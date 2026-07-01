import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        ArrayList<String> stocks = new ArrayList<>();
        boolean isRight = true;
        while (isRight) {
            System.out.println("...Stocks...");
            System.out.println("1:...Add Items...");
            System.out.println("2:...View Items...");
            System.out.println("3:...Change Item...");
            System.out.println("4:...Remove Items...");
            System.out.println("5:...Exit...");
            System.out.print("Which action do you want to perform : ");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter the items = ");
                    try {
                        String stock = sc.nextLine();
                        stocks.add(stock);
                    }catch (InputMismatchException e){
                        System.out.println("Invalid Data");
                        System.err.println(e.getMessage());
                        e.printStackTrace();
                    }
                    System.out.println("Item is successfully Added");
                    break;
                case 2:
                    if(stocks.isEmpty()){
                        System.out.println("Stock is empty");
                    }
                    else {
                        System.out.print("The available Stock is : ");
                        for (int i = 0; i < stocks.size(); i++) {
                            System.out.println(stocks.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter the number of Item do you want to change and also Enter Item name = ");
                    //nested try-catch it is used to get exception on specific part:
                    try{

                        try{
                            int change=sc.nextInt();
                            sc.nextLine();
                            change=change-1;
                            String item=sc.nextLine();
                            stocks.set(change, item);
                        }
                        catch(IndexOutOfBoundsException e){
                            System.out.println("The Index of Item is not Found");
                        }
                    }
                    catch(InputMismatchException e){
                        System.out.println("Please Enter first Item number then space and then Enter name of Item ");
                    }
                    break;
                case 4:
                    System.out.print("Enter the number of the Item you  want to remove = ");
                    try {
                        int number = sc.nextInt();
                        if (number <= 0 || number > stocks.size()) {
                            System.out.println("Invalid Choice");
                        } else {
                            number = number - 1;
                            stocks.remove(number);
                            System.out.println("Item is successfully Remove");
                        }
                    }
                    catch (InputMismatchException e){
                        System.out.println("Please Enter Number");
                    }
                    break;
                case 5:
                    isRight=false;
                    System.out.println("Program End");
                    break;
                default:
                    System.out.println("...Ïnvalid Choice...");
            }
        }
    }
}