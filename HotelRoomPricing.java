package com.codegnan.controlstatements;

import java.util.Scanner;

public class HotelRoomPricing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int room = sc.nextInt();
		int season = sc.nextInt();
		String price = " ";
		switch(room) {
		case 1:
 		if(season==1) {
			price="$100";
		}else if(season==1){
			price="$80";
		}else {
			price="Invalid Input";
		}
		break;
		case 2:
			if(season==1) {
				price="$200";
			}else if(season==2){
				price="$150";
			}else {
				price="Invalid Input";
			}
		break;
		default:
			price="Invalid Input";
		}
	       System.out.println(price);
		sc.close();
		}
	}


			
		
		
		

	


