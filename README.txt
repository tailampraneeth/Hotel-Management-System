=====================================================
  HOTEL MANAGEMENT SYSTEM – OOSD Lab (Weeks 1–9)
  WINDOWS SETUP GUIDE
=====================================================

STEP 1 — Install Java JDK 21
─────────────────────────────
1. Go to: https://www.oracle.com/java/technologies/downloads/
   (Choose "Windows x64 Installer")
2. Install it (defaults are fine).
3. Open a NEW PowerShell / CMD and type:
       java -version
   You should see something like: openjdk version "21.x.x"

   ✦ If "java" is still not found, add it to PATH:
     - Search Windows → "Environment Variables"
     - Under "System Variables" → Path → Edit → New
     - Add: C:\Program Files\Java\jdk-21\bin
     - Click OK everywhere, then restart your terminal.


STEP 2 — Download JavaFX SDK
──────────────────────────────
1. Go to: https://gluonhq.com/products/javafx/
2. Choose:
     Version  : 21 (LTS)
     OS       : Windows
     Type     : SDK
3. Download and extract the ZIP.
4. Rename / move the extracted folder so it is at:
       C:\javafx-sdk\
   Inside C:\javafx-sdk\lib\ you should see files like:
       javafx.controls.jar
       javafx.graphics.jar
       ... etc.

   ✦ If you extract it somewhere else, open compile_and_run.bat
     in Notepad and change this line to match your path:
         SET FX_PATH=C:\javafx-sdk\lib


STEP 3 — Run the Application
──────────────────────────────
Option A (easiest):
  Double-click   compile_and_run.bat
  (or right-click → "Run as administrator" if needed)

Option B (separate steps):
  Double-click   compile.bat    ← builds the JAR
  Double-click   run.bat        ← launches the app


TROUBLESHOOTING
───────────────
• "java not found"
  → JDK not installed, or not on PATH (see Step 1).

• "JavaFX not found at C:\javafx-sdk\lib"
  → Folder doesn't exist or wrong path.
    Edit FX_PATH in the .bat file to match your folder.

• "Error: JavaFX runtime components are missing"
  → You ran: java -jar HotelManagement.jar
    Don't do that. Always use run.bat instead.

• App window doesn't appear / crashes instantly
  → Make sure JDK version and JavaFX version MATCH (both 21).
  → Java 11 + JavaFX 11 also works if you prefer.


PROJECT STRUCTURE
──────────────────
HotelManagementSystem\
├── src\hotel\
│   ├── Amenities.java        ← Week 1: Interface
│   ├── Room.java             ← Week 1: Abstract class + Week 6: Serializable
│   ├── StandardRoom.java     ← Week 1: Inheritance, @Override
│   ├── DeluxeRoom.java       ← Week 1: Multi-inheritance via interface
│   ├── LuxuryRoom.java       ← Week 1: Inheritance
│   ├── RoomType.java         ← Week 2: Enum with constructor & methods
│   ├── Customer.java         ← Week 2: Wrapper classes, autoboxing/unboxing
│   ├── Booking.java          ← Week 6: Serializable
│   ├── Pair.java             ← Week 7: Generic class <T, U>
│   ├── GenericUtils.java     ← Week 7: Generic methods, bounded types
│   ├── HotelDataStore.java   ← Week 8: ArrayList, HashMap, Iterator, sort
│   ├── FileManager.java      ← Week 5: FileWriter/FileReader + Week 6: Serialization
│   ├── BookingService.java   ← Week 3: Threads + Week 4: Synchronization
│   └── HotelApp.java         ← Week 9: JavaFX GUI
├── compile.bat
├── run.bat
├── compile_and_run.bat       ← START HERE
└── README.txt                ← this file


TECH STACK
──────────
  Language   : Java 21
  GUI        : JavaFX 21  (Gluon SDK — gluonhq.com/products/javafx/)
  Build      : Custom Windows batch scripts (.bat)
  Persistence: Java Object Serialization (ObjectOutputStream / ObjectInputStream)
               + plain-text File I/O (FileWriter / FileReader)
  Packaging  : Executable JAR with manifest (manifest_win.txt)


KEY FEATURES
────────────
  • Room Management
      – Three room tiers: Standard, Deluxe (with amenities), and Luxury
      – Abstract Room base class with polymorphic pricing via @Override
      – RoomType enum carries per-type metadata (capacity, base rate, etc.)

  • Customer & Booking Management
      – Customer records with wrapper-class fields (autoboxing / unboxing)
      – Booking objects are fully serializable for persistent storage
      – Pair<T,U> and GenericUtils enable type-safe utility operations

  • Threaded Booking Service
      – Dedicated HousekeepingThread runs concurrently with the main app
      – Synchronized RequestBuffer prevents race conditions (Week 4)
      – Demonstrates producer-consumer pattern with wait / notify

  • File-Based Persistence
      – FileManager handles both text logs and binary serialization
      – hotel_log.txt records runtime events for auditing
      – Data survives application restarts via .ser / object streams

  • Collections & Data Store
      – HotelDataStore uses ArrayList, HashMap, and Iterator
      – Built-in sorting of rooms and bookings

  • JavaFX GUI (HotelApp.java)
      – Full graphical interface: room grid, booking forms, customer list
      – Scene-graph layout with FXML-free pure-Java UI construction
      – Event-driven architecture tying all backend classes together
