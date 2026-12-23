# Building

```bash
# test and build
./gradlew :src:all:editotsutorrents:testDebugUnitTest :src:all:editotsutorrents:assembleRelease

# write the repository files to repo/
python3 scripts/build_repo.py

# test against the live services
EDITOTSU_LIVE=1 ./gradlew :src:all:editotsutorrents:testDebugUnitTest --tests '*LiveCheck*' -i
```

The normal tests use recorded responses from `src/all/editotsutorrents/src/test/resources/fixtures`.

## Signing

Without a key, the build is signed with the debug key. To use your own, set all four values, either in `signing.properties` (ignored by git) or as environment variables:

| `signing.properties` | Environment |
|:--|:--|
| `storeFile` | `EXT_STORE_FILE` |
| `storePassword` | `EXT_STORE_PASSWORD` |
| `keyAlias` | `EXT_KEY_ALIAS` |
| `keyPassword` | `EXT_KEY_PASSWORD` |

## Publishing

A push to `main` that changes the code runs [`build.yml`](../.github/workflows/build.yml). It tests, builds with the release key, refuses any other signer and publishes to the [`repo` branch](https://github.com/patrykjaki/anime-extensions/tree/repo).

SHA-256 of the release key's certificate:

```
6290c3ad20ff8222c77b1a5871d8884397004e31fb0658d43db78f4f6210f408
```
