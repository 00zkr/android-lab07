# Stars Gallery

A compact Android gallery for browsing famous actors and actresses, filtering by name, sharing the app, and updating ratings from a small popup.

<p>
<img width="300" alt="stars-list" src="https://github.com/user-attachments/assets/d9528406-7fba-478d-a768-03f93c054edc" />
<img width="300" alt="stars-filter" src="https://github.com/user-attachments/assets/d1e6187e-fbca-4bcf-97c9-8f97533da06c" />
</p>

## Overview

Stars Gallery is built with Java and XML layouts. The project uses a splash screen, a `RecyclerView`, a custom adapter with the ViewHolder pattern, a `SearchView` filter, and a rating popup for interactive updates.

## Features

- Animated splash screen before the gallery opens.
- `RecyclerView` list with circular-style portraits and rating bars.
- Custom adapter using the ViewHolder pattern.
- Live name filtering from the app bar search action.
- Share action in the toolbar.
- Tap a star to edit the rating in a popup.
- Layered structure with beans, DAO, service, adapter, and UI packages.

## Tech Stack

- Java
- Android SDK
- XML layouts
- AppCompat
- Material Components
- RecyclerView
- Gradle

## App Screens

### Stars List

The gallery screen displays star cards with a portrait, name, rating bar, and numeric rating.

### Search Filter

The search action filters the `RecyclerView` instantly and restores the full list when the query is cleared.

## Project Structure

```text
app/src/main/
  java/com/example/lab07/
    beans/Star.java
    dao/IDao.java
    service/StarService.java
    adapter/StarAdapter.java
    ui/SplashActivity.java
    ui/ListActivity.java
  res/layout/
    activity_splash.xml
    activity_list.xml
    star_item.xml
    star_edit_item.xml
  res/menu/
    menu.xml
```

## Implementation

`StarService` stores the gallery data in memory. `StarAdapter` renders each row, filters by name, animates row appearance, and opens a rating dialog when an item is selected.

## Build

```powershell
.\gradlew.bat assembleDebug
```
