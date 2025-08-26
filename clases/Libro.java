package clases;

public class Libro {
	
	//atributos
	
	private String titulo;
	private String autor;
	private double precioDeRemplazo;
	

	//constructor
	
	public Libro(String titulo, String autor, double precioDeRemplazo) {
		
		this.titulo = titulo;
		this.autor = autor;
		this.precioDeRemplazo = precioDeRemplazo;
	} 
	
	//Getter y Setter
	
	public String getTitulo() {
		return titulo;
	}
	

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getPrecioDeReemplazo() {
        return precioDeRemplazo;
    }

    public void setPrecioDeReemplazo(double precioDeRemplazo) {
        this.precioDeRemplazo = precioDeRemplazo;
        
    }
   
        
        public String toString() {
            return "Título: " + titulo + ", Autor: " + autor;
        }

}
