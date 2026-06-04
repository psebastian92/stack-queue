package QueueStack;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Ejemplo educativo de estructura de datos Queue (Cola).
 * Concepto clave: FIFO (First In, First Out - Primero en entrar, Primero en salir).
 * Caso práctico: Fila de reproducción de canciones (Lista de espera).
 */
public class QueueEjemplo {

	public static void main(String[] args) {
		
		// NOTA PARA ALUMNOS: Queue es una interfaz en Java. No podemos hacer 'new Queue()'.
		// Usamos la clase 'LinkedList' que implementa los comportamientos de una cola.
		Queue<String> filaReproduccion = ingresarCanciones();
		
		System.out.println("--- INICIO DEL REPRODUCTOR ---");
		
		// 1. Mostramos la canción que está al frente (la que está sonando o por sonar).
		verCancionActual(filaReproduccion);
		
		System.out.println("\n--- SIMULANDO CLIC EN 'SIGUIENTE CANCIÓN' ---");
		
		// 2. Modificamos la cola pasándola como argumento.
		// Al igual que con el Stack, se pasa por referencia. Modifica la cola del main directamente.
		reproducirSiguiente(filaReproduccion);
		
		System.out.println("\n--- ESTADO DE LA FILA TRAS EL CAMBIO ---");
		
		// 3. Comprobamos que el frente cambió a la siguiente canción que estaba esperando.
		verCancionActual(filaReproduccion);
	}

	/**
	 * Elimina y reproduce la canción al frente de la cola utilizando .poll()
	 * EXPLICACIÓN ALUMNOS: Es 'void' por el paso por referencia. 
	 * Modifica el objeto original en memoria de forma directa.
	 */
	private static void reproducirSiguiente(Queue<String> colaIngresada) {
		
		// Mostramos la cola completa antes de alterar su contenido
		System.out.println("Fila de reproducción antes de cambiar: " + colaIngresada);
		
		// .poll() cumple doble función: remueve el elemento del frente y a la vez lo devuelve.
		// NOTA: Si la cola estuviera vacía, .poll() devuelve 'null' sin romper el programa.
		String cancionFinalizada = colaIngresada.poll();
		
		System.out.println("Terminó de sonar y sale de la fila: " + cancionFinalizada);
		
		// La cola ahora tiene una canción menos y el frente se desplazó a la siguiente
		System.out.println("Nueva fila de reproducción: " + colaIngresada);
	}

	/**
	 * Examina el frente de la cola utilizando .peek() sin alterar la estructura.
	 */
	private static void verCancionActual(Queue<String> cola) {
		// .peek() inspecciona el frente (la canción más antigua agregada que sigue esperando)
		String cancionActual = cola.peek();
		
		System.out.println("Canción actual en el frente: " + cancionActual);
	}

	/**
	 * Inicializa la cola agregando elementos mediante .add()
	 * REPRESENTACIÓN EN MEMORIA (De izquierda a derecha):
	 * [Frente 🎧] "Cancion_A.mp3" -> "Cancion_B.mp3" -> [Final 🔽] "Cancion_C.mp3"
	 */
	private static Queue<String> ingresarCanciones() {
		Queue<String> cola = new LinkedList<>();
		
		// .add() inserta elementos siempre al final (cola) de la estructura.
		cola.add("Bohemian Rhapsody - Queen");      // Primero en entrar (Frente)
		cola.add("Billie Jean - Michael Jackson");
		cola.add("Stayin' Alive - Bee Gees");       // Último en entrar (Final)
		
		return cola;
	}
}
