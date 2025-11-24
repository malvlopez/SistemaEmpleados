public class EmpleadoHoras extends Empleado {
    private int horasTrabajadasAlMes;
    private double pagoPorHora;

    public int getHorasTrabajadasAlMes() {
        return horasTrabajadasAlMes;
    }

    public double getPagoPorHora() {
        return pagoPorHora;
    }

    public void setHorasTrabajadasAlMes(int horasTrabajadasAlMes) {
        if (horasTrabajadasAlMes < 0){
            throw new IllegalArgumentException("La horas trabajadas no pueden ser negativas");
        }if (horasTrabajadasAlMes > 240){
            throw new IllegalArgumentException("Explotacion laboral");
        }
        this.horasTrabajadasAlMes = horasTrabajadasAlMes;
    }

    public void setPagoPorHora(double pagoPorHora) {
        if (pagoPorHora <= 0){
            throw new IllegalArgumentException("El pago no debe ser 0 ni menor");
        }
        this.pagoPorHora = pagoPorHora;
    }


    public EmpleadoHoras(String codigo, String nombre, String apellido, String cargo, int horasTrabajadasAlMes, double pagoPorHora) {
        super(codigo, nombre, apellido, cargo);
        setPagoPorHora(pagoPorHora);
        setHorasTrabajadasAlMes(horasTrabajadasAlMes);
        calcularSuealdoTotal();
    }

    @Override
    public void calcularSuealdoTotal() {
        double total = horasTrabajadasAlMes * pagoPorHora;;
        super.setSueldoTotal(total);
    }
}
