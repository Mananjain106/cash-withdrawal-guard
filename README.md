# cash-withdrawal-guard

Asks a customer for a face check only when a risk rule fires, so most sessions are never interrupted.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

- [ ] The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- [ ] Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- [ ] Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- [ ] Run it on a real arm64 phone. The emulator camera is not good enough for liveness.
- [ ] Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## Questions

### Can it replace signature checks?

That is a compliance question, not a technical one. Write down what a pass is allowed to unlock before you ship.

### Where do the rules come from?

They are my guess at sensible defaults. Replace them with whatever your fraud team actually sees.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Nothing in this project makes a network call.

### Is this production ready?

Still being filled in. The roadmap below is what I intend to do next.

## Files

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `RiskRules.kt`
- `StepUpViewModel.kt`
- `Ui.kt`

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent.
