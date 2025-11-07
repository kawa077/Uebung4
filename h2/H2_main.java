package h2;

public class H2_main {
	public static void main (String[] args) {
		boolean x=true;
		boolean y=false;
		boolean a=true;
		boolean b=false;
		boolean c=true;
		int input=10;
		
		switch(input) {
		case 0:
			x=false;
			y=false;
			break;
		case 1:
			x=false;
			y=true;
			break;
		case 10:
			
			x=true;
			y=false;
			break;
		case 11:
			x=true;
			y=true;
			a=true;
			break;
			default:
			
		}
		
		if (x && y) {
			a=true;
		} else {
			a=false;	
		}
		if (x || y) {
			b=true;
		} else {
			b=false;
		}
		if(x && y) {
			c=false;
			if (x && y==false) {
				c=true;
				if (x==false && y) {
					c=false;
					if (x==false && y== false) {
						c=true;
					}
				}
			}
		}
		System.out.println(x);
		System.out.println(y);
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
	}
}
