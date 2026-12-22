package es.studium.hibernate;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner (System.in);
		int opcion=-1;
		do {
			try {
				System.out.println("1. Crear videojuego");
				System.out.println("2. Consultar videojuegos");
				System.out.println("3. Actualizar videojuego");
				System.out.println("4. Eliminar videojuego");
				System.out.println("0. Salir");
				System.out.println("Introduce una opción del menú");
				
				opcion=Integer.parseInt(teclado.nextLine()); //Si el usuario introduce letras se produce una NumberFormatException que controlo en el catch.
				
				
				switch (opcion) {
				case 1:
					System.out.println("Dame el titulo del videojuego");
					String titulo=teclado.nextLine();
					System.out.println("Dame la plataforma");
					String plataforma=teclado.nextLine();
					System.out.println("Dame el precio");
					double precio= Double.parseDouble(teclado.nextLine());
					
					
					if (titulo.trim().isEmpty()==false && plataforma.trim().isEmpty()==false && precio>0) { //metemos el trim para eliminar los casos en los que el cliente meta accidentalmente un espacio
						//Si todo esta correcto creamos el objeto:
						Videojuegos videojuego = new Videojuegos(titulo,plataforma,precio);
						VideojuegosManager.crear(videojuego); //Al haber definido los metodos de VideojuegosManager como static, no tengo porque instanciar un objeto de la clase VideojuegosManager para hacer uso de ellos.
					}
					else {
						System.out.println("Los datos que has introducido no son válidos");
					}
					
					break;
				case 2:
					VideojuegosManager.leer();
					break;
				case 3:
					System.out.println("Dame el identificador del videojuego");
					int idVideojuego = Integer.parseInt(teclado.nextLine());
					System.out.println("Dame el titulo nuevo del videojuego");
					String tituloNuevo=teclado.nextLine();
					System.out.println("Dame la plataforma nueva");
					String plataformaNueva=teclado.nextLine();
					System.out.println("Dame el precio nuevo");
					double precioNuevo= Double.parseDouble(teclado.nextLine());
					
					if (idVideojuego>0 && precioNuevo>0 && tituloNuevo.trim().isEmpty()==false && plataformaNueva.trim().isEmpty()==false ) {
						Videojuegos videojuegoActualizado = new Videojuegos(tituloNuevo,plataformaNueva,precioNuevo);
						videojuegoActualizado.setIdVideojuego(idVideojuego);
						VideojuegosManager.actualizar(videojuegoActualizado);
					}
					else {
						System.out.println("Los datos no son validos");
					}
					
					break;
				case 4:
					System.out.println("Dame el identificador del videojuego");
					int idVideojuegoEliminar=Integer.parseInt(teclado.nextLine());
					if (idVideojuegoEliminar>0) {
						VideojuegosManager.eliminar(idVideojuegoEliminar);
					}
					else {
						System.out.println("El identificador no es correcto");
					}
					break;
				case 0:
					break;
				default:
					System.out.println("La opción introducida no existe. Por favor, introduzca una de las anteriores.");
				}
			
			}
				catch (NumberFormatException e) {
					System.out.println("Error: " + e.getMessage());
				}
		}while (opcion!=0);
		
		teclado.close();//Cierro el scanner
		
	}

}
