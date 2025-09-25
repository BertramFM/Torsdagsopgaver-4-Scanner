import java.util.ArrayList;
import java.util.Scanner;

class GameMenu {
	
	private ArrayList<String> actions = new ArrayList<>();


	public GameMenu(ArrayList<String> actions){

		this.actions = actions;
	}

	public void displayMenu() {

		for (String a : actions){
			System.out.println(a);
		}
	}

	public String promptUser(){
		Scanner sc = new Scanner(System.in);
		System.out.println("Type a number to choose an action");
		displayMenu();
		String choice = sc.nextLine();
		return choice;
	}
}