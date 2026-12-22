# Product Delivery Scheduler (Android)

An Android app for tracking products from new, to scheduled, to delivered, with data stored on the device in SQLite. I wrote it for my Software for Mobile Devices course (2024). It is unfinished.

## What's there

- Three swipeable tabs (new, scheduled, delivered), each with a product count
- Add a product with a title, date and price
- Edit, delete or mark a new product as scheduled
- `DatabaseHelper`, which handles all the SQLite reads and writes

## Not finished

- `MainActivity.java` does not compile yet: the Cancel button in the add-product dialog uses a `dialog` variable that is never declared.
- The edit, delete and status actions on the scheduled and delivered tabs are empty placeholders, so nothing can be marked as delivered.

## Built with

Java, `ViewPager2` with `TabLayout`, `RecyclerView`, `SQLiteOpenHelper`, min SDK 24, target SDK 34.

Open the project in Android Studio to work on it.
