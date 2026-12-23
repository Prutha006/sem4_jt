import java.util.*;

class Person{
    
    private String name ;
    private int age;
    
    
    public Person(){}
        public Person(String name, int age){
            this.name = name;
            this.age = age;
        }
        public String getName(){
            return this.name;
        }
        public int getAge(){
            return this.age;
        }
        public void setName(String name){
            this.name = name;
        }
        public void setAge(int age){
            this.age = age;
        }
        public String toString(){
            return "{Name : "+ name + "Age : "+ age +"}" ;
        }
        
};

class Student extends Person{
    
    private int rollno;
    private double marks[];
    private static int count = 0;
    
   
    public Student(){
        super();
    }
    public Student(int rollno){
        super();
        this.rollno = rollno;
    }
    public Student(int rollno, double marks[]){
        super();
        this.rollno = rollno;
        this.marks = new double[marks.length];
        for (int i = 0; i < marks.length; i++) {
    this.marks[i] = marks[i];
}
    }
    public Student(int rollno, String name, int age, double marks[]){
        super(name, age);
        this.rollno = rollno;
        this.marks = new double[marks.length];
        for (int i = 0; i < marks.length; i++) {
    this.marks[i] = marks[i];
}
    }
    public int getRollno(){
        return this.rollno;
    }
    public double[] getMarks(){
        return this.marks;
    }
    public void setRollno(int rollno){
        this.rollno = rollno;
    }
    public void setMarks(double marks[]){
        this.marks = new double[marks.length];
        for (int i = 0; i < marks.length; i++) {
    this.marks[i] = marks[i];
}
    }
    public String toString(){
        
        return "{Name : "+ this.getName() + "|  Age : "+ this.getAge() + "|   Rollno"+rollno+"}";
    }
    public void displayDetails(){
        System.out.println("Name : "+  this.getName() + "|  Age : "+ this.getAge() + "|  Rollno"+rollno);
        System.out.println("Marks : ");
        for (int i = 0; i < marks.length; i++) {
            System.out.print(this.marks[i] + "  ");
        }
        System.out.println();
    }
    public static int getCount(){
        return count;
    }
    public static Student avg(Student s1, Student s2){
        double sum1 = 0.0;
        double sum2 = 0.0;
        for(double i : s1.marks){
            sum1+=i;
        }
        sum1 /= s1.marks.length;
        
        for(double i : s2.marks){
            sum2+=i;
        }
        sum2 /= s2.marks.length;
        if(sum1 > sum2){
            return s1;
        }
        else{
            return s2;
        }
    }
    
};

public class Main{
    public static void main(String args[]){
        // scanner sc = new scanner(System.in);
        Student students[] = new Student[3];
        students[0] = new Student(25,"abc",25,new double[]{1,2,3,4,5});
        students[1] = new Student(25,"cde",25,new double[]{10,2,3,4,5});
        students[2] = new Student(25,"efg",25,new double[]{100,2,3,4,5});
        
        Student max_avg_student = Student.avg(students[0], Student.avg(students[1],students[2]));
        max_avg_student.displayDetails();
        
    }
};
