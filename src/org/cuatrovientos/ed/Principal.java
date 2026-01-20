package org.cuatrovientos.ed;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int option = 0;
		Scanner scan = new Scanner(System.in);
		Invoice factura = new Invoice("Ander");
		do {
			
			// Show menu
			option = Utils.show_menu();
			// State machine
			Utils.state_machine(option, factura);
			
			
		}while(option != 0);
	}

}
