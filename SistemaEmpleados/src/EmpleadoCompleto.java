public class EmpleadoCompleto extends Empleado {
    private double sueldoBase;
    private int cantidadDeBonos;

    public double getSueldoBase() {
        return sueldoBase;
    }

    public double getCantidadDeBonos() {
        return cantidadDeBonos;
    }

    public void setSueldoBase(double sueldoBase) {
        if (sueldoBase < 470){
            throw new IllegalArgumentException("El salario minimo para el empleado a tiempo completo es de 470");
        }
        this.sueldoBase = sueldoBase;
    }

    public void setCantidadDeBonos(int cantidadDeBonos) {
        if (cantidadDeBonos<0){
            throw new IllegalArgumentException("La cantidad de bonos no puede ser negativa");
        }
        this.cantidadDeBonos = cantidadDeBonos;
    }

    public EmpleadoCompleto(String codigo, String nombre, String apellido, String cargo, double sueldoBase, int cantidadDeBonos) {
        super(codigo, nombre, apellido, cargo);
        setSueldoBase(sueldoBase);
        setCantidadDeBonos(cantidadDeBonos);
        calcularSuealdoTotal();
    }


    public double calcularValorBonos(){
        return (sueldoBase/4)*cantidadDeBonos;
    }

    @Override
    public void calcularSuealdoTotal() {
        double Total = sueldoBase + calcularValorBonos();
        super.setSueldoTotal(Total);
    }

}
