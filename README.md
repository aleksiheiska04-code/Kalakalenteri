# Fishing Log Application (JavaFX)

## Overview
This application is a simple fishing log built with JavaFX.  
Users can record their catches by entering:

- Fish species
- Lake name
- Weight (kg)

The application allows managing, editing, and filtering fishing data.

---

## Features

### Basic functionality (CRUD)
- Add new catch
- Edit existing catch
- Delete catch

### Data persistence
- Data is saved to a file (`tasks.csv`)
- Data is loaded automatically on startup

### Filtering
You can filter catches by:
- Fish species
- Lake name
- Minimum weight
- Maximum weight

All filters work simultaneously.

### Smart input fields
- Fish and lake fields support typing + suggestions
- Previously entered values are stored as suggestions

---

## Technologies used
- Java 17
- JavaFX
- Maven

---

## Project structure (MVC)

- **model**
    - Task (data model)
    - DataStore (file handling)

- **view**
    - main.fxml (main UI)
    - edit.fxml (edit window)

- **controller**
    - MainController
    - EditController

---

## How to run

### Option 1 (recommended)
Run using Maven:
