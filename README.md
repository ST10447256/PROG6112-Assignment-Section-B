Explanation of the GBV Alert System Application
1. Purpose of the Application

The GBV (Gender-Based Violence) Alert System is designed to help victims of gender-based violence quickly send an emergency alert to the nearest police station.

When the victim enters their personal details (name, ID, phone number, and location), the application will:

Find the nearest police station using coordinates.

Send an alert to that station.

Start a voice recording simulation to collect evidence.

Display a pop-up report with all the details.

This is a Java GUI console replacement, using JOptionPane to show pop-ups instead of text-based input.

2. How the Program Uses Course Concepts

✅ Advanced Arrays

We store multiple police stations in an array.

Each police station has a name, ID, and coordinates (x, y).

The program loops through the array to calculate distances and determine the nearest police station.

✅ Inheritance

We created a base class Person with attributes like name, ID, and location coordinates.

Two subclasses were created:

Victim (extends Person, adds phone number)

PoliceStation (extends Person, represents a station with coordinates)

This demonstrates object-oriented design and reusability.

✅ Constructors

Every class uses constructors to initialize objects quickly.
Example:

Victim victim = new Victim("Lerato", "9308210456083", 5, 6, "0821234567");


✅ Information Hiding

All attributes (name, id, location) are declared private.

Access is only possible via getter methods like getName() or getId().

This prevents accidental data modification and enforces encapsulation.

✅ Loops

A for loop is used to go through the police station array and calculate distances.

The nearest station is selected by comparing each distance.

✅ Report Output

Instead of printing to the console, the application shows a pop-up message (JOptionPane) with:

Victim details

Nearest police station details

Status of voice recording

Alert status

✅ Unit Tests

Using JUnit tests, we verify:

Victim creation and correct storage of details.

Police station creation.

Voice recorder functionality (start/stop recording).

That the nearest police station calculation works correctly.

3. Program Flow

The program starts with a Welcome message (pop-up).

The victim enters their details:

Name

ID

Phone number

Location (as X and Y coordinates)

The victim presses OK to confirm sending an alert.

The program finds the nearest police station by calculating Euclidean distance:

𝑑
𝑖
𝑠
𝑡
𝑎
𝑛
𝑐
𝑒
=
(
𝑥
1
−
𝑥
2
)
2
+
(
𝑦
1
−
𝑦
2
)
2
distance=
(x1−x2)
2
+(y1−y2)
2
	​


where (x1, y1) is the victim’s location, and (x2, y2) is a station’s location.

The system starts the voice recorder simulation.

A final report appears in a pop-up window showing:

Victim details

Police station alerted

Status of recording

Alert confirmation

4. Example Run (Pop-up Simulation)

1️⃣ Welcome Message:

"=== Welcome to the GBV Alert System ==="

2️⃣ Victim enters details (via pop-ups):

Name: Lerato

ID: 9308210456083

X = 5

Y = 6

Phone: 0821234567

3️⃣ System calculates nearest station:

Victim: (5, 6)

Police Stations:

Westonaria (2, 3) → Distance = 4.24

Randfontein (6, 8) → Distance = 2.23 ✅ nearest

Johannesburg (10, 12) → Distance = 7.81

👉 Nearest = Randfontein Police Station

4️⃣ Final Report Pop-up:

=== GBV Alert System Report ===

Victim Name: Lerato
Victim ID: 9308210456083
Victim Location: (5, 6)
Phone Number: 0821234567

Nearest Police Station Alerted:
Station Name: Randfontein Police Station
Station ID: PS102
Station Location: (6, 8)

Voice Recording: Started Successfully
Alert Status: SENT

5. Why This Program is Useful

It shows how Java concepts (arrays, loops, inheritance, constructors, encapsulation) can be applied to a real-world social problem.

It gives a practical demonstration of object-oriented programming.

It could be extended in future with:

Real GPS locations instead of coordinates.

Actual voice recording integration.

Sending alerts via SMS or internet.

✅ In short:
This program is a first-year Java project that tackles a serious problem (GBV) while demonstrating programming fundamentals like advanced arrays and inheritance in a structured, meaningful way.
