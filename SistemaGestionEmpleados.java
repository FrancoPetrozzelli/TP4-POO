public class SistemaGestionEmpleados {
    public static void main(String[] args) {
        
        // ========== PRUEBA 1: Constructor completo ==========
        System.out.println("PRUEBA 1: Crear empleados con constructor completo");
        
        Empleado emp1 = new Empleado(1, "Juan Pérez", "Desarrollador", 450000.0);
        Empleado emp2 = new Empleado(2, "María García", "Diseñadora", 420000.0);
        
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println("\n→ Total de empleados creados: " + Empleado.mostrarTotalEmpleados() + "\n");
        
        
        // ========== PRUEBA 2: Constructor simplificado ==========

        System.out.println(" PRUEBA 2: Crear empleados con constructor simple   ");
        System.out.println("          (ID automático y salario por defecto)      ");
        
        Empleado emp3 = new Empleado("Carlos Rodríguez", "Analista");
        Empleado emp4 = new Empleado("Ana Martínez", "Tester");
        
        System.out.println(emp3);
        System.out.println(emp4);
        System.out.println("\n→ Total de empleados creados: " + Empleado.mostrarTotalEmpleados() + "\n");
        
        
        // ========== PRUEBA 3: Actualizar salario por porcentaje ==========
        System.out.println("PRUEBA 3: Actualizar salario por PORCENTAJE");
        
        System.out.println("Antes: " + emp1);
        emp1.actualizarSalario(15.0);  // 15% de aumento
        System.out.println("Después: " + emp1);
        
        System.out.println("\n");
        System.out.println("Antes: " + emp3);
        emp3.actualizarSalario(10.0);  // 10% de aumento
        System.out.println("Después: " + emp3);
        System.out.println();
        
        
        // ========== PRUEBA 4: Actualizar salario por cantidad fija ==========
        System.out.println("PRUEBA 4: Actualizar salario por CANTIDAD FIJA     ");
        
        System.out.println("Antes: " + emp2);
        emp2.actualizarSalario(50000);  // Aumento fijo de $50,000
        System.out.println("Después: " + emp2);
        
        System.out.println("\n");
        System.out.println("Antes: " + emp4);
        emp4.actualizarSalario(30000);  // Aumento fijo de $30,000
        System.out.println("Después: " + emp4);
        System.out.println();
        
        
        // ========== PRUEBA 5: Usar getters y setters ==========
        System.out.println(" PRUEBA 5: Uso de Getters y Setters                 ");
        
        System.out.println("→ Cambiando puesto de " + emp1.getNombre());
        System.out.println("  Puesto anterior: " + emp1.getPuesto());
        emp1.setPuesto("Senior Developer");
        System.out.println("  Puesto nuevo: " + emp1.getPuesto());
        System.out.println("\n" + emp1);
        System.out.println();
        
        
        // ========== RESUMEN FINAL ==========
        System.out.println("RESUMEN FINAL - TODOS LOS EMPLEADOS");
        
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
        System.out.println(emp4);
        
        System.out.println(" TOTAL DE EMPLEADOS EN EL SISTEMA: " + 
                           String.format("%-17d", Empleado.mostrarTotalEmpleados()) );
        
        
        // ========== PRUEBA 6: Demostrar que totalEmpleados es estático ==========
        System.out.println(" PRUEBA 6: Atributo estático (sin instanciar)       ");
        
        // Crear más empleados
        new Empleado("Pedro López", "Gerente");
        new Empleado("Laura Fernández", "Contadora");
        
        // Llamar al método estático directamente desde la clase
        System.out.println("→ Total empleados (sin instanciar objeto): " + 
                           Empleado.mostrarTotalEmpleados());
        

        System.out.println("FIN");

    }
}