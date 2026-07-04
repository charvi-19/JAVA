import java.util.Scanner;

public class Selfinto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student();
        System.out.println("Enter name:");
        s1.name = sc.nextLine();
        System.out.println("Enter age:");   
        s1.age = sc.nextInt();          
        s1.attendClass();
        s1.createNotes();
        s1.selfIntroduction();
    }
}
class Student{
        String name;
        int age;

        public void attendClass(){
            System.out.println(name + " is attending class.");
        }
        public void createNotes(){
            System.out.println(name + " is creating notes.");
        }
        public void selfIntroduction(){
            System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
        }
    }