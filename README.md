# CARROM POOL ASSISTANT V1 — Android starter

This is an Android/Kotlin starter project for a floating practice guide.

## Included
- Android app home screen
- Overlay permission request
- MediaProjection screen-capture permission and virtual display session
- Floating guide panel with ON/OFF and CLOSE
- Sample red/white practice guide lines
- GitHub Actions workflow to build a debug APK

## Important limitations
The sample lines are fixed visual guides. This version does **not** detect live carrom coins, identify pockets, calculate real trajectories, or automate shots. The screen-capture session is started but its frames are not yet analysed. Auto-play against other players is not included. Use this as a practice aid only.

## Build on GitHub
1. Upload the contents of this project to the root of your `carrom-pool-assistant-v1` repository, replacing the old HTML-only files if you want this Android project to be the repository's main project.
2. Commit to `main`.
3. Open the repository's **Actions** tab.
4. Select **Build Android APK** and run it, or wait for the push workflow.
5. When completed, open the workflow run and download the `CarromPoolAssistantV1-debug` artifact.

The APK is a debug build for testing, not a Play Store release.
