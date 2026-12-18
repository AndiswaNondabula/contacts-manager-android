# Project status

This document describes the submitted Contacts coursework app and its current scope. It separates the implemented source behaviour from work still needing Android build and device verification.

## Implemented scope

- Displays an app-owned contact list in a two-column staggered card grid.
- Expands a selected card to show edit, message and dial actions.
- Adds contacts and edits their name, phone number and avatar index.
- Cycles through ten bundled avatar images; out-of-range indices use a fallback image.
- Writes and reads the list using Java object serialization and `contacts.dat` in app-private storage.
- Opens a dialler using `ACTION_DIAL` and an SMS composer using `ACTION_SENDTO`.

The manifest has no contact, phone-call, SMS or network permission declarations. The app does not synchronize with the system Contacts Provider or send messages itself.

## Validation scope

The five Java source files, activity declarations, UI callbacks, layouts, serialization path and Gradle configuration were reviewed. The existing `ExampleUnitTest` and `ExampleInstrumentedTest` are Android Studio examples checking arithmetic and the application ID; they do not cover the contact workflows.

A bounded Java 21 smoke check compiled the original platform-independent `Contact` class and round-tripped its sample list through `ObjectOutputStream` and `ObjectInputStream` in memory. All ten records, list order and all 30 field values were preserved. The application Java source files were unchanged. The temporary harness is outside the repository, and no Android classes were replaced with stubs.

A complete Android build, Gradle dependency resolution, device UI, saved-file recovery and dialler/SMS handoffs have not been executed during portfolio preparation.

## Known limitations and proposed improvements

| Area | Current behaviour | Improvement |
| --- | --- | --- |
| Input validation | Blank names and numbers, duplicate records and arbitrary number strings can be saved. | Trim inputs, validate required fields and define how duplicate entries should be handled. |
| Loading saved data | Any exception while opening or reading the file triggers sample-data creation and a new save. This can replace existing data after a corrupt or incompatible file is encountered. | Distinguish a missing file from damaged data, preserve the failed file and offer explicit recovery. |
| Save errors | File errors become runtime exceptions with no recoverable screen state. | Report failures and preserve the unsaved edits for retry. |
| File format | Uses Java serialization with no explicit `serialVersionUID` or migration strategy. | Add a versioned persistence format or database and migration tests. |
| Responsiveness | File reading and writing happen synchronously on the UI thread. | Move storage work off the UI thread. |
| Editing identity | The form uses a list position and singleton state. After process loss, that state may not be restored before saving an edit. | Use stable contact IDs and restore the selected record from persistent storage. |
| Avatar state | The selected avatar index is not explicitly saved for activity recreation. | Preserve form state across rotation and other lifecycle changes. |
| External actions | The app starts dialler/SMS intents without handling a missing compatible app. | Handle unavailable actions and show a useful message. |
| Layout and accessibility | The list has a fixed height of 680 dp, and card action icons have no content descriptions. | Check multiple screen sizes, adjust constraints and add accessible labels. |
| Missing operations | No delete, search, sorting, import/export or system contact synchronization. | Add only the operations needed for the next version. |

## Useful device checks

After a successful Android Studio build, check these flows using test data:

1. First launch displays the samples, and saved contacts survive a normal relaunch.
2. Adding and editing a contact updates the correct card and persists all fields.
3. Card expansion, avatar changes and navigation behave correctly across rotation and process recreation.
4. Empty and malformed inputs are handled as intended after validation is added.
5. Dialler and SMS actions open the expected app, with a graceful fallback when no handler is installed.
6. Missing, corrupt or incompatible saved files receive distinct recovery handling after that improvement is implemented.

These are proposed checks, not completed Android tests.

## Packaging changes

Added the README and this status document, and expanded `.gitignore`. Preserved all submitted application Java, XML, assets and Gradle configuration. Generated output, IDE metadata, machine-specific `local.properties` and compiled app packages are excluded.

Only the Contacts Android app from Practical 2 is included. The separate publish/subscribe console exercise and coursework reflection PDF are outside this repository's scope. No licence has been assigned as part of packaging.
