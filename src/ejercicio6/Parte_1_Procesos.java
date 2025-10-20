package ejercicio6;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Parte_1_Procesos {

	/**
	 * 
	 * @param args
	 * @throws IOException : nos evita errores de entrada y salida
	 * @throws InterruptedException : ocurre cuando un hilo (thread) que está en 
	 * espera o dormido es interrumpido desde otro hilo.
	 * 
	 * no se debe poner las excepciones en el main siempre con try y catch
	 * 
	 */
	public static void main(String[] args) throws IOException, InterruptedException {
		
		/**
		 * Guardamos en la variable os (Sistema Operativo) lo que nos devuelve el System.getProperty,
		 * con os.name nos devuelve el nombre del SO que estamos usando y lo pasa a minúsculas todo 
		 */
		String os = System.getProperty("os.name").toLowerCase();
		
		/**
		 * Utilizamos un if, si el SO es Windows hace una cosa y si es Linux o Mac otra
		 */
		if (os.contains("win")) {
			
			/**
			 * Creamos un "concepto" proceso con ProcessBuilder, como en POO con los constructores,
			 * y en Process guardamos en proceso ya creado y lo iniciamos con .start()
			 */
			ProcessBuilder pbwW = new ProcessBuilder("cmd", "/C", "miScript.bat");
			Process pwW = pbwW.start();
			
			/**
			 * El método getInputStream() devuelve un flujo de entrada desde el proceso
			 * luego se convierte el InputStream en un lector de caracteres
			 * BufferedReader permite leer texto línea por línea de manera eficiente
			 * 
			 */
			BufferedReader reader = new BufferedReader(new InputStreamReader(pwW.getInputStream()));
			String line;
			//Lee una línea del flujo y la guarda en la variable line
			//readLine() devuelve null cuando ya no hay más texto por leer, cuando el proceso termina su salida.
			while ((line = reader.readLine()) != null) {
				//Imprime en la consola cada línea que se ha leído del proceso.
			    System.out.println(line);
			}

			/**
			 * Este flujo contiene los mensajes de error que el proceso externo imprime en su salida de error estándar.
			 */
			BufferedReader errorReader = new BufferedReader(new InputStreamReader(pwW.getErrorStream()));
			while ((line = errorReader.readLine()) != null) {
				//el system.err muestra como un error.
			    System.err.println(line);
			}
			
			/**
			 * hace esperar al proceso padre hasta que termine el proceso hijo
			 */
			pwW.waitFor();
			
			/**
			 * recogemos lo que devuleve el método si es distinto de 0 el proceso no ha terminado o ha habido un error,
			 * si es 0 el proceso ha acabado con éxito
			 */
			int num= pwW.exitValue();
			
			if (num == 0) {
				System.out.println("Proceso terminado");
			}else if(num >0) {
				System.err.println("Proceso no acabado o interrumpido");
			}
					
			
			
			
			
			
			
		}else if (os.contains("nix")||os.contains("nux")||os.contains("mac")) {
			
			ProcessBuilder pbwLM = new ProcessBuilder("sh", "script.sh");
			Process pwLM = pbwLM.start();
			
			pwLM.waitFor();
			
			int num = pwLM.exitValue();
			
			if (num== 0) {
				System.out.println("Proceso terminado");
			}else {
				System.err.println("Proceso no acabado o interrumpido");
			}
		}
		
		
	}
	
}
