import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student{
    String USN, Name;
    Float Marks;
    Result result;

    Student(String u, String n, float m){
        USN = u;
        Name = n;
        Marks = m;
        if(Marks == -1){
            result = Result.ABSENT;
        }
        else if(Marks >= 40){
            result = Result.PASS;
        }
        else{
            result = Result.FAIL;
        }
    }
    void display(){
        System.out.println("USN : " + USN);
        System.out.println("Name : " + Name);
        System.out.println("Marks : " + Marks);
        System.out.println("Result : " + result);
    }
}

public class Enumain{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter marks : "); float marks = scan.nextFloat();
        Float marks2 = marks;
        Student s1 = new Student("1BF25CS178", "Pallav E", marks2);
        s1.display();

        scan.close();
    }
}