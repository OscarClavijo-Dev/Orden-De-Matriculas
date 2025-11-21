package co.uptc.edu.negocio;


public class Aspirante {

	// Atributos de la clase
	
	private String tipoDocumento;
	private String numeroDocumento;
	private String nombreApellidos;
	private String telefono;
	private String direccion;
	
	
	// Getters and Setters
	
	
	public String getTipoDocumento() {
		return tipoDocumento;
	}
	public void setTipoDocumento(String tipoDocumento) {
		if (tipoDocumento.equals("CC") || tipoDocumento.equals("TI") || tipoDocumento.equals("CE")) {
			this.tipoDocumento = tipoDocumento;
		}else {
			throw new IllegalArgumentException("Tipo de documento no válido. Solo se permite: CC, TI, CE");
		}
		
	}
	
	public String getNumeroDocumento() {
	    return numeroDocumento;
	}
	
	public void setNumeroDocumento(String numeroDocumento) {
	    this.numeroDocumento = numeroDocumento;
	}
	
	public String getNombreApellidos() {
		return nombreApellidos;
	}
	public void setNombreApellidos(String nombreApellidos) {
		if (nombreApellidos == null || nombreApellidos.isBlank()) {
			throw new IllegalArgumentException("el nombre y apellido no pueden estar vacios");
		}
		this.nombreApellidos = nombreApellidos.toUpperCase();
	}
	
	public String getTelefono() {
	    return telefono;
	}

	public void setTelefono(String telefono) {
	    this.telefono = telefono;
	}
	
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	
	
	
	// Constructor
	
	public Aspirante(String tipoDocumento, String numeroDocumento, String nombres, String apellidos, String telefono, String direccion) {
	    setTipoDocumento(tipoDocumento);
	    setNumeroDocumento(numeroDocumento);
	    setNombreApellidos(nombres + " " + apellidos);
	    setTelefono(telefono);
	    setDireccion(direccion);
	}
	
	
	
	
	// metodos
	
	
	 public String getNombreCompleto() {
	        return (nombreApellidos).toUpperCase();
	    }
	    
	    // Método para validar tipo de documento (solo CC, TI, CE para matrícula)
	 
	    public boolean validarTipoDocumento() {
	        return tipoDocumento.equals("CC") || tipoDocumento.equals("TI") || tipoDocumento.equals("CE");
	    }
	
	public void mostrarInformacionAspirante() {
		
		System.out.println("Tipo de Documento: " + tipoDocumento);
		System.out.println("Número de Documento: " + numeroDocumento);
		System.out.println("Nombres y Apellidos del Aspirante: " + nombreApellidos);
		System.out.println("Número de Telefono del Aspirante: " + telefono);
		System.out.println("Dirección del Aspirante: " + direccion);
		
		
	}
	
	
	
	
	
}
