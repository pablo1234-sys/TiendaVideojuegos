package es.studium.hibernate;

import jakarta.persistence.Column;
//Para las anotaciones tenemos que hacer las siguientes importaciones:
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity  //	Indica que la clase representa una entidad persistente.
@Table(name="videojuegos") //Especifamos la tabla asociada a la clase.
public class Videojuegos {
	
	//Declaramos los atributos como privados para poder hacer uso de la encapsulación y solo acceder o modificarlos 
	//mediante los getters o setters correspondientes.
	
	@Id // Identifico el atributo que representa la clave primaria (idVideojuego).
	@GeneratedValue(strategy=GenerationType.IDENTITY) //@GeneratedValue indica que el identificador se genera automaticamente (es decir, idVideojuego).
	@Column(name="idVideojuego")					  //@Column especifica la columna asociada a un atributo. En este caso, el atributo idVideojuego esta asociado a la columna idVideojuego.
	private int idVideojuego;						  //GenerationType.IDENTITY indica que la base de datos se encarga de generar el identificador mediante AUTO_INCREMENT. 
	
	@Column (name="titulo")
	private String titulo;
	
	@Column (name="plataforma")
	private String plataforma;
	
	@Column (name="precio")
	private double precio;
	
	//Constructor vacío. Hibernate lo necesita para instanciar los objetos.
	public Videojuegos () { 
		
	}
	//Constructor parametrizado sin ID. Permite crear objetos sin indicar su identificador, ya que MYSQL lo genera automáticamente.
	public Videojuegos(String titulo, String plataforma, double precio) {
		this.titulo=titulo;
		this.plataforma=plataforma;
		this.precio=precio;	
	}
	//Generamos getters y setters:
	public String getTitulo () {
		return titulo;
	}
	public String getPlataforma() {
		return plataforma;
	}
	public double getPrecio() {
		return precio;
	}
	public int getIdVideojuego() {
		return idVideojuego;
	}
	
	
	public void setTitulo(String titulo) {
		this.titulo=titulo;
	}
	public void setPlataforma (String plataforma) {
		this.plataforma=plataforma;
	}
	public void setPrecio(double precio) {
		this.precio=precio;
	}
	public void setIdVideojuego (int idVideojuego) {
		this.idVideojuego=idVideojuego;
	}
	
	

}


