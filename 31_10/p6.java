class Student{
    String USN, Name;

    Student(String u, String n){
        USN = u;
        Name = n;
    }

    void display(){
        System.out.println("USN : " + USN);
        System.out.println("Name : " + Name);
    }
}

public class p6{
    public static void main(String args[]){
        Student s = new Student("1BF25CS213", "Jake");
        s.display();

        Student s2 = new Student("1BF25CS231", "Moksha");
        s2.display();
    }
}