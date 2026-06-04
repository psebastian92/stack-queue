package QueueStack;

import java.util.Stack;

/**
 * Ejemplo educativo de estructura de datos Stack (Pila).
 * Concepto clave: LIFO (Last In, First Out - Último en entrar, Primero en salir).
 * Caso práctico: Historial de navegación web (Botón "Atrás").
 */
public class StackEjemplo {

	public static void main(String[] args) {
		
		// 1. Se crea la pila en memoria y se reciben los datos iniciales.
		Stack<String> pilaWeb = ingresarSitioWeb();
		
		System.out.println("--- INICIO DEL PROGRAMA ---");
		
		// 2. Mostramos el elemento que está arriba del todo (Tope).
		verUltimoSitioWeb(pilaWeb);
		
		System.out.println("\n--- SIMULANDO CLIC EN BOTÓN 'ATRÁS' ---");
		
		// 3. Modificamos la pila pasándola como argumento.
		// NOTA PARA ALUMNOS: Pasamos "pilaWeb" por referencia. El método modificará 
		// este objeto directamente en la memoria, afectando a esta estructura local del main.
		quitarUltimoSitioWeb(pilaWeb);
		
		System.out.println("\n--- ESTADO FINAL ---");
		
		// 4. Comprobamos que el tope cambió automáticamente en el main tras el paso por referencia.
		verUltimoSitioWeb(pilaWeb);
	}

	/**
	 * Elimina el elemento del tope de la pila utilizando .pop()
	 * EXPLICACIÓN ALUMNOS: Es de tipo 'void' porque en Java las colecciones se pasan 
	 * por referencia (dirección de memoria). No hace falta retornar el objeto modificado; 
	 * los cambios impactan directamente a la pila del main.
	 */
	private static void quitarUltimoSitioWeb(Stack<String> pilaIngresada) {
		
		// Mostramos la pila completa antes de alterar su contenido
		System.out.println("Pila completa antes de eliminar: " + pilaIngresada);
		
		// .pop() cumple doble función: remueve el elemento del tope y a la vez lo devuelve
		String elementoEliminado = pilaIngresada.pop();
		
		System.out.println("Elemento eliminado (salió del tope): " + elementoEliminado);
		
		// La pila ahora tiene un elemento menos y el tope bajó al siguiente
		System.out.println("Nueva estructura de la pila: " + pilaIngresada);
	}

	/**
	 * Examina el tope de la pila utilizando .peek() sin alterar la estructura.
	 */
	private static void verUltimoSitioWeb(Stack<String> pilaWeb) {
		// .peek() inspecciona el tope (último elemento insertado) sin removerlo
		String ultimoSitioWeb = pilaWeb.peek();
		
		System.out.println("Sitio actual en el tope: " + ultimoSitioWeb);
	}

	/**
	 * Inicializa la pila agregando elementos mediante .push()
	 * REPRESENTACIÓN EN MEMORIA (De abajo hacia arriba):
	 * [Tope 🔝]  ://tiktok.com    (Último en entrar)
	 * [Medio ]  ://instagram.com
	 * [Fondo 🔽] ://google.com    (Primero en entrar)
	 */
	private static Stack<String> ingresarSitioWeb() {
		Stack<String> pila = new Stack<>();
		
		// .push() inserta elementos apilándolos uno encima del otro
		pila.push("://google.com");
		pila.push("://instagram.com");
		pila.push("://tiktok.com");
		
		return pila;
	}
}
