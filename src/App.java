
public class App {

    public static void main(String[] args) throws Exception {
        System.out.println("Desmostrando encapsulamiento en Java.");

        System.out.println("Constructores.");

        // Constructor vacío.

        // Clase contenedora - nombre x instancia - new (constructor)
        Estudiante st1 = new Estudiante(null, 0, 0);
        System.out.println("Constructor vacío");
        System.out.println("Nombre: " + st1.getName());
        System.out.println("Estado: " + st1.getEstado());
        System.out.println("\n");

        Estudiante st2 = new Estudiante("Ana Garcia", 20, 4.5);
        System.out.println("Constructor con parámetros. ");
        System.out.println("Nombre: " + st2.getName());
        System.out.println("Edad: " + st2.getEdad());
        System.out.println("Promeio: " + st2.getAverage());
        System.out.println("\n");

        /// Constructor completo
        Estudiante st3 = new Estudiante("Aurora Ortiz", 26, 3.5, "Activo",
                120);
        System.out.println("Constructor completo");
        System.out.println("Nombre: " + st3.getName());
        System.out.println("Edad: " + st3.getEdad());
        System.out.println("Promedio: " + st3.getAverage());
        System.out.println("Creditos aprobados: " + st3.getCreditosAprobados());
        System.out.println("Estado: " + st3.getEstado());
        System.out.println("\n");

        // Demostración por el setters con variaciones

        Estudiante estudiante = new Estudiante();
        System.out.println("** Setters con validaciones. **");

        System.out.println("Probando el setter del nombre.");
        estudiante.setName("Emmanuel");
        System.out.println("Nombre establecido: " + estudiante.getName());
        System.out.println("\n");

        System.out.println("Probando el setter de Edad.");
        estudiante.setEdad(44);
        System.out.println("Edad establecida: " + estudiante.getEdad());
        System.out.println("\n");

        System.out.println("Probando el setter de promedio.");
        estudiante.setAverage(2.4);
        System.out.println("Promedio establecido: " + estudiante.getAverage());
        System.out.println("\n");

        // Demostrar estados de calificación
        System.out.println("Estado de calificación - Probando setEstado");
        estudiante.setEstado("Activo");
        System.out.println("Estado establecido para ese estudiante: " + estudiante.getEstado());
        System.out.println("\n");

        // Calificaciones por promedio
        System.out.println("Calificaciones por promedio. ");
        Estudiante test1 = new Estudiante("Test1", 20, 5);
        Estudiante test2 = new Estudiante("Test2", 20, 3);
        Estudiante test3 = new Estudiante("Test3", 20, 2);
        Estudiante test4 = new Estudiante("Test4", 20, 1);
        Estudiante test5 = new Estudiante("Test5", 20, 4);
        Estudiante test6 = new Estudiante("Test6", 20, 3.5);
        Estudiante test7 = new Estudiante("Test7", 20, 4.1);

        System.out.println(test1.getName() + ": promedio -> " + test1.getAverage() + " " + test1.obtenerCalificación());
        System.out.println(test2.getName() + ": promedio -> " + test2.getAverage() + " " +  test2.obtenerCalificación());
        System.out.println(test3.getName() + ": promedio -> " + test3.getAverage() + " " +  test3.obtenerCalificación());
        System.out.println(test4.getName() + ": promedio -> " + test4.getAverage() + " " +  test4.obtenerCalificación());
        System.out.println(test5.getName() + ": promedio -> " + test5.getAverage() + " " +  test5.obtenerCalificación());
        System.out.println(test6.getName() + ": promedio -> " + test6.getAverage() +  " " + test6.obtenerCalificación());
        System.out.println(test7.getName() + ": promedio -> " + test7.getAverage() +  " " + test7.obtenerCalificación());
        System.out.println("\n");

        System.out.println("Demostración con operadores ternarios.");
        System.out.println("Evaluar el estado académico de las personas.");

        System.out.println("Nombre: " + test1.getName() + " - " + test1.obtenerEstadoAcademico() + 
        "(" + (test1.estaAprobado() ? "si" : "no" ) + ").");

         System.out.println("Nombre: " + test2.getName() + " - " + test2.obtenerEstadoAcademico() + 
        "(" + (test2.estaAprobado() ? "si" : "no" ) + ").");

         System.out.println("Nombre: " + test3.getName() + " - " + test3.obtenerEstadoAcademico() + 
        "(" + (test3.estaAprobado() ? "si" : "no" ) + ").");

         System.out.println("Nombre: " + test4.getName() + " - " + test4.obtenerEstadoAcademico() + 
        "(" + (test4.estaAprobado() ? "si" : "no" ) + ").");

         System.out.println("Nombre: " + test5.getName() + " - " + test5.obtenerEstadoAcademico() + 
        "(" + (test5.estaAprobado() ? "si" : "no" ) + ").");

         System.out.println("Nombre: " + test6.getName() + " - " + test6.obtenerEstadoAcademico() + 
        "(" + (test6.estaAprobado() ? "si" : "no" ) + ").");

         System.out.println("Nombre: " + test7.getName() + " - " + test7.obtenerEstadoAcademico() + 
        "(" + (test7.estaAprobado() ? "si" : "no" ) + ").");

   







    }
}
