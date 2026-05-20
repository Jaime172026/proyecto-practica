package DEBER4;

public class Administrador extends Usuario {
    private double saldo;
    private String cargo;
    private double sueldo;

    public Administrador(){
        super();
    }
    public Administrador (String email, String usuario, String contrasena,
        double saldo, String cargo, double sueldo){
        super(email, usuario, contrasena);
        this.saldo=saldo;
        this.cargo=cargo;
        this.sueldo=sueldo;
    }


    public void setSaldo(double saldo){
    this.saldo=saldo;
    }
    public double getSaldo(){
    return saldo;
    }

    public void setCargo(String cargo){
    this.cargo=cargo;
    }
    public String getCargo(){
    return cargo;
    }

    public void setSueldo(double sueldo){
    this.sueldo=sueldo;
    }
    public double getSueldo(){
    return sueldo;
    }

    public void mostrarDatosA() {
    super.mostrarDatos();
    System.out.println("Saldo: " + saldo);
    System.out.println("Cargo: " + cargo);
    System.out.println("Saldo: " + sueldo);
    }
}
