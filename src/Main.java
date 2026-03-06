import jdbc.Company;
import jdbc.DatabaseUtils;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Company company = new Company();
        company.getAllEmployee();

        while(true){
            System.out.println("""
                1. Add Employee
                2. Update Employee
                3. Show All Employees
                4. Delete Employee
                5. Exit
                """);
            System.out.print("Select an Option: ");
            String option = scanner.nextLine();
            switch (option){
                case "1":{
                    company.addEmployee();
                    break;
                }
                case "2":{
                    company.updateEmployee();
                    break;
                }
                case "3":{
                    company.displayAllEmployee();
                    break;
                }
                case "4":{
                    company.deleteEmployee();
                    break;
                }
                case "5":{
                    System.out.println("Thanks for using our system. Goodbye!");
                    System.exit(0);
                    break;
                }
                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
