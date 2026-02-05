# Animex_sb

This is the **Animex_sb** project.

## 📂 Database Setup

To restore database queries from the provided SQL file, or to perform a data restoration from a previous backup, follow these steps:

### 🔧 Requirements
- MySQL or MariaDB installed
- Access to the MySQL command-line tool or a GUI like phpMyAdmin

### 📥 Restore from `db_dati.sql`

The primary SQL dump file is located at:
`Animex_sb/database/db_dati.sql`

Before proceeding, make sure you have an existing MySQL/MariaDB database (you can create one with a name like `animex_sb_db` or whatever you prefer).

#### 🖥️ Using MySQL command line:

1.  Open a terminal (Command Prompt or PowerShell on Windows, Terminal on Mac/Linux).
2.  Navigate to the project directory:
    ```bash
    cd path/to/Animex_sb/database
    ```
    (Replace `path/to/Animex_sb` with the actual path to your project folder).

3.  Log in to your MySQL server as the `root` user (or a user with the necessary permissions) and restore the database. Replace `your_password` with your MySQL user's password and `your_database_name` with the name of the database where you want to restore the data.

    ```bash
    mysql -u root -p your_database_name < db_dati.sql
    ```
    You'll be prompted for the `root` user's password.

---

### ⬆️ Restoring Data with `mysqldump`

If you have previously backed up your data into `db_dati.sql` using `mysqldump` and you want to restore it, you can do so from the `database` folder.

#### 🖥️ Using MySQL command line for restoration:

1.  Make sure you are in the `Animex_sb/database` directory in your terminal, as explained above:
    ```bash
    cd path/to/Animex_sb/database
    ```

2.  To restore data from the `db_dati.sql` file, use the following command. Replace `your_password` with your MySQL user's password and `your_database_name` with the name of the database where you want to restore the data.

    ```bash
    mysql -u root -p your_database_name < db_dati.sql
    ```
    You'll be prompted for the `root` user's password.

    **Note:** This command will **overwrite** any existing data in `your_database_name` with the data from the `db_dati.sql` file. Make sure to back up your current database if necessary before performing this operation.
