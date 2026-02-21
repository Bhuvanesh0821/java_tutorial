public class LeapYear {
    public static void main(String[] args){
        int year=2026;
        if(year%4==0 &&  year!=100 || year%400==0){
            System.out.println("It is leap year");
        }
        else{
            System.out.println("It is not leap year");
        }
    }
}
