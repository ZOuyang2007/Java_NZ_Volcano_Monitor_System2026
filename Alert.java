/** A broadcast warning for a volcano. 
*/
public class Alert {
    private final String volcanoName;
    private final int alertLevel;
    private final double risk;
    
    /** Constructor for Alert
    */
    public Alert(String volcanoName, int alertLevel, double risk) {
        this.volcanoName = volcanoName;
        this.alertLevel = alertLevel;
        this.risk = risk;
    }
    
    /** Method that returns name of Volcano
    @return volcanoName
    */
    public String getVolcanoName() { 
        return volcanoName; 
    }

    /** Method that returns Alert Level of Volcano
    @return alertLevel
    */  
    public int getAlertLevel() { 
        return alertLevel; 
    }

    /** Method that returns Risk of Volcano
    @return risk
    */   
    public double getRisk() { 
        return risk; 
    }
 
    @Override
    /** Returns String in format "<volcanoName> - alert level <alertLevel>"
    */ 
    public String toString() {
        return String.format("%s - alert level %d (risk %.2f)", volcanoName, alertLevel, risk);
    }
}
 