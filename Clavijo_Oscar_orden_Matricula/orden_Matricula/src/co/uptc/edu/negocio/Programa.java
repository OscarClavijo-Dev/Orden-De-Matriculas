package co.uptc.edu.negocio;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Programa {

	
	// Atributos
	
	private int codigoPrograma;
	private String nombrePrograma;
	private String facultad;
	private LocalDateTime fechaRegistro;
	private LocalDateTime horaRegistro;
	private double valorMatricula;
    private static int consecutivoSemestre = 1;
	
	
	//Getters and setters
	
	public int getCodigoPrograma() {
		return codigoPrograma;
	}
	public void setCodigoPrograma(int codigoPrograma) {
		this.codigoPrograma = codigoPrograma;
	}
	public String getNombrePrograma() {
		return nombrePrograma;
	}
	public void setNombrePrograma(String nombrePrograma) {
		this.nombrePrograma = nombrePrograma;
	}
	public String getFacultad() {
		return facultad;
	}
	public void setFacultad(String facultad) {
		this.facultad = facultad;
	}
	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public LocalDateTime getHoraRegistro() {
		return horaRegistro;
	}
	public void setHoraRegistro(LocalDateTime horaRegistro) {
		this.horaRegistro = horaRegistro;
	}
	
	public double getValorMatricula() {
        return valorMatricula;
    }
    
    public void setValorMatricula(double valorMatricula) {
        this.valorMatricula = valorMatricula;
    }
	
	
	
	// Constructores
	
	public Programa(int codigoPrograma, String nombrePrograma, String facultad) {
	
		this.codigoPrograma = codigoPrograma;
		this.nombrePrograma = nombrePrograma;
		this.facultad = facultad;
	}
	
	
	
	public Programa(int codigoPrograma, String nombrePrograma, String facultad, double valorMatricula) {
	    setCodigoPrograma(codigoPrograma);
	    setNombrePrograma(nombrePrograma);
	    setFacultad(facultad);
	    setValorMatricula(valorMatricula);
	    this.fechaRegistro = LocalDateTime.now();
	    this.horaRegistro = LocalDateTime.now();
	}
	
	
	// Metodos
	
	// Devuelve la fecha de registro en formato "yyyy-MM-dd HH:mm"
	
	public String getfechaRegistro() {
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		return fechaRegistro.format(formatter);
	}
	
	// Genera un número aleatorio de formulario (de 6 dígitos)
	
	public int generarNumeroFormulario() {
        Random random = new Random();
        return 100000 + random.nextInt(900000);
    }
	
	// Genera un código de estudiante basado en el año, semestre y consecutivo
	
	public String generarCodigoEstudiante() {
        int año = fechaRegistro.getYear();
        int mes = fechaRegistro.getMonthValue();
        int semestre = (mes <= 6) ? 1 : 2;
        String codigo = String.format("%d-%d-%03d", año, semestre, consecutivoSemestre);
        consecutivoSemestre++;
        return codigo;
    }
	
	// Formatea la fecha y hora actual
	
	private String getFechaHoraFormato() {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
	    return fechaRegistro.format(formatter);
	}
	
	

	
	// Genera la orden de matrícula completa en formato de texto
	
    public String generarOrdenMatricula(Aspirante aspirante) {
        if (!aspirante.validarTipoDocumento()) {
            return "ERROR: El tipo de documento no es válido. Solo se aceptan CC, TI o CE para matrícula.";
        }
        
        StringBuilder orden = new StringBuilder();
        
        orden.append("        UNIVERSIDAD PEDAGÓGICA Y TECNOLÓGICA DE COLOMBIA\n");
        orden.append("                    ORDEN DE MATRÍCULA\n");
        orden.append("═══════════════════════════════════════════════════════════════\n\n");
        orden.append("Número de Formulario: ").append(generarNumeroFormulario()).append("\n");
        orden.append("Fecha y Hora: ").append(getFechaHoraFormato()).append("\n\n");
        orden.append("───────────────────────────────────────────────────────────────\n");
        orden.append("                    DATOS DEL ASPIRANTE\n");
        orden.append("───────────────────────────────────────────────────────────────\n");
        orden.append("Tipo de Documento: ").append(aspirante.getTipoDocumento()).append("\n");
        orden.append("Número de Documento: ").append(aspirante.getNumeroDocumento()).append("\n");
        orden.append("Nombres y Apellidos: ").append(aspirante.getNombreCompleto()).append("\n");
        orden.append("Código de Estudiante: ").append(generarCodigoEstudiante()).append("\n\n");
        orden.append("───────────────────────────────────────────────────────────────\n");
        orden.append("                    DATOS DEL PROGRAMA\n");
        orden.append("───────────────────────────────────────────────────────────────\n");
        orden.append("Código del Programa: ").append(codigoPrograma).append("\n");
        orden.append("Nombre del Programa: ").append(nombrePrograma).append("\n");
        orden.append("Facultad: ").append(facultad).append("\n\n");
        orden.append("───────────────────────────────────────────────────────────────\n");
        orden.append("                    VALOR A CANCELAR\n");
        orden.append("───────────────────────────────────────────────────────────────\n");
        orden.append(String.format("Derecho de Matrícula: $%,.2f\n", valorMatricula));
        orden.append("═══════════════════════════════════════════════════════════════\n");
        
        return orden.toString();
    }
	
	
	public void mostrarInformacionPrograma() {
		
		System.out.println("Codigo del programa: " + codigoPrograma);
		System.out.println("Nombre del programa: " + nombrePrograma);
		System.out.println("Facultad a la cual pertenece el programa: " + facultad);
		System.out.println("Fecha registro:" + fechaRegistro);
		System.out.println("Hora de registro: " + horaRegistro);
		System.out.println("Valor de matrícula: $" + String.format("%,.2f", valorMatricula));
		
		
	}
}
	
	 

