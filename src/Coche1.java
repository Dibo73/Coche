public class coche1 extends Coche {
    public coche1() {
    }

    @Override
    //metodo el cual pisa al de la clase main
    public void informacion() {
        System.out.println("Modelo: " + getModelo() + " Marca: " + getMarca() + " Anio: " + getAnio());
    }
}
