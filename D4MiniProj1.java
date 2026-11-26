import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
public class D4MiniProj1 {
    public static void main(String[] args) {
        ArrayList<Integer> id=new ArrayList();
        ArrayList<Integer> marks=new ArrayList<>();
        ArrayList<String> names=new ArrayList<>();
        LinkedList<String> attendance=new LinkedList<>(); 
        Scanner s=new Scanner(System.in);
        while (true) {
           System.out.println("====================================");
System.out.println(" STUDENT MANAGEMENT SYSTEM");
System.out.println("====================================");
System.out.println("1. Add Student");
System.out.println("2. Display All Students");
System.out.println("3. Search Student");
System.out.println("4. Update Student Marks");
System.out.println("5. Remove Student");
System.out.println("6. Add Student Attendance");
System.out.println("7. Display Attendance");
System.out.println("8. Remove Attendance");
System.out.println("9. Display Student Statistics");
System.out.println("10. Sort Student Names");
System.out.println("11. Exit");
System.out.print("Enter Your Choice: ");
     int num=s.nextInt();
     switch (num) {
        case 1:
            System.out.println("❤️❤️❤️Enter Sudent details❤️❤️❤️");
            System.out.println("Enter Student Id:");
            id.add(s.nextInt());
            System.out.println("Enter Student Name:");
            names.add(s.nextLine());
            s.nextLine();
            System.out.println("Enter Student Marks:");
            marks.add(s.nextInt());
            break;
        case 2:
            for(int i=0;i<(id.size());i++){
               System.out.println(id.get(i) + ". " + names.get(i) +" "+ " " + marks.get(i));
            }
        break;
        case 3:
          System.out.println("Enter a Student roll:");
          int r=s.nextInt();
          int d=id.indexOf(r);
          if(id.contains(r)){
            System.out.println(r+" . "+names.get(d)+" "+" "+marks.get(d));
          }
          else{
           System.out.println("Not cotains student");
          }
        break;
        case 4:
        System.out.println("Enter a Student roll:");
          int g=s.nextInt();
          int f=id.indexOf(g);
          System.out.println("Enter a Student marks:");
          marks.set(f,s.nextInt());
          System.out.println(g+" . "+names.get(f)+" "+" "+marks.get(f));
        break;
        case 5:
         System.out.println("Enter rull number to remove:");
         int j=id.indexOf(s.nextInt());
         id.remove(j);
         names.remove(j);
         marks.remove(j);
        break;
        case 6:
        System.out.println("Enter student roll :");
        int h=s.nextInt();
        int w=id.indexOf(h);
        if(id.contains(h)){
            attendance.add(names.get(w));
        }
        else{
            System.out.println("Not available");
        }
        break;
        case 7:
          System.out.println("Student presenties");
          for(int i=0;i<(attendance.size());i++){
               System.out.println(attendance.get(i) + " " );
            }
        break;
        case 8:
          System.out.println("Enter student roll :");
        int l=s.nextInt();
        int p=id.indexOf(l);
        if(attendance.contains(l)){
            attendance.remove(names.get(p));
        }
        else{
            System.out.println("Not available");
        }
        break;
        case 9:
            for(int i=0;i<(id.size());i++){

               System.out.println(id.get(i) + ". " + names.get(i) + " " + marks.get(i)+" ");
            }
        break;
        case 10:
        Collections.sort(names);
System.out.println(names);
        break;
        case 11:

        break;
        default:System.out.println("Enter Valid option");
            break;
     }
        }
    }
}
