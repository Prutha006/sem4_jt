import java.util.*;

class LowAttendenceException extends Exception{
    String error;
    LowAttendenceException(String error){
        this.error = error;
    }
    void printError(){
        System.out.println("Low Attendence Exception caught !!!");
    }
}

public class lab4p2 {
    public static void main(String args[]){
        int attendence;
        System.out.print("GIVE YOUR ATTENDENCE : ");
        Scanner sc = new Scanner(System.in);
        try{
           attendence = sc.nextInt();
           if(attendence < 75){
               throw new LowAttendenceException("low attendence");
           }
        }
        catch (LowAttendenceException e){
            e.printError();
        }
    }
}
