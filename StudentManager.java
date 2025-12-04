import java.util.*;

public class StudentManager {
    ArrayList<Student> list=new ArrayList<>();

    public void loadFromFile(String path){
        list=FileUtil.load(path);
        System.out.println("Loaded students from file:");
        for(Student s:list) s.display();
    }

    public void add(Student s){
        list.add(s);
    }

    public void view(){
        Iterator<Student> it=list.iterator();
        while(it.hasNext()) it.next().display();
    }

    public void searchByName(String name){
        for(Student s:list)
            if(s.name.equalsIgnoreCase(name)) s.display();
    }

    public void deleteByName(String name){
        list.removeIf(s->s.name.equalsIgnoreCase(name));
    }

    public void sortByMarks(){
        list.sort((a,b)->Double.compare(b.marks,a.marks));
        System.out.println("Sorted Student List by Marks:");
        view();
    }
}
