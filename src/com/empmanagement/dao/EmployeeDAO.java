package com.empmanagement.dao;

import com.empmanagement.util.DbConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EmployeeDAO {

    Scanner sc = new Scanner(System.in);

    DbConfig db = new DbConfig();
    Connection connection = db.getDbConnection();

    public void fetchAllData(){
        String selectSql = "select * from emp";
        try {
            PreparedStatement ps = connection.prepareStatement(selectSql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                System.out.print(rs.getString(1) + " ");
                System.out.print(rs.getString(2) + " ");
                System.out.print(rs.getString(3) + " ");
                System.out.print(rs.getString(4) + " ");
                System.out.print(rs.getString(5) + " ");
                System.out.print(rs.getString(6) + " ");
                System.out.print(rs.getString(7) + " ");
                System.out.print(rs.getString(8) + " ");
                System.out.println();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void fetchById(int empNo) {
        String selectSql = "select * from emp where empno = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(selectSql);
            ps.setInt(1,empNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                System.out.print(rs.getString(1) + " ");
                System.out.print(rs.getString(2) + " ");
                System.out.print(rs.getString(3) + " ");
                System.out.print(rs.getString(4) + " ");
                System.out.print(rs.getString(5) + " ");
                System.out.print(rs.getString(6) + " ");
                System.out.print(rs.getString(7) + " ");
                System.out.print(rs.getString(8) + " ");
            } else {
                System.out.println("Employee data is not found please enter the valid emp no");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void fetchByJobName(String jobName) {
        String selectSql = "select * from emp where job = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(selectSql);
            ps.setString(1, jobName);
            ResultSet rs = ps.executeQuery();
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.print(rs.getString(1) + " ");
                System.out.print(rs.getString(2) + " ");
                System.out.print(rs.getString(3) + " ");
                System.out.print(rs.getString(4) + " ");
                System.out.print(rs.getString(5) + " ");
                System.out.print(rs.getString(6) + " ");
                System.out.print(rs.getString(7) + " ");
                System.out.print(rs.getString(8) + " ");
                System.out.println();
            }
            if (!found){
                System.out.println("Employee data not found. Please enter a valid job name.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void save() {
        System.out.println("Enter emp name");
        String empName = sc.next();
        System.out.println("Enter job name");
        String empJob = sc.next();
        System.out.println("Enter mgr no");
        Integer mgr = sc.nextInt();
        System.out.println("Enter hireDate");
        String hireDate = sc.next();
        System.out.println("Enter sal");
        Double empSal = sc.nextDouble();
        System.out.println("Enter comm");
        Double empComm = sc.nextDouble();
        System.out.println("Enter deptNo");
        Integer empDeptNo = sc.nextInt();
        String insertSql = "insert into emp values (0,?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = connection.prepareStatement(insertSql);
            ps.setString(1, empName);
            ps.setString(2, empJob);
            ps.setObject(3, mgr);
            ps.setString(4, hireDate);
            ps.setObject(5,empSal);
            ps.setObject(6,empComm);
            ps.setObject(7, empDeptNo);
            int rowsAffected = ps.executeUpdate();
            System.out.println(rowsAffected + " Rows Affected");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateJob(int empNo, String newJob) {
        String updateSql = "update emp set job = ? where empno = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(updateSql);
            ps.setString(1,newJob);
            ps.setObject(2, empNo);
            int rowsAffected = ps.executeUpdate();
            System.out.println(rowsAffected + " Rows Affected");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateSal(int empNo, double sal) {
        String updateSql = "update emp set sal = ? where empno = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(updateSql);
            ps.setDouble(1, sal);
            ps.setInt(2,empNo);
            int rowsAffected = ps.executeUpdate();
            System.out.println(rowsAffected + " Rows Affected");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteById(int empNo) {
        String deleteSql = "delete from emp where empno = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(deleteSql);
            ps.setInt(1,empNo);
            int rowsAffected = ps.executeUpdate();
            System.out.println(rowsAffected + " Rows Affected Data delete successfully");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
