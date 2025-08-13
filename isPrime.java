package com.studypedia;

public class isPrime {

	public static void main(String[] args) {
		int n =9;
		for(int i=2;i<=n-1;i++)
		{
			if(n%i==0) {
				System.out.println("Number is prime:\n ");
				break;
			}
		}
		
	}

}
