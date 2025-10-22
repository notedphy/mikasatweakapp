# Changelog

## [1.0.0] - 2024-10-22

### Added
- Initial release of MikasaTweak
- Changed application name from Android Tweaks to MikasaTweak
- Updated package name to `com.anothernop.mikasatweak`
- Generated custom app icon with "MT" branding
- Updated all UI themes to use MikasaTweak branding
- Added Mikasa-inspired color scheme

### Features
- 🌐 Real-time Network Monitor with live charts
- 🔄 DNS Changer with preset and custom DNS servers
- ⚡ GPU Governor Control with root access
- 🖥️ CPU Governor Control with frequency adjustment
- 🔥 Kernel Flasher with safety checks and backup
- 📜 Bash Script Runner with syntax highlighting
- 🚀 Network Performance Tweaks
- 🔧 Advanced TCP Configuration
- ℹ️ About screen with Mikasa Ackerman inspiration

### Technical
- Updated all package declarations from `com.anothernop.androidtweaks` to `com.anothernop.mikasatweak`
- Fixed all import statements throughout the codebase
- Updated AndroidManifest.xml with new theme and package names
- Updated build.gradle with new applicationId and namespace
- Created utility classes for root access, network monitoring, and constants
- Added NetworkMonitorService for background monitoring
- Added BootReceiver for auto-start functionality
- Updated GitHub Actions workflows with new app name
- Updated README.md with MikasaTweak branding
- Added proper ProGuard rules for all dependencies

### Dependencies
- Jetpack Compose for modern UI
- Hilt for dependency injection
- libsu for root access
- MPAndroidChart for network charts
- Retrofit for network operations
- Lottie for animations
- Material Design 3 components

### Build Configuration
- Updated Gradle wrapper to version 8.4
- Configured proper build variants (debug/release)
- Added signing configuration for release builds
- Set up ProGuard for code obfuscation
- Configured GitHub Actions for CI/CD pipeline

### Icons and Assets
- Generated custom app icon with "MT" letters
- Blue gradient background matching Mikasa theme
- Added adaptive icon support
- Created proper mipmap directories for different densities

### Theme
- Updated Material 3 theme with Mikasa colors
- Added custom primary, secondary, and accent colors
- Updated dark/light theme support
- Enhanced About screen with Mikasa Ackerman inspiration

### Bug Fixes
- Fixed package name inconsistencies
- Removed problematic dependencies (AAChartCore, Termux)
- Added missing utility classes
- Fixed import statements throughout the project
- Resolved build configuration issues

### Documentation
- Updated README.md with new app name and features
- Added comprehensive installation instructions
- Updated build instructions
- Added contribution guidelines
- Updated changelog and version information

---

## Upcoming Features
- [ ] More advanced network monitoring features
- [ ] Additional CPU/GPU tuning options
- [ ] Backup and restore functionality
- [ ] Script library and community scripts
- [ ] More customization options
- [ ] Performance benchmarking tools