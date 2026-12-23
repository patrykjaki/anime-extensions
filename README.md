<div align="center">

<img src="src/all/editotsutorrents/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="Editotsu" width="112">

# Editotsu Extensions

Anime extensions made for [Editotsu](https://github.com/patrykjaki/editotsu). They also work in Aniyomi.

[![Add to Editotsu](https://img.shields.io/badge/Add%20to-Editotsu-1f8a8a?style=for-the-badge)](https://intradeus.github.io/http-protocol-redirector/?r=editotsu://add-repo?type=anime%26url=https://raw.githubusercontent.com/patrykjaki/anime-extensions/repo/index.min.json)
[![Add to Aniyomi](https://img.shields.io/badge/Add%20to-Aniyomi-d32f2f?style=for-the-badge)](https://intradeus.github.io/http-protocol-redirector/?r=aniyomi://add-repo?url=https://raw.githubusercontent.com/patrykjaki/anime-extensions/repo/index.min.json)

[![Build](https://github.com/patrykjaki/anime-extensions/actions/workflows/build.yml/badge.svg)](https://github.com/patrykjaki/anime-extensions/actions/workflows/build.yml)

</div>

## Install

Open this page on your phone and tap a button above, or add this address as an anime extension repository:

```
https://raw.githubusercontent.com/patrykjaki/anime-extensions/repo/index.min.json
```

## Editotsu Torrents

Finds torrent releases for the episode you want to watch.

- **The right episode.** Releases are matched by episode id and by name, so other seasons and shows with the same title are left out.
- **Batches too.** From a full season, only the file of your episode is played.
- **Details you can trust.** Codec, HDR, audio and subtitle tracks are read from the file's own report when there is one, and from the release name otherwise.
- **Newest version first.** Replaced versions of a release are hidden. A setting shows them.
- **Debrid, if you use it.** TorBox, Real-Debrid, AllDebrid, Premiumize and Debrid-Link.

### Which app?

| | Editotsu | Aniyomi |
|:--|:--|:--|
| Playing torrents | Built in | Needs TorrServer |
| Choosing a release | Sort by seeders, size or quality. Filter by resolution, codec, HDR and group. | A list with name, size and seeders |

## Problems

[Open an issue](https://github.com/patrykjaki/anime-extensions/issues) with the show, the episode and the release name.

## For developers

- [Release data format](docs/release-data.md): what the extension sends to the app. Other apps and extensions are welcome to use it.
- [Building](docs/building.md): build, test and sign the extension yourself.

## Disclaimer

This repository hosts no media and no torrent files. The extension reads public indexers and passes their links to the app. It is not affiliated with Aniyomi, Kitsu, AniList, AniDB, any indexer or any release group.

Show data comes from [Kitsu](https://kitsu.app), with [AniList](https://anilist.co) as the fallback, and episode ids from [ani.zip](https://api.ani.zip). The API stubs come from [aniyomiorg/extensions-lib](https://github.com/aniyomiorg/extensions-lib) (Apache-2.0, compile-only).
