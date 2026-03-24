import java.util.Objects;

public class PabellonCirugia {
    //Atributos
    private int numero;
    private String especialidad;
    private Estado estado;
    //Constructor
    public PabellonCirugia (int numero, String especialidad){
        this.numero = numero;
        this.especialidad = especialidad;
        estado = Estado.DISPONIBLE;
    }
    //Metodos
    public int getNumero (){
        return this.numero;
    }

    public String getEspecialidad(){
        return this.especialidad;
    }

    public Estado getEstado(){
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String toString(){

        return "Numero: " + numero + "," + " Especialidad: " + especialidad + "," + " Estado: " + estado.name().toLowerCase();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PabellonCirugia that = (PabellonCirugia) o;
        return numero == that.numero;
    }

}
