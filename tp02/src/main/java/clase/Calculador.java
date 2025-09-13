package clase;

import java.util.Iterator;

public class Calculador <M extends Modificador>{
	public double CalcularMontoTotal(Factura<M> factura) {
		double montoTotal = 0;
		for (Iterator itProducto = factura.getListaProducto().iterator(),
				itDescuento = factura.getListaModificadores().iterator(); itProducto.hasNext();) {
			ItemProducto producto = (ItemProducto)itProducto.next();
			ProductDiscount descuento = (ProductDiscount)itDescuento.next();
			montoTotal += (producto.calcularTotal()-descuento.applayProductDiscount())*producto.getCantidad();
		}
		factura.setMontoTotal(montoTotal);
		return factura.getMontoTotal();
	}
	
	
	public Factura<M> calcularTotalFactura(Factura<M> factura){
		Factura<M> facturaRet = new Factura<M>();
	    double totalDescuentoFactura = 0.0;
		double totalNeto = CalcularMontoTotal(factura);
		for (Modificador mod : factura.getListaModificadores()) {
	        if (mod instanceof Billdiscount) {
	            totalDescuentoFactura += mod.applayBillDiscount();
	        }
	    }

	    double totalFacturaFinal = totalNeto - totalDescuentoFactura;
	    facturaRet.setMontoTotal(totalFacturaFinal);
	    return facturaRet;
	}
	
	public Factura<M> calcularDescuentoTotalPorPoductos(Factura<M> factura){
		Factura<M> facturaRet = new Factura<M>();
		double total = 0.0;
		for (Modificador mod : factura.getListaModificadores()) {
			if( mod instanceof ProductDiscount)
				total += mod.applayProductDiscount();
		}
		facturaRet.setMontoTotal(total);
		return facturaRet;
	}
	public Factura<M> calcularDescuentoTotalPorFactura(Factura<M> factura){
		Factura<M> facturaRet = new Factura<M>();
		double total = 0;
		for (Modificador mod : factura.getListaModificadores()) {
			if( mod instanceof Billdiscount)
				total += mod.applayBillDiscount();
		}
		facturaRet.setMontoTotal(total);
		return facturaRet;
	}
}
