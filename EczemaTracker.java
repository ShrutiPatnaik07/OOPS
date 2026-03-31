package miniproject2;

import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age  = age;
    }
}

class EczemaEntry extends Person {
    int severity;
    boolean[] symptoms;   // 0: Dry skin, 1: Itchy, 2: Infected, 3: Cracked/Bleeding
    boolean[] triggers;   // 0: Stress, 1: Sweat, 2: Dust, 3: Pet dander, 4: Certain fabrics, 5: Weather change

    EczemaEntry(String name, int age, int severity, boolean[] symptoms, boolean[] triggers) {
        super(name, age);
        this.severity = severity;
        this.symptoms = symptoms;
        this.triggers = triggers;
    }

    String getSeverityLabel() {
        if (severity <= 3)       return "Mild";
        else if (severity <= 6)  return "Moderate";
        else                     return "Severe";
    }

    void displayEntry(int entryNumber) {
        String[] symptomNames = {"Dry skin", "Itchy", "Infected", "Cracked/Bleeding"};
        String[] triggerNames = {"Stress", "Sweat", "Dust", "Pet dander", "Certain fabrics", "Weather change"};

        System.out.println("\n--- Entry " + entryNumber + " ---");
        System.out.println("Name     : " + name);
        System.out.println("Severity : " + severity + "/10 (" + getSeverityLabel() + ")");

        System.out.print("Symptoms : ");
        boolean anySymptom = false;
        for (int i = 0; i < symptoms.length; i++) {
            if (symptoms[i]) {
                System.out.print(symptomNames[i] + "  ");
                anySymptom = true;
            }
        }
        if (!anySymptom) System.out.print("None");
        System.out.println();

        System.out.print("Triggers : ");
        boolean anyTrigger = false;
        for (int i = 0; i < triggers.length; i++) {
            if (triggers[i]) {
                System.out.print(triggerNames[i] + "  ");
                anyTrigger = true;
            }
        }
        if (!anyTrigger) System.out.print("None");
        System.out.println();
    }
}

public class EczemaTracker {

    static int[] symptomCount = new int[4];
    static int[] triggerCount = new int[6];

    static boolean[] pickSymptoms(Scanner sc) {
        System.out.println("\nSymptoms (enter numbers separated by spaces, e.g. 1 3):");
        System.out.println("1. Dry skin");
        System.out.println("2. Itchy");
        System.out.println("3. Infected");
        System.out.println("4. Cracked/Bleeding");
        System.out.print("Your choice: ");

        boolean[] selected = new boolean[4];
        String line = sc.nextLine().trim();
        String[] tokens = line.split(" ");

        for (String token : tokens) {
            switch (token.trim()) {
                case "1": selected[0] = true; break;
                case "2": selected[1] = true; break;
                case "3": selected[2] = true; break;
                case "4": selected[3] = true; break;
                default: System.out.println("Ignoring invalid option: " + token.trim());
            }
        }
        return selected;
    }

    static boolean[] pickTriggers(Scanner sc) {
        System.out.println("\nTriggers (enter numbers separated by spaces, e.g. 1 2):");
        System.out.println("1. Stress");
        System.out.println("2. Sweat");
        System.out.println("3. Dust");
        System.out.println("4. Pet dander");
        System.out.println("5. Certain fabrics");
        System.out.println("6. Weather change");
        System.out.print("Your choice: ");

        boolean[] selected = new boolean[6];
        String line = sc.nextLine().trim();
        String[] tokens = line.split(" ");

        for (String token : tokens) {
            switch (token.trim()) {
                case "1": selected[0] = true; break;
                case "2": selected[1] = true; break;
                case "3": selected[2] = true; break;
                case "4": selected[3] = true; break;
                case "5": selected[4] = true; break;
                case "6": selected[5] = true; break;
                default: System.out.println("Ignoring invalid option: " + token.trim());
            }
        }
        return selected;
    }

    static void printSummary(EczemaEntry[] entries, int total) {
        String[] symptomNames = {"Dry skin", "Itchy", "Infected", "Cracked/Bleeding"};
        String[] triggerNames = {"Stress", "Sweat", "Dust", "Pet dander", "Certain fabrics", "Weather change"};

        System.out.println("\n=============================");
        System.out.println("         SUMMARY");
        System.out.println("=============================");

        for (int i = 0; i < total; i++) {
            entries[i].displayEntry(i + 1);
        }

        // Average severity
        double totalSeverity = 0;
        for (int i = 0; i < total; i++) {
            totalSeverity += entries[i].severity;
        }
        double avg = totalSeverity / total;
        System.out.println("\nAverage Severity    : " + avg + "/10");

        // Most common symptom
        for (int i = 0; i < total; i++) {
            for (int j = 0; j < 4; j++) {
                if (entries[i].symptoms[j]) symptomCount[j]++;
            }
        }
        int maxS = 0;
        for (int i = 1; i < 4; i++) {
            if (symptomCount[i] > symptomCount[maxS]) maxS = i;
        }
        System.out.println("Most Common Symptom : " + symptomNames[maxS]);

        // Most common trigger
        for (int i = 0; i < total; i++) {
            for (int j = 0; j < 6; j++) {
                if (entries[i].triggers[j]) triggerCount[j]++;
            }
        }
        int maxT = 0;
        for (int i = 1; i < 6; i++) {
            if (triggerCount[i] > triggerCount[maxT]) maxT = i;
        }
        System.out.println("Most Common Trigger : " + triggerNames[maxT]);
        System.out.println("=============================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine();

        EczemaEntry[] entries = new EczemaEntry[100];
        int count = 0;
        String choice = "yes";

        while (choice.equalsIgnoreCase("yes") || choice.equalsIgnoreCase("y")) {
            System.out.println("\n===== Entry " + (count + 1) + " =====");

            int severity = 0;
            while (severity < 1 || severity > 10) {
                System.out.print("Severity (1-10): ");
                severity = sc.nextInt();
                sc.nextLine();
                if (severity < 1 || severity > 10)
                    System.out.println("Please enter a value between 1 and 10.");
            }

            boolean[] symptoms = pickSymptoms(sc);
            boolean[] triggers = pickTriggers(sc);

            entries[count] = new EczemaEntry(name, age, severity, symptoms, triggers);
            count++;

            // Show entry recap with severity label
            entries[count - 1].displayEntry(count);

            System.out.print("\nLog another entry? (yes/no): ");
            choice = sc.nextLine().trim();
        }

        if (count == 0) {
            System.out.println("No entries logged.");
        } else {
            printSummary(entries, count);
        }

        sc.close();
    }
}