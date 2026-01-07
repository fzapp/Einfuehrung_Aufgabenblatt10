package p1;

public class P1_main {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public static Betrag summe(Betrag a, Betrag b) {
		int summeEuro = a.getEuro() + b.getEuro();
		int summeCent = a.getCent() + b.getCent();
		Betrag output = new Betrag(summeEuro, summeCent);
		return output;
	}

}
