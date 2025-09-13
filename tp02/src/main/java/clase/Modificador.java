package clase;

public abstract class Modificador {
	protected String NombreDescuento;
	protected float porcentaje;
	
	
	public Modificador() {
		super();
	}
	public Modificador(String nombreDescuento, float porcentaje) {
		super();
		NombreDescuento = nombreDescuento;
		this.porcentaje = porcentaje;
	}
	
	
	public String getNombreDescuento() {
		return NombreDescuento;
	}
	public float getPorcentaje() {
		return porcentaje;
	}
	
	public abstract double applayProductDiscount();
	
	public abstract double applayBillDiscount();
	
}
