import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;

    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        cantCuentasCreadas++;
        codCuenta = codCuenta + cantCuentasCreadas;
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        saldo = (pSaldo >= 0) ? pSaldo : 0;
        fechaCreacion = obtenerFechaCreacion();
        cantDepositosRealizados = 0;
        cantRetirosExitososRealizados = 0;
    }

    public Cuenta(double pSaldo) {
        cantCuentasCreadas++;
        codCuenta = codCuenta + cantCuentasCreadas;
        nombreCuentaHabiente = "Pendiente de asignar";
        saldo = (pSaldo >= 0) ? pSaldo : 0;
        fechaCreacion = obtenerFechaCreacion();
        cantDepositosRealizados = 0;
        cantRetirosExitososRealizados = 0;
    }

    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    public String getCodCuenta() {
        return codCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double depositar(double monto) {
        if (monto > 0) {
            saldo = saldo + monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            saldo = saldo - monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    private boolean validarRetiro(double monto) {
        return monto > 0 && monto <= saldo;
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    private String obtenerFechaCreacion() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formatoFecha.format(fecha);
    }

    public String toString() {
        return "========== Ficha de la Cuenta ==========\n"
             + "Codigo de cuenta: " + codCuenta + "\n"
             + "Cuenta habiente: " + nombreCuentaHabiente + "\n"
             + "Saldo actual: " + saldo + "\n"
             + "Fecha de creacion: " + fechaCreacion + "\n"
             + "Depositos realizados: " + cantDepositosRealizados + "\n"
             + "Retiros exitosos realizados: " + cantRetirosExitososRealizados + "\n"
             + "========================================";
    }
}