# Product Delivery Scheduler (Android)

An Android app for tracking products from new, to scheduled, to delivered, with data stored on the device in SQLite. I wrote it for my Software for Mobile Devices course (2024). It is unfinished.

## What's there

- Three swipeable tabs (new, scheduled, delivered), each with a product count
- Add a product with a title, date and price
- Edit, delete or schedule a new product
- `DatabaseHelper`, which handles all the SQLite reads and writes

## Not finished

- The edit, delete and status actions on the scheduled and delivered tabs are empty placeholders, so nothing can be marked as delivered.
- Rotating the screen after opening the scheduled or delivered tab can crash the app.
- Saving an edited product with an empty price crashes the app.

## Built with

Java, `ViewPager2` with `TabLayout`, `RecyclerView`, `SQLiteOpenHelper`, min SDK 24, target SDK 34.

## Run it

Open the project in Android Studio, let Gradle sync, and run the `app` configuration on Android 7.0 or later.
