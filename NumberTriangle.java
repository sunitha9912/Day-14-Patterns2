package com.codegnan.Day14;

public class NumberTriangle {
	
	    public static void main(String[] args) {
	        int n = 6;
	        for (int i = 1; i <= n; i++) {
	            for (int s = i; s < n; s++)
	                System.out.print(" ");
	            for (int j = 1; j <= i; j++)
	                System.out.print(i + " ");
	            System.out.println();
	        }
	    }
	}


