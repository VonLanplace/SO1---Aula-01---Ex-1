package View;

import Controler.CalcularTempo;

public class MainMenu {
	public static void main(String[] args) {
		for (int i = 2; i < 5; i++) {
			int[] num = new int[(int) Math.pow(10, i)];
			CalcularTempo.LerVetor(num);
		}
	}
}
