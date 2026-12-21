package eu.kanade.tachiyomi.animeextension.all.editotsutorrents

import eu.kanade.tachiyomi.animeextension.all.editotsutorrents.EpisodeMatcher.Numbering
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** Release names list alternate titles as "A / B - 02"; torrent file paths use '/' for folders. */
class AlternateTitleTest {
    private val aid = 9541
    private val ep = EpisodeRef(
        aid = aid, eid = null, anidbEp = 2, season = 1, seasonEp = 2, absolute = 2,
        query = "Shingeki no Kyojin", titles = Titles.keys(listOf("Shingeki no Kyojin", "Attack on Titan")),
    )

    private fun candidates(name: String, tagged: Boolean): List<Selection.Candidate> {
        val json = org.json.JSONObject()
            .put("info_hash", "0123456789abcdef0123456789abcdef01234567")
            .put("title", name)
            .put("num_files", 1)
        if (tagged) json.put("anidb_aid", aid)
        return Selection.candidates(listOf(ToshoParser.parseRow(json)!!), ep)
    }

    @Test
    fun `a later season named only in the first title is rejected`() {
        val name = "Shingeki no Kyojin The Final Season Part 2 / Kyojin F Part 2 - 02"
        assertEquals("title continues: thefinalseasonpart2", EpisodeMatcher.rejectReason(name, ep, requireTitle = false))
        assertTrue(candidates(name, tagged = true).isEmpty())
        assertTrue(candidates(name, tagged = false).isEmpty())
    }

    @Test
    fun `a later season is rejected whichever title names it`() {
        for (name in listOf(
            "[Group] Shingeki no Kyojin / Attack on Titan The Final Season - 02 [1080p]",
            "[Group] Attack on Titan The Final Season / Shingeki no Kyojin - 02 [1080p]",
            "[Group] AoT / Attack on Titan The Final Season / Shingeki no Kyojin - 02 [1080p]",
        )) {
            assertNotNull(name, EpisodeMatcher.rejectReason(name, ep, requireTitle = false))
            assertTrue(name, candidates(name, tagged = true).isEmpty())
        }
    }

    @Test
    fun `a season number in any title counts`() {
        val name = "[Group] Attack on Titan Season 2 / Shingeki no Kyojin - 02 [1080p]"
        assertEquals(Numbering.Single(2, 2), EpisodeMatcher.numbering(name))
        assertTrue(EpisodeMatcher.contradicts(name, ep))
    }

    @Test
    fun `dual-title releases of the entry are accepted`() {
        for (name in listOf(
            "[Group] Shingeki no Kyojin / Attack on Titan - 02 [1080p]",
            "[Group] Attack on Titan / Shingeki no Kyojin - 02 [1080p]",
            "[Group] Shingeki no Kyojin - 02 / Attack on Titan - 02 [1080p]",
            "[Group] Shingeki no Kyojin S01E02 / Attack on Titan [1080p]",
            "[Group] Attack on Titan Season 1 / Shingeki no Kyojin - 02 [1080p]",
            "進撃の巨人 / Shingeki no Kyojin - 02 [1080p]",
            "[Group] Shingeki no Kyojin / 進撃の巨人 - 02 [1080p]",
            "[Group] Shingeki no Kyojin / AoT - 02 [1080p]",
        )) {
            for (tagged in listOf(true, false)) {
                assertTrue("$name tagged=$tagged", candidates(name, tagged).singleOrNull() is Selection.Candidate.Direct)
            }
        }
    }

    @Test
    fun `a slash inside a title does not split it`() {
        val fate = ep.copy(titles = Titles.keys(listOf("Fate/stay night")))
        assertNull(EpisodeMatcher.rejectReason("[Group] Fate/stay night - 02 [1080p]", fate, requireTitle = true))
        assertNotNull(EpisodeMatcher.rejectReason("[Group] Fate/stay night Unlimited Blade Works - 02 [1080p]", fate, requireTitle = true))
    }

    @Test
    fun `files in a torrent are judged by their file name only`() {
        val files = listOf(
            TorrentFile(0, "Attack on Titan Season 1-4 + OVAs/Shingeki no Kyojin The Final Season/Shingeki no Kyojin The Final Season - 02.mkv", 300, isPad = false),
            TorrentFile(1, "Attack on Titan Season 1-4 + OVAs/Season 2/Shingeki no Kyojin S02E02.mkv", 200, isPad = false),
            TorrentFile(2, "Attack on Titan Season 1-4 + OVAs / Extras / Shingeki no Kyojin - 02.mkv", 100, isPad = false),
        )
        assertEquals(2, EpisodeMatcher.pickFile(files, ep, rowIsThisEpisode = false)?.index)
    }
}
