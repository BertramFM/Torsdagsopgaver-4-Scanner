import java.util.Scanner;

class Main {
	
	public static void main(String[] args){

		Scanner sc = new Scanner(System.in);

		System.out.print("\nPlease type your name: ");

		String name = sc.nextLine();

		System.out.println("\nHello HERO " + name + "\n");

		System.out.print("Please type your age: ");

		int age = sc.nextInt();

		System.out.println("\nYou are " + age + " years old");

		int retirementAge = (67 - age);

		System.out.println("You have " + retirementAge + " years until you can retire\n");
		
	}
}