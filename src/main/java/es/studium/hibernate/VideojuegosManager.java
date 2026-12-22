package es.studium.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class VideojuegosManager {
	// Utilizamos static para compartir una única fábrica de sesiones 
	//y acceder a ella sin necesidad de crear un objeto de VideojuegosManager.
    //La idea es crear una única SessionFactory y reutilizarla para todas 
	//nuestras operaciones CRUD, evitando crear una nueva fábrica innecesariamente.
	private static SessionFactory sessionFactory;
	private static Session getSession() {
		if (sessionFactory==null) { //asi nos aseguramos que no haya ninguna fabrica de sesiones previamente.
			// Creamos un objeto Configuration, cargamos la configuración del archivo
			// hibernate.cfg.xml y construimos la fábrica que nos permitirá abrir sesiones.
			sessionFactory=new Configuration().configure().buildSessionFactory(); 
			
		
		}
		Session session = sessionFactory.openSession();
		return session;
  }
	
	public static void crear(Videojuegos videojuego) {
			Session session = null; //tenemos que declararlas fuera del try que si no generará error.
			Transaction tx = null; //idem
		
		try {
			session = getSession(); //Creamos la sesion y la abrimos.
			tx =session.beginTransaction(); //Iniciamos la transaccion.
			session.persist(videojuego); //intentamos registrar el objeto para guardarlo en la base de datos creada anteriormente.
			tx.commit(); //Confirmamos los cambios
			System.out.println("Operación realizada con éxito");
		}
		catch (Exception e) { //capturamos las excepciones y deshacemos la transaccion si algo sale mal.
			if (tx!=null &&tx.isActive()==true) {//Comprobamos que hemos conseguido crear la transaccion y que sigue activa. 
				//Si la transaccion no existe o no esta activa, seria absurdo intentar deshacerla y nos daría error. De esta forma lo evito.
			tx.rollback(); //Por ende, deshacemos los cambios no confirmados.
			
			}
			System.out.println("Error: " + e.getMessage()); //Capturo cualquier error así.
		}
		finally { 
			//Cerramos la sesion, independientemente de que la operacion funcione o falle.
			if (session!=null && session.isOpen()==true) { //Igual que antes. Tenemos que verificar que existe una sesión para que no se genere otro error.
				session.close();
			}
		}
	}
	public static void leer() {
		Session session=null;
		try {
			session = getSession(); //como es static, no me hace falta crear un objeto de la clase para usar el metodo.
			//Hacermos la consulta HQL. Tenemos que usar la clase java que representa los datos almacenados en MYSQL (Videojuegos)
			List<Videojuegos> resultado= session.createQuery("FROM Videojuegos" ,Videojuegos.class).list();
			//con createQuery creamos la consulta HQL.
			//Videojuego.class es el tipo de objeto que quiero obtener.
			//list realiza la consulta y devuelve una lista con los objetos recuperados.
		
			//Recorremos la lista:
			for (Videojuegos videojuego:resultado)	{
				System.out.println("Identificador: " + videojuego.getIdVideojuego());
				System.out.println("Titulo: " + videojuego.getTitulo());
				System.out.println("Plataforma: " + videojuego.getPlataforma());
				System.out.println("Precio: " + videojuego.getPrecio());
				
			}
			
		}
		catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		finally {
			if(session!=null && session.isOpen()==true) {
				session.close();
			}
		}
		
	}
	
   public static void actualizar (Videojuegos videojuego) {
	   //Hibernate utiliza el id del objeto para localizar el registro correspondiente y actualizar los datos, por ende
	   //tengo que conocer su identificador. Para eso es este metodo.
	   Session session = null;
	   Transaction tx=null;
	   
	   try { //Igual que los casos anteriores, tenemos que usar un try-catch-finally para tratar las excepciones.
		   session = getSession();
		   tx = session.beginTransaction();
		   //Comprobamos si existe el juego. Para ello, comprobamos que exista un registro con ese id. Si no, existente será igual a null.
		   Videojuegos existente = session.get(Videojuegos.class,videojuego.getIdVideojuego());
		   if (existente!=null) {
			   session.merge(videojuego);   
			   tx.commit();
			   System.out.println("Videojuego actualizado correctamente");
		   }
		   else if (existente==null) {
			   System.out.println("No existe ese videojuego en la base de datos, por lo que no se puede actualizar");
			   tx.rollback();  // Cancelo la transacción iniciada ("tx") porque el videojuego no existe (existente=null)
		   }
		   
	   }
	   catch (Exception e) {
		   if (tx!=null && tx.isActive()==true) {
			   tx.rollback();
			 
		   }
		   System.out.println("Error: " + e.getMessage()); //Pongo fuera el mensaje de error para tambien informar del error si no se ha conseguido iniciar la transaccion.
	   }
	   finally {
		   if (session!=null && session.isOpen()==true) {
			   session.close();
		   }
	   }
   }
   
   public static void eliminar (int idVideojuego) {
	   //Como solo quiero eliminar un videojuego no me hace falta el objeto en sí
	   //si no que con la clave primaria me basta para identificarlo y encontrarlo.
	   Session session = null;
	   Transaction tx = null;
	   
	   try {
		   session=getSession();
		   tx=session.beginTransaction();
		   Videojuegos existente = session.get(Videojuegos.class,idVideojuego);
		   if (existente!=null) {
			   session.remove(existente);
			   tx.commit();
			   System.out.println("Videojuego eliminado correctamente");
		   }
		   else if (existente==null) {
			   System.out.println("No existe ese videojuego, por lo que no se puede borrar");
			   tx.rollback();
		   }
	   }
	   catch (Exception e){
		   if (tx!=null && tx.isActive()==true) {
			   tx.rollback();
		   }
		   System.out.println("Error: " + e.getMessage());
	   }
	   
	   
	   finally {
		   if (session!=null && session.isOpen()) {
			   session.close();
		   }
	   }
		   
	   }
  	
} 
