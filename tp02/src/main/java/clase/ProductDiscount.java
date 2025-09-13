package clase;

public class ProductDiscount extends Modificador{

	private ItemProducto refProducto;
	
	
	
	public ProductDiscount() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ProductDiscount(String nombreDescuento, float porcentaje, ItemProducto refProducto) {
		super(nombreDescuento, porcentaje);
		this.refProducto = refProducto;
	}

	
	public ItemProducto getRefProducto() {
		return refProducto;
	}

	@Override
	public double applayProductDiscount() {
		return Math.round(refProducto.getPrecio()*porcentaje);
	}

	@Override
	public double applayBillDiscount() {
		return 0;
	}

	@Override
	public String toString() {
		return String.format(" porcentaje= %.2f, Descuento Producto= %.2f\n", this.getPorcentaje(), this.applayProductDiscount());
	}

}
