package es.studium.hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class ClientePersistenciaXXX
{
	private static final String URL = "jdbc:mysql://localhost/hotelXXX";
	private static final String USUARIO = "hotelUser";
	private static final String CLAVE = "Studium2025;";

	private static final List<String> CAMPOS = List.of("nombre", "apellidos", "email", "dni", "clave");
	private static final List<String> CAMPOS_LECTURA = List.of("idCliente", "nombre", "apellidos", "email", "dni",
			"clave");

	private static Connection conectar() throws ClassNotFoundException, SQLException
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(URL, USUARIO, CLAVE);
	}

	public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave)
	{
		int idGenerado = -1;
		String sql = "INSERT INTO clienteXXX (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = conectar();
				PreparedStatement pst = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
		{
			pst.setString(1, nombre);
			pst.setString(2, apellidos);
			pst.setString(3, email);
			pst.setString(4, dni);
			pst.setString(5, clave);
			pst.executeUpdate();
			try (ResultSet claves = pst.getGeneratedKeys())
			{
				if (claves.next())
				{
					idGenerado = claves.getInt(1);
				}
			}
		}
		catch (ClassNotFoundException cnf)
		{
			System.out.println("Driver erróneo " + cnf);
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL " + sqle);
		}
		return idGenerado;
	}

	public static String leerCliente(int idCliente, String campo)
	{
		String valor = null;
		if (!CAMPOS_LECTURA.contains(campo))
		{
			System.out.println("Campo no válido: " + campo);
			return null;
		}
		String sql = "SELECT " + campo + " FROM clienteXXX WHERE idCliente = ?";
		try (Connection con = conectar(); PreparedStatement pst = con.prepareStatement(sql))
		{
			pst.setInt(1, idCliente);
			try (ResultSet rs = pst.executeQuery())
			{
				if (rs.next())
				{
					valor = rs.getString(1);
				}
			}
		}
		catch (ClassNotFoundException cnf)
		{
			System.out.println("Driver erróneo " + cnf);
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL " + sqle);
		}
		return valor;
	}

	public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor)
	{
		boolean actualizado = false;
		if (!CAMPOS.contains(campo))
		{
			System.out.println("Campo no válido: " + campo);
			return false;
		}
		String sql = "UPDATE clienteXXX SET " + campo + " = ? WHERE idCliente = ?";
		try (Connection con = conectar(); PreparedStatement pst = con.prepareStatement(sql))
		{
			pst.setString(1, nuevoValor);
			pst.setInt(2, idCliente);
			actualizado = pst.executeUpdate() > 0;
		}
		catch (ClassNotFoundException cnf)
		{
			System.out.println("Driver erróneo " + cnf);
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL " + sqle);
		}
		return actualizado;
	}

	public static boolean eliminarCliente(int idCliente)
	{
		boolean eliminado = false;
		String sql = "DELETE FROM clienteXXX WHERE idCliente = ?";
		try (Connection con = conectar(); PreparedStatement pst = con.prepareStatement(sql))
		{
			pst.setInt(1, idCliente);
			eliminado = pst.executeUpdate() > 0;
		}
		catch (ClassNotFoundException cnf)
		{
			System.out.println("Driver erróneo " + cnf);
		}
		catch (SQLException sqle)
		{
			System.out.println("Error de SQL " + sqle);
		}
		return eliminado;
	}
}