# Product Delivery Scheduler (Android)

An Android app for tracking products from new, to scheduled, to delivered, with data stored on the device in SQLite. I wrote it for my Software for Mobile Devices course (2024).

## Features

- Three swipeable tabs (new, scheduled, delivered), each with a product count
- Add a product with a title, date and price
- Edit or delete a product on any tab
- Tap a product to move it on: new to scheduled, then scheduled to delivered. A delivered product can be moved back to scheduled.

## Built with

Java, `ViewPager2` with `TabLayout`, `RecyclerView`, `SQLiteOpenHelper`, min SDK 24, target SDK 34.

## Run it

Open the project in Android Studio, let Gradle sync, and run the `app` configuration on Android 7.0 or later.
