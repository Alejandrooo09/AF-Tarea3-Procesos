package tarea3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Padre {

	public static void main(String[] args) {
		try (BufferedReader lector = new BufferedReader(new InputStreamReader(System.in))) {
			System.out.println("Introduce la fecha de inicio de prácticas (dd/mm/yyyy):");
			String fechaPedida = lector.readLine().trim();
			// Validacion
			if (!fechaPedida.matches("\\d{2}/\\d{2}/\\d{4}")) {
				System.out.println("❌ Formato incorrecto. Asegúrate de que la fecha esté en formato dd/mm/yyyy.");
				return;
			}

			ProcessBuilder p = new ProcessBuilder("java", "-cp", "bin", "tarea3.Hijo", fechaPedida);
			// p.directory(new File("."));
			Process proceso = p.start();
			BufferedReader bw = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
			// leer la linea
			String resultado = bw.readLine();
			int estado = proceso.waitFor();
			if (estado == 0 && resultado != null) {
				System.out.println("faltan " + resultado + "dias para ir a las practicas ");
			} else {
				System.out.println("ERROR,el proceso termino con codigo " + estado);
			}

		} catch (Exception e) {
		}
	}
}
