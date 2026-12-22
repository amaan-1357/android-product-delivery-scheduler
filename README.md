# Product Delivery Scheduler (Android)

An Android app for tracking products from new, to scheduled, to delivered, with data stored on the device in SQLite. I wrote it for my Software for Mobile Devices course (2024). It is unfinished.

## What's there

- Three swipeable tabs (new, scheduled, delivered), each with a product count
- Add a product with a title, date and price
- Code to edit, delete or schedule a new product
- `DatabaseHelper`, which handles all the SQLite reads and writes

## Not finished

- The New Products tab doesn't show its products, because its `RecyclerView` has no layout manager. Editing, deleting and scheduling are written but can't be reached until that is fixed.
- After you tap OK in the add-product dialog, the product is saved but the dialog stays open and the count doesn't update until the app restarts.
- The edit, delete and status actions on the scheduled and delivered tabs are empty placeholders, so nothing can be marked as delivered.

## Built with

Java, `ViewPager2` with `TabLayout`, `RecyclerView`, `SQLiteOpenHelper`, min SDK 24, target SDK 34.

## Run it

Open the project in Android Studio, let Gradle sync, and run the `app` configuration on Android 7.0 or later.
