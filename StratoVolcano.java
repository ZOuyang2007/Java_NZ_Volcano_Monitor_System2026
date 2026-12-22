import java.util.*;
 
public class StratoVolcano extends Volcano {
    private double gasPressure;
 
    public StratoVolcano(String name, double gasPressure) {
        super(name);
        setGasPressure(gasPressure);
    }

    public StratoVolcano(String name, double gasPressure, List<EruptionEvent> eruptionHistory, QueueADT seismicReadings, List<String> info) {
        super(name, eruptionHistory, seismicReadings, info);
        setGasPressure(gasPressure);
    }    
    /** Method sets Gas Pressure
    @param gasPressure
    */
    public void setGasPressure(double gasPressure) {
        if (gasPressure < 0) {
            throw new IllegalArgumentException("Gas pressure must be >= 0");
        }
        this.gasPressure = gasPressure;
    }
    /** Method that returns gasPressure
    @return gasPressure
    */
    public double getGasPressure() { 
        return gasPressure; 
    }
    /** Method that calculates risk
    @return risk
    */
    @Override
    public double calculateRisk() {
        return Math.min(100, (gasPressure * 0.5) + (averageSeismicReading() * 0.5));
    }
    /** Method that returns valcano type
    @return volcanoType
    */
    @Override
    public String getType() { 
        return "Stratovolcano"; 
    }
    
    @Override
    public List<String> getCoreAttributes() {
        List<String> attributes = new ArrayList<>();
        attributes.add("Gas Pressure: " + String.format("%.1f", gasPressure));
        attributes.add("Avg Seismic: " + String.format("%.1f", getAverageSeismicReading()));
        return attributes;
    }
 
    @Override
    protected void displayExtra() {
        System.out.println("Gas pressure: " + gasPressure);
    }
}
 