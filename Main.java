import java.io.*;
import java.util.*;

class InvalidScoreException extends Exception {
    public InvalidScoreException(String message) {
        super(message);
    }
}

class Student {
    String name;
    int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }
}

public class Main {

    public static void main(String[] args) {
        List<Student> students = readFile("src/students.txt");

        if (students.isEmpty()) {
            System.out.println("No valid data.");
            return;
        }

        processData(students);
        writeFile("report.txt", students);
    }

    public static List<Student> readFile(String filename) {
        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = br.readLine()) != null) {
                try {
                    String[] parts = line.split(",");

                    String name = parts[0];
                    int score = Integer.parseInt(parts[1]);

                    if (score < 0 || score > 100) {
                        throw new InvalidScoreException("Invalid score: " + line);
                    }

                    students.add(new Student(name, score));
                    System.out.println("Valid: " + line);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid data: " + line);
                } catch (InvalidScoreException e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        } catch (IOException e) {
            System.out.println("Error reading file!");
        }

        return students;
    }

    public static void processData(List<Student> students) {

        double sum = 0;
        int max = Integer.MIN_VALUE;
        String topStudent = "";

        for (Student s : students) {
            sum += s.score;

            if (s.score > max) {
                max = s.score;
                topStudent = s.name;
            }
        }

        double avg = sum / students.size();

        System.out.println("Average: " + avg);
        System.out.println("Highest: " + topStudent + " - " + max);

        students.sort((a, b) -> b.score - a.score);
    }

    public static void writeFile(String filename, List<Student> students) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {

            double sum = 0;
            for (Student s : students) {
                sum += s.score;
            }

            double avg = sum / students.size();

            bw.write("Average: " + avg);
            bw.newLine();

            bw.write("Highest: " + students.get(0).name + " - " + students.get(0).score);
            bw.newLine();

            bw.write("---- Sorted List ----");
            bw.newLine();

            for (Student s : students) {
                bw.write(s.name + " - " + s.score);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing file!");
        }
    }
}