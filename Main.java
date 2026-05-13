import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        AlumnoDAO alumnoDAO = new AlumnoDAO();
        NotaDAO notaDAO = new NotaDAO();

        int opcion;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Ingreso de Alumnos");
            System.out.println("2. Ingreso de Notas");
            System.out.println("3. Eliminar Alumnos");
            System.out.println("4. Actualizar datos y notas de alumnos");
            System.out.println("5. Buscar alumnos por Carnet o por Nombre");
            System.out.println("6. Obtener Promedios");
            System.out.println("7. Listar Alumnos");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("\nIngrese carnet:");
                    String carnet = entrada.nextLine();

                    System.out.println("Ingrese nombres:");
                    String nombres = entrada.nextLine();

                    System.out.println("Ingrese apellidos:");
                    String apellidos = entrada.nextLine();

                    System.out.println("Ingrese seccion A o B:");
                    String seccion = entrada.nextLine();

                    Alumno alumno = new Alumno(carnet, nombres, apellidos, seccion);
                    alumnoDAO.ingresarAlumno(alumno);
                    break;

                case 2:
                    System.out.println("\nIngrese carnet del alumno:");
                    String carnetNota = entrada.nextLine();

                    System.out.println("Ingrese nota 1:");
                    double nota1 = entrada.nextDouble();

                    System.out.println("Ingrese nota 2:");
                    double nota2 = entrada.nextDouble();

                    System.out.println("Ingrese nota 3:");
                    double nota3 = entrada.nextDouble();
                    entrada.nextLine();

                    Nota nota = new Nota(carnetNota, nota1, nota2, nota3);
                    notaDAO.ingresarNota(nota);
                    break;

                case 3:
                    System.out.println("\nIngrese carnet del alumno a eliminar:");
                    String carnetEliminar = entrada.nextLine();

                    System.out.println("¿Esta seguro de eliminar este alumno? S/N");
                    String confirmar = entrada.nextLine();

                    if (confirmar.equalsIgnoreCase("S")) {
                        alumnoDAO.eliminarAlumno(carnetEliminar);
                    } else {
                        System.out.println("Eliminacion cancelada.");
                    }
                    break;

                case 4:
                    System.out.println("\nIngrese carnet del alumno a actualizar:");
                    String carnetActualizar = entrada.nextLine();

                    System.out.println("Ingrese nuevos nombres:");
                    String nuevosNombres = entrada.nextLine();

                    System.out.println("Ingrese nuevos apellidos:");
                    String nuevosApellidos = entrada.nextLine();

                    System.out.println("Ingrese nueva seccion:");
                    String nuevaSeccion = entrada.nextLine();

                    alumnoDAO.actualizarAlumno(carnetActualizar, nuevosNombres, nuevosApellidos, nuevaSeccion);

                    System.out.println("Ingrese nueva nota 1:");
                    double nuevaNota1 = entrada.nextDouble();

                    System.out.println("Ingrese nueva nota 2:");
                    double nuevaNota2 = entrada.nextDouble();

                    System.out.println("Ingrese nueva nota 3:");
                    double nuevaNota3 = entrada.nextDouble();
                    entrada.nextLine();

                    notaDAO.actualizarNotas(carnetActualizar, nuevaNota1, nuevaNota2, nuevaNota3);
                    break;

                case 5:
                    System.out.println("\nIngrese carnet, nombre o apellido a buscar:");
                    String datoBuscar = entrada.nextLine();

                    alumnoDAO.buscarAlumno(datoBuscar);
                    break;

                case 6:
                    notaDAO.obtenerPromedios();
                    break;

                case 7:
                    System.out.println("\nIngrese seccion que desea listar A o B:");
                    String seccionListar = entrada.nextLine();

                    alumnoDAO.listarAlumnos(seccionListar);
                    break;

                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 8);

        entrada.close();
    }
}