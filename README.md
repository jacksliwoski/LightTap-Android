# Light Tap - Android Edition

<img src="https://img.shields.io/badge/Platform-Android-green.svg" alt="Android"/> <img src="https://img.shields.io/badge/Version-1.0--beta-orange.svg" alt="Version"/> <img src="https://img.shields.io/badge/Language-Kotlin-purple.svg" alt="Kotlin"/>

Light Tap is a therapeutic sensory game designed to help ease the effects of anxiety and ADHD. Originally built for Apple Watch, this is the Android mobile version.

## What It Does

The app creates a calming, interactive experience where colored lights appear on your screen at various intervals. Users tap these lights to remove them, receiving sensory feedback through:

- **Haptic vibrations** (adjustable intensity: light, medium, strong)
- **Themed sounds** (wind, ocean, forest)
- **Visual effects** (particle animations, animated backgrounds)
- **Parallax effect** (background responds to device motion using the accelerometer)

## Features

### Three Themed Environments

1. **Sunset Glow** 🌅
   - Orange/red gradients with yellow/white lights
   - Wind sounds

2. **Ocean Lights** 🌊
   - Blue/teal gradients with silver/pearl/seafoam lights
   - Ocean sounds

3. **Forest Twilight** 🌲
   - Green/amber gradients with yellow/lavender/pale green lights
   - Forest sounds

### Customizable Settings

- **Pace**: Controls how frequently lights appear
  - Slow (2 seconds)
  - Medium (1 second)
  - Fast (0.5 seconds)

- **Haptic feedback**: Toggle on/off and adjust intensity (light/medium/strong)
- **Sound**: Toggle on/off with theme-specific ambient sounds
- **Parallax effect**: Background subtly moves using the device's accelerometer

## Technical Architecture

Built with modern Android development tools:

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM (Model-View-ViewModel)
- **Key Components**:
  - `GameViewModel` - Main game logic and state management
  - `Theme.kt` - Three visual themes with color schemes
  - `HapticManager.kt` - Vibration feedback system
  - `SoundManager.kt` - Audio playback
  - `ParticleManager.kt` - Visual particle effects
  - `SettingsManager.kt` - Persistent settings using DataStore

The game prevents lights from overlapping (`GameViewModel.kt:67`) and creates an immersive, calming experience designed for stress relief and focus.

---

## Building and Testing on Windows

### Prerequisites

1. **Install Java Development Kit (JDK)**
   - Download JDK 17 or higher from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/)
   - Add JDK to your PATH environment variable

2. **Install Android Studio**
   - Download from [developer.android.com/studio](https://developer.android.com/studio)
   - During installation, select:
     - Android SDK
     - Android SDK Platform
     - Android Virtual Device (AVD)

3. **Configure Android SDK**
   - Open Android Studio
   - Go to `Tools > SDK Manager`
   - Install:
     - Android SDK Platform 34 (or latest)
     - Android SDK Build-Tools
     - Android Emulator

### Method 1: Using Android Studio (Recommended)

#### Step 1: Open Project
1. Launch Android Studio
2. Click `File > Open`
3. Navigate to the `LightTap-Android` folder
4. Click `OK`
5. Wait for Gradle sync to complete (can take 5-10 minutes first time)

#### Step 2: Set Up Emulator
1. Click `Tools > Device Manager`
2. Click `Create Device`
3. Select a phone (e.g., Pixel 5)
4. Download and select a system image (e.g., Android 13 - API 33)
5. Click `Finish`

#### Step 3: Run the App
1. Select your emulator from the device dropdown (top toolbar)
2. Click the green ▶️ Run button
3. Wait for emulator to boot and app to install
4. The app should launch automatically!

### Method 2: Using Physical Android Device

#### Step 1: Enable Developer Options on Your Phone
1. Open `Settings` on your Android device
2. Go to `About phone`
3. Tap `Build number` 7 times
4. Go back to `Settings > System > Developer options`
5. Enable `USB debugging`

#### Step 2: Connect via USB
1. Connect your phone to your Windows PC via USB cable
2. On your phone, allow USB debugging when prompted
3. In Android Studio, your device should appear in the device dropdown
4. Click the Run button

#### Step 3: Wireless Debugging (Android 11+) - Optional
1. On your phone, go to `Developer options > Wireless debugging`
2. Enable wireless debugging
3. Tap `Pair device with pairing code`
4. In Android Studio, go to `Pair Devices Using Wi-Fi`
5. Enter the pairing code
6. Your device should now appear wirelessly!

### Method 3: Command Line Build

#### Build APK
```bash
# Navigate to project directory
cd LightTap-Android

# Make gradlew executable (Git Bash or WSL)
chmod +x gradlew

# Build debug APK
./gradlew assembleDebug

# APK will be at: app/build/outputs/apk/debug/app-debug.apk
```

#### Install APK on Device
```bash
# Make sure ADB is in your PATH
# Find ADB at: C:\Users\YourName\AppData\Local\Android\Sdk\platform-tools

# Install APK
adb install app/build/outputs/apk/debug/app-debug.apk
```

### Troubleshooting

#### Gradle Sync Failed
- Check internet connection
- Click `File > Invalidate Caches / Restart`
- Delete `.gradle` folder and sync again

#### Emulator Won't Start
- Enable virtualization in BIOS (Intel VT-x or AMD-V)
- Install Intel HAXM: [github.com/intel/haxm](https://github.com/intel/haxm)
- Try ARM64 system image instead of x86

#### App Crashes on Launch
- Check Logcat in Android Studio (bottom panel)
- Ensure minimum Android version is 7.0 (API 24) or higher

#### No Sound Playing
- Add your own audio files to `app/src/main/res/raw/`:
  - `wind_ambient.mp3`
  - `ocean_ambient.mp3`
  - `forest_ambient.mp3`
  - `tap_sound.mp3`
- Free sources: [Freesound.org](https://freesound.org), [Pixabay](https://pixabay.com/sound-effects/)

#### Device Not Detected
- Install device drivers (usually automatic on Windows)
- Try different USB cable/port
- Restart ADB: `adb kill-server && adb start-server`

### Performance Tips

- For best performance, use a device with:
  - Android 7.0 (API 24) or higher
  - Accelerometer sensor (for parallax effect)
  - Good vibration motor (for haptics)

---

## Adding Custom Sounds

1. Find or create ambient sound files (MP3 or OGG format)
2. Name them:
   - `wind_ambient.mp3` (for Sunset Glow)
   - `ocean_ambient.mp3` (for Ocean Lights)
   - `forest_ambient.mp3` (for Forest Twilight)
   - `tap_sound.mp3` (tap feedback sound)
3. Place in `app/src/main/res/raw/`
4. Rebuild the app

**Recommended Sources**:
- [Freesound.org](https://freesound.org) (Creative Commons)
- [ZapSplat.com](https://www.zapsplat.com)
- [Pixabay Sound Effects](https://pixabay.com/sound-effects/)

---

## Project Structure

```
LightTap-Android/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/lighttap/android/
│   │       │   ├── MainActivity.kt
│   │       │   ├── model/
│   │       │   │   ├── Theme.kt
│   │       │   │   ├── GameSettings.kt
│   │       │   │   ├── Light.kt
│   │       │   │   └── Particle.kt
│   │       │   ├── manager/
│   │       │   │   ├── HapticManager.kt
│   │       │   │   ├── SoundManager.kt
│   │       │   │   ├── ParticleManager.kt
│   │       │   │   └── SettingsManager.kt
│   │       │   ├── viewmodel/
│   │       │   │   └── GameViewModel.kt
│   │       │   └── ui/
│   │       │       ├── GameScreen.kt
│   │       │       └── SettingsScreen.kt
│   │       ├── res/
│   │       │   ├── raw/           # Audio files go here
│   │       │   ├── values/
│   │       │   └── ...
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

---

## License

This is a beta version. Created as a therapeutic tool for anxiety and ADHD management.

---

## Support

For issues or questions:
1. Check the Troubleshooting section above
2. Review Logcat output in Android Studio
3. Ensure all prerequisites are installed correctly

---

**Enjoy your calming Light Tap experience!** ✨
