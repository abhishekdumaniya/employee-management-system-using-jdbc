package com.empmanagement;

import com.empmanagement.service.EmployeeService;
import com.empmanagement.util.DbConfig;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DbConfig db = new DbConfig();
        db.getDbConnection();

        EmployeeService employeeService = new EmployeeService();
        boolean stop = true;

        while (stop){
            System.out.println("Welcome to emp management system");
            System.out.println("----------------------------------");
            System.out.println("Select any one");
            System.out.println("1. View all the employees");
            System.out.println("2. View employee by Emp no");
            System.out.println("3. View employee by job");
            System.out.println("4. Add new employee");
            System.out.println("5. Update employee job based on emp no");
            System.out.println("6. Update employee sal based on emp no");
            System.out.println("7. Delete the employee based on the emp id");
            System.out.println("8. Exit");

            int firstOption = sc.nextInt();
            switch (firstOption){
                case 1 : {
                    employeeService.fetchAllData();
                    break;
                }
                case 2 : {
                    System.out.println("Enter employee No");
                    int empNo = sc.nextInt();
                    employeeService.fetchById(empNo);
                    break;
                }
                case 3 : {
                    System.out.println("Please enter the job name");
                    String jobName = sc.next();
                    employeeService.fetchByJobName(jobName);
                    break;
                }
                case 4 : {
                    System.out.println("Adding employee details");
                    employeeService.save();
                    break;
                }
                case  5 : {
                    System.out.println("Update employee job based on emp no");
                    employeeService.updateJob();
                    break;
                }
                case 6 : {
                    System.out.println("Update employee sal based on emp no");
                    employeeService.updateSal();
                    break;
                }
                case 7 : {
                    System.out.println("Are you sure to delete emp data");
                    employeeService.deleteById();
                    break;
                }
                case 8 : {
                    stop = false;
                    System.exit(0);
                    break;
                }
                default: {
                    System.out.println("Please select the valid options");
                    break;
                }
            }
        }
    }
}
