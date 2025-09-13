package clase;

public class ItemProducto {
	private String nombre;
	private float precio;
	private float impuesto;
	private int cantidad;
	
	public ItemProducto(String nombre, float precio, float impuesto, int cantidad) {
		super();
		this.nombre = nombre;
		this.precio = precio;
		this.impuesto = impuesto;
		this.cantidad = cantidad;
	}
	
	public float calcularTotal()
	{
		return (precio+precio*impuesto);
	}


	public String getNombre() {
		return nombre;
	}


	public float getPrecio() {
		return precio;
	}


	public float getImpuesto() {
		return impuesto;
	}


	public int getCantidad() {
		return cantidad;
	}


	@Override
	public String toString() {
		return String.format("Item:  %s, precio= %.2f, impuesto= %.2f, cantidad= %d", nombre,precio,impuesto,cantidad);
	}
	
}
