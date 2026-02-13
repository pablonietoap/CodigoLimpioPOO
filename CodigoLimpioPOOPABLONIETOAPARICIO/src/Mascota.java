import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Mascota {

	// REGLA: Prefijos de miembros (Regla del PDF)
	// Aplicación: No usamos prefijos como "m_id" o "m_nombre" ya que no es
	// necesario y no es buena práctica.
	// Beneficio: El código es más limpio, sencillo y claro.
	private int id;
	private String nombre;
	private String especie;
	private int edad;
	private boolean vacunada;
	private int mesesDesdeRevision;

	public void pedirDatos(int id) {

		BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));

		this.id = id;

		boolean datosOK = false;

		while (!datosOK) {
			try {
				System.out.print("Introduce el nombre de la mascota: ");
				nombre = lector.readLine();

				do {
					System.out.print("Introduce la especie (Perro/Gato/Conejo/Otro): ");
					especie = lector.readLine();
					if (!especie.equalsIgnoreCase("Perro") && !especie.equalsIgnoreCase("Gato")
							&& !especie.equalsIgnoreCase("Conejo") && !especie.equalsIgnoreCase("Otro")) {
						System.out.println("Especie no válida. Debe ser Perro, Gato, Conejo u Otro.");
					}
				} while (!especie.equalsIgnoreCase("Perro") && !especie.equalsIgnoreCase("Gato")
						&& !especie.equalsIgnoreCase("Conejo") && !especie.equalsIgnoreCase("Otro"));

				do {
					System.out.print("Introduce la edad: ");
					edad = Integer.parseInt(lector.readLine());

					if (edad < 0 || edad > 20)
						System.out.println("La edad no puede ser negativa y superior a 20.");
				} while (edad < 0 || edad > 20);

				System.out.print("¿Está vacunada? (S/N): ");
				vacunada = lector.readLine().equalsIgnoreCase("S");

				do {
					System.out.print("Meses desde la última revisión: ");
					mesesDesdeRevision = Integer.parseInt(lector.readLine());
					if (mesesDesdeRevision < 0)
						System.out.println("No puede ser negativo.");
				} while (mesesDesdeRevision < 0);

				datosOK = true;

			} catch (Exception e) {
				System.out.println("Has introducido algún dato incorrecto.");
			}
		}
	}

	public boolean estaVacunada() {
		return vacunada;
	}

	public boolean necesitaRevision() {
		return mesesDesdeRevision > 12;
	}

	public void mostrarDatos() {

		System.out.println("MASCOTA " + id);
		System.out.println("\tNombre: " + nombre);
		System.out.println("\tEspecie: " + especie);
		System.out.println("\tEdad: " + edad);
		System.out.println("\tVacunada: " + vacunada);
		System.out.println("\tMeses desde la última revisión: " + mesesDesdeRevision);
	}

	public int getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getEspecie() {
		return especie;
	}
}
