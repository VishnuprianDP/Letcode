package inheritance;

 class manager extends employee {

int teamSize;
 manager(String name, int id, int teamSize){
	super(name,id);
	this.teamSize=teamSize;
}
void manageTeam() {
	System.out.println(name+teamSize);
}
public void teamSize() {
	// TODO Auto-generated method stub
	System.out.println(teamSize);
}
}
