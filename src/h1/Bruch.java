package h1;

public class Bruch {
	public int zaehler;
	public int nenner;
//noch testen: iwelche fälle wie durch null teilen oder wenn das die gleiche zahl ist schauen alles und ob x>y und so gilt

	public Bruch(int zaehler, int nenner) { // wenn man die übergabeparameter genau so nennt klappt das nicht?? vlt
		// muss der konstruktor public sein? // mit scope oder so --->ja (ohne public: standartmäßig package private als nur aus h1 erreichbar)
		this.nenner = nenner;
		this.zaehler = zaehler;
		if(zaehler==0) {
			this.nenner = 1;
		}
		if(nenner==0) {
			System.err.println("man darf nicht durch 0 teilen");
			this.zaehler = 0;
		}
		//WAS IST WENN NENNER NULL IST??? 

	}

	private int ggT(int x, int y) { // man müsste das am besten rekursiv machen
		if(x==0 && y==1) {
			return 1;
		}
		if(x==0 && y==0) {
			return 1;
		}
		if (y == 0) {
			return Math.abs(x);
		}

		return ggT(y, x % y); // !!!!!kann man davon ausgehen das a,b>0 und a>b?
	}

	public void shorten() {

		int ggT = ggT(zaehler, nenner); // mit this. ??
		zaehler = zaehler / ggT;
		nenner = nenner / ggT;
		if(nenner<0 && zaehler<0) {
			nenner = Math.abs(nenner);
			zaehler = Math.abs(zaehler);
		}

	}

	public boolean hasSameValueAs(Bruch b) {
		boolean rückgabe = false;
		this.shorten();
		b.shorten();
		if (Math.abs(this.zaehler) == Math.abs(b.zaehler) && Math.abs(this.nenner) == Math.abs(b.nenner)) {
			if(b.zaehler*b.nenner<0 && this.zaehler*this.nenner<0 || b.zaehler*b.nenner>0 && this.zaehler*this.nenner>0) {
			rückgabe = true;
			}
		} else {
			rückgabe = false;
		}

		return rückgabe;
	}
	// problem ist mit den vorzeichen der brüche erste idee war überall math.abs
				// aber dann würde -1/2 = 1/2 usw
				// für sowas einfach alle fälle aufmalen
				// wichtig das man nicht this == b macht weil das sind ja nur referenzen!

}
