package studywithme;

import java.util.Scanner;

public class AreaandPerimeterofaRectangle {

	public static void main(String[] args) {


		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter length: ");
		        int length = sc.nextInt();

		        System.out.print("Enter width: ");
		        int width = sc.nextInt();

		        if (length < 0 || width < 0) {
		            System.out.println("Length and width must be non-negative.");
		        } else {
		            int area = length * width;
		            int perimeter = 2 * (length + width);

		            System.out.println("Area      = " + area);
		            System.out.println("Perimeter = " + perimeter);
		        }

		       
		    }
		}

	


