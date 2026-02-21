public class LogicalOp{
    public static void main(String[] args){
        boolean a=true;
        boolean b=false;
        System.out.println(a&&b); //AND operator lazy operator
        System.out.println(a||b); //OR operator
        System.out.println(!a); //NOT operator
    }
}