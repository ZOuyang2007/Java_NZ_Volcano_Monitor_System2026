public class EruptionEvent {

    /** Constant representing an unknown alert level. */
    private final String date;
    public static final int UNKNOWN_LEVEL = -1;
    private final String description;
    private final int alertLevelReached;

    /**
     Constructs an eruption event with the specified date and description
     @param date the date of the eruption; must not be null or empty
     @param description a description of the eruption; must not be null or empty
     */
    public EruptionEvent(String date, String description) {
        this(date, description, UNKNOWN_LEVEL, true);
    }
      
    /**
     Constructs an eruption event with the specified date, description, and alert level
     @param date the date of the eruption; must not be null or empty
     @param description a description of the eruption; must not be null or empty
     @param alertLevelReached the peak alert level, from 0 to 5
     */
    public EruptionEvent(String date, String description, int alertLevelReached) {
        this(date, description, alertLevelReached, false);
    }
    
    /**
     Constructs an eruption event with the specified date, description, and alert level reached and if level is known.
     @param date the date of the eruption; must not be null or empty
     @param description a description of the eruption; must not be null or empty
     @param alertLevelReached the peak alert level, from 0 to 5, or UNKNOWN_LEVEL if the level is unknown
     @param levekUnknown If level is known 
     @throws IllegalArgumentException if the date or description is null or empty, or if the alert level is invalid
     */
    private EruptionEvent(String date, String description, int alertLevelReached, boolean levelUnknown) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date must not be empty");
        }
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description must not be empty");
        }
        if (!levelUnknown && (alertLevelReached < 0 || alertLevelReached > 5)) {
            throw new IllegalArgumentException("Alert level must be 0-5");
        }
        this.date = date.trim();
        this.description = description.trim();
        this.alertLevelReached = alertLevelReached;
    }

    /**
     * Returns the date of the eruption.
     @return the eruption date
     */
    public String getDate() {
        return date;
    }

    /**
     * Returns the description of the eruption.
     @return the eruption description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the highest alert level reached during the eruption.
     @return the alert level from 0 to 5, or UNKNOWN_LEVEL if unknown
     */
    public int getAlertLevelReached() {
        return alertLevelReached;
    }

    /**
     * Returns a string representation of the eruption event.
     * If the alert level is known, it is included in the returned string.
     @return the eruption date and description, optionally including the peak alert level
     */
    @Override
    public String toString() {
        String text = date + " - " + description;
        return text + " (peak alert level " + alertLevelReached + ")";
    }
}