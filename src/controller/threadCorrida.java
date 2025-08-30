package controller;

public class threadCorrida extends Thread {
	private int corredor;
	private int tamanhoPista = 20;
	private int percorrido = 0;
	private int pulo = 0;

	private static int colocacao = 0;

	public threadCorrida(int _corredor) {
		this.corredor = _corredor;
	}

	public void run() {
		while (percorrido < tamanhoPista) {
			pulo = (int) (Math.random() * 6);
			percorrido += pulo;
			if (percorrido > 20) {
				percorrido = 20;
			}
			try {
				sleep(600);
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println("sapo " + corredor + " pulou " + pulo + "m e percorreu " + percorrido + "m");

		}
		
		colocacao++;
		System.out.println("SAPO" + corredor + " --> " + colocacao + " colocado");

	}

}
