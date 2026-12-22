
import java.util.*;

/**
 * Represents a shield volcano with a lava flow rate and ground inflation level.
 * Extends Volcano and calculates eruption risk using these two attributes.
 */
public class ShieldVolcano extends Volcano {
    private double lavaFlowRate;
    private double groundInflation;

    /**
     * Constructs a shield volcano with the specified name, lava flow rate,
     * and ground inflation level.
     @param name the name of the volcano
     @param lavaFlowRate the lava flow rate of the volcano
     @param groundInflation the ground inflation level, between 0 and 100
     */
    public ShieldVolcano(String name, double lavaFlowRate, double groundInflation) {
        super(name);
        setLavaFlowRate(lavaFlowRate);
        setGroundInflation(groundInflation);
    }

    /**
     * Constructs a shield volcano with the specified attributes and existing
     * eruption history, seismic readings, and additional information.
     @param name the name of the volcano
     @param lavaFlowRate the lava flow rate of the volcano
     @param groundInflation the ground inflation level, between 0 and 100
     @param eruptionHistory the list of recorded eruption events
     @param seismicReadings the queue of seismic readings
     @param info the list of additional information about the volcano
     */
    public ShieldVolcano(String name, double lavaFlowRate, double groundInflation,
                         List<EruptionEvent> eruptionHistory,
                         QueueADT seismicReadings, List<String> info) {
        super(name, eruptionHistory, seismicReadings, info);
        setLavaFlowRate(lavaFlowRate);
        setGroundInflation(groundInflation);
    }

    /**
     * Sets the lava flow rate of the volcano.
     @param lavaFlowRate the new lava flow rate, which must be non-negative
     @throws IllegalArgumentException if the lava flow rate is less than 0
     */
    public void setLavaFlowRate(double lavaFlowRate) {
        if (lavaFlowRate < 0) {
            throw new IllegalArgumentException("Lava flow rate must be >= 0");
        }
        this.lavaFlowRate = lavaFlowRate;
    }

    /**
     * Sets the ground inflation level of the volcano.
     @param groundInflation the new ground inflation level, between 0 and 100
     @throws IllegalArgumentException if ground inflation is less than 0 or greater than 100
     */
    public void setGroundInflation(double groundInflation) {
        if (groundInflation < 0 || groundInflation > 100) {
            throw new IllegalArgumentException("Ground inflation must be between 0 and 100");
        }
        this.groundInflation = groundInflation;
    }

    /**
     * Returns the current lava flow rate of the volcano.
     @return the lava flow rate
     */
    public double getLavaFlowRate() {
        return lavaFlowRate;
    }

    /**
     * Returns the current ground inflation level of the volcano.
     @return the ground inflation level
     */
    public double getGroundInflation() {
        return groundInflation;
    }

    /**
     * Calculates the volcano's eruption risk using the lava flow rate
     * and ground inflation, weighted at 40% and 60% respectively.
     @return the calculated eruption risk
     */
    @Override
    public double calculateRisk() {
        return Math.min(100, (lavaFlowRate * 0.4) + (groundInflation * 0.6));
    }

    /**
     * Returns the type of this volcano.
     @return the string "Shield"
     */
    @Override
    public String getType() {
        return "Shield";
    }

    /**
     * Returns a list of the volcano's core attributes, including
     * its lava flow rate and ground inflation, formatted to one decimal place.
     @return a list containing the formatted core attributes
     */
    @Override
    public List<String> getCoreAttributes() {
        List<String> attributes = new ArrayList<>();
        attributes.add("Lava Flow Rate: " + String.format("%.1f", lavaFlowRate));
        attributes.add("Ground Inflation: " + String.format("%.1f", groundInflation));
        return attributes;
    }

    /**
     * Displays the shield volcano's additional attributes to the console.
     */
    @Override
    protected void displayExtra() {
        System.out.println("Lava flow rate: " + lavaFlowRate + ", ground inflation: " + groundInflation);
    }
}