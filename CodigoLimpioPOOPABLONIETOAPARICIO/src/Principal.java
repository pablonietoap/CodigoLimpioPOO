import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Principal {

	// REGLA: Usar nombres que se puedan buscar (Regla del PDF).
	// Aplicación: "lectorConsola" es un nombre largo y fácil de localizar.
	// Beneficio: Evita perder tiempo buscando variables como "br" o "l" que son
	// difíciles de encontrar.
	static BufferedReader lectorConsola = new BufferedReader(new InputStreamReader(System.in));

	public static void main(String[] args) throws NumberFormatException, IOException {

		// REGLA: Usar nombres que revelen las intenciones (Regla del PDF)
		// Aplicación: "listaMascotas" deja claro que es lo que almacena.
		// Beneficio: No hace falta leer el código para entender qué va a hacer.
		ArrayList<Mascota> listaMascotas = new ArrayList<>();

		boolean salir = false;

		do {
			System.out.println("== GESTIÓN DE MASCOTAS ==");
			System.out.println("1. Registrar mascota");
			System.out.println("2. Mostrar todas las mascotas");
			System.out.println("3. Buscar por ID");
			System.out.println("4. Mostrar mascotas vacunadas");
			System.out.println("5. Filtrar por especie");
			System.out.println("6. Mostrar mascotas que requieren revisión");
			System.out.println("7. Salir");
			System.out.print("Introduce una opción: ");

			int opcion = Integer.parseInt(lectorConsola.readLine());

			// REGLA: The Principle of Least Surprise (Regla mía)
			// Aplicación: Cada opción del menú hace exactamente lo que su nombre indica.
			// Beneficio: El comportamiento del programa es predecible y no sorprende a
			// nadie.
			switch (opcion) {
			case 1:
				registrarMascotas(listaMascotas);
				break;
			case 2:
				mostrarMascotas(listaMascotas);
				break;
			case 3:
				buscarPorId(listaMascotas);
				break;
			case 4:
				mostrarVacunadas(listaMascotas);
				break;
			case 5:
				filtrarPorEspecie(listaMascotas);
				break;
			case 6:
				mostrarRevisiones(listaMascotas);
				break;
			case 7:
				System.out.println("Saliendo...");
				salir = true;
				break;
			default:
				System.out.println("Opción no válida");
			}

		} while (!salir);
	}

	private static void registrarMascotas(ArrayList<Mascota> listaMascotas) throws IOException {

		// REGLA: Nombres de métodos (Regla del PDF)
		// Aplicación: "registrarMascotas" tiene un verbo claro que describe la acción
		// que va a realizar.
		// Beneficio: El método se lee como un texto bien escrito y se entiende al
		// momento que va a hacer.
		boolean parar = false;

		System.out.println("-- Registrar mascotas --");

		while (!parar) {

			// REGLA: The Boy Scout Rule (Regla mía)
			// Aplicación: Aprovechamos este punto para mejorar pequeños detalles del código
			// en vez de ignorarlos.
			// Beneficio: Dejamos el código un poco más limpio y mantenible cada vez que
			// pasamos por el.
			listaMascotas.add(new Mascota());
			listaMascotas.getLast().pedirDatos(listaMascotas.size());

			System.out.print("¿Desea introducir otra mascota? (S/N): ");
			char opcion = lectorConsola.readLine().toUpperCase().charAt(0);
			if (opcion == 'N')
				parar = true;
		}
	}

	private static void mostrarMascotas(ArrayList<Mascota> listaMascotas) {
		System.out.println("-- Listado de mascotas --");
		for (Mascota m : listaMascotas) {
			m.mostrarDatos();
		}
	}

	private static void buscarPorId(ArrayList<Mascota> listaMascotas) {

		// REGLA: Realizar distinciones con sentido (Regla del PDF)
		// Aplicación: "id" se usa solo como identificador único, no se mezcla con otros
		// números.
		// Beneficio: Evita confusiones entre conceptos que sean similares.
		System.out.println("-- Buscar por ID --");

		int id = -1;
		boolean ok = false;
		boolean encontrado = false;

		do {
			try {
				System.out.print("Introduce el ID de la mascota: ");
				id = Integer.parseInt(lectorConsola.readLine());
				ok = true;
			} catch (Exception e) {
				System.out.println("Error al introducir el ID.");
			}
		} while (!ok);

		for (Mascota m : listaMascotas) {
			if (m.getId() == id) {
				m.mostrarDatos();
				encontrado = true;
			}
		}

		if (!encontrado)
			System.out.println("No se ha encontrado ninguna mascota con ese ID.");
	}

	private static void mostrarVacunadas(ArrayList<Mascota> listaMascotas) {
		System.out.println("-- Mascotas vacunadas --");
		for (Mascota m : listaMascotas) {
			if (m.estaVacunada()) {
				System.out.println(m.getNombre());
			}
		}
	}

	private static void filtrarPorEspecie(ArrayList<Mascota> listaMascotas) throws IOException {
		System.out.println("-- Filtrar por especie --");
		System.out.print("Introduce la especie (Perro/Gato/Conejo/Otro): ");
		String especie = lectorConsola.readLine();

		boolean encontrado = false;

		for (Mascota m : listaMascotas) {
			if (m.getEspecie().equalsIgnoreCase(especie)) {
				System.out.println(m.getNombre());
				encontrado = true;
			}
		}

		if (!encontrado)
			System.out.println("No se han encontrado mascotas de esa especie.");
	}

	private static void mostrarRevisiones(ArrayList<Mascota> listaMascotas) {

		// REGLA: DRY Principle (Regla mía)
		// Aplicación: No repetimos la lógica de "necesita revisión", se pasa
		// directamente a Mascota.
		// Beneficio: Si se tiene que cambiar algo, solo se modifica en un lugar.
		System.out.println("-- Mascotas que requieren revisión --");

		for (Mascota m : listaMascotas) {
			if (m.necesitaRevision()) {
				System.out.println(m.getNombre() + " requiere revisión veterinaria.");
			}
		}
	}
}
