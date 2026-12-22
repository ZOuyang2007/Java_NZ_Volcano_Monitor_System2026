# Java_NZ_Volcano_Monitor_System2026

Note: This is a learning project, not a real monitoring tool.

A simple java console application done as a learning project near end of 2026 to test and experiment with object oriented programming. The application simulates monitoring and storing information on volcanoes in New Zealand. View eruption history, add seismic readings, check risk scores and manage alerts through a simple text menu. The volcano facts and eruption histories were taken from Wikipedia.

Built this near the end of 2026 to learn and experiment with Java, object-oriented programming and data structures, including which structure works best for which job.


Features
  View and add eruption records
  Calculate risk score from 0 to 100 and convert it to an alert level from 0 to 5
  Keep the last ten seismic readings for each volcano 
  Broadcast a warning when a check puts a volcano at level 3 or higher
  View active alerts and undo the most recent one
  Rank all volcanoes from most to least dangerous


Volcano types
  Stratovolcano (Ruapehu, Ngauruhoe): 
      A tall steep cone shaped volcano built up of hardened lava, ash and rock. Its thick, sticky magma traps gas, so eruptions are often explosive.
  Shield volcano (Rangitoto): 
      A wide volcano with gentle slopes shaped like a shield lying on the ground. It is built mostly from runny lava that spreads a long way before it cools, so eruptions are usually less explosive.
  Caldera (Taupo, Rotorua): 
      a large basin formed when the ground collapses after a huge eruption empties the magma chamber below. It contains magma chambers/vents.


How risk is calculated
  Each type of volcano has its own calculation:
  Type	                  Risk score
  Stratovolcano		        50% gas pressure + 50% average seismic reading, capped at 100
  Shield		              40% lava flow rate + 60% ground inflation, capped at 100
  Caldera	                90 if magma can reach the surface through its vents otherwise 20


Java and OOP concepts covered and implemented 
  Abstraction and inheritance: 
      Volcano is an abstract class extended by StratoVolcano, ShieldVolcano and Caldera
  Polymorphism: 
      Each subclass overrides calculateRisk(), so the rest of the program can treat every volcano the same way
  Encapsulation: 
      fields are private and setters reject invalid values
  Interfaces: 
      QueueADT and StackADT separate what a data structure does from how it is built
  Recursion: 
      used to search caldera vent networks including ones that contain loops


Data structures: which was best for what
    A big part of this project was trying out different data structures and matching each one to a job. I wrote the queue and stack myself and used Java's built-in ArrayList for the lists.
    Data structures used : Queue (array-based), Stack (linked node), List (ArrayList), Graph (linked objects)


Project structure
File	                          Purpose
VolcanoApp.java	                Main program, menu and starting data
MonitoringSystem.java	          Manages the volcanoes, alerts and risk ranking
Volcano.java	                  Abstract base class for all volcanoes
StratoVolcano.java              The three volcano classes
ShieldVolcano.java 
Caldera.java	
Vent.java	                      A vent in a caldera's network
EruptionEvent.java	            A past eruption record
Alert.java	                    A warning for a volcano
QueueADT.java                   Queue Interface and implementation
ArrayQueue.java	                
StackADT.java                   Stack interface and implementation
LinkedStack.java	
Testing.java	                  Edge case tests
