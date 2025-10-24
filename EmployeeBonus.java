package com.codegnan.controlstatements;

import java.util.Scanner;

public class EmployeeBonus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int code = sc.nextInt(); // role code 1,2,3
		int salary = sc.nextInt(); // employee salary
		int bonus = 0;
		switch (code) {
		case 1: // Manager
			bonus = salary * 10 / 100; // 10% of salary
			System.out.println(bonus);
			break;

		case 2: // Developer
			bonus = salary * 5 / 100; // 5% of salary
			System.out.println(bonus);
			break;

		case 3: // Intern
			bonus = 500; // flat bonus
			System.out.println(bonus);
			break;

		default:
			System.out.println("Invalid Role");
		}

		sc.close();

	}

}
