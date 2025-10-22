# MikasaTweak

A comprehensive Android tweaking application with root access for advanced system customization and performance optimization. Inspired by Mikasa Ackerman's strength and precision.

## Features

### 🌐 Network Monitor
- Real-time network speed monitoring
- Live bandwidth usage charts
- Download/upload statistics
- Data usage tracking

### 🔄 DNS Changer
- Pre-configured DNS servers (Google, Cloudflare, OpenDNS, etc.)
- Custom DNS server support
- Quick DNS switching
- DNS backup and restore

### ⚡ GPU Governor Control
- GPU frequency scaling
- Performance profiles
- Power saving modes
- Real-time GPU monitoring

### 🖥️ CPU Governor Control
- CPU frequency adjustment
- Multiple governor profiles
- Min/max frequency settings
- Core management

### 🔥 Kernel Flasher
- Safe kernel flashing
- Automatic backup creation
- Flash verification
- Recovery options

### 📜 Script Runner
- Bash script execution
- Root script support
- Script editor with syntax highlighting
- Output logging

### 🚀 Network Tweaks
- TCP optimization
- Buffer size adjustment
- Congestion control
- Performance presets

### 🔧 TCP Configuration
- Advanced TCP settings
- Congestion algorithms
- Window scaling
- Timestamps and ECN

### ℹ️ About
- App information
- Developer credits
- Feature list
- Contact links

## Requirements

- **Android Version**: 7.0+ (API Level 24+)
- **Root Access**: Required for most features
- **Storage**: For kernel backups and scripts

## Installation

1. Download the APK from the [Releases](https://github.com/anothernop/mikasatweak/releases) page
2. Enable "Install from unknown sources" in your device settings
3. Install the APK
4. Grant root permissions when prompted

## Usage

### Network Monitor
1. Open the app and navigate to Network Monitor
2. Tap "Start Monitor" to begin tracking
3. View real-time speed charts and usage statistics

### DNS Changer
1. Go to DNS Changer section
2. Select a preset DNS or enter custom servers
3. Tap "Apply DNS" to change settings

### CPU/GPU Governor
1. Navigate to CPU or GPU Governor section
2. Select desired governor profile
3. Adjust frequency settings if needed
4. Apply changes

### Kernel Flasher
⚠️ **WARNING**: Kernel flashing can potentially brick your device. Always create backups!

1. Go to Kernel Flasher section
2. Backup your current kernel
3. Select a kernel image file
4. Confirm and flash

### Script Runner
1. Open Script Runner
2. Write or load a bash script
3. Tap "Run Script" to execute with root privileges

## Build Instructions

### Prerequisites
- Android Studio Arctic Fox or later
- JDK 17
- Android SDK (API 34)

### Building from Source

1. Clone the repository:
```bash
git clone https://github.com/notedphy/mikasatweakapp.git
cd mikasatweak
```

2. Open the project in Android Studio

3. Build the APK:
```bash
./gradlew assembleDebug
```

4. For release build:
```bash
./gradlew assembleRelease
```

### GitHub Actions

This project uses GitHub Actions for automated builds:

- **Code Quality**: Runs ktlint and detekt
- **Unit Tests**: Executes all unit tests
- **Debug Build**: Creates debug APK for testing
- **Release Build**: Creates signed release APK (main branch only)

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request to MikasaTweak repository

## Dependencies

- [Jetpack Compose](https://developer.android.com/jetpack/compose) - Modern UI toolkit
- [Hilt](https://dagger.dev/hilt/) - Dependency injection
- [Retrofit](https://square.github.io/retrofit/) - HTTP client
- [libsu](https://github.com/topjohnwu/libsu) - Root access library
- [MPAndroidChart](https://github.com/PhilJay/MPAndroidChart) - Chart library
- [Lottie](https://github.com/airbnb/lottie-android) - Animation library

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Disclaimer

**⚠️ IMPORTANT WARNING**: This application requires root access and modifies system files. Improper use can potentially damage your device or cause instability. Always create backups before making changes and use at your own risk. The developer is not responsible for any damage to your device.

## Developer

Developed by **anothernop** with ❤️

- [GitHub](https://github.com/anothernop)
- [Email](mailto:anothernop@example.com)

## Support

If you encounter any issues:

1. Check the [Issues](https://github.com/anothernop/mikasatweak/issues) page
2. Create a new issue with detailed information
3. Include device model, Android version, and steps to reproduce

## Changelog

### v1.0.0
- Initial release of MikasaTweak
- All core features implemented
- Modern Material 3 UI with Mikasa-inspired design
- Root access support
- Real-time monitoring
- Script execution
- Wings of Freedom inspired branding