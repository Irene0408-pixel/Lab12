
public class IDCard extends Card{
	private int version=1;
	
	public IDCard(String name,int ID) {
		super(name,ID);
	}
	public void replace() {
		version++;
	}
	public int getID() {
		return super.getID();
	}
	public void getInfo() {
		System.out.println("<ID CARD INFO>");
		super.getInfo();
		System.out.println("Card version:"+version);
	}
	

}
