package com.codegnan.controlstatements;

import java.util.Scanner;

public class TaxCalculatorSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);
		        int code = sc.nextInt();      // region code
		        int income = sc.nextInt();    // income amount
		        int tax = 0;                  // to store calculated tax
		        switch (code) {
		            case 1: // North
		                tax = (income * 5) / 100;
		                System.out.println(tax);
		                break;
		            case 2: // South
		                tax = (income * 6) / 100;
		                System.out.println(tax);
		                break;
		            case 3: // East
		                tax = (income * 7) / 100;
		                System.out.println(tax);
		                break;
		            case 4: // West
		                tax = (income * 8) / 100;
		                System.out.println(tax);
		                break;
		            default:
		                System.out.println("Invalid Region");
		        }

		        sc.close();
		    }
		}

	


