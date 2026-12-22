import java.io.*;

/**
Simple edge case tests for the NZ Volcano Monitoring System.
Input was tested manually through VolcanoApp
 */
public class Testing {
    private static int number = 0;
    private static int passed = 0;

    public static void main(String[] args) throws Exception {
        System.out.println("=== Edge / boundary cases ===");
        edgeCases();
        System.out.println();
        System.out.println("Result: " + passed + "/" + number + " passed");
    }

    // ---------------------------------------------------------------- helpers

    /** Method that checks code and prints wtether it passed
      @param test Description of what was testted
      @param input Input tested 
      @param expected What is expected
      @param actual What actually was produced
    */
    private static void check(String test, String input, String expected, String actual) {
        number++;
        boolean ok = expected.equals(actual);
        if (ok) {
            passed++;
        
        }
        String bool;
        if (ok) {
            bool = "Pass";
        }
        else {
            bool = "Fail";
        }
        System.out.printf("%d. %s  %-38s input: %-12s expected: %s%n", number, bool, test, input, expected);
        if (!ok) {
            System.out.println("              actual: " + actual);
        }
    }
   
    /** Method to attempt to run run code and return statement of what happened
       @param Code to be ran
       @return statement of what happened  
    */
    private static String attempt(Runnable code) {
        try {
            code.run();
            return "OK";
        } catch (RuntimeException e) {
            return "Error";
        } catch (StackOverflowError e) {
            return "StackOverflowError";
        }
    }

    /** Method to add reading to volcano
       @param volcano Volcano for reading to be added
       @param reading Reading to be added
       @return statement of what happened  
    */
    private static String addReading(Volcano volcano, double reading) {
        try {
            volcano.addSeismicReading(reading);
            return "OK";
        } catch (IllegalArgumentException e) {
            return "Error";
        }
    }
 
    /** Method to create sheild volcano
       @param lava lavaLevel
       @param inflation ground inflation level
       @return statement of what happened  
    */
    private static String makeShield(double lava, double inflation) {
        try {
            new ShieldVolcano("S", lava, inflation);
            return "OK";
        } catch (IllegalArgumentException e) {
            return "Error";
        }
    }
 
    /** Method to make eruption
       @param date Date
       @param level Level
       @return statement of what happened  
    */
    private static String makeEruption(String date, int level) {
        try {
            new EruptionEvent(date, "test", level);
            return "OK";
        } catch (IllegalArgumentException e) {
            return "Error";
        }
    }
 
    /** Method to calculate caldera risk and to see if loop will go forever
       @param chamber Magma chamber
       @return statement of what happened  
    */
    private static String calderaRisk(Vent chamber) {
        try {
            new Caldera("C", chamber).calculateRisk();
            return "OK";
        } catch (StackOverflowError e) {
            return "StackOverflowError";
        }
    }
 
    /** Method to add volcano to system
       @param system Monitoring sytem 
       @param volcano Volcano to be added
       @return statement of what happened  
    */
    private static String addVolcano(MonitoringSystem system, Volcano volcano) {
        try {
            system.addVolcano(volcano);
            return "OK";
        } catch (IllegalArgumentException e) {
            return "Error";
        }
    }
 
    /** Method to try find volcano in system
       @param system Monitoring System
       @param name Name of volcano to find
       @return statement of what happened  
    */
    private static String findVolcano(MonitoringSystem system, String name) {
        try {
            system.getVolcano(name);
            return "OK";
        } catch (IllegalArgumentException e) {
            return "Error";
        }
    }

   // all edge cases
    private static void edgeCases() {
        // Alert level bands
        check("Risk just below level 1", "14.99", "0", "" + Volcano.toAlertLevel(14.99));
        check("Risk exactly on level 1", "15", "1", "" + Volcano.toAlertLevel(15));
        check("Risk just below warning level", "59.99", "2", "" + Volcano.toAlertLevel(59.99));
        check("Risk exactly on warning level", "60", "3", "" + Volcano.toAlertLevel(60));
        check("Lowest risk", "0", "0", "" + Volcano.toAlertLevel(0));
        check("Highest risk", "100", "5", "" + Volcano.toAlertLevel(100));

        // Seismic readings
        StratoVolcano v = new StratoVolcano("Test", 0);
        check("Average with no readings", "(none)", "0.0", "" + v.getAverageSeismicReading());
        check("Seismic reading of 0", "0", "OK", attempt(() -> v.addSeismicReading(0)));
        check("Negative seismic reading", "-1", "Error", attempt(() -> v.addSeismicReading(-1)));

        StratoVolcano q = new StratoVolcano("Queue", 0);
        for (int i = 1; i <= 11; i++) {
            q.addSeismicReading(i);
        }
        check("11 readings keeps only 10", "1 to 11", "10", "" + q.getSeismicReadings().size());
        check("Oldest reading is dropped", "1 to 11", "2.0", "" + q.getSeismicReadings().get(0));

        // Vents and volcano values
        check("Vent pressure exactly 100", "100", "not blocked",new Vent("V", 100).isBlocked() ? "blocked" : "not blocked");
        check("Vent pressure just over 100", "100.1", "blocked",new Vent("V", 100.1).isBlocked() ? "blocked" : "not blocked");
        check("Ground inflation at maximum", "100", "OK", makeShield(0, 100));
        check("Ground inflation over maximum", "101", "Error", makeShield(0, 101));
        check("Very high gas pressure", "1000", "100.0", "" + new StratoVolcano("H", 1000).calculateRisk());
 
        Vent a = new Vent("V1", 10);
        Vent b = new Vent("V2", 10);
        a.connectVent(b);
        b.connectVent(a);
        check("Vents connected in a loop", "V1<->V2", "OK", calderaRisk(a));
 
        // Eruption records
        check("Eruption level at maximum", "5", "OK", makeEruption("2000", 5));
        check("Eruption level over maximum", "6", "Error", makeEruption("2000", 6));
        check("Eruption level -1", "-1", "Error", makeEruption("2000", -1));
        check("Empty eruption date", "(blank)", "Error", makeEruption("", 3));
 
        // Monitoring system
        MonitoringSystem m = new MonitoringSystem();
        m.addVolcano(new StratoVolcano("Ruapehu", 10));
        check("Lookup ignores capitals", "rUaPeHu", "Ruapehu", m.getVolcano("rUaPeHu").getName());
        check("Unknown volcano", "Etna", "Error", findVolcano(m, "Etna"));
        check("Duplicate volcano name", "RUAPEHU", "Error", addVolcano(m, new StratoVolcano("RUAPEHU", 10)));
        check("No volcano at all", "null", "Error", addVolcano(m, null));
    }

}