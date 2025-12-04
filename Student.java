public class Student {
    public int roll;
    public String name, email, course;
    public double marks;

    public Student(int r,String n,String e,String c,double m){
        roll=r; name=n; email=e; course=c; marks=m;
    }

    public String serialize(){
        return roll + "," + name + "," + email + "," + course + "," + marks;
    }

    public void display(){
        System.out.println("Roll No: "+roll);
        System.out.println("Name: "+name);
        System.out.println("Email: "+email);
        System.out.println("Course: "+course);
        System.out.println("Marks: "+marks);
        System.out.println();
    }
}
