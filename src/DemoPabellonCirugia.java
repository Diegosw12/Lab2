import java.util.Scanner;

public class DemoPabellonCirugia {
    PabellonCirugia [] misPabellones = new PabellonCirugia[6];
    Scanner sc = new Scanner (System.in);
    public static void main (String[]args){
        DemoPabellonCirugia p = new DemoPabellonCirugia();
        p.procesa();
    }

    public void procesa(){

        for (int i=0; i<misPabellones.length; i++){
            System.out.println("Pabellon " + (i+1));
            System.out.println("Numero: ");
            int numero = sc.nextInt();
            System.out.println("Especialidad: ");
            String especialidad = sc.next();

            misPabellones[i]= new PabellonCirugia(numero, especialidad);
        }

        for (int i = 1; i < misPabellones.length; i+=2){
            misPabellones[i].setEstado(Estado.OCUPADO);
        }

        for (PabellonCirugia pc : misPabellones){
            System.out.println(pc.toString());
        }

        for (int i = 0; i < misPabellones.length; i++) {
            for (int j = i+1; j < misPabellones.length; j++) {
                if (misPabellones[i].equals(misPabellones[j])){
                    System.out.println("Los pabellones iguales son: 0" + (i+1) + " y " + (j+1));
                }
            }
        }
    }
}
