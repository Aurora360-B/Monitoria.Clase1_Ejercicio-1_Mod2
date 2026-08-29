public class Estudiante {

    // Modificador de accesos: private, public y protecte y default
    // Private: todo el que lo tenga solo se puede usar en esa clase.

    // Atributos de un estudiante

    private String name;
    private int edad;
    private double average;
    private String estado; // Activo, inactivo, graduado
    private int creditosAprobados;

    // Constructor por defecto.

    public Estudiante() {
        this.name = "sin nombre";
        this.edad = 0;
        this.average = 0.0;
        this.estado = "Inactivo";
        this.creditosAprobados = 0;
    }

    // Constructor con parametros:

    public Estudiante(String name, int edad, double average) {
        this.name = name;
        this.edad = edad;
        this.average = average;
        this.estado = "Activo";
        this.creditosAprobados = 0;

    }

    // Constructor completo.
    public Estudiante(String name, int edad, double average, String estado, int creditosAprobados) {
        this.name = name;
        this.edad = edad;
        this.average = average;
        this.estado = estado;
        this.creditosAprobados = creditosAprobados;
    }

    /*
     * GETTER: obtener todo el dato que tiene esa variable en especifico.
     * SETTER: Cambiar estados mediante validación, ejecucion que se haga mediante
     * el setter, lo quiero
     * editar mediante un método, edita la ifnormaciónq ue contiene esa atributo
     * especifico,
     * TRabajan juntos, lo que cambia es la narrativa.
     * Pueden trabajar de manera independiente, pero depende de la logica del
     * negocio cuando son necesarios
     * los dos.
     * 
     * Parte del metodo getter: public, que es el modificador de acceso.
     * String: tipo de dato de atributo que queremos traer
     * getname() se coloca la palabra get al principio del nombre del metodo para
     * hacer referencia a la
     * operación.
     * No recibimos nada () porque estamos trayendo datos.
     * dentro del cuerpo de las llaves, tenemos un return con la variable
     */

    public String getName() {
        return name;
    }

    public int getEdad() {
        return edad;
    }

    public double getAverage() {
        return average;
    }

    public String getEstado() {
        return estado;
    }

    public int getCreditosAprobados() {
        return creditosAprobados;
    }

    /*
     * El métod setters es e que nos permite obtener los datos, tambien es public,
     * su tipo de retorno
     * es void, el nombre es setName(), recibimos el (String name) que es el dato
     * que recibimos
     * para el seter
     */

    public void setName(String name) {
        // Validaciones con if-else,
        /*
         * Ambos son metodos: trim().isEmpty()
         * trim() = elimina los espacios al principio y al final de la cadena de texto
         * ingresada,
         * .isEmpty() = revisa que no este vaío el contenido que ingresó.
         * 
         * Esta linea dice: if (name!= null && !name.trim().isEmpty())
         * 
         * si el nombre es diferente de null (nulo (aunque hayan espacios)), y el nombre
         * que está
         * ingresando es diferente a que solamente este ingresando espacios .trim() y
         * que este vació,
         * entonces retornalo. Es decir que this.name = name; este nombre anterior,
         * entonces ahora va a tener
         * el nuevo nombre que está ingresando.
         * Si no se cumple, arroja error.
         * 
         * el get es solo para dejar ver, el set es para editar la info alojada.
         */

        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Error, el nombre no puede estar vacío.");
        }

    }

    public void setEdad(int edad) {
        if (edad >= 15 && edad <= 110) {
            this.edad = edad;

        } else {
            System.out.println("Error, edad inválida. Debe estar entre 15 y 110 años.");
        }
    }

    public void setAverage(double average) {
        // validación
        if (average >= 0.0 && average <= 5.0) {
            this.average = average;

            actualizarEstadoPorPromedio();
        } else {
            System.out.println("Error, promedio inválido.");
        }
    }

    public void setEstado(String estado) {
        switch (estado) {
            case "Activo":
            case "Inactivo":
            case "Graduado":
                this.estado = estado;
                break;

            default:
                System.out.println("Error, estado no válido. ");
                break;
        }
    }

    // Actualizar los créditos aprobados.
    public void setCreditosAprobados(int creditosAprobados) {

        // Validación con ternario.
        this.creditosAprobados = (creditosAprobados >= 0 ? creditosAprobados : 0);

    }

    private void actualizarEstadoPorPromedio() {
        if (this.average >= 3.0) {
            this.estado = "Activo";

        } else if (this.average >= 2.0) {
            System.out.println("Advertencia: promedio bajo.");

        } else {
            this.estado = "Inactivo";
            System.out.println("Estudiante en riesgo académico.");
        }

    }

    public String obtenerCalificación() {
        String calificacion;
        int promedioEntero = (int) this.average;

        switch (promedioEntero) {
            case 5:
                calificacion = "Excelente";

                break;
            case 4:
                calificacion = "Sobresaliente";
                break;

            case 3:
                calificacion = "Aceptable";
                break;
            case 2:
                calificacion = "Insificiente";
                break;

            default:
                calificacion = "deficiente";

        }

        return calificacion;
    }

    // Metodo para confirmar si una persona esta o no aprobada.

    public boolean estaAprobado() {
        return (this.average >= 3.0) ? true : false;
    }

    public String obtenerEstadoAcademico() {
        return (this.average >= 3.0) ? "Aprobado" : "Reprobado";
    }

    // Metodo para calcular si se gradua o no.
    public boolean puedeGraduarse() {
        return (this.creditosAprobados >= 160 && this.average >= 3.0) ? true : false;
    }

    /*
     * @Override
     * public String toString() {
     * return "Estudiante [name=" + name + ", edad=" + edad + ", average=" + average
     * + ", estado=" + estado
     * + ", creditosAprobados=" + creditosAprobados + "]";
     * }
     */

    // Metodo para mostrar información, para que se vea mas detallado, con mas
    // exactitud.

    public void mostrarInformacion() {
        System.out.println("          Información del estudiante.          ");
        System.out.println("Nombre: " + this.name);
        System.out.println("Edad: " + this.edad);
        System.out.println("Promedio: " + this.average);
        System.out.println("Estado: " + this.estado);
        System.out.println("Créditos aprobados: " + this.creditosAprobados);
        System.out.println("Calificación: " + obtenerCalificación());
        System.out.println("Estado Académico: " + obtenerEstadoAcademico());
        System.out.println("Puede graduarse: " + (puedeGraduarse() ? "si" : "no"));

    }

}
