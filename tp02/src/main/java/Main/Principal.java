package Main;

import java.text.Format;
import java.util.Iterator;

import javax.swing.text.StyledEditorKit.ForegroundAction;

import clase.Billdiscount;
import clase.Calculador;
import clase.Factura;
import clase.ItemProducto;
import clase.Modificador;
import clase.ProductDiscount;

public class Principal {

	public static void main(String[] args) {
		System.out.println("Caso 01: ");
		Caso01();
		System.out.println("-------------------------------------------");

		System.out.println("-------------------------------------------");
		System.out.println("Caso 02: ");
		Caso02();
		System.out.println("-------------------------------------------");

		System.out.println("-------------------------------------------");
		System.out.println("Caso 03: ");
		Caso03();
		System.out.println("-------------------------------------------");

	}

	public static void Caso01() {
		
		ItemProducto prod1 = new ItemProducto("Bicicleta", 780000f, 0.21f, 1);
		ItemProducto prod2 = new ItemProducto("Vaporera", 94000f, 0.105f, 3);

		Modificador descProd1 = new ProductDiscount("Descuento Bici", 0.05f, prod1);
		Modificador descProd2 = new ProductDiscount("Descuento Vaporera", 0.03f, prod2);

		Factura<Modificador> miFactura = new Factura<Modificador>();

		miFactura.getListaProducto().add(prod1);
		miFactura.getListaProducto().add(prod2);

		miFactura.getListaModificadores().add(descProd1);
		miFactura.getListaModificadores().add(descProd2);

		Modificador descFactura = new Billdiscount("Descuento caso 1", 0f, 10000f, miFactura);
		miFactura.getListaModificadores().add(descFactura);

		Calculador<Modificador> calculeitor = new Calculador<Modificador>();

		System.out.println("Productos:  \n");
		for (Iterator itDescuento = miFactura.getListaModificadores().iterator();itDescuento.hasNext();) {
			Modificador descuento = (Modificador) itDescuento.next();
			if(descuento instanceof ProductDiscount)
				System.out.println(String.format("%s%s TOTAL PRODUCTO: %.2f",((ProductDiscount) descuento).getRefProducto(),descuento.toString(),(((ProductDiscount) descuento).getRefProducto().calcularTotal()-descuento.applayProductDiscount())*((ProductDiscount) descuento).getRefProducto().getCantidad()));
		}
		Factura<Modificador> facturaFinal = calculeitor.calcularTotalFactura(miFactura);
		Factura<Modificador> descuentosTotalProd = calculeitor.calcularDescuentoTotalPorPoductos(miFactura);
		System.out.println(String.format("Total descuentos productos: %.2f", descuentosTotalProd.getMontoTotal()));
		System.out.println(String.format("Total Factura Neto: %.2f", calculeitor.CalcularMontoTotal(miFactura)));
		System.out.println(String.format("Monto fijo: 10000\t Total: -10000\n"
				       	  			   + "Porcentaje: 0\t Total: -%.2f", calculeitor.calcularDescuentoTotalPorFactura(miFactura).getMontoTotal()-10000));
		System.out.println(String.format("Total Factura Final: %.2f", facturaFinal.getMontoTotal()));

	}

	public static void Caso02() {
		
		ItemProducto prod1 = new ItemProducto("Lavarropa", 510000f, 0.105f, 1);
		ItemProducto prod2 = new ItemProducto("Tostadora", 40000f, 0.21f, 2);
		ItemProducto prod3 = new ItemProducto("Heladera", 890000f, 0.105f, 3);
		ItemProducto prod4 = new ItemProducto("Ventilador", 158000f, 0.21f, 4);

		Modificador descProd1 = new ProductDiscount("Descuento Lavarropa", 0.15f, prod1);
		Modificador descProd2 = new ProductDiscount("Descuento Tostadora", 0.35f, prod2);
		Modificador descProd3 = new ProductDiscount("Descuento Heladera", 0.25f, prod3);
		Modificador descProd4 = new ProductDiscount("Descuento Ventilador", 0.1f, prod4);

		Factura<Modificador> miFactura = new Factura<Modificador>();

		miFactura.getListaProducto().add(prod1);
		miFactura.getListaProducto().add(prod2);
		miFactura.getListaProducto().add(prod3);
		miFactura.getListaProducto().add(prod4);

		miFactura.getListaModificadores().add(descProd1);
		miFactura.getListaModificadores().add(descProd2);
		miFactura.getListaModificadores().add(descProd3);
		miFactura.getListaModificadores().add(descProd4);
		
		Modificador descFactura = new Billdiscount("Descuento caso 2", 0.05f, 15000f, miFactura);
		miFactura.getListaModificadores().add(descFactura);
		
		Calculador<Modificador> calculeitor = new Calculador<Modificador>();
		
		System.out.println("Productos:  \n");
		for (Iterator itDescuento = miFactura.getListaModificadores().iterator();itDescuento.hasNext();) {
			Modificador descuento = (Modificador) itDescuento.next();
			if(descuento instanceof ProductDiscount)
				System.out.println(String.format("%s%s TOTAL PRODUCTO: %.2f",((ProductDiscount) descuento).getRefProducto(),descuento.toString(),(((ProductDiscount) descuento).getRefProducto().calcularTotal()-descuento.applayProductDiscount())*((ProductDiscount) descuento).getRefProducto().getCantidad()));
		}

		Factura<Modificador> facturaFinal = calculeitor.calcularTotalFactura(miFactura);
		Factura<Modificador> descuentosTotalProd = calculeitor.calcularDescuentoTotalPorPoductos(miFactura);
		System.out.println(String.format("Total descuentos productos: %.2f", descuentosTotalProd.getMontoTotal()));
		System.out.println(String.format("Total Factura Neto: %.2f", calculeitor.CalcularMontoTotal(miFactura)));
		System.out.println(String.format("Monto fijo: 15000\t Total: -15000\n"
				   					   + "Porcentaje: 0.05\t Total: -%.2f", calculeitor.calcularDescuentoTotalPorFactura(miFactura).getMontoTotal()-15000));
		System.out.println(String.format("Total Factura Final: %.2f", facturaFinal.getMontoTotal()));

	}

	public static void Caso03() {
		
		ItemProducto prod1 = new ItemProducto("Notebook", 1400000, (float)0.21, 1);
		ItemProducto prod2 = new ItemProducto("Sony Music Center", 2600000, (float)0.21, 1);

		Modificador descProd1 = new ProductDiscount("Descuento Notebook", (float)0, prod1);
		Modificador descProd2 = new ProductDiscount("Descuento Sony Music Center", (float)0.18, prod2);

		Factura<Modificador> miFactura = new Factura<Modificador>();

		miFactura.getListaProducto().add(prod1);
		miFactura.getListaProducto().add(prod2);

		miFactura.getListaModificadores().add(descProd1);
		miFactura.getListaModificadores().add(descProd2);

		Modificador descFactura = new Billdiscount("Descuento caso 3", 0, 0, miFactura);
		miFactura.getListaModificadores().add(descFactura);

		Calculador<Modificador> calculeitor = new Calculador<Modificador>();

		System.out.println("Productos:  ");
		for (Iterator itDescuento = miFactura.getListaModificadores().iterator();itDescuento.hasNext();) {
			Modificador descuento = (Modificador) itDescuento.next();
			if(descuento instanceof ProductDiscount)

				System.out.println(String.format("%s%s TOTAL PRODUCTO: %.2f",((ProductDiscount) descuento).getRefProducto(),descuento.toString(),(((ProductDiscount) descuento).getRefProducto().calcularTotal()-descuento.applayProductDiscount())*((ProductDiscount) descuento).getRefProducto().getCantidad()));
		}
		Factura<Modificador> facturaFinal = calculeitor.calcularTotalFactura(miFactura);
		Factura<Modificador> descuentosTotalProd = calculeitor.calcularDescuentoTotalPorPoductos(miFactura);
		System.out.println(String.format("Total descuentos productos: %.2f", descuentosTotalProd.getMontoTotal()));
		System.out.println(String.format("Total Factura Neto: %.2f", calculeitor.CalcularMontoTotal(miFactura)));
		System.out.println(String.format("Monto fijo: 0\t Total: -0\n"
									   + "Porcentaje: 0\t Total: -%.2f", calculeitor.calcularDescuentoTotalPorFactura(miFactura).getMontoTotal()));
		System.out.println(String.format("Total Factura Final: %.2f", facturaFinal.getMontoTotal()));

	}
}
