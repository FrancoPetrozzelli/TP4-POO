public class Empleado {
    // Atributos de instancia (privados - encapsulamiento)
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    // Atributo estático - compartido por todas las instancias
    private static int totalEmpleados = 0;
    
    // CONSTRUCTOR 1: Recibe todos los atributos
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;                   // Uso de 'this' para distinguir parámetro de atributo
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;               // Incrementar contador estático
    }
    
    // CONSTRUCTOR 2: Recibe solo nombre y puesto (sobrecarga)
    public Empleado(String nombre, String puesto) {
        totalEmpleados++;               // Primero incrementar para obtener ID
        this.id = totalEmpleados;       // ID automático basado en el contador
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 300000.0;        // Salario por defecto
    }
    
    // MÉTODO SOBRECARGADO 1: Actualizar salario por porcentaje
    public void actualizarSalario(double porcentaje) {
        double aumento = this.salario * (porcentaje / 100);
        this.salario += aumento;
        System.out.println("✓ Salario actualizado con " + porcentaje + "% de aumento");
        System.out.println("  Aumento: $" + String.format("%.2f", aumento));
    }
    
    // MÉTODO SOBRECARGADO 2: Actualizar salario por cantidad fija
    public void actualizarSalario(int cantidadFija) {
        this.salario += cantidadFija;
        System.out.println("✓ Salario actualizado con aumento fijo de $" + cantidadFija);
    }
    
    // MÉTODO toString(): Representación legible del objeto
    @Override
    public String toString() {
        return "Empleado #" + id + 
               " | Nombre: " + nombre + 
               " | Puesto: " + puesto + 
               " | Salario: $" + String.format("%.2f", salario);
    }
    
    // MÉTODO ESTÁTICO: Mostrar total de empleados creados
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
    
    // GETTERS Y SETTERS (Encapsulamiento)
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getPuesto() {
        return puesto;
    }
    
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    public static int getTotalEmpleados() {
        return totalEmpleados;
    }
}