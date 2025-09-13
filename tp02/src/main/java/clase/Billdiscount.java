package clase;

public class Billdiscount extends Modificador{
	protected float montoFijo;
	private Factura<Modificador> factura;
	public Billdiscount(String nombreDescuento, float porcentaje, float montoFijo, Factura<Modificador> factura) {
		super(nombreDescuento, porcentaje);
		this.montoFijo = montoFijo;
		this.factura = factura;
	}
	@Override
	public double applayProductDiscount() {
		return 0;
	}
	@Override
	public double applayBillDiscount() {
		return montoFijo + factura.getMontoTotal()*porcentaje;
	}
	
	
	
}
