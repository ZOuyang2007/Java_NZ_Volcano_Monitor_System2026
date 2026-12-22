import java.util.*;
 
public class Caldera extends Volcano {
    private Vent magmaChamber;
    private static final double HIGH_RISK = 90;
    private static final double LOW_RISK = 20;
 
    /** Basic Constructor
    @param name Name of Caldera
    @param magmaChamber magma camber object
    */
    public Caldera(String name, Vent magmaChamber) {
        super(name);
        this.magmaChamber = magmaChamber;
    }

    /** Basic Constructor
    @param name Name of Caldera
    @param magmaChamber magma camber object
    @param eruptionHistory List of previous eruptions
    @param seismicReadings Queue of last ten seimic readings
    @param info Information on individual Caldera 
    */
    public Caldera(String name, Vent magmaChamber, List<EruptionEvent> eruptionHistory, QueueADT seismicReadings, List<String> info) {
    super(name, eruptionHistory, seismicReadings, info);
    this.magmaChamber = magmaChamber;
    }
 
    /** Settor method for MagmaChamber
    @param magmaChamber Magma Chamber to be set
    */
    public void setMagmaChamber(Vent magmaChamber) { 
        this.magmaChamber = magmaChamber; 
    }
    
    /** Gettor method for MagmaChamber
    @return magmaChamber Magma Chamber 
    */
    public Vent getMagmaChamber() { 
        return magmaChamber; 
    }
 
    @Override
    /** Method to calculate risk based off if magma can reach surface
        @return risk 
     */
    public double calculateRisk() {
        if (canErupt()) {
            return HIGH_RISK;
        } else {
            return LOW_RISK;
        }
    }
    
    /** Method to check if magma can reach surface
        @param vent Vent to be checked, magmaChamber to be put first
        @return boolean whether magam can reach surface
     */
  
    private boolean canReachSurface(Vent vent, List<Vent> visited) {
        if (vent == null || vent.isBlocked() || visited.contains(vent)) {
            return false;        
        }
        visited.add(vent);
        if (vent.isSurface()) {
            return true;                         
        }
        for (Vent next : vent.getVentList()) {
            if (canReachSurface(next, visited)) {
                return true;
            }
        }
        return false;                                              
    }
    
    /** Public method that checks if magam can reach surface
        @return boolean whther Caldera magam can reach surface
     */
    public boolean canErupt() {
        return canReachSurface(magmaChamber, new ArrayList<>());
    }
 
    @Override
    /** Method that return core attributes of the individual Caldera
        @return attributes List of attributes of Caldera eg. whther the magma can reach surface
     */
    public List<String> getCoreAttributes() {
        List<String> attributes = new ArrayList<>();
        attributes.add("Magma can reach surface: " + canErupt());
        return attributes;
    }
        
    /** Method to return Volcano type
    @return Type Volcano type
    */
    @Override
    public String getType() { 
        return "Caldera"; 
    }
}