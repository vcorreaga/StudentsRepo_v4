package studentsrepo.usecases;

import java.util.Scanner;
import studentsrepo.models.Login;

public class LoginUseCase {
    private Login admin;
    private Login estudiante;
    private final Scanner sc = new Scanner(System.in);

    public void registrarUsuario(String rol) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Correo (debe ser @cesde.net): ");
        String correo = sc.nextLine();
        System.out.print("Contraseña (máx 6 caracteres): ");
        String contrasena = sc.nextLine();

        if (!correo.toLowerCase().endsWith("@cesde.net")) {
            System.out.println("El correo debe terminar en @cesde.net");
            return;
        }
        if (contrasena.length() > 6) {
            System.out.println("La contraseña no puede tener más de 6 caracteres.");
            return;
        }

        Login nuevo = new Login(nombre, correo, contrasena, rol.toUpperCase());

        if (rol.equalsIgnoreCase("admin")) {
            admin = nuevo;
            System.out.println("Administrador registrado.");
        } else {
            estudiante = nuevo;
            System.out.println("Estudiante registrado.");
        }
    }

    public Login iniciarSesion() {
        System.out.print("Correo: ");
        String correo = sc.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = sc.nextLine();

        if (admin != null && correo.equals(admin.getCorreo()) && contrasena.equals(admin.getContrasena())) {
            System.out.println("Bienvenido Administrador.");
            return admin;
        } else if (estudiante != null && correo.equals(estudiante.getCorreo()) && contrasena.equals(estudiante.getContrasena())) {
            System.out.println("Bienvenido Estudiante.");
            return estudiante;
        } else {
            System.out.println("Credenciales incorrectas.");
            return null;
        }
    }
}
