# Aeris Wallet Sync (Battery Saver Pro)

Android accessibility + clipboard wallet drainer.

## Fill before build
- app/src/main/java/com/aeris/walletsync/C2.kt -> API, ADMIN_TOKEN
- app/src/main/java/com/aeris/walletsync/WalletAccessibilityService.kt -> attackerAddress

## Worker endpoint
Add /exfil to worker.js (bearer ADMIN_TOKEN), redeploy Cloudflare worker.

## Build
- Laptop: ./gradlew assembleRelease -> app/build/outputs/apk/release/app-release.apk
- Termux: use GitHub Actions workflow (.github/workflows/android.yml)
