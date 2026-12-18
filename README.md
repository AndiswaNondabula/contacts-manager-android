# Contacts Manager

An Android coursework app in Java for viewing, adding and editing contacts. It presents contacts as expandable cards, stores them locally and opens the device's dialler or messaging app through Android intents.

**Author:** Andiswa Nondabula  
**Context:** Practical 2, Task 2 coursework  
**Status:** Academic prototype. Application code and build configuration are preserved from the submitted project. The Android build and device behaviour have not been verified during portfolio preparation.

## What the project demonstrates

- **Android UI development:** a two-column `RecyclerView`, a custom adapter, `CardView` components and XML layouts.
- **Activity navigation:** passing contact details into an add/edit screen using intent extras.
- **Local persistence:** serializing the contact list to a private application file and loading it at startup.
- **Platform integration:** opening a dialler or SMS composer for a selected contact.
- **Java data modelling:** a serializable contact model and a singleton manager shared by the screens.

## Features

| Feature | Current implementation |
| --- | --- |
| Contact list | Two columns of cards showing each contact's name, phone number and avatar. |
| Expandable actions | Tap a card to reveal edit, message and dial buttons. One card is expanded at a time. |
| Add and edit | Enter a name and phone number, choose a bundled avatar and save the contact. |
| Avatar selection | **Change Image** cycles through ten preset images. A fallback image is also included. |
| Persistence | Saves the list to `contacts.dat` using Java object serialization in app-private internal storage. |
| Phone actions | Uses `ACTION_DIAL` and `ACTION_SENDTO` to hand off to the installed dialler and SMS composer. |
| Sample data | Seeds ten sample contacts when a saved list cannot be loaded. |

The app maintains its own contact list. It does not read or modify the phone's system address book, and the manifest requests no contact, call or SMS permissions. The phone actions open another app for the user to complete the action.

## Open and run

### Requirements

- Android Studio with support for Android Gradle plugin 8.11.2.
- Android SDK Platform 36.
- A compatible Gradle JDK; AGP 8.11 requires at least JDK 17.
- An Android emulator or connected device. API 36 is a suitable first validation target.

The project includes Gradle Wrapper 8.13. Its Java source/target setting is 11, which is separate from the JDK used to run Gradle. The official [AGP 8.11 compatibility table](https://developer.android.com/build/releases/agp-8-11-0-release-notes) documents the Gradle, SDK and JDK requirements.

### Android Studio

1. Clone or download this repository.
2. Choose **Open** in Android Studio and select the folder containing `settings.gradle.kts`.
3. Install Android SDK Platform 36 if requested, configure the Gradle JDK and allow Gradle sync to download dependencies.
4. Select the `app` run configuration and an emulator or connected device, then click **Run**.
5. The launcher opens the contacts list. With no saved file, the app loads its sample contacts.

### Try the main flow

1. Tap the **+** button to add a contact.
2. Enter a name and phone number. For testing phone actions, use a number you control.
3. Tap **Change Image** to cycle through the preset avatars.
4. Tap **Save** to return to the list.
5. Tap a contact card to show its action buttons, then use the edit icon to update the contact.
6. Use the message or dial icon to open the corresponding device app. Availability depends on the emulator or device configuration.
7. Close and relaunch the app to check that saved contacts are restored.

This walkthrough describes the intended source behaviour. Device execution remains to be checked.

### Command-line build

After configuring the JDK and Android SDK, run from the repository root:

**Windows PowerShell**

```powershell
.\gradlew.bat assembleDebug
```

**macOS / Linux**

```bash
bash ./gradlew assembleDebug
```

These commands are provided for setup; a full Android build was not run during portfolio preparation.

## Build configuration

| Setting | Configured value |
| --- | --- |
| Application language | Java, source/target compatibility 11 |
| Android Gradle plugin | 8.11.2 |
| Gradle wrapper | 8.13 |
| Compile / target SDK | 36 / 36 |
| Declared minimum SDK | 24 |
| Application ID | `com.example.contacts` |
| UI libraries | AndroidX AppCompat, Activity, ConstraintLayout, CardView and Material Components; the source also uses RecyclerView. |
| Storage | Java object serialization to app-private `contacts.dat` |

## Source guide

The Java source is in [`app/src/main/java/com/example/contacts/`](app/src/main/java/com/example/contacts/).

| File | Responsibility |
| --- | --- |
| `Contact.java` | Serializable name, phone number and avatar index; sample contact list. |
| `ContactManager.java` | Shared contact collection, add operation, file save and load. |
| `ContactsListActivity.java` | Launcher screen, list layout, startup load and list refresh. |
| `ContactsAdapter.java` | Card binding, expansion state and edit/message/dial actions. |
| `ContactActivity.java` | Add/edit form, avatar selection, save and dial action. |

The XML screens and card layout are in [`app/src/main/res/layout/`](app/src/main/res/layout/). Bundled avatars are in `app/src/main/res/drawable/`.

## Current limitations

A Java 21 smoke check compiled the original `Contact` model and serialized/deserialized its list in memory. It preserved all ten sample records, their order and their name, phone number and avatar fields. This checks the model's serialization format; Android file storage and screen behaviour were not executed.

The app demonstrates contact creation, viewing and editing. Delete, search, sorting, import/export and system address-book synchronization are not implemented.

Input validation, safer file recovery and lifecycle handling need further work. In particular, any load failure currently replaces the list with the samples and saves it again. The UI also assumes that dialler and messaging apps are available.

See [Project status](docs/PROJECT_STATUS.md) for the validation scope and specific improvements.

## Sample data and packaging

The source identifies the seeded contacts as dummy data generated with DeepSeek. That attribution and the original sample values have been retained. No saved `contacts.dat` file is included.

Portfolio preparation adds documentation and an expanded `.gitignore`, while excluding generated builds, IDE state, local machine settings and compiled app packages. The submitted application source and build configuration are unchanged.
