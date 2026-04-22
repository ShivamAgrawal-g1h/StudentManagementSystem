import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;

    Student(int id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }

    void display(){
        System.out.println("ID : "+id+", Name : "+name + ", Age : "+age);
    }
}
class StudentManagementSystem {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent(){
        System.out.println("Enter ID : ");
        int id = sc.nextInt();
        sc.nextLine(); // to consume \n after user enters id

        for(Student s : students){
            if(s.id == id){
                System.out.println("ID already exists!");
                return;
            }
        }

        System.out.println("Enter Name : ");
        String name = sc.nextLine();

        System.out.println("Enter Age : ");
        int age = sc.nextInt();

        students.add(new Student(id,name,age));
        System.out.println("Student Added!\n");
    }

    public static void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No students found.\n");
            return;
        }

        for(Student s : students){
            s.display();
        }
        System.out.println();
    }

    public static void searchStudents(){
        System.out.println("Enter ID to search : ");
        int id = sc.nextInt();

        for(Student s : students){
            if(s.id == id){
                s.display();
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    static void deleteStudent(){
        System.out.println("Enter student Id to delete :");
        int id = sc.nextInt();

        Iterator<Student> itr = students.iterator();
        while(itr.hasNext()){
            if(itr.next().id == id){
                itr.remove();
                System.out.println("Student deleted.\n");
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    static void main()
    {
        System.out.println("Welcome to student management system");
        while(true){
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. EXIT");

            System.out.println("Choose : ");
            int choice = sc.nextInt();

            switch(choice){
                case 1 : addStudent(); break;
                case 2 : viewStudents(); break;
                case 3 : searchStudents(); break;
                case 4 : deleteStudent(); break;
                case 5 : System.exit(0);
                default:
                    System.out.println("Invalid choice\n");
            }
            System.out.println("----------------------");
        }
    }
}