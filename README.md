# Student Records Android App

An Android CRUD mobile application built with Kotlin, Jetpack Compose, and Room Database.

## Team Members & Roles

| Member | Role | Feature (CRUD) | Branch | Files Owned |
| --- | --- | --- | --- | --- |
| Member 1 | Team Leader / Maintainer | Project setup, database, docs | `feature/setup-docs` | Gradle files, `MainActivity.kt`, `StudentViewModel.kt`, `data/*`, `README.md` |
| Member 2 | Developer | Create: add-student screen | `feature/create` | `ui/AddStudentScreen.kt`, `util/Validation.kt` |
| Member 3 | Developer | Read: student list + search | `feature/read` | `ui/StudentListScreen.kt` |
| Member 4 | Developer | Update: edit-student screen | `feature/update` | `ui/EditStudentScreen.kt` |
| Member 5 | Developer / UI | Delete + app theme | `feature/delete` | `ui/DeleteConfirmDialog.kt`, `ui/theme/Color.kt`, `ui/theme/Theme.kt` |

## How to Clone and Run

1. Clone the repository:
   ```bash
   git clone https://github.com/your-org/student-records-android.git
   ```
2. Open the project in Android Studio.
3. Wait for Gradle sync to complete.
4. Launch an Android Emulator or connect a physical device with USB debugging.
5. Click **Run** (Green play button) or press `Shift+F10`.

## Features
- **Create**: Add new student records with validation (Name, Course, Year Level 1-5).
- **Read**: Display all student records with real-time search functionality.
- **Update**: Edit existing student details.
- **Delete**: Remove a student record with confirmation dialog.
- **Local Persistence**: Powered by Room SQLite database.

## Team Motto
Team motto: TBD
