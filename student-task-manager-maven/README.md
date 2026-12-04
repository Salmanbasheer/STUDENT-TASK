# Student Task Manager (Java Maven)

A Java console application configured for Maven builds and Jenkins CI pipelines.

## Project Structure

```text
student-task-manager-maven/
├── pom.xml
├── Jenkinsfile
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   └── java/com/student/
    │       ├── App.java
    │       ├── Task.java
    │       └── TaskManager.java
    └── test/
        └── java/com/student/
            └── TaskManagerTest.java
```

## Requirements
- JDK 17 or later
- Apache Maven 3.8 or later
- Jenkins with Pipeline, Git, and JUnit plugins

## Run Locally

```bash
mvn clean package
java -jar target/student-task-manager-1.0-SNAPSHOT.jar
```

## Jenkins Setup
1. Push this project folder to a GitHub repository.
2. In Jenkins, create **New Item -> Pipeline**.
3. Choose **Pipeline script from SCM**, select **Git**, enter your repository URL, and set Script Path to `Jenkinsfile`.
4. Configure tools under **Manage Jenkins -> Tools**:
   - JDK name: `JDK17`
   - Maven name: `Maven`
5. Click **Build Now**. The pipeline works automatically on both Windows and Linux/macOS agents.
