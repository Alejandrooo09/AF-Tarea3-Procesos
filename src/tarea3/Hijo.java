package tarea3;

import java.lang.invoke.StringConcatFactory;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class Hijo {

	public static void main(String[] args) {
		try {
			// Comprobar que se ha pasado una fecha como argumento
			if (args.length == 0) {
				System.out.println("No se ha recibido ninguna fecha.");
				System.exit(1);
			}

			// Leer la fecha del argumento
			String fechaTexto = args[0];

			// Crear el formateador para dd/MM/yyyy
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

			// Parsear la fecha del argumento
			LocalDate fechaObjetivo = LocalDate.parse(fechaTexto, formato);

			// Obtener la fecha actual del sistema
			LocalDate fechaActual = LocalDate.now();

			// Calcular los días entre hoy y la fecha objetivo
			long diasRestantes = ChronoUnit.DAYS.between(fechaActual, fechaObjetivo);

			// Evitar números negativos (si la fecha ya pasó)
			if (diasRestantes < 0) {
				diasRestantes = 0;
			}

			// Imprimir el resultado (lo leerá el proceso padre)
			System.out.println(diasRestantes);

			System.exit(0); // finaliza correctamente

		} catch (DateTimeParseException e) {
			System.out.println("Formato de fecha incorrecto. Usa dd/mm/yyyy");
			System.exit(1); // error de formato
		} catch (Exception e) {
			System.out.println("Error inesperado: " + e.getMessage());
			System.exit(1);
		}
	}

}
