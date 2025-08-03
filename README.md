# Music Player

A simple and modern music player built with **Java 17** and **JavaFX 21**.

## Table of contents

- [Demo](#-demo)
- [Features](#-features)
- [Installation](#-installation)
- [Project structure](#-project-structure)
- [Contributions](#-contributions)
- [Author](#-author)

---

## 🎬 Demo

![Demo project gif](./assets/musicplayer.png)

### ✨ Features

- Play, pause, skip, and rewind songs.
- Displays song name, artist, and cover image.
- Interactive progress bar with seeking.
- Repeat and shuffle modes.
- Playlist management with multiple file support.
- Animated audio visualizer bars.
- Fully styled with CSS.

## 🚀 Requirements

- Java 17 or higher
- Maven 3.6+
- JavaFX SDK 21.0.4 (required only if running manually without `jlink`)

## 🛠️ Run Instructions

### 🔹 Option 1: Development run

```bash
  mvn clean javafx:run
```

This launches the app using the javafx-maven-plugin.

### 🔹 Option 2: Build a .jar file

```bash
    mvn clean package
```

Then run with:

```bash
    java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml,javafx.media -jar target/MusicPlayer-1.0-SNAPSHOT.jar
```

Replace `/path/to/javafx-sdk/lib` with your actual path to the JavaFX SDK.

### 🔹 Option 3: Create native runtime image.

```bash
    mvn clean javafx:jlink
```

This generates a self-contained application under:

```bash
    target/app/
```

- On Linux/MacOS:
```bash
    ./target/app/bin/MusicPlayer
```

- On Windows:
```bash
    target\app\bin\MusicPlayer.bat
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/carlos/musicplayer/
│   │       ├── components/
│   │       ├── controllers/
│   │       ├── models/
│   │       ├── services/
│   │       └── utils/
│   │       └── App.java
│   ├── resources/
│   │   ├── images/
│   │   ├── styles/
│   │   └── views/
```

## 📦 Dependencies

- [JavaFX](https://openjfx.io/)
- [FontAwesomeFX](https://bitbucket.org/Jerady/fontawesomefx)
- [JUnit 5](https://junit.org/)

## 🤝 Contributions

Contributions are welcome! If you want to improve this project, please follow these steps:

1. Fork the repository
2. Create a new branch:
   ```bash
   git checkout -b my-feature
   ```
3. Make your changes and commit them:
   ```bash
   git commit -m "feat: Add some feature"
   ```
4. Push to the branch:
   ```bash
   git push origin my-feature
   ```
5. Open pull request.

Make sure your code follows the existing style and includes necessary tests.

## 👤 Author

**Carlos Lopez**
- GitHub: [@carloslopez98](https://github.com/carloslopez98)
- Email: carloslopez18.c@gmail.com
- LinkedIn: [linkedin.com/in/carloslopez98](https://linkedin.com/in/carloslopez98)