package clase;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Factura<T extends Modificador>{


	private double montoTotal =  0.0;
	private List<T> listaModificadores = new ArrayList<T>();
	private List<ItemProducto> listaProducto = new ArrayList<ItemProducto>();
	
	public Factura() {
		super();
	}


	public double getMontoTotal() {
		return montoTotal;
	}


	public void setMontoTotal(double montoTotal) {
		this.montoTotal = montoTotal;
	}


	public List<T> getListaModificadores() {
		return listaModificadores;
	}


	public List<ItemProducto> getListaProducto() {
		return listaProducto;
	}

	@Override
	public String toString() {
		return "Factura: montoTotal=" + montoTotal + ", listaModificadores=" + listaModificadores + ", listaProducto="
				+ listaProducto + "\n";
	}
	
}
