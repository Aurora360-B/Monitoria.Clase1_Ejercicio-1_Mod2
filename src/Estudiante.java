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

    /* El métod setters es e que nos permite obtener los datos, tambien es public, su tipo de retorno 
    es void, el nombre es setName(), recibimos el (String name) que es el dato que recibimos
    para el seter */

    public void setName(String name){
        // Validaciones con if-else, 
        /* 
        
        
        
        
        */
        if (name!= null && !name.trim().isEmpty()) {
            this.name = name; 
        } else {
            System.out.println("Error, el nombre no puede estar vacío.");
        }


    }

}
