# Mood Tracker

A Java console application for recording your moods, with the date, time and optional notes.

## Features

- Add a mood for today or for a past date and time
- Reject duplicate entries (same name, date and time; the name ignores case)
- Edit the notes of an existing mood
- Delete a single mood, or all moods on a date
- Search for a single mood, or all moods on a date
- List all moods
- Save moods to a text file

## Requirements

- Java 11 or later

## How to Run

```bash
git clone <your-repository-url>
cd <repository-folder>
javac *.java
java MoodTracker
```

## Menu

| Input | Action |
|-------|--------|
| `a` | Add a mood |
| `d` | Delete mood(s) |
| `e` | Edit a mood's notes |
| `s` | Search moods |
| `M` | Show all moods |
| `w` | Write moods to `Moods.txt` |
| `Exit` | Quit the program |

Menu inputs are case-sensitive.

## Input Formats

- Date: `MM/dd/yyyy` (for example, `12/14/2026`)
- Time: `HH:mm:ss`, 24-hour (for example, `18:30:00`)

Moods added for the current day are stored with the time `00:00:00`. Use that time to edit, search for or delete them.

## Project Structure

| File | Purpose |
|------|---------|
| `MoodTracker.java` | Menu and mood operations |
| `Mood.java` | Mood data model |
| `InvalidMoodException.java` | Thrown when a duplicate mood is added |

## Limitations

- Moods are kept in memory and are lost when the program closes.
- `Moods.txt` is overwritten on each save and is not loaded at startup.

## Author

Made by Pranav Arun
