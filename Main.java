import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);
        String path="data/students.txt";
        StudentManager sm=new StudentManager();

        sm.loadFromFile(path);
        FileUtil.randomRead(path);

        while(true){
            System.out.println("===== Capstone Student Menu =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Name");
            System.out.println("4. Delete by Name");
            System.out.println("5. Sort by Marks");
            System.out.println("6. Save and Exit");
            System.out.print("Enter choice: ");
            String ch=sc.nextLine();

            switch(ch){
                case "1":
                    System.out.print("Enter Roll No: ");
                    int r=Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Name: ");
                    String n=sc.nextLine();
                    System.out.print("Enter Email: ");
                    String e=sc.nextLine();
                    System.out.print("Enter Course: ");
                    String c=sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double m=Double.parseDouble(sc.nextLine());

                    sm.add(new Student(r,n,e,c,m));
                    break;

                case "2": sm.view(); break;
                case "3":
                    System.out.print("Enter Name: ");
                    sm.searchByName(sc.nextLine());
                    break;
                case "4":
                    System.out.print("Enter Name: ");
                    sm.deleteByName(sc.nextLine());
                    break;
                case "5": sm.sortByMarks(); break;
                case "6":
                    FileUtil.save(path, sm.list);
                    System.out.println("Saved. Exiting.");
                    return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
