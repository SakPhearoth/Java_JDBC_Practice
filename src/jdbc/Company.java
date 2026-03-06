package jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class Company {
    Scanner input = new Scanner(System.in);
    List<Employee> employees = new ArrayList<>();

    public void addEmployee() {
        System.out.println("==== Add Employee Info ===");
        System.out.print("Enter Employee Name: ");
        String name = input.nextLine();
        System.out.print("Enter Employee Salary: ");
        double salary = input.nextDouble();
        input.nextLine();

        String insertEmployee = """
                insert INTO employee (name, salary) VALUES (?, ?);
                """;

        System.out.println("Employee Added Successfully!!");

        try (Connection conn = DatabaseUtils.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(insertEmployee)
        ) {
            preparedStatement.setString(1, name);
            preparedStatement.setDouble(2, salary);
            preparedStatement.executeUpdate();
            getAllEmployee();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void getAllEmployee() {

        ArrayList<Employee> temp = new ArrayList<>();
        System.out.println("==== Get All Employee Info ===");

        String queryEmployee = """
                SELECT * FROM employee;
                """;

        try (Connection conn = DatabaseUtils.getConnection();
             Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(queryEmployee)
        ) {
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                double salary = resultSet.getDouble("salary");

                temp.add(new Employee(id, name, salary));
            }
            employees.addAll(temp);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void displayAllEmployee() {

        if (employees.isEmpty()) {
            System.out.println("No Employee to Display");
        }
        System.out.println("==== Display All Employee Info ===");
        for (Employee employee : employees) {
            System.out.println(employee.toString());
        }
    }

    public void updateEmployee() {
        System.out.println("==== Update Employee Info ===");
        System.out.print("Enter Employee ID: ");
        int id = input.nextInt();
        input.nextLine();
        String name = "";
        double salary = 0;

        boolean isFound = false;

        for (Employee employee : employees) {
            if (id == employee.getId()) {
                System.out.print("Enter Employee Name: ");
                name = input.nextLine();
                System.out.print("Enter Employee Salary: ");
                salary = input.nextDouble();
                isFound = true;

                employee.setName(name);
                employee.setSalary(salary);

                System.out.println("Updated successfully!!");

            }
        }
        if (!isFound) {
            System.out.println("Employee ID not found");
        }

        // update to database
        String update = """
                    UPDATE employee SET name = ?, salary = ? where id = ?;
                """;
        try (Connection conn = DatabaseUtils.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(update);) {
            preparedStatement.setString(1, employees.get(0).getName());
            preparedStatement.setDouble(2, employees.get(0).getSalary());
            preparedStatement.setInt(3, id);

            preparedStatement.executeUpdate();
        } catch (SQLException e) {

        }
    }

    public void deleteEmployee() {
        int id;
        Iterator<Employee> iterator = employees.iterator();
        System.out.println("==== Delete Employee Info ====");
        String delete = """
                DELETE FROM employee WHERE id = ?;
                """;
        try (Connection conn = DatabaseUtils.getConnection();
             PreparedStatement preparedStatement = conn.prepareStatement(delete);) {
            System.out.print("Input Employee ID to Delete: ");
            id = input.nextInt();
            preparedStatement.setInt(1, id);

            int rowAffected = preparedStatement.executeUpdate();
            if (rowAffected == 0) {
                System.out.println("Failed to delete this employee.");
            } else {
                System.out.println("Deleted Successfully!!");
            }

//            for (Employee employee : employees) {
//                if (employee.getId() == id) {
//                    employees.remove(employee);
//
//                }
//            }
            while (iterator.hasNext()){
                Employee employee = iterator.next();
                if(employee.getId() == id){
                    iterator.remove();
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
