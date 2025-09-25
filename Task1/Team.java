import java.util.ArrayList;

class Team {
	
	private ArrayList<String> playerName = new ArrayList<>();
	private String teamName;
	private int rank;



	public Team(String teamName) {
		this.teamName = teamName;
	}

	public void setRank(int rank){
		this.rank = rank;
	}

	public void addPlayer(String name){
		playerName.add(name);
	}


	@Override
	public String toString(){
		StringBuilder pL = new StringBuilder();
		pL.append("Hold: ").append(this.teamName)
			.append(" Rang: ").append(this.rank)
				.append("\nSpillere:\n");

		for (String players : playerName){
			pL.append(players).append("\n");
		}


		return pL.toString();
	}

}