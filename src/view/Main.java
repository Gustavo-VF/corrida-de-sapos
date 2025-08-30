package view;

import controller.threadCorrida;

public class Main {

	public static void main(String[] args) {

		Thread c1 = new threadCorrida(1);
		Thread c2 = new threadCorrida(2);
		Thread c3 = new threadCorrida(3);
		Thread c4 = new threadCorrida(4);
		Thread c5 = new threadCorrida(5);

		c1.start();
		c2.start();
		c3.start();
		c4.start();
		c5.start();
	}
	
}
