package Search;

import java.util.Scanner;

public class SimpleSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Bitte geben Sie eine Zahl von 1 bis 100000: ");
		int gesucht = sc.nextInt();
		
		
		int count = 0;
		int[] search = new int[100000];
		for(int j=0; j < search.length ; j++) {
			search[j]= j+1;
		}
		for (int i : search) {
			if (i != gesucht) {
				count ++;
			}
			else if (i == gesucht){
				System.out.println("Nach dem " + count + " mal suchen, finden wir " + gesucht + "!");
			}
		}
		sc.close();
	}

}
