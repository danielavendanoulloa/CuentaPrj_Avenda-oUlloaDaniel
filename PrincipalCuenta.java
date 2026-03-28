import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class PrincipalCuenta {
    static BufferedReader in;
    static PrintStream out;

    static Cuenta[] cuentas;
    static int cantCuentasRegistradas;
    static int indiceCuentaActual;

    public static void main(String[] args) throws java.io.IOException {
        in = new BufferedReader(new InputStreamReader(System.in));
        out = System.out;

        cuentas = new Cuenta[100];
        cantCuentasRegistradas = 0;
        indiceCuentaActual = -1;

        boolean noSalir = true;
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion();
            noSalir = ejecutarAccion(opcion);
        } while (noSalir);
    }

    public static void mostrarMenu() {
        out.println();
        out.println("======================================");
        out.println("          MENU PRINCIPAL CUENTA       ");
        out.println("======================================");
        out.println("1. Crear cuenta");
        out.println("2. Conocer cantidad de cuentas creadas");
        out.println("3. Listar cuentas");
        out.println("4. Seleccionar cuenta actual");
        out.println("5. Asignar nombre del cuenta habiente");
        out.println("6. Depositar en la cuenta actual");
        out.println("7. Retirar de la cuenta actual");
        out.println("8. Consultar saldo de la cuenta actual");
        out.println("9. Consultar estado de la cuenta actual");
        out.println("10. Salir");
        out.println("======================================");

        if (hayCuentaActualSeleccionada()) {
            out.println("Cuenta actual seleccionada: " + cuentas[indiceCuentaActual].getCodCuenta());
        } else {
            out.println("Cuenta actual seleccionada: ninguna");
        }
    }

    public static int leerOpcion() throws java.io.IOException {
        out.print("Digite una opcion: ");
        return Integer.parseInt(in.readLine());
    }

    public static boolean ejecutarAccion(int opcion) throws java.io.IOException {
        switch (opcion) {
            case 1:
                crearCuenta();
                break;
            case 2:
                consultarCantidadCuentasCreadas();
                break;
            case 3:
                listarCuentas();
                break;
            case 4:
                seleccionarCuentaActual();
                break;
            case 5:
                asignarNombreCuentaHabiente();
                break;
            case 6:
                depositarCuentaActual();
                break;
            case 7:
                retirarCuentaActual();
                break;
            case 8:
                consultarSaldoCuentaActual();
                break;
            case 9:
                consultarEstadoCuentaActual();
                break;
            case 10:
                out.println("Fin del programa.");
                return false;
            default:
                out.println("Opcion invalida.");
        }
        return true;
    }

    public static void crearCuenta() throws java.io.IOException {
        if (cantCuentasRegistradas >= cuentas.length) {
            out.println("No es posible crear mas cuentas.");
            return;
        }

        out.println();
        out.println("=== Crear Cuenta ===");
        out.println("1. Crear con nombre y saldo");
        out.println("2. Crear solo con saldo");
        out.print("Seleccione una opcion: ");
        int opcionCreacion = Integer.parseInt(in.readLine());

        double saldoInicial;
        String nombre;

        switch (opcionCreacion) {
            case 1:
                out.print("Digite el nombre del cuenta habiente: ");
                nombre = in.readLine();

                out.print("Digite el saldo inicial: ");
                saldoInicial = Double.parseDouble(in.readLine());

                cuentas[cantCuentasRegistradas] = new Cuenta(nombre, saldoInicial);
                cantCuentasRegistradas++;
                out.println("Cuenta creada exitosamente.");
                break;

            case 2:
                out.print("Digite el saldo inicial: ");
                saldoInicial = Double.parseDouble(in.readLine());

                cuentas[cantCuentasRegistradas] = new Cuenta(saldoInicial);
                cantCuentasRegistradas++;
                out.println("Cuenta creada exitosamente.");
                break;

            default:
                out.println("Opcion de creacion invalida.");
        }
    }

    public static void consultarCantidadCuentasCreadas() {
        out.println("Cantidad total de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
    }

    public static void listarCuentas() {
        if (cantCuentasRegistradas == 0) {
            out.println("No existen cuentas registradas.");
            return;
        }
    
        out.println();
        out.println("=== Listado de Cuentas ===");
        for (int i = 0; i < cantCuentasRegistradas; i++) {
            out.println("Indice: " + i);
            out.println(cuentas[i].toString());
            out.println();
        }
    }

    public static void seleccionarCuentaActual() throws java.io.IOException {
        if (cantCuentasRegistradas == 0) {
            out.println("No existen cuentas para seleccionar.");
            return;
        }

        listarCuentas();
        out.print("Digite el indice de la cuenta a seleccionar: ");
        int indice = Integer.parseInt(in.readLine());

        if (indice >= 0 && indice < cantCuentasRegistradas) {
            indiceCuentaActual = indice;
            out.println("Cuenta actual seleccionada correctamente: "
                    + cuentas[indiceCuentaActual].getCodCuenta());
        } else {
            out.println("No existe una cuenta con ese indice.");
        }
    }

    public static void asignarNombreCuentaHabiente() throws java.io.IOException {
        if (!hayCuentaActualSeleccionada()) {
            out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        out.print("Digite el nombre del cuenta habiente: ");
        String nombre = in.readLine();

        cuentas[indiceCuentaActual].setNombreCuentaHabiente(nombre);
        out.println("Nombre asignado correctamente.");
    }

    public static void depositarCuentaActual() throws java.io.IOException {
        if (!hayCuentaActualSeleccionada()) {
            out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }
    
        out.print("Digite el monto a depositar: ");
        double monto = Double.parseDouble(in.readLine());
    
        double saldoAntes = cuentas[indiceCuentaActual].getSaldo();
        double saldoDespues = cuentas[indiceCuentaActual].depositar(monto);
    
        if (monto > 0 && saldoDespues > saldoAntes) {
            out.println("Deposito exitoso. Saldo actual: " + saldoDespues);
        } else {
            out.println("No fue posible realizar el deposito. Saldo actual: " + saldoDespues);
        }
    }

    public static void retirarCuentaActual() throws java.io.IOException {
        if (!hayCuentaActualSeleccionada()) {
            out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }
    
        out.print("Digite el monto a retirar: ");
        double monto = Double.parseDouble(in.readLine());
    
        double saldoAntes = cuentas[indiceCuentaActual].getSaldo();
        double saldoDespues = cuentas[indiceCuentaActual].retirar(monto);
    
        if (monto > 0 && saldoDespues < saldoAntes) {
            out.println("Retiro exitoso. Saldo actual: " + saldoDespues);
        } else {
            out.println("No fue posible realizar el retiro. Saldo actual: " + saldoDespues);
        }
    }

    public static void consultarSaldoCuentaActual() {
        if (!hayCuentaActualSeleccionada()) {
            out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        out.println("Saldo actual: " + cuentas[indiceCuentaActual].getSaldo());
    }

    public static void consultarEstadoCuentaActual() {
        if (!hayCuentaActualSeleccionada()) {
            out.println("Debe seleccionar primero una cuenta actual.");
            return;
        }

        out.println(cuentas[indiceCuentaActual].toString());
    }

    public static boolean hayCuentaActualSeleccionada() {
        return indiceCuentaActual >= 0 && indiceCuentaActual < cantCuentasRegistradas;
    }
}