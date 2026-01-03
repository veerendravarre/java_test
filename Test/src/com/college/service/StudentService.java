package com.college.service;


public class StudentService {

    public double calculateDiscountedFee(double fee, String department) {
        if (department.equalsIgnoreCase("IT")) {
            return fee * 0.10; // 10% discount
        }
        return 0;
    }
}
