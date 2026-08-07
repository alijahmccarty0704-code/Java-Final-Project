import java.util.Scanner;

public class MissionSystemApp {
    static void menuChoices(){

    System.out.println("Mission Management Readiness System");
    System.out.println("1. Add personnel");
    System.out.println("2. Add equipment");
    System.out.println("3. Add readiness task");
    System.out.println("4. View all records");
    System.out.println("5. Search Records");
    System.out.println("6. Update a record");
    System.out.println("7. Generate readiness report");
    System.out.println("8. Save data");
    System.out.println("9. Load data");
    System.out.println("0. Exit");
}
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        
        boolean menuLoop = true;

        while (menuLoop) {
            int menuChoice;

            menuChoices();

            System.out.print("Please enter a selection: ");
            menuChoice = scnr.nextInt();

            switch (menuChoice) {
                case 0:
                    System.out.println("GoodBye!");
                    menuLoop = false;
                    break;
                case 1:
                    System.out.println("Personnel");
                    break;
                case 2:
                    System.out.println("Equipment");
                    break;
                case 3:
                    System.out.println("readiness");
                    break;
                case 4:
                    System.out.println("view records");
                    break;
                case 5:
                    System.out.println("search records");
                    break;
                case 6:
                    System.out.println("update record");
                    break;
                case 7:
                    System.out.println("generate report");
                    break;
                case 8:
                    System.out.println("Save data");
                    break;
                case 9:
                    System.out.println("load data");
                    break;
                default:
                    System.out.println("invalid option");
                    break;
            }
        }
        scnr.close();
    }
}
