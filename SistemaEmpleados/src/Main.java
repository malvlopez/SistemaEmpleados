
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Empresa emp = new Empresa();
        int opcion = 0;

        do {
            System.out.println("=".repeat(10)+ "MENU"+ "=".repeat(10));
            System.out.println("1.Registrar empleado tiempo completo");
            System.out.println("2. Registrar empleado medio tiempo");
            System.out.println("3. Mostrar empleados registrados");
            System.out.println("4. Mostrar Estadísticas");
            System.out.println("5. Salir");
            
            try{
                opcion= Integer.parseInt(sc.nextLine());
            }catch ( NumberFormatException e) {
                System.out.println("El valor ingresado debe ser un entero");
                continue;
            }catch (Exception e){
                System.out.println("Error del programa");
            }

            try{
                if (opcion == 1){
                    System.out.print("Codigo: ") ;
                    String codigo= sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Cargo: ");
                    String cargo= sc.nextLine();
                    System.out.print("Sueldo Base: ");
                    double sueldoBase= Double.parseDouble(sc.nextLine());
                    System.out.print("Cantidad de bonos: ");
                    int bonos= Integer.parseInt(sc.nextLine());
                    emp.agregarEmpleado(new EmpleadoCompleto(codigo, nombre, apellido, cargo, sueldoBase, bonos));
                }else if (opcion == 2){
                    System.out.print("Codigo: ") ;
                    String codigoH= sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombreH = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellidoH = sc.nextLine();
                    System.out.print("Cargo: ");
                    String cargoH= sc.nextLine();
                    System.out.print("Cantidad de Horas mensuales: ");
                    int horas= Integer.parseInt(sc.nextLine());
                    System.out.print("Pago por hora: ");
                    double pagoHoras= Double.parseDouble(sc.nextLine());
                    emp.agregarEmpleado(new EmpleadoHoras(codigoH, nombreH, apellidoH, cargoH, horas, pagoHoras));
                } else if (opcion==3) {
                    emp.MostrarEmpleados();
                }else if (opcion==4){
                    System.out.println("El promedio de los sueldos de todos los empleados es de: "+ emp.promedio());
                }
            }catch (Exception e){
                System.out.println("Error del programa");
            }
        }while(opcion != 5);
    }
}