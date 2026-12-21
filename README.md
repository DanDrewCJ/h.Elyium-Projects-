# RuneSquad (Google-less Summoners War Team Builder)

A local-first, Google-free team builder for Summoners War Arena and PvP content. All data is stored locally on your device.

## Prerequisites
* **Node.js & npm** (v18+)
* **Android SDK / Gradle** (only required if compiling an Android APK)

---

## Option 1: Run Locally in Browser
Run the app directly as a local web server on Linux or Android (via Termux):

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd h.Elyium-
   ```

2. **Install dependencies:**
   ```bash
   npm install
   ```

3. **Start the local server:**
   ```bash
   npm run dev
   ```
   Open the `localhost` URL shown in your terminal inside any mobile or desktop browser.

---

## Option 2: Build an Android APK
Wrap the web build using Capacitor to generate a standalone `.apk`:

1. **Build the web assets:**
   ```bash
   npm run build
   ```

2. **Initialize Capacitor & add Android:**
   ```bash
   npm install @capacitor/core @capacitor/cli @capacitor/android
   npx cap init RuneSquad com.dandrewcj.runesquad --web-dir=dist
   npx cap add android
   npx cap sync
   ```

3. **Compile the APK:**
   * **On Linux (Android Studio):** Run `npx cap open android`, then go to **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
   * **On Android (Termux):** Navigate to the `android` folder and run Gradle directly:
     ```bash
     cd android
     ./gradlew assembleDebug
     ```
     Your compiled APK will be located at `android/app/build/outputs/apk/debug/app-debug.apk`.
