public class Main {
	public static void main(String[] args) {
		Lily lp = new LilyPut(3.2, 4.2, "White");
		lp.showMessage();
	}
}

class Flower {
	double petal_length;
	double sepal_length;
	Flower(double p, double s) {
		petal_length = p;
		sepal_length = s;
	}

	void showMessage() {
		System.out.println("This is a flower");
	}
}

class Lily extends Flower {
	Lily(double p, double s) {
		super(p, s);
	}

	void showMessage() {
		System.out.println("Lily: " + this.petal_length + " " + this.sepal_length);
	}
}

class LilyPut extends Lily {
	String color;
	LilyPut(double p, double s, String c) {
		super(p, s);
		color = c;
	}

	void showMessage() {
		System.out.println("LilyPut - petal_length: " + this.petal_length + " sepal_length: " + this.sepal_length + " Color: " + color);
	}
}
