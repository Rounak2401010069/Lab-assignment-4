import java.io.*;
import java.util.*;

public class FileUtil {
    public static ArrayList<Student> load(String path){
        ArrayList<Student> list=new ArrayList<>();
        try(BufferedReader br=new BufferedReader(new FileReader(path))){
            String line;
            while((line=br.readLine())!=null){
                String[] p=line.split(",");
                if(p.length==5){
                    list.add(new Student(
                        Integer.parseInt(p[0]), p[1], p[2], p[3], Double.parseDouble(p[4])
                    ));
                }
            }
        }catch(Exception e){ System.out.println("Error loading file."); }
        return list;
    }

    public static void save(String path,ArrayList<Student> list){
        try(BufferedWriter bw=new BufferedWriter(new FileWriter(path))){
            for(Student s:list){
                bw.write(s.serialize());
                bw.newLine();
            }
        }catch(Exception e){ System.out.println("Error saving file."); }
    }

    public static void randomRead(String path) throws Exception {
        RandomAccessFile raf=new RandomAccessFile(path,"r");
        System.out.println("Random read first 40 bytes:");
        byte[] b=new byte[40];
        raf.read(b);
        System.out.println(new String(b));
        raf.close();
    }
}
