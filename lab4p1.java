import java.util.*;

class Student{
    private String studentName;
    private int testScores[] = new int[4] ;
    private String testResult;

    public void Student(String studentName){
        this.studentName = studentName;
    }
    public void  generateResult(){}

    public void setTestScore(int testNumber, int testScore){
        this.testScores[testNumber] = testScore;
    }
    public String getStudentName(){
        return this.studentName;
    }
    public void setStudentName(String name){
        this.studentName = name;
    }
    public void setTestScore(int scores[]){
        for(int i = 0 ; i < 4 ; i ++){
            this.testScores[i] = scores[i];
        }
    }
    public int[] getTestScore(){
        return this.testScores;
    }
    public String getTestResult(){
        return this.testResult;
    }
    public void setTestResult(String result){
        this.testResult = result;
    }
}

class UndergraduateStudent extends Student{
    public UndergraduateStudent(String studentName){
        super(studentName);
    }
    public void generateResult(){
        int total = 0;
       for(int i = 0 ; i <4 ; i++){
           total += getTestScore()[i];
       }
       int avg = total/4;
       if(avg >= 60){
           this.setTestResult("Pass");
       }
       else{
           this.setTestResult("Fail");
       }
    }
}

class graduateStudent extends Student{
    public graduateStudent(String studentName){
        super(studentName);
    }
    public void generateResult(){

    }
}

public class lab4p1{
    public static void main(String arg){

    }
}
