import java.util.*;

public class Vent {
   private final String name;
   private final double pressure;
   //just using java's buildt in List ADT
   private final List<Vent> vents = new ArrayList<>();
   public static final double BLOCKED_PRESSURE = 100;

   /** Constructor for Vent, makes sure pressure is valid < 0
   */
   public Vent(String name, double pressure) {
      if (pressure < 0) {
         throw new IllegalArgumentException("Pressure must be >= 0");
      }
      this.name = name;
      this.pressure = pressure;
   }
   
   /** Method to add vent to list of vents
      @param other The vent to be added to list of vents
   */
   public void connectVent(Vent other) { 
      vents.add(other); 
   }
   /** Method to get Name of Vent 
      @return name Name of Vent
   */
   public String getName() { 
      return name; 
   }
   /** Method to get Pressure of Vent 
      @return pressure Pressure of vent 
   */  
   public double getPressure() { 
      return pressure; 
   }
   /** Method to get List of vents 
      @return vents List of vents
   */   
   public List<Vent> getVentList() { 
      return vents; 
   }
   /** Method to check if vent is blocked
      @return boolean True if pressure greater than blocked pressure number, else False
   */   
   public boolean isBlocked() { 
      return pressure > BLOCKED_PRESSURE; 
   }
   /** Method to check if vent is surface
      @return boolean True if List of vents is empty, else False
   */  
   public boolean isSurface() { 
      return vents.isEmpty(); 
   }
   @Override
   /** Turns Vent into readable String format
      @return String Information in form - (name P: pressure)
   */ 
   public String toString() { 
      return name + " (P: " + pressure + ")"; 
   }
}