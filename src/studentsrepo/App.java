package studentsrepo;

import java.util.Scanner;
import studentsrepo.models.Login;
import studentsrepo.usecases.LoginUseCase;
import studentsrepo.controllers.RepositorioController;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LoginUseCase loginUC = new LoginUseCase();
        RepositorioController repoC = new RepositorioController();

        int opcion;
        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar Administrador");
            System.out.println("2. Registrar Estudiante");
            System.out.println("3. Iniciar Sesión");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    loginUC.registrarUsuario("admin");
                    break;
                case 2:
                    loginUC.registrarUsuario("estudiante");
                    break;
                case 3:
                    Login u = loginUC.iniciarSesion();
                    if (u != null) {
                        if ("ESTUDIANTE".equals(u.getRol())) {
                            System.out.print("Título del proyecto: ");
                            String titulo = sc.nextLine();
                            System.out.print("Descripción: ");
                            String desc = sc.nextLine();
                            repoC.crearProyecto(titulo, desc, u.getNombre());
                        } else {
                            int opAdmin;
                            do {
                                System.out.println("\n--- MENU ADMIN ---");
                                System.out.println("1. Ver todos los proyectos");
                                System.out.println("2. Aprobar proyecto");
                                System.out.println("3. Rechazar proyecto");
                                System.out.println("4. Ver proyectos aprobados");
                                System.out.println("5. Salir");
                                System.out.print("Opción: ");
                                opAdmin = sc.nextInt();
                                sc.nextLine();

                                switch (opAdmin) {
                                    case 1 -> repoC.listarTodos();
                                    case 2 -> {
                                        repoC.listarTodos();
                                        System.out.print("Índice a aprobar: ");
                                        int iA = sc.nextInt(); sc.nextLine();
                                        repoC.aprobar(iA);
                                    }
                                    case 3 -> {
                                        repoC.listarTodos();
                                        System.out.print("Índice a rechazar: ");
                                        int iR = sc.nextInt(); sc.nextLine();
                                        repoC.rechazar(iR);
                                    }
                                    case 4 -> repoC.listarAprobados();
                                }
                            } while (opAdmin != 5);
                        }
                    }
                    break;
            }
        } while (opcion != 4);

        sc.close();
    }
}
