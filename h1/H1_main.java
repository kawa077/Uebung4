package h1;

public class H1_main {
	public static void main (String[] args) {
		int zone = 4;
		double price = 2.50;
		
		switch (zone) {
		case 1: 
			price=2.00;
			break;
		case 2:
			price=2.35;
			break;
		case 3:
			price=2.85;
			break;
		case 4:
			price=2.85;
			break;
		case 5:
			price=3.55;
			break;
		default:
			price=4;
				}
		System.out.println("Der Preis liegt bei "+price+"€.");
	}

}
