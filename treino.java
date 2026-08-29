import java.util.Locale;
import java.util.Scanner;

public class treino {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		String figure;
		double pi =  3.14159;
		double  a, b, c;
		
		
		System.out.println("Choose one of the following figures: triangle, circle, trapezoid, square, rectangle");
		figure = sc.next();
		if (figure.equals("triangle")) {
			System.out.println("What is the value of the base A");
			a = sc.nextDouble();
			System.out.println("What is the value of the height B");
			c = sc.nextDouble();
			double trianglea = (a * c)/2;
			System.out.printf("The area of the triangle is %.2f%n", trianglea);
		}
		else if (figure.equals("circle")) {
			System.out.println("What is the radius c of the circle");
			c = sc.nextDouble();
			double circlea = Math.pow(c,2) * pi;
			System.out.println(circlea);
		}
		else if (figure.equals("trapezoid")) {
			System.out.println("What is the base a, b and height c of the figure");
			a = sc.nextDouble(); b = sc.nextDouble(); c = sc.nextDouble();
			double trapezea = ((a +b)*c)/2;
			System.out.println(trapezea);
			
		}
		else if (figure.equals("square")) {
			System.out.println("What is the side b of the square");
			b = sc.nextDouble();
			double squarea = Math.pow(b,2);
			System.out.println(squarea);
		}
		else if (figure.equals("rectangle")) {
			System.out.println("What is the height a of the rectangle");
			a = sc.nextDouble();
			System.out.println("What is the base b of the rectangle");
			b = sc.nextDouble();
			double rectanglea = a * b;
			System.out.println(rectanglea);
		}
		else {
			System.out.println("This operation is not valid");
		}
		sc.close();
	}
}
