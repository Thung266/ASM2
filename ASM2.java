import java.util.*;

class Student {
    String id;
    String name;
    double mark;

    public Student(String id, String name, double mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }

    public void display() {
        System.out.println(id + " | " + name + " | " + mark);
    }
}

public class ASM2 {

    static ArrayList<Student> list = new ArrayList<>();
    static HashMap<String, Student> map = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            try {

                System.out.println("\n===== STUDENT MANAGEMENT =====");
                System.out.println("1. Add Student");
                System.out.println("2. Edit Student");
                System.out.println("3. Delete Student");
                System.out.println("4. Display Students");
                System.out.println("5. Bubble Sort");
                System.out.println("6. Selection Sort");
                System.out.println("7. Linear Search");
                System.out.println("8. Binary Search");
                System.out.println("9. Exit");

                System.out.print("Choose: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        editStudent();
                        break;

                    case 3:
                        deleteStudent();
                        break;

                    case 4:
                        displayStudents();
                        break;

                    case 5:
                        bubbleSort();
                        break;

                    case 6:
                        selectionSort();
                        break;

                    case 7:
                        linearSearch();
                        break;

                    case 8:
                        binarySearch();
                        break;

                    case 9:
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a number!");
            }
        }
    }

    // ADD STUDENT
    static void addStudent() {
        try {

            System.out.print("Enter ID: ");
            String id = sc.nextLine();

            if (map.containsKey(id)) {
                System.out.println("ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Mark: ");
            double mark = Double.parseDouble(sc.nextLine());

            Student s = new Student(id, name, mark);

            list.add(s);
            map.put(id, s);

            System.out.println("Student added successfully!");

        } catch (Exception e) {
            System.out.println("Input error!");
        }
    }

    // EDIT STUDENT
    static void editStudent() {

        System.out.print("Enter ID to edit: ");
        String id = sc.nextLine();

        if (map.containsKey(id)) {

            try {
                Student s = map.get(id);

                System.out.print("Enter new name: ");
                s.name = sc.nextLine();

                System.out.print("Enter new mark: ");
                s.mark = Double.parseDouble(sc.nextLine());

                System.out.println("Student updated!");

            } catch (Exception e) {
                System.out.println("Update error!");
            }

        } else {
            System.out.println("Student not found!");
        }
    }

    // DELETE STUDENT
    static void deleteStudent() {

        System.out.print("Enter ID to delete: ");
        String id = sc.nextLine();

        if (map.containsKey(id)) {

            Student s = map.get(id);

            list.remove(s);
            map.remove(id);

            System.out.println("Student deleted!");

        } else {
            System.out.println("Student not found!");
        }
    }

    // DISPLAY STUDENTS
    static void displayStudents() {

        if (list.isEmpty()) {
            System.out.println("No students in list!");
            return;
        }

        for (Student s : list) {
            s.display();
        }
    }

    // BUBBLE SORT
    static void bubbleSort() {

        for (int i = 0; i < list.size() - 1; i++) {

            for (int j = 0; j < list.size() - i - 1; j++) {

                if (list.get(j).mark > list.get(j + 1).mark) {

                    Student temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }

        System.out.println("Sorted by Bubble Sort!");
    }

    // SELECTION SORT
    static void selectionSort() {

        for (int i = 0; i < list.size() - 1; i++) {

            int min = i;

            for (int j = i + 1; j < list.size(); j++) {

                if (list.get(j).mark < list.get(min).mark) {
                    min = j;
                }
            }

            Student temp = list.get(min);
            list.set(min, list.get(i));
            list.set(i, temp);
        }

        System.out.println("Sorted by Selection Sort!");
    }

    // LINEAR SEARCH
    static void linearSearch() {

        System.out.print("Enter name to search: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Student s : list) {

            if (s.name.equalsIgnoreCase(name)) {
                s.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // BINARY SEARCH
    static void binarySearch() {

        bubbleSort();

        System.out.print("Enter mark to search: ");
        double mark = Double.parseDouble(sc.nextLine());

        int left = 0;
        int right = list.size() - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (list.get(mid).mark == mark) {

                list.get(mid).display();
                return;

            } else if (list.get(mid).mark < mark) {

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        System.out.println("Student not found!");
    }
}