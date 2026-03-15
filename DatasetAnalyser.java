
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.FileReader;

public class DatasetAnalyser{
    public void analyse() throws java.io.IOException, FileNotFoundException {
        
        int employeeCount = 0;
        int totalSalary = 0;
        int highestSalary = 0;
        int lowestSalary = Integer.MAX_VALUE;
            
        BufferedReader reader = new BufferedReader(new FileReader("employees.csv"));
        String line;
        reader.readLine();
        
        while((line = reader.readLine()) != null){
            
            String data[] = line.split(",");
            
            String name = data[0];
            int age = Integer.parseInt(data[1]);
            int salary = Integer.parseInt(data[2]);
            
            Employee employee = new Employee(name, age, salary);
            employeeCount++;
            totalSalary += employee.getSalary();

            if(employee.getSalary() > highestSalary) {
                 highestSalary = employee.getSalary();
            }

            if(employee.getSalary() < lowestSalary) {
                lowestSalary = employee.getSalary();
            }
        }
        reader.close();
        double averageSalary = (double)totalSalary/ employeeCount;
        
        System.out.println("DATASET REPORT");
        System.out.println("--------------");
        System.out.println("Total Employees: " + employeeCount);
        System.out.println("Average Salary: " + averageSalary);
        System.out.println("Highest Salary: " + highestSalary);
        System.out.println("Lowest Salary: " + lowestSalary);
        
        }
    }