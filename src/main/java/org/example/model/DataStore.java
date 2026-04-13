package org.example.model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataStore {

    private static final String FILE = "tasks.csv";

    public static List<Task> load() {
        List<Task> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return list;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(";", 3);
                String fish = p.length > 0 ? p[0] : "";
                String lake = p.length > 1 ? p[1] : "";
                double weight = p.length > 2 ? Double.parseDouble(p[2]) : 0.0;
                list.add(new Task(fish, lake, weight));
            }
        } catch (Exception ignored) {}

        return list;
    }

    public static void save(List<Task> list) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (Task t : list) {
                pw.println(t.getFish() + ";" + t.getLake() + ";" + t.getWeight());
            }
        } catch (Exception ignored) {}
    }
}