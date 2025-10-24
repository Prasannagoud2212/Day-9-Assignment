package com.codegnan.controlstatements;

import java.util.Scanner;

public class LibraryFineCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int code = sc.nextInt();   // code 1,2,3
		        int days = sc.nextInt();   // number of overdue days
		        int fine = 0;
		        switch (code) {
		            case 1:
		                if (days >= 1 && days <= 5) {
		                    fine = days * 1;
		                    System.out.println(fine);
		                } else {
		                    System.out.println("Invalid Code");
		                }
		                break;

		            case 2:
		                if (days >= 6 && days <= 10) {
		                    fine = days * 2;
		                    System.out.println(fine);
		                } else {
		                    System.out.println("Invalid Code");
		                }
		                break;

		            case 3:
		                if (days > 10 && days <= 30) {
		                    fine = days * 5;
		                    System.out.println(fine);
		                } else {
		                    System.out.println("Invalid Code");
		                }
		                break;

		            default:
		                System.out.println("Invalid Code");
		        }

		        sc.close();
		    }
		}

	


