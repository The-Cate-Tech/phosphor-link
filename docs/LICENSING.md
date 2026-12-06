# Licensing

Phosphor Link is free software: **GPL-3.0-or-later**, copyright Dennis Godowsky. The full
text is [LICENSE](../LICENSE). "Phosphor" and "Cate-Tech" as names are covered by
[TRADEMARKS.md](../TRADEMARKS.md): the code is yours to use under the GPL; the names say
who made a build.

## What's inside the APK, and under what

Every part is under a licence that allows it inside a GPL-3.0 app.

| Library | Licence | Used for |
|---|---|---|
| AndroidX (Activity, Lifecycle) and Jetpack Compose with Material 3 | Apache-2.0 | the screens |
| Kotlin standard library, kotlinx.coroutines | Apache-2.0 | the language, background work |
| kotlinx.serialization | Apache-2.0 | reading the computer's answers |
| ZXing core and zxing-android-embedded | Apache-2.0 | scanning the pairing code, without Google Play services |

Paparazzi (Apache-2.0) is used only to draw the README's screenshots on a computer; it is
a test tool and nothing of it is in the APK.

## What the APK carries, and why

An APK is a distribution of its own, so it carries everything the licences of its parts
ask for, inside it (`app/src/main/assets/licenses/`), shown on its **Licences** screen
(⋮ → About & licences):

| Obligation | How |
|---|---|
| The GPL text goes with the app | `COPYING.txt`, the same text as `LICENSE` |
| Where the source is | `NOTICES.md` names this repository and the version's tag; GitHub's build log shows the APK made from it |
| Apache-2.0: the licence, and any NOTICE file | `Apache-2.0.txt`, and ZXing's `NOTICE` as `ZXing-NOTICE.txt` |

## Keeping it true

`scripts/check-licences.py` runs before every build on GitHub and fails when:

- a library is added to `app/build.gradle.kts` without a line in `NOTICES.md`
- a file `NOTICES.md` names isn't in the app
- `COPYING.txt` differs from `LICENSE`

So a new dependency can't arrive without its licence travelling with it.

## How it's written

Phosphor Link is written by Dennis Godowsky with Claude, Anthropic's AI model, as a
programming assistant. Commits made that way say so in a `Co-Authored-By` line. Dennis
directs the design, decides, tests on his own phone and owns the result.
