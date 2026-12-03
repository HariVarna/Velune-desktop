
<div align="center">

 <img src="https://raw.githubusercontent.com/HariVarna/Velune-desktop/main/desktop/icons/velune.png" width="110" />

</div>

# 🌌 Velune Desktop
<div align="center">

<pre>
██╗   ██╗███████╗██╗     ██╗   ██╗███╗   ██╗███████╗
██║   ██║██╔════╝██║     ██║   ██║████╗  ██║██╔════╝
██║   ██║█████╗  ██║     ██║   ██║██╔██╗ ██║█████╗
╚██╗ ██╔╝██╔══╝  ██║     ██║   ██║██║╚██╗██║██╔══╝
 ╚████╔╝ ███████╗███████╗╚██████╔╝██║ ╚████║███████╗
  ╚═══╝  ╚══════╝╚══════╝ ╚═════╝ ╚═╝  ╚═══╝╚══════╝
</pre>

</div>

### 🎧 YouTube Music Desktop Client for Windows (`.exe`)

🚫 No Ads • 💰 No Subscription • ⚡ Self-Contained Windows `.exe`

<div align="center">

![Release](https://img.shields.io/github/v/release/HariVarna/Velune-desktop?style=for-the-badge&logo=github&logoColor=white&labelColor=18181B&color=3B82F6)
![Downloads](https://img.shields.io/github/downloads/HariVarna/Velune-desktop/total?style=for-the-badge&logo=github&logoColor=white&labelColor=18181B&color=10B981)
![Stars](https://img.shields.io/github/stars/HariVarna/Velune-desktop?style=for-the-badge&logo=github&logoColor=white&labelColor=18181B&color=F59E0B)
![License](https://img.shields.io/github/license/HariVarna/Velune-desktop?style=for-the-badge&labelColor=18181B&color=EF4444)

<br>

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Compose Desktop](https://img.shields.io/badge/Compose%20Desktop-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)
![Windows x64](https://img.shields.io/badge/Windows%20x64-.exe-0078D6?style=for-the-badge&logo=windows&logoColor=white)

</div>


<br>
<hr>

⚠️ Fork & Upstream Notice

This repository (`HariVarna/Velune-desktop`) is a Windows Desktop conversion/fork of [Velune](https://github.com/nikhilvishwakarma00/Velune) by Nikhil Vishwakarma, built with Compose Multiplatform Desktop and packaged as a standalone Windows `.exe` installer and portable `.exe` app.

Releases published from `HariVarna/Velune-desktop` are **desktop fork releases** and are **not** official upstream releases from `nikhilvishwakarma00/Velune`.

<hr>
<br>

## 📥 Download Windows `.exe`

<div align="center">

<a href="https://github.com/HariVarna/Velune-desktop/releases/latest">
  <img src="assets/badge_github.png" height="54" alt="Download Windows .exe from GitHub Releases">
</a>

</div>

1. Go to [GitHub Releases](https://github.com/HariVarna/Velune-desktop/releases/latest).
2. Download **`Velune-Setup-<version>-x64.exe`** (Windows installer, per-user — no admin required) or **`Velune-Portable-<version>-x64.zip`** (extract and run `Velune.exe`).
3. Both distributions bundle a self-contained **JDK 21 runtime** and standalone **`ffplay.exe`** — no Java or FFmpeg installation is needed.
   > If Windows SmartScreen warns about an unsigned publisher on first run, click **More info → Run anyway**.


## 🚀 Why Velune?

Velune is not just another music player — it's a **complete reimagination of YouTube Music**.

* ⚡ **Faster** than the official app
* 🎵 Built for audiophiles & power users
* 📦 True offline-first experience
* 🎨 Stunning **Material You** interface

> 💡 This is YouTube Music — *but unlocked*

---

## 🎯 Highlight Feature

### 🎤 Real-Time Synced Lyrics

Experience lyrics like never before:

- Word-by-word sync  
- Smooth animations  
- Translation support  
- Fully immersive playback  

---

## 📸 Preview

<div align="center">

<img src="screenshots/Home.png" width="140"/>
<img src="screenshots/Now Playing.png" width="140"/>
<img src="screenshots/History.png" width="140"/>
<img src="screenshots/Stats.png" width="140"/>

<br/>

<img src="screenshots/Library.png" width="140"/>
<img src="screenshots/Settings.png" width="140"/>
<img src="screenshots/About.png" width="140"/>

</div>



---

## ✨ Features

### 🎵 Core Experience
- Ad-Free Playback  
- Full Library Sync  
- Offline Caching (Encrypted)  
- Background Playback  

### 🔊 Audio Engine
- Gapless Playback  
- Crossfade Engine  
- Silence Skipping  
- Loudness Normalization (EBU R128)  
- Tempo & Pitch Control  
- System EQ Integration  

### 🎨 UI & Discovery
- Material You (Dynamic Colors)  
- Synced Lyrics + Translation  
- Discord Rich Presence  
- Personalized Home Feed  
- Year in Review Stats  
- Custom Animated Loader  

---

## 🛠 Desktop Tech Stack & Project Structure

| Layer | Stack |
|------|------|
| Language | Kotlin (JVM 21) |
| UI | Compose Multiplatform Desktop + Material 3 (`m3color`) |
| Audio | Bundled `ffplay.exe` + `:innertube` (`NewPipeExtractor` + `Rhino`) |
| Lyrics | BetterLyrics (TTML) + SimpMusic + LrcLib + KuGou + YouTube Music |
| Persistence | Per-user JSON storage (`%LOCALAPPDATA%\Velune\state.json`) |
| Packaging | Compose Desktop (`jpackage` `.exe` / `.msi` / portable `.zip`) |

```bash
Velune-desktop/
├── desktop/        # Compose Desktop UI, player, miniplayer, icons & packaging
├── innertube/      # YouTube Music API & stream resolver
├── betterlyrics/   # Synced TTML lyrics provider
├── simpmusic/      # Synced lyrics provider
├── lrclib/         # LrcLib lyrics provider
├── kugou/          # KuGou lyrics provider
└── canvas/         # Canvas metadata client
```

### ⌨️ Desktop Keyboard Shortcuts
- `F11` / `Esc`: Toggle Fullscreen (or exit Now Playing)
- `Ctrl + Space`: Play / Pause
- `Ctrl + Left` / `Ctrl + Right`: Previous / Next track
- `Ctrl + Up` / `Ctrl + Down`: Volume Up / Down
- `Ctrl + M`: Toggle Portable MiniPlayer / Dynamic Island
- `Ctrl + L`: Toggle Full-Screen Now Playing & Lyrics
- `Ctrl + +` / `Ctrl + -`: Resize Window

### 💻 Run & Build `.exe` Locally

**Requirements:** Windows x64 + **JDK 21** (no Android SDK needed)

```powershell
git clone https://github.com/HariVarna/Velune-desktop.git
cd Velune-desktop

# Run in development mode
.\run-desktop.ps1

# Run offline tests
.\gradlew.bat test --no-daemon

# Build Windows x64 .exe installer, .msi, and portable .zip
.\run-desktop.ps1 -PackageExe
```

*(For local audio packaging, place a standalone Windows x64 `ffplay.exe` at `desktop/appResources/windows/ffplay.exe` — GitHub Actions stages it automatically.)*

---

## 📦 GitHub `.exe` Release Pipeline

Pushing a version tag matching `v*` (e.g., `v1.2.2`, or `v1.2.2-rc1` for a prerelease) triggers [Desktop Release (Windows)](.github/workflows/desktop-release.yml):

```powershell
# 1. Update veluneDesktopVersion in gradle.properties and commit
git tag v1.2.2
git push origin v1.2.2
```

GitHub Actions automatically runs tests, bundles JDK 21 + standalone `ffplay.exe`, packages the installers, and publishes:
- `Velune-Setup-<version>-x64.exe`
- `Velune-Portable-<version>-x64.zip`
- `Velune-<version>-x64.msi`
- `SHA256SUMS.txt`

*(See [DESKTOP_RELEASE_GUIDE.md](DESKTOP_RELEASE_GUIDE.md) and [WINDOWS_X64_RELEASE.md](WINDOWS_X64_RELEASE.md) for optional Authenticode signing secrets and details.)*

-------------------------------------------------------------------------

## 💬 Community

Have a feature request, found a bug,
or just want to share your favorite music setups? Join the official Velune community!

* *Discord:* [Join the Velune Server](https://discord.gg/cJNHTdpP6H)
* *GitHub Discussions:* [Open a Discussion](https://github.com/nikhilvishwakarma00/Velune/discussions)



--------------------------------------------------------------------------------------------------------------


🙌 Credits\
Huge respect to these projects:

Archivetune -base framework

Metrolist

InnerTune

Kizzy

SimpMusic

BetterLyrics

⚖️ Legal
Velune is an independent client and is not affiliated with YouTube or Google.\
Please support artists through official platforms ❤️\
Licensed under GPL-3.0
 

💙 Built with passion by Nikhil\
⭐ Star the repo if Velune impressed you\
🚀 Help it reach more people

## 🔗 Star History

<div align="center">
  <a href="https://star-history.com/HariVarna/Velune-desktop&Date">
    <picture>
      <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=HariVarna/Velune-desktop&type=Date&theme=dark" />
      <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/svg?repos=HariVarna/Velune-desktop&type=Date" />
      <img alt="Star History Chart" src="https://api.star-history.com/svg?repos=HariVarna/Velune-desktop&type=Date" />
    </picture>
  </a>

  <br/>
  <br/><br/>
</div>
 
