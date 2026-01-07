package p2;

public class String2 implements Editable {
	private String mainString;
	
	String2(String s){
		mainString = s;
	}

	@Override
	public void addPrefix(String a) {
		mainString = a.concat(mainString);
		// TODO Auto-generated method stub
		
	}

	@Override
	public void addPostfix(String s) {
		mainString = mainString.concat(s);
		// TODO Auto-generated method stub
		
	}
	
	public String toString() {
		return mainString;
		
	}
	
	

}
