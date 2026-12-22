package EmployeeManagement;

import java.io.*;
import java.util.ArrayList;

public class EmployeeService {

    ArrayList<Employee> employees = new ArrayList<>();

    File file = new File("employees.txt");

    public EmployeeService() {
        loadFromFile();
    }

    public void addEmployee(Employee emp) {
        employees.add(emp);
        saveToFile();
    }

    public void viewEmployees() {
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    public Employee searchEmployee(int id) {
        for (Employee emp : employees) {
            if (emp.id == id) {
                return emp;
            }
        }
        return null;
    }

    public void updateEmployee(int id, String name,
                               String department, double salary) {

        Employee emp = searchEmployee(id);

        if (emp != null) {
            emp.name = name;
            emp.department = department;
            emp.salary = salary;
            saveToFile();
        }
    }

    public void deleteEmployee(int id) {
        employees.remove(searchEmployee(id));
        saveToFile();
    }

    public void saveToFile() {
        try (FileWriter writer = new FileWriter(file)) {

            for (Employee emp : employees) {
                writer.write(emp.toString() + "\n");
            }

        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void loadFromFile() {
        try {
            file.createNewFile();

            BufferedReader reader =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");

                employees.add(new Employee(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        Double.parseDouble(data[3])
                ));
            }

            reader.close();

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}