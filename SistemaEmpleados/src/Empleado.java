public abstract class Empleado {
    private String codigo;
    private String nombre;
    private String apellido;
    private String cargo;
    private double sueldoTotal;

    public Empleado(){}

    public double getSueldoTotal() {
        return sueldoTotal;
    }

    public void setSueldoTotal(double sueldoTotal) {
        if (sueldoTotal < 0){
            throw new IllegalArgumentException("El valor del sueldo no puede ser negativo");
        }
        this.sueldoTotal = sueldoTotal;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCodigo(String codigo) {
        if (codigo.length()!=5){
            throw new IllegalArgumentException("El codigo debe tener 5 caracteres");
        }if(codigo==null || codigo.isEmpty()){
            throw new IllegalArgumentException("El codigo no puede ser vacio");
        }
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede ser vacio");
        }
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        if (apellido==null || apellido.trim().isEmpty()){
            throw new IllegalArgumentException("El apellido no puede ser vacio");
        }
        this.apellido = apellido;
    }

    public void setCargo(String cargo) {
        if (cargo==null || cargo.trim().isEmpty()){
            throw new IllegalArgumentException("El cargo no puede ser vacio");
        }
        this.cargo=cargo;
    }

    public Empleado(String codigo, String nombre, String apellido, String cargo) {
        setCodigo(codigo);
        setNombre(nombre);
        setApellido(apellido);
        setCargo(cargo);
    }

    public abstract void calcularSuealdoTotal();

    public String mostrarInfo(){
        return "[" + codigo + "||" + nombre + " " + apellido + "||" + cargo +  "||" + sueldoTotal + "||"+ "]";
    }

}
