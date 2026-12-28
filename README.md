# Student Record Manager (IT 802 Project)

A small Java Swing application made in NetBeans IDE. It saves student records in a MySQL table and shows them on screen.

## Files

- `StudentRecord.java` - the full program (one file, no package)
- `school.sql` - creates the database `school` and the table `student`

## Steps to run on the school lab computer

1. Open **MySQL** (MySQL Workbench or the MySQL command line).
   Run the commands in `school.sql`, or type them by hand:

   ```sql
   CREATE DATABASE school;
   USE school;
   CREATE TABLE student (
       roll INT PRIMARY KEY,
       name VARCHAR(40),
       marks INT
   );
   ```

2. Open **NetBeans** and choose **File > New Project > Java with Ant > Java Application**.
   Name it `StudentRecord` and finish the wizard.

3. Add the MySQL driver to the project:
   In the Projects window, right-click **Libraries > Add JAR/Folder** and pick
   `mysql-connector-j-8.x.x.jar` (ask the lab teacher for the file if it is not there).

4. Delete the default `StudentRecord.java` that NetBeans made, or open it and replace
   all its code with the code from `StudentRecord.java` in this repo.
   Keep the class name `StudentRecord`.

5. Check the MySQL password in the `connect()` method:

   ```java
   con = DriverManager.getConnection(
       "jdbc:mysql://localhost:3306/school", "root", "root");
   ```

   The first `root` is the MySQL user name. The second `root` is the password.
   If the lab computer has no password, change the second one to `""`.

6. Press **Run** (F6). The window "Student Record Manager" opens.
   Type Roll 1, Name, Marks and click **Add**. Then click **Show All** to see the rows.

## If NetBeans is not available

If your lab has Java installed but not NetBeans, open a terminal in this folder and run:

```
javac StudentRecord.java
java -cp .;<path-to-mysql-connector.jar> StudentRecord
```

On Linux or macOS use `:` instead of `;` in the class path.
