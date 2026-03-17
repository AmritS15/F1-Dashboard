package com.f1app.service;

import java.util.HashMap;
import java.util.Map;

/**
 * Full race results for all 24 races of the F1 season.
 * Data from Formula1.com: https://www.formula1.com/en/results/
 * Points include fastest lap bonus where applicable.
 */
final class RaceResultsData {
    static Map<Integer, Map<String, Integer>> loadAll(int season) {
        if (season == 2025) {
            return load2025();
        }
        return load2024();
    }

    private static Map<Integer, Map<String, Integer>> load2024() {
        Map<Integer, Map<String, Integer>> map = new HashMap<>();

        map.put(1, race(26, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Sergio Perez", "Carlos Sainz", "Charles Leclerc", "George Russell",
                "Lando Norris", "Lewis Hamilton", "Oscar Piastri", "Fernando Alonso", "Lance Stroll"));

        Map<String, Integer> r2 = new HashMap<>();
        r2.put("Max Verstappen", 25);
        r2.put("Sergio Perez", 18);
        r2.put("Charles Leclerc", 16);
        r2.put("Oscar Piastri", 12);
        r2.put("Fernando Alonso", 10);
        r2.put("George Russell", 8);
        r2.put("Lando Norris", 4);
        r2.put("Lewis Hamilton", 2);
        r2.put("Nico Hulkenberg", 1);
        map.put(2, r2);

        map.put(3, race(25, 19, 15, 12, 10, 8, 6, 4, 2, 1,
                "Carlos Sainz", "Charles Leclerc", "Lando Norris", "Oscar Piastri", "Sergio Perez",
                "Lance Stroll", "Yuki Tsunoda", "Fernando Alonso", "Nico Hulkenberg", "Kevin Magnussen"));

        map.put(4, race(26, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Sergio Perez", "Carlos Sainz", "Charles Leclerc", "Lando Norris",
                "Fernando Alonso", "George Russell", "Oscar Piastri", "Lewis Hamilton", "Yuki Tsunoda"));

        map.put(5, race(25, 18, 15, 12, 10, 8, 7, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "Sergio Perez", "Charles Leclerc", "Carlos Sainz",
                "George Russell", "Fernando Alonso", "Oscar Piastri", "Lewis Hamilton", "Nico Hulkenberg"));

        map.put(6, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Max Verstappen", "Charles Leclerc", "Sergio Perez", "Carlos Sainz",
                "Lewis Hamilton", "Yuki Tsunoda", "George Russell", "Fernando Alonso", "Esteban Ocon"));

        map.put(7, race(25, 18, 15, 12, 10, 8, 7, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "Charles Leclerc", "Oscar Piastri", "Carlos Sainz",
                "Lewis Hamilton", "George Russell", "Sergio Perez", "Lance Stroll", "Yuki Tsunoda"));

        map.put(8, race(25, 18, 15, 12, 10, 8, 7, 4, 2, 1,
                "Charles Leclerc", "Oscar Piastri", "Carlos Sainz", "Lando Norris", "George Russell",
                "Max Verstappen", "Lewis Hamilton", "Yuki Tsunoda", "Alexander Albon", "Pierre Gasly"));

        map.put(9, race(25, 18, 15, 13, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "George Russell", "Lewis Hamilton", "Oscar Piastri",
                "Fernando Alonso", "Lance Stroll", "Daniel Ricciardo", "Pierre Gasly", "Esteban Ocon"));

        map.put(10, race(25, 19, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "Lewis Hamilton", "George Russell", "Charles Leclerc",
                "Carlos Sainz", "Oscar Piastri", "Sergio Perez", "Pierre Gasly", "Esteban Ocon"));

        map.put(11, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "George Russell", "Oscar Piastri", "Carlos Sainz", "Lewis Hamilton", "Max Verstappen",
                "Nico Hulkenberg", "Sergio Perez", "Kevin Magnussen", "Daniel Ricciardo", "Pierre Gasly"));

        map.put(12, race(25, 18, 15, 12, 11, 8, 6, 4, 2, 1,
                "Lewis Hamilton", "Max Verstappen", "Lando Norris", "Oscar Piastri", "Carlos Sainz",
                "Nico Hulkenberg", "Lance Stroll", "Fernando Alonso", "Alexander Albon", "Yuki Tsunoda"));

        map.put(13, race(25, 18, 15, 12, 10, 8, 6, 5, 2, 1,
                "Oscar Piastri", "Lando Norris", "Lewis Hamilton", "Charles Leclerc", "Max Verstappen",
                "Carlos Sainz", "Sergio Perez", "George Russell", "Yuki Tsunoda", "Lance Stroll"));

        map.put(14, race(25, 18, 15, 12, 10, 8, 7, 4, 2, 1,
                "Lewis Hamilton", "Oscar Piastri", "Charles Leclerc", "Max Verstappen", "Lando Norris",
                "Carlos Sainz", "Sergio Perez", "Fernando Alonso", "Esteban Ocon", "Daniel Ricciardo"));
        // Russell DQ - 0 pts

        map.put(15, race(26, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Max Verstappen", "Charles Leclerc", "Oscar Piastri", "Carlos Sainz",
                "Sergio Perez", "George Russell", "Lewis Hamilton", "Pierre Gasly", "Fernando Alonso"));

        map.put(16, race(25, 18, 16, 12, 10, 8, 6, 4, 2, 1,
                "Charles Leclerc", "Oscar Piastri", "Lando Norris", "Carlos Sainz", "Lewis Hamilton",
                "Max Verstappen", "George Russell", "Sergio Perez", "Alexander Albon", "Kevin Magnussen"));
        // Franco Colapinto - skip

        Map<String, Integer> r17 = new HashMap<>();
        r17.put("Oscar Piastri", 25);
        r17.put("Charles Leclerc", 18);
        r17.put("George Russell", 15);
        r17.put("Lando Norris", 13);
        r17.put("Max Verstappen", 10);
        r17.put("Fernando Alonso", 8);
        r17.put("Alexander Albon", 6);
        r17.put("Lewis Hamilton", 2);
        map.put(17, r17);

        map.put(18, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Max Verstappen", "Oscar Piastri", "George Russell", "Charles Leclerc",
                "Lewis Hamilton", "Carlos Sainz", "Fernando Alonso", "Nico Hulkenberg", "Sergio Perez"));

        Map<String, Integer> r19 = new HashMap<>();
        r19.put("Charles Leclerc", 25);
        r19.put("Carlos Sainz", 18);
        r19.put("Max Verstappen", 15);
        r19.put("Lando Norris", 12);
        r19.put("Oscar Piastri", 10);
        r19.put("George Russell", 8);
        r19.put("Sergio Perez", 6);
        r19.put("Nico Hulkenberg", 4);
        map.put(19, r19);

        map.put(20, race(25, 18, 16, 12, 10, 8, 6, 4, 2, 1,
                "Carlos Sainz", "Lando Norris", "Charles Leclerc", "Lewis Hamilton", "George Russell",
                "Max Verstappen", "Kevin Magnussen", "Oscar Piastri", "Nico Hulkenberg", "Pierre Gasly"));

        Map<String, Integer> r21 = new HashMap<>();
        r21.put("Max Verstappen", 26);
        r21.put("Esteban Ocon", 18);
        r21.put("Pierre Gasly", 15);
        r21.put("George Russell", 12);
        r21.put("Charles Leclerc", 10);
        r21.put("Lando Norris", 8);
        r21.put("Yuki Tsunoda", 6);
        r21.put("Oscar Piastri", 4);
        r21.put("Lewis Hamilton", 1);
        map.put(21, r21);

        map.put(22, race(25, 18, 15, 12, 10, 9, 6, 4, 2, 1,
                "George Russell", "Lewis Hamilton", "Carlos Sainz", "Charles Leclerc", "Max Verstappen",
                "Lando Norris", "Oscar Piastri", "Nico Hulkenberg", "Yuki Tsunoda", "Sergio Perez"));
        // Norris +1 fastest lap

        map.put(23, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 2,
                "Max Verstappen", "Charles Leclerc", "Oscar Piastri", "George Russell", "Pierre Gasly",
                "Carlos Sainz", "Fernando Alonso", "Zhou Guanyu", "Kevin Magnussen", "Lando Norris"));
        // Norris +1 fastest lap

        map.put(24, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Carlos Sainz", "Charles Leclerc", "Lewis Hamilton", "George Russell",
                "Max Verstappen", "Pierre Gasly", "Nico Hulkenberg", "Fernando Alonso", "Oscar Piastri"));

        return map;
    }

    /** 2025 season - calendar order: Australia, China, Japan, Bahrain, Saudi Arabia, Miami, Emilia-Romagna, Monaco, Spain, Canada, Austria, Great Britain, Belgium, Hungary, Netherlands, Italy, Azerbaijan, Singapore, USA, Mexico, Brazil, Las Vegas, Qatar, Abu Dhabi */
    private static Map<Integer, Map<String, Integer>> load2025() {
        Map<Integer, Map<String, Integer>> map = new HashMap<>();
        // R1 Australia
        map.put(1, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Max Verstappen", "George Russell", "Kimi Antonelli", "Alexander Albon",
                "Lance Stroll", "Nico Hulkenberg", "Charles Leclerc", "Oscar Piastri", "Lewis Hamilton"));
        // R2 China
        map.put(2, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Oscar Piastri", "Lando Norris", "George Russell", "Max Verstappen", "Esteban Ocon",
                "Kimi Antonelli", "Alexander Albon", "Oliver Bearman", "Lance Stroll", "Carlos Sainz"));
        // R3 Japan
        map.put(3, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "Oscar Piastri", "Charles Leclerc", "George Russell",
                "Kimi Antonelli", "Lewis Hamilton", "Isack Hadjar", "Alexander Albon", "Oliver Bearman"));
        // R4 Bahrain
        map.put(4, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Oscar Piastri", "George Russell", "Lando Norris", "Charles Leclerc", "Lewis Hamilton",
                "Max Verstappen", "Pierre Gasly", "Esteban Ocon", "Yuki Tsunoda", "Oliver Bearman"));
        // R5 Saudi Arabia
        map.put(5, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Oscar Piastri", "Max Verstappen", "Charles Leclerc", "Lando Norris", "George Russell",
                "Kimi Antonelli", "Lewis Hamilton", "Carlos Sainz", "Alexander Albon", "Isack Hadjar"));
        // R6 Miami
        map.put(6, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Oscar Piastri", "Lando Norris", "George Russell", "Max Verstappen", "Alexander Albon",
                "Kimi Antonelli", "Charles Leclerc", "Lewis Hamilton", "Carlos Sainz", "Yuki Tsunoda"));
        // R7 Emilia-Romagna
        map.put(7, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "Oscar Piastri", "Lewis Hamilton", "Alexander Albon",
                "Charles Leclerc", "George Russell", "Carlos Sainz", "Isack Hadjar", "Yuki Tsunoda"));
        // R8 Monaco
        map.put(8, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Charles Leclerc", "Oscar Piastri", "Max Verstappen", "Lewis Hamilton",
                "Isack Hadjar", "Esteban Ocon", "Liam Lawson", "Alexander Albon", "Carlos Sainz"));
        // R9 Spain
        map.put(9, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Oscar Piastri", "Lando Norris", "Charles Leclerc", "George Russell", "Nico Hulkenberg",
                "Lewis Hamilton", "Isack Hadjar", "Pierre Gasly", "Fernando Alonso", "Max Verstappen"));
        // R10 Canada
        map.put(10, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "George Russell", "Max Verstappen", "Kimi Antonelli", "Oscar Piastri", "Charles Leclerc",
                "Lewis Hamilton", "Fernando Alonso", "Nico Hulkenberg", "Esteban Ocon", "Carlos Sainz"));
        // R11 Austria
        map.put(11, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Oscar Piastri", "Charles Leclerc", "Lewis Hamilton", "George Russell",
                "Liam Lawson", "Fernando Alonso", "Gabriel Bortoleto", "Nico Hulkenberg", "Esteban Ocon"));
        // R12 Great Britain
        map.put(12, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Oscar Piastri", "Nico Hulkenberg", "Lewis Hamilton", "Max Verstappen",
                "Pierre Gasly", "Lance Stroll", "Alexander Albon", "Fernando Alonso", "George Russell"));
        // R13 Belgium
        map.put(13, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Oscar Piastri", "Lando Norris", "Charles Leclerc", "Max Verstappen", "George Russell",
                "Alexander Albon", "Lewis Hamilton", "Liam Lawson", "Gabriel Bortoleto", "Pierre Gasly"));
        // R14 Hungary
        map.put(14, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Oscar Piastri", "George Russell", "Charles Leclerc", "Fernando Alonso",
                "Gabriel Bortoleto", "Lance Stroll", "Liam Lawson", "Max Verstappen", "Kimi Antonelli"));
        // R15 Netherlands
        map.put(15, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Oscar Piastri", "Max Verstappen", "Isack Hadjar", "George Russell", "Alexander Albon",
                "Oliver Bearman", "Lance Stroll", "Fernando Alonso", "Yuki Tsunoda", "Esteban Ocon"));
        // R16 Italy
        map.put(16, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "Oscar Piastri", "Charles Leclerc", "George Russell",
                "Lewis Hamilton", "Alexander Albon", "Gabriel Bortoleto", "Kimi Antonelli", "Isack Hadjar"));
        // R17 Azerbaijan
        map.put(17, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "George Russell", "Carlos Sainz", "Kimi Antonelli", "Liam Lawson",
                "Yuki Tsunoda", "Lando Norris", "Lewis Hamilton", "Charles Leclerc", "Isack Hadjar"));
        // R18 Singapore
        map.put(18, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "George Russell", "Max Verstappen", "Lando Norris", "Oscar Piastri", "Kimi Antonelli",
                "Charles Leclerc", "Fernando Alonso", "Lewis Hamilton", "Oliver Bearman", "Carlos Sainz"));
        // R19 USA
        map.put(19, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Lando Norris", "Charles Leclerc", "Lewis Hamilton", "Oscar Piastri",
                "George Russell", "Yuki Tsunoda", "Nico Hulkenberg", "Oliver Bearman", "Fernando Alonso"));
        // R20 Mexico
        map.put(20, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Charles Leclerc", "Max Verstappen", "Oliver Bearman", "Oscar Piastri",
                "Kimi Antonelli", "George Russell", "Lewis Hamilton", "Esteban Ocon", "Gabriel Bortoleto"));
        // R21 Brazil
        map.put(21, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Lando Norris", "Kimi Antonelli", "Max Verstappen", "George Russell", "Oscar Piastri",
                "Oliver Bearman", "Liam Lawson", "Isack Hadjar", "Nico Hulkenberg", "Pierre Gasly"));
        // R22 Las Vegas (Norris, Piastri DQ)
        Map<String, Integer> r22 = new HashMap<>();
        r22.put("Max Verstappen", 25);
        r22.put("George Russell", 18);
        r22.put("Kimi Antonelli", 15);
        r22.put("Charles Leclerc", 12);
        r22.put("Carlos Sainz", 10);
        r22.put("Isack Hadjar", 8);
        r22.put("Nico Hulkenberg", 6);
        r22.put("Lewis Hamilton", 4);
        r22.put("Esteban Ocon", 2);
        r22.put("Oliver Bearman", 1);
        map.put(22, r22);
        // R23 Qatar
        map.put(23, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Oscar Piastri", "Carlos Sainz", "Lando Norris", "Kimi Antonelli",
                "George Russell", "Fernando Alonso", "Charles Leclerc", "Liam Lawson", "Yuki Tsunoda"));
        // R24 Abu Dhabi
        map.put(24, race(25, 18, 15, 12, 10, 8, 6, 4, 2, 1,
                "Max Verstappen", "Oscar Piastri", "Lando Norris", "Charles Leclerc", "George Russell",
                "Fernando Alonso", "Esteban Ocon", "Lewis Hamilton", "Nico Hulkenberg", "Lance Stroll"));

        return map;
    }

    private static Map<String, Integer> race(int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10,
                                             String d1, String d2, String d3, String d4, String d5,
                                             String d6, String d7, String d8, String d9, String d10) {
        Map<String, Integer> m = new HashMap<>();
        int[] pts = {p1, p2, p3, p4, p5, p6, p7, p8, p9, p10};
        String[] drivers = {d1, d2, d3, d4, d5, d6, d7, d8, d9, d10};
        for (int i = 0; i < drivers.length; i++) {
            m.put(drivers[i], pts[i]);
        }
        return m;
    }
}
