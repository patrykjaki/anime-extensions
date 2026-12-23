# Release data format

Version 1. The extension sends facts about each release as JSON in aniyomi's `Video.internalData`, so the app doesn't have to guess them from the title.

## Rules

- `"editotsu": 1` marks the format and its version. Anything else is not this format.
- Every other key is optional. A key is left out when its value isn't known, and the app can then read that detail from the title.
- Ignore keys you don't know.
- Sizes are in bytes. Languages are BCP-47 tags (`ja`, `pt-BR`).
- The video URL is a magnet link that ends in `&index=<fileIdx>`.
- The resolution is not in the JSON. It is in `Video.resolution`.

## Example

```json
{
  "editotsu": 1,
  "infoHash": "05bd3a45...",
  "fileIdx": 4,
  "torrentName": "[Group] Show - S01 [BD 1080p]",
  "fileName": "Show - S01E05.mkv",
  "sizeBytes": 336967292,
  "seeders": 42,
  "leechers": 5,
  "numFiles": 28,
  "tags": { "from": "name", "group": "Group", "source": "BD" },
  "media": {
    "from": "mediainfo",
    "codec": "AV1",
    "bitDepth": 10,
    "width": 1920,
    "height": 1080,
    "audio": [{ "lang": "ja", "codec": "Opus", "channels": 2 }],
    "subtitles": [{ "lang": "en", "format": "ASS", "forced": false }]
  }
}
```

## Release

| Key | Meaning |
|:--|:--|
| `infoHash`, `fileIdx` | The torrent, and the episode's file inside it |
| `torrentName`, `fileName` | Names as published |
| `sizeBytes` | Size of the episode's file |
| `sizeApprox` | `true` when the indexer only gave a rounded size |
| `seeders`, `leechers` | Counts at the time of the search |
| `numFiles` | Files in the torrent. More than 1 means a batch |
| `tracker`, `source` | Ids of the tracker and of the indexer that listed the release |
| `anidbEid`, `anidbAid` | AniDB episode and anime ids |
| `trusted`, `remake` | Marks set by the indexer |

## `tags`: read from the release name

| Key | Meaning |
|:--|:--|
| `group` | Release group |
| `source` | `BD`, `WEB-DL`, `WEBRip` and so on |
| `service` | Streaming service the release was taken from, for example `CR` |
| `revision` | For example `v2` |
| `censorship` | Whether the name says censored or uncensored |

## `media`: what is in the file

`from` says how sure the values are: `mediainfo` was read from the file, `name` was taken from the release name.

| Key | Meaning |
|:--|:--|
| `codec`, `bitDepth`, `hdr` | Video |
| `width`, `height`, `durationSec` | Only with `mediainfo` |
| `audio` | Tracks with `lang`, `codec`, `channels`, `title`, `default`. Only with `mediainfo` |
| `subtitles` | Tracks with `lang`, `format`, `title`, `forced`, `default`. Only with `mediainfo` |
| `audioKind`, `multiSubs` | Only with `name`: `dual`, `dub` or `multi`, and whether it has several subtitles |

## Playing through a debrid service

| Key | Meaning |
|:--|:--|
| `debrid` | Id of the service the user set up |
| `resolve` | `true`: call the extension's `resolveVideo` before playing. If it returns no link, play the magnet |
| `instant` | `true`: the service has the release ready |
