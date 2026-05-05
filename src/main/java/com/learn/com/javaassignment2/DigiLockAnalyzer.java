package com.learn.com.javaassignment2;
import java.util.Scanner;

public class DigiLockAnalyzer {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter security code: ");
		String number=sc.next();
		int [] lock= new int[number.length()];
		boolean hasFive=false;
		int sum=0;
		
		for(int i =0; i<number.length();i++) {
			lock[i] = number.charAt(i)-'0';
			if(lock[i]<=0) {
				System.out.println("Error");
				return;
			}
			if(lock[i]==5) {
				hasFive = true;	
			}
		}
			for(int i=0;i<4; i++){
				if(lock[i]%2==0) {
					lock[i]*=lock[i];
				}
				else if(lock[i]%2!=0) {
					lock[i]=(lock[i]*lock[i]*lock[i]);
				}
				System.out.print(lock[i] +" ");	
		}
		for(int i : lock) {
			sum+=i;
		}
		System.out.println("");
		
		if(sum%2==0) {
			sum/=2;
		}else {
			sum=(sum*3)+1;
		}
		System.out.println(sum);
		if(sum<=50) {
			System.out.println("Level : Weak");
		}else if(sum>=51 && sum<=150) {
			System.out.println("Level : Moderate");
		}else if(sum>=151 && sum<=300) {
			System.out.println("Level : Strong");
		}else if(sum>300) {
			System.out.println("Level : Utra Secure");
		}
		else {
			
		}
		if(hasFive) {
			System.out.println("Hidden Security Trigger Activated!");
		
		}
	}
}

