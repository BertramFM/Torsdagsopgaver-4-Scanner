class Main {
	
	public static void main(String[] args) {
		Team team1 = new Team("FCK");
		Team team2 = new Team("BIF");
		Team team3 = new Team("FCM");
		Team team4 = new Team("OB");
		Team team5 = new Team("FCN");
		Team team6 = new Team("AGF");
		
		team1.setRank(1);
		team2.setRank(2);
		team3.setRank(3);
		team4.setRank(4);
		team5.setRank(5);
		team6.setRank(6);

		team1.addPlayer("Son");
		team2.addPlayer("Messi");
		team3.addPlayer("Neymar");
		team4.addPlayer("Bissouma");
		team5.addPlayer("Richarlison");
		team6.addPlayer("Kane");

		System.out.println(team1); // When you call the team1, it automatically calls the toString method
		System.out.println(team2);
		System.out.println(team3);
		System.out.println(team4);
		System.out.println(team5);
		System.out.println(team6);


	}
}