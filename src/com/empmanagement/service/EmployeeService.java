package com.empmanagement.service;

import com.empmanagement.dao.EmployeeDAO;
import java.util.Scanner;

public class EmployeeService {

    EmployeeDAO employeeDAO = new EmployeeDAO();
    Scanner sc = new Scanner(System.in);

    public void fetchAllData() {
        employeeDAO.fetchAllData();
    }

    public void fetchById(int empNo) {
        employeeDAO.fetchById(empNo);
    }

    public void fetchByJobName(String jobName) {
        employeeDAO.fetchByJobName(jobName);
    }

    public void save() {
        employeeDAO.save();
    }

    public void updateJob() {
        System.out.println("Enter emp no");
        int empNo = sc.nextInt();
        System.out.println("Enter a new job");
        String newJob = sc.next();
        employeeDAO.updateJob(empNo, newJob);
    }

    public void updateSal() {
        System.out.println("Enter emp no");
        int empNo = sc.nextInt();
        System.out.println("Enter updated sal");
        double sal = sc.nextDouble();
        employeeDAO.updateSal(empNo, sal);
    }

    public void deleteById() {
        System.out.println("Please enter 1(delete) or 2(Go back)");
        int n = sc.nextInt();
        if (n == 1){
            System.out.println("Enter a emp no");
            int empNo = sc.nextInt();
            employeeDAO.deleteById(empNo);
        } else if (n == 2) {
            System.out.println("Okay thanks for your response");
        } else {
            System.out.println("Enter a valid number 1 or 2");
        }
    }
}
