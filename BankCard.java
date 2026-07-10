
public class BankCard extends Card {
	private int expYear;
	public BankCard(String name,int expYear) {
		super(name);
		this.expYear=expYear;
	}
	public void replace(int year) {
		if(year<this.expYear) {
			System.out.println("Your card has not expired.");
		}else {
			this.expYear=year+1;
		}
	}
	public void getInfo() {
		System.out.println("<BANK CARD INFO>");
		System.out.println("Name:"+getName());
		System.out.println("Expire year:"+expYear);
	}

}
