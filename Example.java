package com.app;
import java.util.function.*;
public class Example  {
public static void main(String[] args) {
	char[][] tele = {{'1','2','3'},
			         {'4','5','6'},
			         {'7','8','9'},
			         {'*','0','#'}};
	
	for(char[] row : tele) {
		for(char column : row ) {
			System.out.print(column+ " ");
			
		}
		System.out.println();
	}

}
		
		
}