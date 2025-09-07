package com.arrayinput;

import java.util.Scanner;

public class EvenelementCount {

	public static void main(String[] args) {
		// count the even and odd element count
		int arr[] = {7,10,17,20,48,67};
		int evenno=0;
		int oddno=0;
		for(int i =0;i<arr.length;i++) {
		if(arr[i]%2==0) {
			evenno++;
		}	else {
			oddno++;
		}
		}
        System.out.println("count of the even no:"+evenno);
        System.out.println("count of the even no:"+oddno);
	}

}
