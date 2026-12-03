# Student Records

## Project Description

Student Records is an Android mobile application developed using Kotlin and Jetpack Compose. The system allows users to manage student information through Create, Read, Update, and Delete (CRUD) operations.

The application uses Room Database to store student records locally on the device.

## Technologies Used

- Kotlin
- Android Studio
- Jetpack Compose
- Room Database
- SQLite
- Git
- GitHub

## Team Members and Responsibilities

| Member | Name                      | Role | Responsibility |
|---|---------------------------|---|---|
| Member 1 | DAGON, JOHN WINLOYD  S.   | Team Leader | Project Setup, Database, Documentation |
| Member 2 | ALVAREZ, KIAN CLARK  P.   | Developer | Add Student |
| Member 3 | APARICE, JOSE PAUL  L.    | Developer | Student List and Search |
| Member 4 | DALDE, LEANNE JANELLE  B. | Developer | Edit Student |
| Member 5 | BUNAO, RON RUPERT  M.     | Developer | Delete and Application Theme |

## Application Features

1. **Create Student** - Add a student record containing their name, course, and year level.
2. **Read Student** - Display all saved student records.
3. **Search Student** - Search student records by name or course.
4. **Update Student** - Edit existing student information.
5. **Delete Student** - Remove student records with a confirmation dialog.

## Database Information

The application uses Room Database with SQLite for local data storage.

The student table contains the following fields:

| Field | Description |
|---|---|
| id | Automatically generated student ID |
| name | Student name |
| course | Student course |
| yearLevel | Student year level |

Five sample students are automatically inserted when the database is created for the first time.

## Sample Student Records

| Student Name | Course | Year Level |
|---|---|---|
| ALVAREZ, KIAN CLARK P. | BSIT | 3 |
| APARICE, JOSE PAUL L. | BSIT | 3 |
| BUNAO, RON RUPERT M. | BSIT | 3 |
| DAGON, JOHN WINLOYD S. | BSIT | 3 |
| DALDE, LEANNE JANELLE B. | BSIT | 3 |

## Requirements

- Android Studio
- Android SDK
- Git
- Android Emulator or Android phone

## How to Clone the Repository

Open a terminal and execute:

```bash
git clone https://github.com/YOUR_GITHUB_USERNAME/student-records-android.git
```

Replace `TheGon67` with the repository owner's GitHub username.

## How to Run the Application

1. Open Android Studio.
2. Select Open Project.
3. Choose the cloned Student Records folder.
4. Wait for Gradle Sync to finish.
5. Start an Android emulator or connect an Android phone.
6. Click Run.

## Application Screenshot

Add a screenshot of the working Student Records application here after the application features have been integrated.

## GitHub Repository

[Student Records Android Repository](https://github.com/TheGon67/student-records-android.git)