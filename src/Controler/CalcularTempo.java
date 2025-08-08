package Controler;

public class CalcularTempo {
	public static void LerVetor(int[] numeros) {
		double TempoInicial = System.nanoTime();
		for (int num: numeros) {
		}
		double TempoFinal = System.nanoTime();
		double TempoTotal = TempoFinal - TempoInicial;
		TempoTotal /= Math.pow(10, 9);
		System.out.println("Tempo com " + numeros.length + " valores = " + TempoTotal + "s.");
	}
}
