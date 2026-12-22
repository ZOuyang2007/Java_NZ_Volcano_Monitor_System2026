import java.util.*;

/**
 * Runs the New Zealand volcano monitoring and eruption prediction application.
 * Allows users to select volcanoes, view eruption records, assess risks,
 * manage seismic readings, and monitor active alerts.
 */
public class VolcanoApp {

    /** Scanner used to read user input from the console. */
    private static final Scanner input = new Scanner(System.in);

    /**
     * Starts the application, builds the monitoring system, and displays
     * the menu until the user chooses to quit.
     @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        MonitoringSystem nz = buildSystem();
        System.out.println("=== NZ Volcano Monitoring & Eruption Prediction System ===");
        System.out.println("Active warnings at start-up: " + nz.getAlertCount());

        Volcano chosen = chooseVolcano(nz);
        int answer = -1;

        while (answer != 0) {
            printMenu(chosen);
            answer = readInt("Please enter a number between 0 and 10: ", 0, 10);
            System.out.println();

            switch (answer) {
                case 1:
                    showEruptionEvents(chosen);
                    break;
                case 2:
                    showRiskAssessment(nz, chosen);
                    break;
                case 3:
                    addEruptionEvent(nz, chosen);
                    break;
                case 4:
                    showInformation(chosen);
                    break;
                case 5:
                    showSeismicReadings(chosen);
                    break;
                case 6:
                    addSeismicReading(nz, chosen);
                    break;
                case 7:
                    showRanking(nz);
                    break;
                case 8:
                    nz.displayActiveAlerts();
                    break;
                case 9:
                    nz.undoLastAlert();
                    break;
                case 10:
                    chosen = chooseVolcano(nz);
                    break;
                case 0:
                    System.out.println("OK, bye.");
                    break;
                default:
                    break;
            }
        }
        input.close();
    }

    /**
     * Displays the available menu options for the selected volcano.
     @param chosen the volcano currently selected by the user
     */
    private static void printMenu(Volcano chosen) {
        System.out.println();
        System.out.println("Current volcano: " + chosen.getName() + " (" + chosen.getType() + ")");
        System.out.println(" 1  Show eruption records");
        System.out.println(" 2  Risk assessment");
        System.out.println(" 3  Add an eruption record");
        System.out.println(" 4  Current information on this volcano");
        System.out.println(" 5  Last ten seismic readings");
        System.out.println(" 6  Add a new seismic reading");
        System.out.println(" 7  Display all volcanoes by risk");
        System.out.println(" 8  Display active alerts");
        System.out.println(" 9  Undo the most recent alert");
        System.out.println(" 10 Change volcano");
        System.out.println(" 0  Quit");
    }

    /**
     * Displays the available volcanoes and asks the user to select one
     * using its number or name.
     @param nz the monitoring system containing the volcanoes
     @return the volcano selected by the user
     */
    private static Volcano chooseVolcano(MonitoringSystem nz) {
        boolean active = true;
        Volcano chosen = null;
        List<Volcano> volcanoes = nz.getVolcanoes();
        System.out.println();
        System.out.println("Available volcanoes:");
        for (int i = 0; i < volcanoes.size(); i++) {
            System.out.printf(" %d  %s (%s)%n", i + 1, volcanoes.get(i).getName(), volcanoes.get(i).getType());
        }

        while (active) {
            String text = readLine("Choose a volcano (number or name): ");
            try {
                int number = Integer.parseInt(text);
                if (number >= 1 && number <= volcanoes.size()) {
                    chosen = volcanoes.get(number - 1);
                }
            } catch (NumberFormatException notANumber) {
                try {
                    chosen = nz.getVolcano(text);
                } catch (IllegalArgumentException notFound) {

                }
            }
            if (chosen != null) {
                System.out.println("You have chosen " + chosen.getName() + " (" + chosen.getType() + ").");
                active = false;
            } else {
                System.out.println("No volcano matches \"" + text + "\". Check the spelling or enter its number.");
            }
        }
        return chosen;
    }

    /**
     * Displays all recorded eruption events for the specified volcano.
     * If no events are recorded, a message is displayed instead.
     @param volcano the volcano whose eruption history will be displayed
     */
    private static void showEruptionEvents(Volcano volcano) {
        List<EruptionEvent> records = volcano.getEruptionHistory();
        System.out.println("Eruption records for " + volcano.getName() + ":");
        if (records.isEmpty()) {
            System.out.println("  (none recorded)");
            return;
        }
        for (int i = 0; i < records.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + records.get(i));
        }
    }

    /**
     * Calculates and displays the selected volcano's risk score,
     * core attributes, alert level, and public warning status.
     @param nz the monitoring system used to access warning settings
     @param volcano the volcano being assessed
     */
    private static void showRiskAssessment(MonitoringSystem nz, Volcano volcano) {
        double risk = volcano.calculateRisk();
        int level = Volcano.toAlertLevel(risk);
        System.out.println("Risk assessment for " + volcano.getName() + " (" + volcano.getType() + "):");
        for (String line : volcano.getCoreAttributes()) {
            System.out.println("  " + line);
        }
        System.out.printf("  Risk score: %.1f%n", risk);
        System.out.println("  GeoNet alert level: " + level + " (" + Volcano.alertDescription(level) + ")");
        System.out.println("  Public warning: " + (level >= MonitoringSystem.WARNING_LEVEL ? "Yes (level 3 or higher)" : "No"));
    }

    /**
     * Prompts the user for eruption details and adds a new eruption event
     * to the selected volcano's history through the monitoring system.
     @param nz the monitoring system managing the volcano
     @param volcano the volcano receiving the new eruption event
     */
    private static void addEruptionEvent(MonitoringSystem nz, Volcano volcano) {
        String date = readLine("Date or period (e.g. 2007, 1995 - 1996, 25,500 years ago): ");
        String description = readLine("Description: ");
        String levelText = readLine("Peak alert level 0-5 (leave blank if unknown): ");

        try {
            EruptionEvent record;
            if (levelText.isEmpty()) {
                record = new EruptionEvent(date, description);
            } else {
                record = new EruptionEvent(date, description, Integer.parseInt(levelText));
            }
            nz.addEruptionEvent(volcano.getName(), record);
            System.out.println("Record added to " + volcano.getName() + "'s history.");
        } catch (NumberFormatException e) {
            System.out.println("The alert level must be a whole number. Record not added.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage() + ". Record not added.");
        }
    }

    /**
     * Displays the selected volcano's name, stored information, core
     * attributes, current risk score, alert level, and eruption record count.
     @param volcano the volcano whose information will be displayed
     */
    private static void showInformation(Volcano volcano) {
        System.out.println("Name: " + volcano.getName());
        for (String line : volcano.getInfo()) {
            System.out.println(line);
        }
        System.out.println("Monitoring type: " + volcano.getType());
        for (String line : volcano.getCoreAttributes()) {
            System.out.println(line);
        }
        System.out.printf("Current risk score: %.1f%n", volcano.calculateRisk());
        System.out.println("Current GeoNet alert level: " + volcano.getAlertLevel() + " (" + Volcano.alertDescription(volcano.getAlertLevel()) + ")");
        System.out.println("Eruption records stored: " + volcano.getEruptionHistory().size());
    }

    /**
     * Displays the seismic readings for the selected volcano in chronological
     * order, followed by their average. Displays a message if there are none.
     @param volcano the volcano whose seismic readings will be displayed
     */
    private static void showSeismicReadings(Volcano volcano) {
        List<Double> readings = volcano.getSeismicReadings();
        System.out.println("Last " + readings.size() + " seismic readings for " + volcano.getName() + " (oldest first):");
        if (readings.isEmpty()) {
            System.out.println("  (no readings yet)");
            return;
        }
        for (int i = 0; i < readings.size(); i++) {
            System.out.printf("  %2d. %.2f%n", i + 1, readings.get(i));
        }
        System.out.printf("  Average: %.2f%n", volcano.getAverageSeismicReading());
    }

    /**
     * Prompts the user for a new seismic reading and adds it to the
     * selected volcano through the monitoring system. Displays the updated
     * risk score and alert level.
     @param nz the monitoring system managing the volcano
     @param volcano the volcano receiving the new seismic reading
     */
    private static void addSeismicReading(MonitoringSystem nz, Volcano volcano) {
        double value = readDouble("New seismic intensity reading (0 or more): ");
        try {
            int levelBefore = volcano.getAlertLevel();
            nz.addSeismicReading(volcano.getName(), value);
            System.out.printf("Reading added. Risk is now %.1f, alert level %d (was %d).%n", volcano.calculateRisk(), volcano.getAlertLevel(), levelBefore);
            if (!(volcano instanceof StratoVolcano)) {
                System.out.println("Note: only stratovolcano risk uses seismic readings.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage() + ". Reading not added.");
        }
    }

    /**
     * Displays all volcanoes ranked from highest to lowest risk,
     * including each volcano's risk score and alert level.
     @param nz the monitoring system containing the volcanoes to rank
     */
    private static void showRanking(MonitoringSystem nz) {
        System.out.println("Volcanoes from most to least dangerous:");
        int rank = 1;
        for (Volcano volcano : nz.volcanoesByRisk()) {
            double risk = volcano.calculateRisk();
            int level = Volcano.toAlertLevel(risk);
            System.out.printf("  %d. %s - Risk Score: %.1f (Level %d: %s)%n", rank++, volcano.getName(), risk, level, Volcano.alertDescription(level));
        }
    }

    /**
     * Displays a prompt and reads a line of user input, removing
     * leading and trailing whitespace.
     @param prompt the message displayed before input is read
     @return the user's input with leading and trailing whitespace removed
     */
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    /**
     * Reads an integer from the user and repeats the prompt until the
     * value is within the specified inclusive range.
     @param prompt the message displayed before input is read
     @param min the minimum permitted integer
     @param max the maximum permitted integer
     @return the integer entered by the user within the permitted range
     */
    private static int readInt(String prompt, int min, int max) {
        boolean active = true;
        int value = min;
        while (active) {
            String text = readLine(prompt);
            try {
                value = Integer.parseInt(text);
                if (value >= min && value <= max) {
                    active = false;
                } else {
                    System.out.println("Please enter a whole number from " + min + " to " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number from " + min + " to " + max + ".");
            }
        }
        return value;
    }

    /**
     * Reads a double value from the user and repeats the prompt until
     * valid numeric input is provided.
     @param prompt the message displayed before input is read
     @return the double value entered by the user
     */
    private static double readDouble(String prompt) {
        boolean active = true;
        double value = 0;
        while (active) {
            String text = readLine(prompt);
            try {
                value = Double.parseDouble(text);
                active = false;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, e.g. 42.5");
            }
        }
        return value;
    }

    /**
     * Creates the monitoring system and initialises it with five volcanoes,
     * their information, seismic readings, eruption histories, and vent
     * networks where applicable. Refreshes the system before returning it.
     @return the fully initialised monitoring system
     */
    private static MonitoringSystem buildSystem() {
        MonitoringSystem nz = new MonitoringSystem();

        StratoVolcano ruapehu = new StratoVolcano("Ruapehu", 110.0);
        ruapehu.addInfo("Volcano type: Stratovolcano (composite cone)");
        ruapehu.addInfo("Location: North Island, New Zealand");
        ruapehu.addInfo("Elevation: 2,797 metres");
        addReadings(ruapehu, new double[]{29.8, 33.78, 76.11, 71.4, 92.17, 97.17, 99.89, 99.69, 99.99, 100.0});
        ruapehu.addEruptionEvent(new EruptionEvent("1861", "The earliest known historical eruption of Mount Ruapehu."));
        ruapehu.addEruptionEvent(new EruptionEvent("1889 - 1925", "Small eruptions in 1889, 1895, 1903, and 1925 spilled water from Crater Lake, triggering mudflows (lahars)."));
        ruapehu.addEruptionEvent(new EruptionEvent("March - December 1945", "A major eruptive phase built a lava dome and cast massive clouds of ash across the region, causing widespread irritation and smothering crops."));
        ruapehu.addEruptionEvent(new EruptionEvent("24 December 1953", "Tangiwai Disaster: A collapse of a tephra-ice dam sent a catastrophic lahar down the Whangaehu River, destroying a railway bridge and causing 151 fatalities."));
        ruapehu.addEruptionEvent(new EruptionEvent("22 June 1969", "A moderate phreatic eruption hurled rocks up to 1 kilometre and generated lahars that destroyed a ski-field kiosk at Whakapapa."));
        ruapehu.addEruptionEvent(new EruptionEvent("1971 & 1975", "Explosive summit activity caused crater bulges, ash blasts, and recurring lahars impacting river valleys and ski areas."));
        ruapehu.addEruptionEvent(new EruptionEvent("1995 - 1996", "Significant explosive eruptions sent massive ash plumes into the air, emptied the Crater Lake multiple times, and produced extensive lahars."));
        ruapehu.addEruptionEvent(new EruptionEvent("25 September 2007", "A short, 7-minute explosive eruption scattered ash, rocks, and water across the summit plateau and triggered lahars down two valleys."));

        StratoVolcano ngauruhoe = new StratoVolcano("Ngauruhoe", 30.0);
        ngauruhoe.addInfo("Volcano type: Stratovolcano (andesitic cone / vent of Tongariro)");
        ngauruhoe.addInfo("Location: North Island, New Zealand");
        ngauruhoe.addInfo("Elevation: 2,291 metres");
        addReadings(ngauruhoe, new double[]{12.5, 15.75, 18.2, 19.5, 20.0, 20.5, 21.8, 24.25, 25.5, 22.0});
        ngauruhoe.addEruptionEvent(new EruptionEvent("1839", "First recorded historical eruption, noting an explosive ash discharge."));
        ngauruhoe.addEruptionEvent(new EruptionEvent("1870", "A major eruption that produced significant ash plumes and sent lava flows down the northern slopes."));
        ngauruhoe.addEruptionEvent(new EruptionEvent("1948 - 1949", "A highly active phase featuring explosive ash eruptions and thick blocky lava flows moving down the northwestern side."));
        ngauruhoe.addEruptionEvent(new EruptionEvent("1954 - 1955", "A major effusive and explosive eruption sequence that produced roughly 8 million cubic metres of lava, reshaping the inner crater."));
        ngauruhoe.addEruptionEvent(new EruptionEvent("January 1973", "Explosive sub-plinian activity launched ash columns up to 4 kilometres high and initiated pyroclastic avalanches."));
        ngauruhoe.addEruptionEvent(new EruptionEvent("1974 - 1975", "The most recent major eruptive phase, characterized by violent, cannon-like explosions that hurled massive blocks up to 3 kilometres away and generated pyroclastic density currents."));

        Caldera taupo = new Caldera("Taupo", buildTaupoNetwork());
        taupo.addInfo("Volcano type: Supervolcano (caldera)");
        taupo.addInfo("Location: North Island, New Zealand");
        taupo.addInfo("Elevation: 360 metres (lake surface elevation)");
        addReadings(taupo, new double[]{92.41, 15.6, 68.3, 3.75, 41.18, 88.02, 51.64, 7.9, 73.1, 29.53});
        taupo.addEruptionEvent(new EruptionEvent("300,000 years ago", "Taupo volcano first begins erupting, initiating its long history of rhyolitic volcanic activity."));
        taupo.addEruptionEvent(new EruptionEvent("65,000 years ago", "The dacitic Mount Tauhara eruption occurs, significantly altering the local northeastern landscape."));
        taupo.addEruptionEvent(new EruptionEvent("25,500 years ago", "The catastrophic Oruanui Eruption. This massive supervolcanic event ejected ~1,170 cubic km of material, forming the modern caldera now filled by Lake Taupo."));
        taupo.addEruptionEvent(new EruptionEvent("9460 BCE - 3rd Century CE", "A series of at least 26 smaller, distinct Holocene eruptive periods characterized by dome growth, pumice, and localized ash falls."));
        taupo.addEruptionEvent(new EruptionEvent("232 CE", "The Hatepe (Taupo) Eruption. One of the most violent explosive events globally in the last 5,000 years, blanketing the North Island in ignimbrite and ash."));

        Caldera rotorua = new Caldera("Rotorua", buildRotoruaNetwork());
        rotorua.addInfo("Volcano type: Caldera");
        rotorua.addInfo("Location: North Island, New Zealand");
        rotorua.addInfo("Elevation: 280 - 290 metres (lake surface elevation)");
        addReadings(rotorua, new double[]{67.4, 39.97, 66.7, 93.0, 88.63, 71.55, 13.5, 28.6, 93.6, 79.5});
        rotorua.addEruptionEvent(new EruptionEvent("240,000 years ago", "The massive Mamaku Ignimbrite eruption. This colossal event ejected over 340 cubic km of rhyolitic material, triggering the collapse of the 22-km-wide Rotorua Caldera."));
        rotorua.addEruptionEvent(new EruptionEvent("Pleistocene Epoch", "Post-collapse magmatic activity shifts from explosive eruptions to effusive lava dome growth, slowly forming features like Mount Ngongotaha and Mokoia Island."));
        rotorua.addEruptionEvent(new EruptionEvent("< 25,000 years ago", "The youngest known magmatic phase of the caldera, concluding with the extrusion of three distinct rhyolitic lava domes before magmatic activity paused."));
        rotorua.addEruptionEvent(new EruptionEvent("15,000 years ago", "Deposition of the Rotorua Ash layer, resulting from a massive eruption sequence within the active regional volcanic system."));
        rotorua.addEruptionEvent(new EruptionEvent("Historical Era", "Frequent localized hydrothermal eruptions of steam, gas, mud, and rock occur across active geothermal fields like Whakarewarewa, Ohinemutu, and Kuirau Park."));
        rotorua.addEruptionEvent(new EruptionEvent("November - December 2016", "Notable hydrothermal explosions rock Lake Rotorua near Ohinemutu, launching columns of steaming water and lake-bottom sediment up to 30 metres into the air."));

        ShieldVolcano rangitoto = new ShieldVolcano("Rangitoto", 80.0, 65.0);
        rangitoto.addInfo("Volcano type: Shield volcano (monogenetic)");
        rangitoto.addInfo("Location: North Island, New Zealand");
        rangitoto.addInfo("Elevation: 260 metres");
        addReadings(rangitoto, new double[]{14.52, 88.3, 41.96, 62.0, 7.45, 91.13, 33.6, 55.84, 82.1, 19.07});
        rangitoto.addEruptionEvent(new EruptionEvent("6,000 years ago", "Initial underwater and coastal volcanic activity occurs at the site, building up early basaltic foundations well before the main island-forming events."));
        rangitoto.addEruptionEvent(new EruptionEvent("1400 - 1450 CE", "The primary shield-building phase. Massive effusive eruptions pour basaltic lava flows and throw out scoria, building the base of the island. Maori footprints preserved in ash on nearby Motutapu Island date to this era."));
        rangitoto.addEruptionEvent(new EruptionEvent("1500 - 1550 CE", "A second major eruptive phase occurs after a brief dormancy. Renewed explosive activity constructs the prominent central scoria cones and finalizes the iconic symmetrical profile seen today."));
        rangitoto.addEruptionEvent(new EruptionEvent("Post - 1550 CE to Present", "The volcano enters its current dormant state. Unlike the large calderas, Rangitoto is a monogenetic volcano, meaning it is expected to erupt only once from its main vents, though the broader Auckland Volcanic Field remains active."));

        nz.addVolcano(ruapehu);
        nz.addVolcano(ngauruhoe);
        nz.addVolcano(taupo);
        nz.addVolcano(rotorua);
        nz.addVolcano(rangitoto);
        nz.refreshAll();
        return nz;
    }

    /**
     * Builds and connects the vent network used by the Taupo caldera.
     @return the first vent in the connected Taupo vent network
     */
    private static Vent buildTaupoNetwork() {
        Vent chamber = new Vent("V1", 60);
        Vent v2 = new Vent("V2", 75);
        Vent v3 = new Vent("V3", 140);
        Vent v4 = new Vent("V4", 85);
        Vent v5 = new Vent("V5", 40);
        chamber.connectVent(v2);
        chamber.connectVent(v4);
        v2.connectVent(v3);
        v4.connectVent(v5);
        return chamber;
    }

    /**
     * Builds and connects the vent network used by the Rotorua caldera.
     @return the first vent in the connected Rotorua vent network
     */
    private static Vent buildRotoruaNetwork() {
        Vent chamber = new Vent("V1", 70);
        Vent v2 = new Vent("V2", 95);
        Vent v3 = new Vent("V3", 130);
        Vent v4 = new Vent("V4", 120);

        chamber.connectVent(v2);
        chamber.connectVent(v4);
        v2.connectVent(v3);
        return chamber;
    }

    /**
     * Adds each supplied seismic reading to the specified volcano.
     @param volcano the volcano receiving the readings
     @param readings the array of seismic readings to add
     */
    private static void addReadings(Volcano volcano, double[] readings) {
        for (double reading : readings) {
            volcano.addSeismicReading(reading);
        }
    }
}