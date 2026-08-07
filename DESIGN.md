# Mission Readiness Management System — Design

## Document Status

**In development**

This document records the current design of the application. It will be updated as new classes and features are designed, implemented, and tested.

## Project Goal

The application is intended to help defense-company administrators track personnel and the assets or equipment assigned to them. The completed system will provide a central place to view records, update readiness information, save data, and generate a readiness report.

## Design Principles

- Keep each class focused on one main responsibility.
- Store each public class in its own Java file.
- Keep user-interface logic separate from record data when possible.
- Validate user input before changing stored data.
- Document decisions as the project develops.

## Class Responsibilities

### `MissionSystemApp`

**Current responsibility:**

- Starts the application.
- Creates the `Scanner` used for console input.
- Displays the main menu.
- Repeats the menu until the user selects the exit option.
- Uses a `switch` statement to route each menu selection.

**Planned responsibility:**

- Call the appropriate class or method for each menu action.
- Coordinate the user interface without directly managing every record field.

**Not currently responsible for:**

- Storing personnel, equipment, or readiness-task records.
- Providing a graphical user interface.

### `Personnel`

**Current status:** Core record fields and public constructor implemented; access and update behavior is still in progress.

**Current responsibility:**

- Represents one personnel record.
- Stores the personnel ID, name, role, and readiness status.
- Initializes all four fields when a new object is constructed.

**Implemented design:**

| Field | Purpose | Access |
|---|---|---|
| `personnelID` | Uniquely identifies the personnel record | Private |
| `name` | Stores the person's name | Private |
| `role` | Stores the person's assigned role | Private |
| `readinessStatus` | Stores the person's current readiness status | Private |

- The class has a public constructor that requires values for all four fields.
- All record fields are private to protect the object's internal data.

**Decisions still open:**

- Which fields can be updated after the object is created?
- Which fields need public getter methods?
- What validation rules apply to each field?
- What actions belong inside the `Personnel` class?
- What should be displayed when a personnel record is printed?

### Planned Classes

The menu establishes the need for these record types, but their exact fields and behavior have not been finalized:

- `Equipment` — represents one tracked asset or equipment item.
- `ReadinessTask` — represents one task that contributes to mission readiness.

An additional manager class may be needed to own the collections and perform searches, updates, and reporting. That decision remains open until the record classes are designed.

## Data Management

The application is expected to store multiple records using collections such as `ArrayList`. The following decisions are still open:

- Which class will own each collection?
- Will each record type use a separate collection?
- How will the application find a record by ID?
- How will duplicate IDs be detected and rejected?
- Will loading saved data replace existing records or skip duplicates?

## Menu Flow

The current menu flow is:

1. The application creates one `Scanner` for console input.
2. A Boolean flag controls whether the menu loop continues.
3. The application displays the menu and reads a selection.
4. A `switch` statement routes the selection to the matching placeholder action.
5. After a normal action finishes, the application returns to the menu.
6. Selecting `0` changes the loop flag and ends the application.
7. The application closes the `Scanner` after the loop finishes.

Future menu cases will call real application operations instead of printing placeholder messages.

## File Storage

File persistence is planned but has not been designed yet. Before implementation, decide:

- Which record types will be saved?
- Whether each record type will use its own file.
- What order and delimiter will be used for saved fields.
- How saved text will be converted back into objects.
- How the application will handle missing, empty, or malformed files.

## Readiness Calculation

The readiness calculation has not been finalized. The design must eventually define:

- What makes a personnel record ready.
- What makes an equipment record operational.
- What makes a readiness task complete.
- How those results contribute to the overall readiness status.
- What result should be shown when no records exist.

## Decision Log

| Decision | Reason | Status |
|---|---|---|
| Build a console application first | Uses course concepts and allows the core behavior to be tested before considering a GUI | Implemented |
| Place public classes in separate files | Keeps responsibilities organized and follows standard Java file structure | Implemented |
| Use a `while` loop for the main menu | Allows the user to perform multiple actions before exiting | Implemented |
| Use a `switch` statement for menu routing | Clearly maps each numeric choice to one application action | Implemented |
| Create one `Scanner` outside the loop | Allows the same input resource to be reused until the application exits | Implemented |
| Store personnel ID, name, role, and readiness status as private fields | These values define one personnel record while remaining protected from direct outside access | Implemented |
| Require all four personnel values through a public constructor | Ensures each new personnel object starts with the required record data | Implemented |
| Separate record storage from menu control | Prevents the application entry point from owning every responsibility | Planned |

## Open Questions

- Which personnel fields can be changed after construction?
- Which personnel fields require public getter methods?
- Which status values will be accepted?
- Which class will own and manage the record collections?
- How will unique IDs be formatted and validated?
- How will assignments connect personnel with equipment?
- What information should appear in the readiness report?
- Should a graphical interface be considered only after the console version is complete?

## Next Design Checkpoint

Decide which personnel fields must be readable or changeable after construction. Document those access rules before adding getter or update methods to `Personnel.java`.
