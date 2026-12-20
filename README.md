# Student Records

A small JavaFX application for teaching session state and, in later steps, a student table and PDF export. It uses JDK 25, Maven, FXML, CSS, and the Java module system. The `main` branch contains the completed application.

## Teaching steps

Each `step-N` branch is a cumulative snapshot. The instructor notes and later branches add the remaining features.

| Branch | What changes |
| --- | --- |
| `step-1` | Start the project with sign-in, `UserSession`, and sign-out. |

## Run

Open this folder as a Maven project in IntelliJ IDEA and select **JDK 25**. Use the shared **Launcher** run configuration in `.run/Launcher.run.xml`, or run:

```sh
./mvnw javafx:run
```

On Windows, use `mvnw.cmd javafx:run`. Sign in with **instructor / demo123**. These classroom credentials are deliberately local; this project focuses on UI state. `UserSession` stores the signed-in `User` without a password and clears it on sign-out.

The project is modular from the first commit. The shared IntelliJ configuration adds `--enable-native-access=javafx.graphics`. After reloading Maven, IntelliJ should launch `-m ba.unze.demo/ba.unze.demo.Launcher`. An old local Launcher configuration using `-classpath` should be replaced with the shared configuration. The Maven JavaFX plugin also supplies the native-access option.

## How this step works

`Launcher` starts `StudentRecordsApplication`. The application owns one `UserSession`, loads `login.fxml` and `main.fxml`, and passes itself to each controller. `LoginController` validates the classroom credentials and saves a password-free `User` in the session. `MainController` displays the user's name and calls `showLogin()` to sign out. `showMain()` refuses to open without a signed-in user.
