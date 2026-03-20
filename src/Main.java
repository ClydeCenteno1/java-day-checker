import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner =  new Scanner(System.in);

        String day ="";

        System.out.print("Enter a day: ");
        day =  scanner.nextLine();

        day = day.substring(0,1).toUpperCase() + day.substring(1);

        switch(day){
            case "Monday" -> System.out.println("It's a weekday");
            case "Tuesday" -> System.out.println("It's a weekday");
            case "Wednesday" -> System.out.println("It's a weekday");
            case "Thursday" -> System.out.println("It's a weekday");
            case "Friday" -> System.out.println("It's a weekday");
            case "Saturday" -> System.out.println("It's a weekend");
            case "Sunday" -> System.out.println("It's a weekend");
            default -> System.out.println(day + " is not a day");
        }

        scanner.close();
    }
}
