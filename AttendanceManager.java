import java.util.Scanner;
public class AttendanceManager {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] students = new String[100];
        int[] attendance = new int[100]; // 1 = present, 0 = absent
        int count = 0;

        while (true) {
            System.out.println("\n--- Student Attendance Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. Show Attendance");
            System.out.println("4. Search Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Attendance Percentage");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter student name: ");
                sc.nextLine();
                students[count] = sc.nextLine();
                attendance[count] = 0;
                System.out.println("Student added!");
                count++;
            }

            else if (choice == 2) {
                if (count == 0) {
                    System.out.println("No students added yet!");
                } else {
                    System.out.print("Enter student number (1 to " + count + "): ");
                    int num = sc.nextInt();

                    if (num < 1 || num > count) {
                        System.out.println("Invalid student number!");
                    } else {
                        System.out.print("Mark attendance (1 = Present, 0 = Absent): ");
                        attendance[num - 1] = sc.nextInt();
                        System.out.println("Attendance marked!");
                    }
                }
            }

            else if (choice == 3) {
                if (count == 0) {
                    System.out.println("No students available!");
                } else {
                    System.out.println("\n--- Attendance List ---");
                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + ". " + students[i] + " - " +
                                (attendance[i] == 1 ? "Present" : "Absent"));
                    }
                }
            }

            else if (choice == 4) {
                sc.nextLine();
                System.out.print("Enter name to search: ");
                String name = sc.nextLine();

                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (students[i].equalsIgnoreCase(name)) {
                        System.out.println("\n Student found!");
                        System.out.println("Student Number:"+(i+1));
                        System.out.println("Name:"+students[i]);
                        System.out.println("Attendance:"+
                                      (attendance[i]==1?"Present":
                "Absent"));
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student not found.");
                }
            }

            else if (choice == 5) {
                System.out.print("Enter student number to remove (1 to " + count + "): ");
                int num = sc.nextInt();

                if (num < 1 || num > count) {
                    System.out.println("Invalid number!");
                } else {
                    for (int i = num - 1; i < count - 1; i++) {
                        students[i] = students[i + 1];
                        attendance[i] = attendance[i + 1];
                    }
                    count--;
                    System.out.println("Student removed successfully!");
                }
            }

            else if (choice == 6) {
                if (count == 0) {
                    System.out.println("No students available!");
                } else {
                    int presentCount = 0;

                    for (int i = 0; i < count; i++) {
                        if (attendance[i] == 1)
                            presentCount++;
                    }

                    double percentage = (presentCount * 100.0) / count;
                    System.out.println("Attendance Percentage: " + percentage + "%");
                }
            }

            else if (choice == 7) {
                System.out.println("Exiting program...");
                break;
            }

            else {
                System.out.println("Invalid option!");
            }
        }

        sc.close();
    }
}