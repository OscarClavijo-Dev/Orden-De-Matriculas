package co.uptc.edu.gui;

import co.uptc.edu.negocio.Aspirante;
import co.uptc.edu.negocio.Programa;
import java.util.Scanner;


public class Principal {

	private static Scanner sc = new Scanner(System.in);
    private static Aspirante aspirante = null;
    private static Programa programa = null;
	
    
    // Muestra el menú principal y procesa las acciones del usuario.
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int opcion;
        
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        *** BIENVENIDO A LA UPTC ***");
        System.out.println("  Universidad Pedagógica y Tecnológica de Colombia");
        System.out.println("═══════════════════════════════════════════════════════════\n");
        
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch (opcion) {
                case 1:
                    registrarAspirante();
                    break;
                case 2:
                    registrarPrograma();
                    break;
                case 3:
                    imprimirOrdenMatricula();
                    break;
                case 4:
                    System.out.println("\n¡Gracias por usar el sistema de matrículas UPTC!");
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("\n Opción inválida. Por favor intente nuevamente.\n");
            }
        } while (opcion != 4);
        
        sc.close();
    }
	
	
	//Menu principal del sistema
	
	private static void mostrarMenu() {
		// TODO Auto-generated method stub
		System.out.println("\n*********************************************************");
        System.out.println("*          SISTEMA DE MATRÍCULA - MENÚ PRINCIPAL         *");
        System.out.println("***********************************************************");
        System.out.println("  1. Registrar Aspirante");
        System.out.println("  2. Registrar Programa");
        System.out.println("  3. Imprimir Orden de Matrícula");
        System.out.println("  4. Salir");
        System.out.println("────────────────────────────────────────────────────────");
        System.out.print("Seleccione una opción: ");
	}

	private static void registrarAspirante() {
		// TODO Auto-generated method stub
		
		System.out.println("\n**********************************************************");
        System.out.println("*          REGISTRO DE ASPIRANTE                       **");
        System.out.println("*************************************************************\n");
        
        String tipoDocumento;
        do {
            System.out.print("Tipo de Documento (RC/TI/CC/CE/PA/PEP): ");
            tipoDocumento = sc.nextLine().toUpperCase();
            if (!tipoDocumento.matches("RC|TI|CC|CE|PA|PEP")) {
                System.out.println(" Tipo de documento inválido. Intente nuevamente.");
            }
        } while (!tipoDocumento.matches("RC|TI|CC|CE|PA|PEP"));
        
        System.out.print("Número de Documento: ");
        String numeroDocumento = sc.nextLine();
        
        System.out.print("Nombres: ");
        String nombres = sc.nextLine();
        
        System.out.print("Apellidos: ");
        String apellidos = sc.nextLine();
        
        System.out.print("Número de teléfono: ");
        String telefono = sc.nextLine();
        
        System.out.print("Dirección: ");
        String direccion = sc.nextLine();
        
        aspirante = new Aspirante(tipoDocumento, numeroDocumento, nombres, 
                                   apellidos, telefono, direccion);
        
        System.out.println("\n✓ Aspirante registrado exitosamente.");
        System.out.println("------------------------------------------------------------");
        aspirante.mostrarInformacionAspirante();
	}
	
	private static void registrarPrograma() {
		// TODO Auto-generated method stub
		System.out.println("\n************************************************************");
        System.out.println("*****           REGISTRO DE PROGRAMA                     ******");
        System.out.println("*************************************************************\n");
        
        System.out.print("Código del Programa: ");
        int codigoPrograma = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Nombre del Programa: ");
        String nombrePrograma = sc.nextLine();
        
        System.out.print("Facultad a la cual pertenece: ");
        String facultad = sc.nextLine();
        
        System.out.print("Valor de Matrícula: $");
        double valorMatricula = sc.nextDouble();
        sc.nextLine();
        
        programa = new Programa(codigoPrograma, nombrePrograma, facultad, valorMatricula);
        
        System.out.println("\n✓ Programa registrado exitosamente.");
        System.out.println("──────────────────────────────────────────────────────");
        programa.mostrarInformacionPrograma();
	}
	
	private static void imprimirOrdenMatricula() {
		// TODO Auto-generated method stub
		System.out.println("\n*********************************************************");
        System.out.println("***         GENERAR ORDEN DE MATRÍCULA                    ***");
        System.out.println("**************************************************************");
        
        if (aspirante == null) {
            System.out.println("\n ERROR: Debe registrar un aspirante primero (Opción 1).");
            return;
        }
        
        if (programa == null) {
            System.out.println("\n ERROR: Debe registrar un programa primero (Opción 2).");
            return;
        }
        
        String ordenMatricula = programa.generarOrdenMatricula(aspirante);
        System.out.println(ordenMatricula);
	}

	

	
}
