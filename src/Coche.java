import java.util.Scanner;
public class Coche {
    int anio;
    String marca;
    String modelo;
//getters y setters para anio, marca y modelo
    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
//metodo informacion que despues sera pisado por la clase coche1
    public void informacion(){
        System.out.println("No hay coche");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Coche coche1 = new coche1();
        int j=0;
        //bucle que permite poner años hasta que el año introducido sea mayor o igual que 1886 (año del 1º coche)
        do {
            System.out.println("Introduce el año: ");
            coche1.setAnio(sc.nextInt());
            if (coche1.getAnio() <= 1886) {
                System.out.println("El año del coche debe ser mayor a 1886 (año del 1º coche)");
            }else{
                j=2;
            }
        }while (j<1);
        sc.nextLine();
//se define la marca
        System.out.println("Introduce la marca: ");
        coche1.setMarca(sc.nextLine());
//se define el modelo
        System.out.println("Introduce el modelo: ");
        coche1.setModelo(sc.nextLine());
//se invoca al metodo informacion
        coche1.informacion();

        sc.close();
    }
}