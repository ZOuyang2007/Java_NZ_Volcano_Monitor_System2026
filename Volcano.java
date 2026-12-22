import java.util.*;
 
public abstract class Volcano {
    public static final int MAX_READINGS = 10;
    private final String name;
    private int geoNetAlertLevel;
    private final List<String> info;
    private final List<EruptionEvent> eruptionHistory;
    private final QueueADT seismicReadings;
 
    protected Volcano(String name) {
        this.name = name;
        this.geoNetAlertLevel = 0;
        this.eruptionHistory = new ArrayList<>();
        this.seismicReadings = new ArrayQueue(MAX_READINGS);
        this.info = new ArrayList<String>();
    }

    protected Volcano(String name, List<EruptionEvent> eruptionHistory, QueueADT seismicReadings, List<String> info) {
        if (eruptionHistory == null || seismicReadings == null || info == null) {
            throw new IllegalArgumentException("Eruption history, seismic readings and info must not be null");
        }
        this.name = name;
        this.geoNetAlertLevel = 0;
        this.eruptionHistory = eruptionHistory;
        this.seismicReadings = seismicReadings;
        this.info = info;
    }
 
    public abstract double calculateRisk();
 
    public abstract String getType();
 
    public abstract List<String> getCoreAttributes();
    /** Method that takes the risk and returns a new alert level
    @return new alert level
    */
    public static int toAlertLevel(double risk) {
        if (risk < 15) {
            return 0;
        }
        if (risk < 35) {
            return 1;
        }   
        if (risk < 60) {
            return 2;
        }
        if (risk < 75) {
            return 3;
        }
        if (risk < 90) {
            return 4;
        }   
        return 5;
    }
    /** Method that returns Description of alert depending on alert level
    @return alertDescription
    */
    public static String alertDescription(int level) {
        switch (level) {
            case 0: 
                return "No Volcanic Unrest";
            case 1: 
                return "Minor Volcanic Unrest";
            case 2: 
                return "Moderate to Heightened Volcanic Unrest";
            case 3: 
                return "Minor Volcanic Eruption";
            case 4: 
                return "Moderate Volcanic Eruption";
            case 5: 
                return "Major Volcanic Eruption";
            default: 
                throw new IllegalArgumentException("Alert level must be 0-5");
        }
    }
    /** Method that sets Alert level
    @return new alert level
    */
    public int updateAlertLevel() {
        geoNetAlertLevel = toAlertLevel(calculateRisk());
        return geoNetAlertLevel;
    }
    /** Method that adds a seismic readings and deleted the oldest reading
    @param intensity
    */
    public void addSeismicReading(double intensity) {
        if (intensity < 0) {
            throw new IllegalArgumentException("Seismic reading must be >= 0");
        }
        if (seismicReadings.isFull()) {
            seismicReadings.dequeue();   
        }
        seismicReadings.enqueue(intensity);
    }
    /** Method that calculates the average readings
    @returns avg / total number of readings
    */
    protected double averageSeismicReading() {
        if (seismicReadings.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (double reading : seismicReadings.toArray()) {
            sum += reading;
        }
        return sum / seismicReadings.size();
    }
    /** Method that returns average of all seismicreadings
    @return averageSeismicReading
    */
    public double getAverageSeismicReading() { 
        return averageSeismicReading();
    }
    /** Method that adds Eruption Event
    */
    public void addEruptionEvent(EruptionEvent event) { 
        if (event == null) {
            throw new IllegalArgumentException("Eruption event must not be null");
        }
        eruptionHistory.add(event); 
    }
    /** Method that returns name of Volcano
    @return volcanoName
    */
    public String getName() { 
        return name; 
    }
    /** Method that returns alert level
    @return AlertLevel
    */
    public int getAlertLevel() { 
        return geoNetAlertLevel; 
    }
     /** Method that returns all of the history of Eruption events
    @return List of EruptionEvent
    */
    public List<EruptionEvent> getEruptionHistory() { 
        return Collections.unmodifiableList(eruptionHistory); 
    }
     /** Method that returns list of Seismic Readings
    @return list of seismic Readings
    */
    public List<Double> getSeismicReadings() {
        List<Double> copy = new ArrayList<>();
        for (double reading : seismicReadings.toArray()) {
            copy.add(reading);
        }
        return copy;
    }
     /** Method that prints the information of Volcano
    */
    public void display() {
        System.out.println("=== " + name + " (" + getType() + ") ===");
        System.out.printf("Risk score:  %.2f%n", calculateRisk());
        System.out.println("Geo Net Alert level: " + geoNetAlertLevel);
        System.out.println("Last seismic readings: " + getSeismicReadings());
        if (eruptionHistory.isEmpty()) {
            System.out.println("Eruption history: none recorded");
        } else {
            System.out.println("Eruption history:");
            for (EruptionEvent r : eruptionHistory) System.out.println("  - " + r);
        }
        displayExtra();
    }

    protected void displayExtra() { 

    }

    public void addInfo(String line) { 
        info.add(line); 
    }
 
    public List<String> getInfo() { 
        return new ArrayList<String>(info); 
    }
}