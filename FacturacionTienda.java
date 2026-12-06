/**
Calcula el importe final a cobrar a un cliente aplicando, por este orden, el descuento
 */
public class FacturacionTienda {

  private static final int CLIENTE_ESTUDIANTE = 1;
  private static final int CLIENTE_JUBILADO = 2;
  private static final int CLIENTE_FAMILIA_NUMEROSA = 3;
  private static final int CLIENTE_EMPLEADO = 4;

  private static final double DESCUENTO_ESTUDIANTE = 0.10;
  private static final double DESCUENTO_JUBILADO = 0.15;
  private static final double DESCUENTO_FAMILIA_NUMEROSA = 0.20;
  private static final double DESCUENTO_EMPLEADO = 0.30;
  private static final double RECARGO_ENVIO_URGENTE = 4.95;
  private static final double FACTOR_IVA = 1.21;

  private FacturacionTienda() {


  /**
   * Punto de entrada: muestra por consola el importe de una compra de prueba.
   */
  public static void main(String[] args) {
    // Prueba de funcionamiento:
    // precioBase = 100.0, unidades = 2, tipoCliente = 1 (estudiante), conEnvio = true
    double resultado = calcularImporteTotal(100.0, 2, CLIENTE_ESTUDIANTE, true);
    System.out.println("Importe total a pagar: " + resultado);
  }


  public static double calcularImporteTotal(
      double precioBase, int unidades, int tipoCliente, boolean conEnvio) {
    double subtotal = precioBase * unidades;
    subtotal = aplicarDescuento(subtotal, tipoCliente);
    subtotal = aplicarRecargoEnvio(subtotal, conEnvio);
    return aplicarIva(subtotal);
  }

  private static double aplicarDescuento(double subtotal, int tipoCliente) {
    if (tipoCliente == CLIENTE_ESTUDIANTE) {
      return subtotal - (subtotal * DESCUENTO_ESTUDIANTE);
    } else if (tipoCliente == CLIENTE_JUBILADO) {
      return subtotal - (subtotal * DESCUENTO_JUBILADO);
    } else if (tipoCliente == CLIENTE_FAMILIA_NUMEROSA) {
      return subtotal - (subtotal * DESCUENTO_FAMILIA_NUMEROSA);
    } else if (tipoCliente == CLIENTE_EMPLEADO) {
      return subtotal - (subtotal * DESCUENTO_EMPLEADO);
    }
    return subtotal;
  }

  private static double aplicarRecargoEnvio(double subtotal, boolean conEnvio) {
    if (conEnvio) {
      return subtotal + RECARGO_ENVIO_URGENTE;
    }
    return subtotal;
  }

  private static double aplicarIva(double subtotal) {
    return subtotal * FACTOR_IVA;
  }
}
