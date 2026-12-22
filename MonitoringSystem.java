import java.util.*;

/** Holds the volcanoes and the stack of active alerts
*/
public class MonitoringSystem {
    public static final int WARNING_LEVEL = 3;
    private final List<Volcano> volcanoes = new ArrayList<>();
    private final StackADT activeAlerts = new LinkedStack();
 
    /** Method that returns a copy of list of volcanos
        @return Copied list of volcanoes
    */
    public List<Volcano> getVolcanoes() { 
        return new ArrayList<>(volcanoes); 
    }
 
    /** Active alerts, most recent (top of stack) first. 
        @return list List of active alerts 
    */
    public List<Alert> getActiveAlerts() {
        List<Alert> list = new ArrayList<>();
        for (Alert alert : activeAlerts.toArray()) {
            list.add(alert);
        }
        return list;
    }
    
    /** Method that returns the number of active alerts
        @return activeAlerts,size() number of active alerts
     */
    public int getAlertCount() { 
        return activeAlerts.size(); 
    }
 
    /** Method that adds a volcano. Names must be unique (case-insensitive) 
    @param volcano Volcano
    */
    public void addVolcano(Volcano volcano) {
        if (volcano == null) {
            throw new IllegalArgumentException("Volcano must not be null");
        }
        if (findVolcano(volcano.getName()) != null) {
            throw new IllegalArgumentException("Volcano already exists: " + volcano.getName());
        }
        volcanoes.add(volcano);
    }
 
    /** Method that linear searchs by name (case-insensitive), Returns null if not found 
    @param name Name of Volcano
    @return v Volcano
    @return null Volcano not in list
    */
    private Volcano findVolcano(String name) {
        for (Volcano volcano : volcanoes) {
            if (volcano.getName().equalsIgnoreCase(name)) {
                return volcano;
            }
        }
        return null;
    }
 
    /** Method that linear searchs by name (case-insensitive). Throw exception if not in list of volcanoes 
    @param name Name of Volcano 
    @return v Volcano
    */
    public Volcano getVolcano(String name) {
        Volcano volcano = findVolcano(name);
        if (volcano == null) {
            throw new IllegalArgumentException("Unknown volcano: " + name);
        }
        return volcano;
    }
    
    /** Method that adds Seismic reading to volcano 
    @param name Name of Volcano
    @param intensity Seismic Reading
    */
    public void addSeismicReading(String name, double intensity) {
        Volcano volcano = getVolcano(name);
        volcano.addSeismicReading(intensity);
        refresh(volcano);
    }
    
    /** Method that adds Eruption record to volcano 
    @param name Name of Volcano
    @param record Eruption Event
    */
    public void addEruptionEvent(String name, EruptionEvent record) {
        if (record == null) {
            throw new IllegalArgumentException("Eruption event must not be null");
        }
        getVolcano(name).addEruptionEvent(record);
    }
 
    /** Method that recalculates the alert level and broadcasts a warning if it is 3 or higher 
    @param v Volcano 
    */
    public void refresh(Volcano volcano) {
        int level = volcano.updateAlertLevel();
        if (level >= WARNING_LEVEL) {
            Alert alert = new Alert(volcano.getName(), level, volcano.calculateRisk());
            activeAlerts.push(alert);
            System.out.println("WARNING BROADCAST: " + alert);
        }
    }
 
    /** Method that refreshes every volcano, useful after changing non-seismic inputs 
    */
    public void refreshAll() {
        for (Volcano volcano : volcanoes) {
            refresh(volcano);
        }
    }
 
    /** Method that undoes the most recent alert
    @return removed Alert that was removed, else null
    */
    public Alert undoLastAlert() {
        if (activeAlerts.isEmpty()) {
            System.out.println("No active alerts to undo.");
            return null;
        }
        Alert removed = activeAlerts.pop();
        System.out.println("Undid alert: " + removed);
        return removed;
    }
 
    /** Displays active alerts, most recent first
     */
    public void displayActiveAlerts() {
        System.out.println("--- Active alerts (most recent first) ---");
        if (activeAlerts.isEmpty()) {
            System.out.println("(none)");
            return;
        }
        for (Alert alerts : activeAlerts.toArray()) {
            System.out.println(alerts);
        }
    }

    /** Method that orders Volcanoes, ordered from most to least dangerous 
    @return list List of Volcanos from most to least dangerous
    */
    public List<Volcano> volcanoesByRisk() {
        List<Volcano> list = new ArrayList<>(volcanoes);   
        list.sort(Comparator.comparingDouble(Volcano::calculateRisk).reversed());
        return list;
    }
    
    /** Method that prints Volcanoes ordered from most to least dangerous 
    */
    public void displayRanking() {
        System.out.println("--- Volcanoes by risk (highest first) ---");
        int rank = 1;
        for (Volcano volcano : volcanoesByRisk()) {
            System.out.printf("%d. %s (%s) - risk %.2f%n", rank++, volcano.getName(), volcano.getType(), volcano.calculateRisk());
        }
    }
 
    /** Method that prints all Volcanoes information
    */
    public void displayAll() {
        for (Volcano volcano : volcanoes) {
            volcano.display();
            System.out.println();
        }
    }
}
 