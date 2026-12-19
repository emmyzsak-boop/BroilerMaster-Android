# BroilerMaster Android
This project wraps the offline BroilerMaster HTML dashboard in an Android app and schedules native daily task notifications.

## Build the APK using GitHub Actions
1. Upload all files and folders in this project to the root of a GitHub repository, including `.github/workflows`.
2. Open the repository's **Actions** tab.
3. Select **Build BroilerMaster APK** → **Run workflow**.
4. When the run finishes, open it and download **BroilerMaster-debug-apk**.
5. Extract `app-debug.apk` from the downloaded artifact ZIP and install it on your Android phone.

The workflow also runs when code is pushed to `main` or `master`. This is a debug APK for direct testing, not a Play Store release. Farm data is local to the app; export backups from the app before uninstalling or clearing its storage. Android notification permissions and battery controls may affect reminders.

## Pre-arrival budget calculator
The app includes a live estimator for chick purchase cost, starter/grower/finisher feed by bag size and current bag prices, vaccines/medicines, litter, labour, heating/fuel, transport, equipment, other costs, and an adjustable emergency reserve. Enter supplier quotes for your location; default feed consumption is an editable planning assumption, not a guarantee.
