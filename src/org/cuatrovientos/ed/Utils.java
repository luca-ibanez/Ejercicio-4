package org.cuatrovientos.ed;

import java.util.Scanner;

public class Utils {
	
	public static void show_menu() {
		Scanner scan = new Scanner(System.in);
		System.out.println("****Welcome****");
		System.out.println("0: Salir.");
		System.out.println("1: Añadir.");
		System.out.println("2: Borrar.");
		System.out.println("3: Mostrar total.");
		
		return Integer.parseInt(scan.nextLine());
	}
	
	public static void state_machine(int opt, Invoice factura) {
		switch(opt) {
		case 1: {
			// Añadir producto
			break;
			
		}
		case 2: {
			// Eliminar
			break;
		}
		case 3: {
			// mostrar todos
			break;
		}
	}
}
}