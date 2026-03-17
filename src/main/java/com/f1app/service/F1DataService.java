package com.f1app.service;

import com.f1app.model.Constructor;
import com.f1app.model.Driver;
import com.f1app.model.Race;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Provides Formula One championship data for the application.
 * Supports 2024 and 2025 seasons.
 */
public class F1DataService {
    private final int season;
    private final List<Driver> drivers;
    private final List<Constructor> constructors;
    private final List<Race> races;
    private final Map<Integer, Map<String, Integer>> raceResultsByRound;

    public F1DataService() {
        this(2024);
    }

    public F1DataService(int season) {
        this.season = season;
        this.drivers = loadDriverStandings();
        this.constructors = loadConstructorStandings();
        this.races = loadRaceCalendar();
        this.raceResultsByRound = loadRaceResults();
    }

    public int getSeason() {
        return season;
    }

    private Map<Integer, Map<String, Integer>> loadRaceResults() {
        return RaceResultsData.loadAll(season);
    }

    /** Total points a driver earned across all 24 races (source of truth for deductions). */
    public int getTotalPointsFromRaceResults(String driverName) {
        int total = 0;
        for (int r = 1; r <= 24; r++) {
            Map<String, Integer> results = raceResultsByRound.get(r);
            if (results != null) {
                Integer pts = results.get(driverName);
                if (pts != null) total += pts;
            }
        }
        return total;
    }

    /** Total points a driver earned in the last N races (rounds 24-N+1 to 24). */
    public int getPointsEarnedInLastRaces(String driverName, int numRaces) {
        int total = 0;
        int fromRound = 24 - numRaces + 1;
        for (int r = fromRound; r <= 24; r++) {
            Map<String, Integer> results = raceResultsByRound.get(r);
            if (results != null) {
                Integer pts = results.get(driverName);
                if (pts != null) total += pts;
            }
        }
        return total;
    }

    /** Number of races with full results (1-24 for simulation). */
    public int getRacesWithFullResults() {
        return 24;
    }

    private List<Driver> loadDriverStandings() {
        if (season == 2025) {
            return loadDriverStandings2025();
        }
        return loadDriverStandings2024();
    }

    private List<Driver> loadDriverStandings2024() {
        List<Driver> list = new ArrayList<>();
        list.add(new Driver(1, "Max Verstappen", "Red Bull Racing", 437, 9, 21, 9, 9, "Netherlands"));
        list.add(new Driver(2, "Lando Norris", "McLaren", 374, 4, 14, 8, 4, "United Kingdom"));
        list.add(new Driver(3, "Charles Leclerc", "Ferrari", 356, 3, 12, 4, 2, "Monaco"));
        list.add(new Driver(4, "Oscar Piastri", "McLaren", 292, 2, 9, 1, 2, "Australia"));
        list.add(new Driver(5, "Carlos Sainz", "Ferrari", 290, 2, 10, 2, 1, "Spain"));
        list.add(new Driver(6, "George Russell", "Mercedes", 245, 2, 6, 4, 2, "United Kingdom"));
        list.add(new Driver(7, "Lewis Hamilton", "Mercedes", 223, 2, 8, 1, 2, "United Kingdom"));
        list.add(new Driver(8, "Sergio Perez", "Red Bull Racing", 152, 0, 6, 0, 2, "Mexico"));
        list.add(new Driver(9, "Fernando Alonso", "Aston Martin", 70, 0, 2, 0, 0, "Spain"));
        list.add(new Driver(10, "Lance Stroll", "Aston Martin", 24, 0, 1, 0, 0, "Canada"));
        list.add(new Driver(11, "Yuki Tsunoda", "Racing Bulls", 66, 0, 1, 0, 0, "Japan"));
        list.add(new Driver(12, "Nico Hulkenberg", "Haas F1 Team", 54, 0, 0, 0, 1, "Germany"));
        list.add(new Driver(13, "Pierre Gasly", "Alpine", 42, 0, 0, 0, 0, "France"));
        list.add(new Driver(14, "Esteban Ocon", "Alpine", 31, 0, 0, 0, 0, "France"));
        list.add(new Driver(15, "Alexander Albon", "Williams", 28, 0, 0, 0, 0, "Thailand"));
        list.add(new Driver(16, "Daniel Ricciardo", "Racing Bulls", 27, 0, 0, 0, 0, "Australia"));
        list.add(new Driver(17, "Kevin Magnussen", "Haas F1 Team", 14, 0, 0, 0, 0, "Denmark"));
        list.add(new Driver(18, "Logan Sargeant", "Williams", 1, 0, 0, 0, 0, "United States"));
        list.add(new Driver(19, "Valtteri Bottas", "Kick Sauber", 0, 0, 0, 0, 0, "Finland"));
        list.add(new Driver(20, "Zhou Guanyu", "Kick Sauber", 0, 0, 0, 0, 0, "China"));
        return list;
    }

    /** 2025 season - data from Formula1.com */
    private List<Driver> loadDriverStandings2025() {
        List<Driver> list = new ArrayList<>();
        list.add(new Driver(1, "Lando Norris", "McLaren", 423, 7, 18, 5, 4, "United Kingdom"));
        list.add(new Driver(2, "Max Verstappen", "Red Bull Racing", 421, 8, 17, 7, 6, "Netherlands"));
        list.add(new Driver(3, "Oscar Piastri", "McLaren", 410, 7, 17, 4, 3, "Australia"));
        list.add(new Driver(4, "George Russell", "Mercedes", 319, 2, 12, 2, 1, "United Kingdom"));
        list.add(new Driver(5, "Charles Leclerc", "Ferrari", 242, 0, 8, 0, 0, "Monaco"));
        list.add(new Driver(6, "Lewis Hamilton", "Ferrari", 156, 0, 4, 0, 0, "United Kingdom"));
        list.add(new Driver(7, "Kimi Antonelli", "Mercedes", 150, 0, 4, 0, 0, "Italy"));
        list.add(new Driver(8, "Alexander Albon", "Williams", 73, 0, 1, 0, 0, "Thailand"));
        list.add(new Driver(9, "Carlos Sainz", "Williams", 64, 0, 1, 0, 0, "Spain"));
        list.add(new Driver(10, "Fernando Alonso", "Aston Martin", 56, 0, 0, 0, 0, "Spain"));
        list.add(new Driver(11, "Nico Hulkenberg", "Kick Sauber", 51, 0, 0, 0, 0, "Germany"));
        list.add(new Driver(12, "Isack Hadjar", "Racing Bulls", 51, 0, 1, 0, 0, "France"));
        list.add(new Driver(13, "Oliver Bearman", "Haas F1 Team", 41, 0, 0, 0, 0, "United Kingdom"));
        list.add(new Driver(14, "Liam Lawson", "Racing Bulls", 38, 0, 0, 0, 0, "New Zealand"));
        list.add(new Driver(15, "Esteban Ocon", "Haas F1 Team", 38, 0, 0, 0, 0, "France"));
        list.add(new Driver(16, "Lance Stroll", "Aston Martin", 33, 0, 0, 0, 0, "Canada"));
        list.add(new Driver(17, "Yuki Tsunoda", "Red Bull Racing", 33, 0, 0, 0, 0, "Japan"));
        list.add(new Driver(18, "Pierre Gasly", "Alpine", 22, 0, 0, 0, 0, "France"));
        list.add(new Driver(19, "Gabriel Bortoleto", "Kick Sauber", 19, 0, 0, 0, 0, "Brazil"));
        list.add(new Driver(20, "Franco Colapinto", "Alpine", 0, 0, 0, 0, 0, "Argentina"));
        list.add(new Driver(21, "Jack Doohan", "Alpine", 0, 0, 0, 0, 0, "Australia"));
        return list;
    }

    private List<Constructor> loadConstructorStandings() {
        if (season == 2025) {
            return loadConstructorStandings2025();
        }
        return loadConstructorStandings2024();
    }

    private List<Constructor> loadConstructorStandings2024() {
        List<Constructor> list = new ArrayList<>();
        list.add(new Constructor(1, "McLaren", 666, 6, "Lando Norris", "Oscar Piastri"));
        list.add(new Constructor(2, "Ferrari", 652, 5, "Charles Leclerc", "Carlos Sainz"));
        list.add(new Constructor(3, "Red Bull Racing", 589, 9, "Max Verstappen", "Sergio Perez"));
        list.add(new Constructor(4, "Mercedes", 468, 4, "Lewis Hamilton", "George Russell"));
        list.add(new Constructor(5, "Aston Martin", 94, 0, "Fernando Alonso", "Lance Stroll"));
        list.add(new Constructor(6, "Alpine", 73, 0, "Pierre Gasly", "Esteban Ocon"));
        list.add(new Constructor(7, "Haas F1 Team", 58, 0, "Nico Hulkenberg", "Kevin Magnussen"));
        list.add(new Constructor(8, "Racing Bulls", 46, 0, "Yuki Tsunoda", "Daniel Ricciardo"));
        list.add(new Constructor(9, "Williams", 17, 0, "Alexander Albon", "Logan Sargeant"));
        list.add(new Constructor(10, "Kick Sauber", 4, 0, "Valtteri Bottas", "Zhou Guanyu"));
        return list;
    }

    /** 2025 season - McLaren 833, Mercedes 469, Red Bull 451, Ferrari 398, etc. */
    private List<Constructor> loadConstructorStandings2025() {
        List<Constructor> list = new ArrayList<>();
        list.add(new Constructor(1, "McLaren", 833, 14, "Lando Norris", "Oscar Piastri"));
        list.add(new Constructor(2, "Mercedes", 469, 2, "George Russell", "Kimi Antonelli"));
        list.add(new Constructor(3, "Red Bull Racing", 451, 8, "Max Verstappen", "Yuki Tsunoda"));
        list.add(new Constructor(4, "Ferrari", 398, 0, "Charles Leclerc", "Lewis Hamilton"));
        list.add(new Constructor(5, "Williams", 137, 0, "Alexander Albon", "Carlos Sainz"));
        list.add(new Constructor(6, "Racing Bulls", 92, 0, "Isack Hadjar", "Liam Lawson"));
        list.add(new Constructor(7, "Aston Martin", 89, 0, "Fernando Alonso", "Lance Stroll"));
        list.add(new Constructor(8, "Haas F1 Team", 79, 0, "Oliver Bearman", "Esteban Ocon"));
        list.add(new Constructor(9, "Kick Sauber", 70, 0, "Nico Hulkenberg", "Gabriel Bortoleto"));
        list.add(new Constructor(10, "Alpine", 22, 0, "Pierre Gasly", "Franco Colapinto"));
        return list;
    }

    private List<Race> loadRaceCalendar() {
        if (season == 2025) {
            return loadRaceCalendar2025();
        }
        return loadRaceCalendar2024();
    }

    private List<Race> loadRaceCalendar2024() {
        List<Race> list = new ArrayList<>();
        list.add(new Race(1, "Bahrain GP", "Sakhir", "Mar 2", "Max Verstappen"));
        list.add(new Race(2, "Saudi Arabian GP", "Jeddah", "Mar 9", "Max Verstappen"));
        list.add(new Race(3, "Australian GP", "Melbourne", "Mar 24", "Carlos Sainz"));
        list.add(new Race(4, "Japanese GP", "Suzuka", "Apr 7", "Max Verstappen"));
        list.add(new Race(5, "Chinese GP", "Shanghai", "Apr 21", "Max Verstappen"));
        list.add(new Race(6, "Miami GP", "Miami", "May 5", "Lando Norris"));
        list.add(new Race(7, "Emilia Romagna GP", "Imola", "May 19", "Max Verstappen"));
        list.add(new Race(8, "Monaco GP", "Monte Carlo", "May 26", "Charles Leclerc"));
        list.add(new Race(9, "Spanish GP", "Barcelona", "Jun 2", "Max Verstappen"));
        list.add(new Race(10, "Canadian GP", "Montreal", "Jun 9", "Max Verstappen"));
        list.add(new Race(11, "Austrian GP", "Spielberg", "Jun 30", "George Russell"));
        list.add(new Race(12, "British GP", "Silverstone", "Jul 7", "Lewis Hamilton"));
        list.add(new Race(13, "Hungarian GP", "Budapest", "Jul 21", "Oscar Piastri"));
        list.add(new Race(14, "Belgian GP", "Spa-Francorchamps", "Jul 28", "Lewis Hamilton"));
        list.add(new Race(15, "Dutch GP", "Zandvoort", "Aug 25", "Lando Norris"));
        list.add(new Race(16, "Italian GP", "Monza", "Sep 1", "Charles Leclerc"));
        list.add(new Race(17, "Azerbaijan GP", "Baku", "Sep 15", "Oscar Piastri"));
        list.add(new Race(18, "Singapore GP", "Singapore", "Sep 22", "Lando Norris"));
        list.add(new Race(19, "United States GP", "Austin", "Oct 20", "Charles Leclerc"));
        list.add(new Race(20, "Mexico City GP", "Mexico City", "Oct 27", "Carlos Sainz"));
        list.add(new Race(21, "São Paulo GP", "Interlagos", "Nov 3", "Max Verstappen"));
        list.add(new Race(22, "Las Vegas GP", "Las Vegas", "Nov 23", "George Russell"));
        list.add(new Race(23, "Qatar GP", "Lusail", "Dec 1", "Max Verstappen"));
        list.add(new Race(24, "Abu Dhabi GP", "Yas Marina", "Dec 8", "Lando Norris"));
        return list;
    }

    /** 2025 calendar order: Australia, China, Japan, Bahrain, Saudi Arabia, Miami, Emilia-Romagna, Monaco, Spain, Canada, Austria, Great Britain, Belgium, Hungary, Netherlands, Italy, Azerbaijan, Singapore, USA, Mexico, Brazil, Las Vegas, Qatar, Abu Dhabi */
    private List<Race> loadRaceCalendar2025() {
        List<Race> list = new ArrayList<>();
        list.add(new Race(1, "Australian GP", "Melbourne", "Mar 16", "Lando Norris"));
        list.add(new Race(2, "Chinese GP", "Shanghai", "Mar 23", "Oscar Piastri"));
        list.add(new Race(3, "Japanese GP", "Suzuka", "Apr 6", "Max Verstappen"));
        list.add(new Race(4, "Bahrain GP", "Sakhir", "Apr 13", "Oscar Piastri"));
        list.add(new Race(5, "Saudi Arabian GP", "Jeddah", "Apr 20", "Oscar Piastri"));
        list.add(new Race(6, "Miami GP", "Miami", "May 4", "Oscar Piastri"));
        list.add(new Race(7, "Emilia Romagna GP", "Imola", "May 18", "Max Verstappen"));
        list.add(new Race(8, "Monaco GP", "Monte Carlo", "May 25", "Lando Norris"));
        list.add(new Race(9, "Spanish GP", "Barcelona", "Jun 1", "Oscar Piastri"));
        list.add(new Race(10, "Canadian GP", "Montreal", "Jun 15", "George Russell"));
        list.add(new Race(11, "Austrian GP", "Spielberg", "Jun 29", "Lando Norris"));
        list.add(new Race(12, "British GP", "Silverstone", "Jul 6", "Lando Norris"));
        list.add(new Race(13, "Belgian GP", "Spa-Francorchamps", "Jul 27", "Oscar Piastri"));
        list.add(new Race(14, "Hungarian GP", "Budapest", "Aug 3", "Lando Norris"));
        list.add(new Race(15, "Dutch GP", "Zandvoort", "Aug 31", "Oscar Piastri"));
        list.add(new Race(16, "Italian GP", "Monza", "Sep 7", "Max Verstappen"));
        list.add(new Race(17, "Azerbaijan GP", "Baku", "Sep 21", "Max Verstappen"));
        list.add(new Race(18, "Singapore GP", "Singapore", "Oct 5", "George Russell"));
        list.add(new Race(19, "United States GP", "Austin", "Oct 19", "Max Verstappen"));
        list.add(new Race(20, "Mexico City GP", "Mexico City", "Oct 26", "Lando Norris"));
        list.add(new Race(21, "São Paulo GP", "Interlagos", "Nov 9", "Lando Norris"));
        list.add(new Race(22, "Las Vegas GP", "Las Vegas", "Nov 22", "Max Verstappen"));
        list.add(new Race(23, "Qatar GP", "Lusail", "Nov 30", "Max Verstappen"));
        list.add(new Race(24, "Abu Dhabi GP", "Yas Marina", "Dec 7", "Max Verstappen"));
        return list;
    }

    public List<Driver> getDriverStandings() {
        return new ArrayList<>(drivers);
    }

    public List<Constructor> getConstructorStandings() {
        return new ArrayList<>(constructors);
    }

    public List<Race> getRaceCalendar() {
        return new ArrayList<>(races);
    }

    public Driver getDriverByName(String name) {
        return drivers.stream().filter(d -> d.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public Constructor getConstructorByName(String name) {
        return constructors.stream().filter(c -> c.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public java.util.List<Race> getRacesWonBy(String driverName) {
        java.util.List<Race> result = new ArrayList<>();
        for (Race r : races) {
            if (r.getWinner().equalsIgnoreCase(driverName)) result.add(r);
        }
        return result;
    }

    public java.util.List<String> getTeamNames() {
        java.util.List<String> names = new ArrayList<>();
        for (Constructor c : constructors) names.add(c.getName());
        return names;
    }
}
