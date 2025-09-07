COMP348 - Assignment 3: Functional Weather Report System
Student Name: John Basha
Student ID: 40286668

Project Description:
---------------------
This Clojure program is a terminal-based weather report assistant. It allows users to view, filter, transform, and analyze weather reports stored in a text file. The entire application is implemented using pure functional programming constructs, following the requirements of the assignment.

Implemented Features:
---------------------
1. View Weather Reports:
   - Displays all weather reports from `weather_data.txt`
   - Sorted by date and formatted into a readable table

2. Transform Weather Reports:
   - Option 1: Convert all temperatures from Celsius to Fahrenheit
   - Option 2: Convert from Fahrenheit to Celsius
   - Uses `mapv` with `assoc` and pure transformation logic

3. Filter Weather Reports:
   - By weather condition (case-sensitive exact match)
   - By temperature range (inclusive minimum and maximum values)

4. Weather Statistics:
   - Computes and displays:
     • Average temperature
     • Hottest day (maximum temperature report)
     • Coldest day (minimum temperature report)
     • Set of unique weather conditions
   - ⚠️ As per the professor's correction, the program does **not** ask for a temperature range when determining the hottest and coldest days.

5. Save and Exit:
   - Saves the current reports to `weather_data.txt`
   - Cleanly exits the program with a goodbye message

Functional Programming Notes:
-----------------------------
- The program uses only immutable data structures (`maps`, `vectors`, and `sets`)
- Logic is expressed using higher-order functions such as `map`, `filter`, `reduce`, `apply`, and `sort-by`
- No mutation, loops, or imperative constructs are used
- Input/output is confined to clearly defined boundary functions

Running Instructions:
----------------------
1. Place the following files in the same folder:
   - `weather.clj`
   - `weather_data.txt`
   - `readme.txt`

2. Run the program using the terminal:
   clojure weather.clj

Submitted Files:
----------------
- weather.clj (full source code)
- weather_data.txt (provided input file)
- readme.txt (this file)