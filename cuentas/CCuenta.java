package cuentas;
/**
 * Clase que representa una cuenta bancaria. Podemos realizar operaciones
 * de ingreso y retirada de dinero, y también consultar el saldo.
 */

public class CCuenta {

    public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public double getTipoInterés() {
		return tipoInterés;
	}

	public void setTipoInterés(double tipoInterés) {
		this.tipoInterés = tipoInterés;
	}
	/**
	 * Nombre del titular de la cuenta.
	 */
	private String nombre;
	/**
	 * Número de la cuenta bancaria.
	 */
    private String cuenta;
    /**
     * Saldo actual de la cuenta.
     */
    private double saldo;
    /**
     * Tipo de interés de la cuenta.
     */
    private double tipoInterés;

    public CCuenta()
    {
    }
    /**
     * Constructor de la clase CCuenta.
     *
     * @param nom nombre del titular de la cuenta
     * @param cue número de la cuenta
     * @param sal saldo inicial de la cuenta
     * @param tipo tipo de interés aplicado a la cuenta
     */
    public CCuenta(String nom, String cue, double sal, double tipo)
    {
        nombre =nom;
        cuenta=cue;
        saldo=sal;
    }
    /**
     * Devuelve el saldo actual de la cuenta.
     *
     * @return saldo disponible en la cuenta
     */

    public double estado()
    {
        return saldo;
    }
    /**
     * Ingresa una cantidad dada en la cuenta.
     *
     * @param cantidad es la cantidad de dinero a ingresar
     * @throws Exception si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception
    {
        if (cantidad<0)
            throw new Exception("No se puede ingresar una cantidad negativa");
        saldo = saldo + cantidad;
    }
    /**
     * Retira una cantidad de dinero de la cuenta.
     *
     * @param cantidad es la cantidad de dinero a retirar
     * @throws Exception si la cantidad es menor o igual que cero
     *         o si no hay saldo suficiente 
     */
    public void retirar(double cantidad) throws Exception
    {
        if (cantidad <= 0)
            throw new Exception ("No se puede retirar una cantidad negativa");
        if (estado()< cantidad)
            throw new Exception ("No se hay suficiente saldo");
        saldo = saldo - cantidad;
    }
}
