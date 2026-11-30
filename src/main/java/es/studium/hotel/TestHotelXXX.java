package es.studium.hotel;


public class TestHotelXXX
{
	private static final String[] CAMPOS = { "idCliente", "nombre", "apellidos", "email", "dni", "clave" };

	private static void mostrarCliente(int id)
	{
		StringBuilder sb = new StringBuilder();
		for (String campo : CAMPOS)
		{
			sb.append(ClientePersistenciaXXX.leerCliente(id, campo)).append(" | ");
		}
		System.out.println(sb);
	}

	public static void main(String[] args)
	{
		System.out.println("=== CREAR 3 CLIENTES ===");
		int id1 = ClientePersistenciaXXX.crearCliente("Manuela", "De la Fuente", "manueladelafuentevazquez1977@gmailcom",
				"12345678A", "clave1");
		int id2 = ClientePersistenciaXXX.crearCliente("Lucía", "Fernández Ruiz", "lucia.fernandez@ejemplo.com",
				"23456789B", "clave2");
		int id3 = ClientePersistenciaXXX.crearCliente("Carlos", "Gómez Pérez", "carlos.gomez@ejemplo.com",
				"34567890C", "clave3");
		System.out.println("Ids generados: " + id1 + ", " + id2 + ", " + id3);

		System.out.println("\n=== LEER CLIENTES ===");
		mostrarCliente(id1);
		mostrarCliente(id2);
		mostrarCliente(id3);

		System.out.println("\n=== ACTUALIZAR ===");
		boolean actualizado = ClientePersistenciaXXX.actualizarCliente(id2, "email", "lucia.nuevo@ejemplo.com");
		System.out.println("¿Email actualizado? " + actualizado);
		System.out.println("Nuevo email: " + ClientePersistenciaXXX.leerCliente(id2, "email"));

		System.out.println("\n=== ELIMINAR ===");
		boolean eliminado = ClientePersistenciaXXX.eliminarCliente(id3);
		System.out.println("¿Cliente " + id3 + " eliminado? " + eliminado);
		System.out.println("Lectura tras eliminar (debe ser null): " + ClientePersistenciaXXX.leerCliente(id3, "nombre"));

		System.out.println("\n=== ESTADO FINAL ===");
		mostrarCliente(id1);
		mostrarCliente(id2);
	}
}