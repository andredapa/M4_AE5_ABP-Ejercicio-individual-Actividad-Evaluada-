package evaGrupal;

import src.Usuario;

public class ServicioDeRegistro {
	private Notificador notificador;

    public ServicioDeRegistro(Notificador notificador) {
        this.notificador = notificador;
    }

    public void registrar(Usuario usuario) {
       
        System.out.println("Usuario registrado: " + usuario.getNombre());
        
       
        notificador.enviar("Bienvenido a la aplicación, " + usuario.getNombre(), usuario);
    }

}
