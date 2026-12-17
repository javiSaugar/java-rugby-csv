package rugby;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		menu();
	}
	//motrar resultado
	//mostrar nombre  de los estadios con mas que la media ç
	//nostrar pais que mas tantos a marcado junto con los tanto
	//mostrar pais que mas tantos le han marcado
	//Clasificatoria 3 p gnara / 1 empatar / 0 perder
	public static void menuSyso() {
		System.out.println("Menu--------");
		System.out.println("1º Mostrar Resultados");
		System.out.println("2º Mostrar Estadios");
		System.out.println("3º Mostrar Mas Marcador");
		System.out.println("4º Mostrar Mas Marcado");
		System.out.println("5º Clasificación");
		System.out.println("0º Salir");
	}
	public static void menu() {
		int opcion = -1;
		do {
			menuSyso();
			opcion = pideNumero("Introduzca la opcion a seleccionar: ");
			menuSwitch(opcion);
		} while (opcion != 0);
	}
	
	public static void menuSwitch(int opcion) {
		switch (opcion) {
		case 1:
			System.out.println("Opcion 1");
			llamada1();
			break;
		case 2:
			System.out.println("Opcion 2");
			llamada2();
			break;
		case 3:
			System.out.println("Opcion 3");
			llamada3();
			break;
		case 4:
			System.out.println("Opcion 4");
			break;
		case 5:
			System.out.println("Opcion 5");
			llamada5();
			break;
		case 0:
			System.out.println("Saliendo ...");
			break;
		default:
			System.out.println("introduzca un valor valido");
			break;
		}
		
	}
	public static int pideNumero(String mensaje) {
		Scanner teclado = new Scanner(System.in);
		int numero = -1;
		try {
			System.out.println(mensaje);
			numero = teclado.nextInt();
			teclado.nextLine();
		} catch (NumberFormatException e) {
			System.out.println("Error "+e.getMessage());
		}
		return numero;
	}
	
	
	public static void llamada1() {
		ManejadorFicheros mnj = new ManejadorFicheros();
		mnj.muestraPartidos();
	}
	public static void llamada2() {
		ManejadorFicheros mnj = new ManejadorFicheros();
		mnj.estadiosMasMedia();
	}
	
	public static void llamada3() {
		ManejadorFicheros mnj = new ManejadorFicheros();
		mnj.muestraMaximoAnotador();
	}
	public static void llamada4() {
		ManejadorFicheros mnj =new  ManejadorFicheros();
		mnj.muestraMaximoAnotado();
	}
	public static void llamada5() {
		ManejadorFicheros mnj = new ManejadorFicheros();
		mnj.mostrarClasificacion();
	}
}
