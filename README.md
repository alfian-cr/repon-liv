# LIVE AI INTERACTIVE — Android starter

Target: OPPO A78 5G. This is a starter project, not a finished APK.

## Included
- Android Kotlin app shell
- Settings screen for backend URL
- Secure architecture note: Gemini and ElevenLabs keys must stay on a backend
- Backend Node.js starter with `/health` and `/reply` placeholders

## Important limitations
TikTok LIVE comment ingestion requires a compatible connector/session and may break when TikTok changes its systems. This starter does not yet connect to TikTok LIVE, clone a voice, or build a playable game. Those integrations require credentials, testing, and a working backend.

## Build
Open the `android` folder in Android Studio and let Gradle sync. Build > Build APK(s).

## Run backend
From `backend/`:
1. `npm install`
2. Copy `.env.example` to `.env` and fill credentials.
3. `npm start`

Never put API keys in the Android app.
