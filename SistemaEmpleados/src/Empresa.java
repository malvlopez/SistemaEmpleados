import java.util.ArrayList;

public class Empresa {
    private ArrayList<Empleado> empleados = new ArrayList<>();

    public void agregarEmpleado(Empleado e){
        if ( e == null ){
            throw new IllegalArgumentException("El objeto es nulo no se puede añadir");
        }
        empleados.add(e);
    }

    public void MostrarEmpleados(){
        for (Empleado e : empleados){
            System.out.println(e.mostrarInfo());
        }
    }

    public Empleado validarMayorSueldo(){
        for (int i =0 ; i < empleados.size() ; i++){
            if (empleados.get(i).getSueldoTotal()> empleados.get(i+1).getSueldoTotal()){
                return empleados.get(i);
            }
        }
        return null;
    }


    public double promedio(){
        double suma=0;
        int cantidad=0;
        for (Empleado e : empleados){
            suma += e.getSueldoTotal();
            cantidad ++;
        }
        return suma/cantidad;
    }
}

