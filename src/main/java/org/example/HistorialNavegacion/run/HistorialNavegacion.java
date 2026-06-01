package org.example.HistorialNavegacion.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 */

public class HistorialNavegacion {

	public static void main(String[] args) throws Exception {
		DBServer.start("HistorialNavegacion-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("HistorialNavegacion"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
