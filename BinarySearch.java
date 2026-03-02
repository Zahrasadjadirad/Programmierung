package Search;

import java.util.Scanner;

public class BinarySearch {

	static int findElement(int[] field, int geSucht) {
		int left = 0;
		int right = field.length - 1;
		boolean isFound = false;
		int middle = 0;
		
		while (!isFound && (left <= right)) {
			middle = (left + right) / 2;
			if (field[middle] == geSucht)
				isFound = true;
			else if (field[middle] < geSucht)
				left = middle + 1;
			else
				right = middle - 1;
		}
		
		if (isFound)
			return middle;
		else
			return -1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int[] numbers = { 2, 3, 6, 10, 11, 13, 16, 18, 22, 23, 25, 27, 29, 30, 34, 35, 36, 38, 39, 44, 47, 49 };

		System.out.println("Geben Sie bitte Ihre gesuchte Zahl an: ");
		int gesucht = sc.nextInt();
		
		if ((findElement(numbers, gesucht)) == -1)
			System.out.println("nicht gefunden!");
		else
			System.out.println("gefunden! \n Die Position in Array ist " + findElement(numbers, gesucht));
	}
}
