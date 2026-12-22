# Java_NZ_Volcano_Monitor_System2026

Note: This is a learning project, not a real monitoring tool.

A simple java console application done as a learning project near end of 2026 to test and experiment with object oriented programing. The application simulates monitoring and storing information on volcanoes in New Zealand. View eruption history, add seismic readings, check risk scores and manage alerts through a simple text menu. The volcano facts and eruption histories were taken from Wikipedia.

Built this near the end of 2026 to learn and experiment with Java, object-oriented programming and data structures, including which structure works best for which job.


## Features
  - View and add eruption records
   - Calculate risk score from 0 to 100 and convert it to an alert level from 0 to 5
  - Keep the last ten seismic readings for each volcano 
  - Broadcast a warning when a check puts a volcano at level 3 or higher
  - View active alerts and undo the most recent one
  - Rank all volcanoes from most to least dangerous


## Volcano types & Risk Calculation 

| Type | Examples | Risk score |
| --- | --- | --- |
| Stratovolcano | Ruapehu, Ngauruhoe | 50% gas pressure + 50% average seismic reading, capped at 100 |
| Shield volcano | Rangitoto | 40% lava flow rate + 60% ground inflation, capped at 100 |
| Caldera | Taupo, Rotorua | 90 if magma can reach the surface through its vents, otherwise 20 |

- **Stratovolcano:** A tall steep cone shaped volcano built up of hardened lava, ash and rock. Its thick, sticky magma traps gas, so eruptions are often explosive
- **Shield volcano:**  A wide volcano with gentle slopes shaped like a shield lying on the ground. It is built mostly from runny lava that spreads a long way before it cools, so eruptions are usually less explosive.
- **Caldera:** a large basin formed when the ground collapses after a huge eruption empties the magma chamber below. It contains magma chambers/vents.

## Java and OOP concepts covered and implemented 

- **Abstraction and inheritance:** `Volcano` is an abstract class with three subclasses
- **Polymorphism:** each subclass has its own `calculateRisk()`
- **Encapsulation:** private fields, and setters that reject invalid values
- **Interfaces:** `QueueADT` and `StackADT`
- **Recursion:** searching caldera vent networks, including ones with loops

## Data structures
  A big part of this project was trying out different data structures and matching each one to a job. I wrote the queue and stack myself and used Java's built-in ArrayList for the lists.
  Data structures used : Queue (array-based), Stack (linked node), List (ArrayList), Graph (linked objects)


## Project structure
- `VolcanoApp.java`: main program, menu and starting data
- `MonitoringSystem.java`: manages volcanoes, alerts and risk ranking
- `Volcano.java`: abstract base class
- `StratoVolcano.java`, `ShieldVolcano.java`, `Caldera.java`: the three volcano types
- `Vent.java`: a vent in a caldera's network
- `EruptionEvent.java`: a past eruption record
- `Alert.java`: a warning for a volcano
- `QueueADT.java`, `ArrayQueue.java`: queue interface and implementation
- `StackADT.java`, `LinkedStack.java`: stack interface and implementation
- `Testing.java`: edge case tests

