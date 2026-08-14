public class BichinhoVirtual {

    //Atributos

    private String nome;
    private int fome;
    private int energia;
    private String humor;


    //Metodos e Construtores

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public int getFome(){
        if (fome == 100){
            IO.println("Estou faminto!");
        } else if (fome <= 70 && fome >= 41) {
            IO.println("Estou com fome!");
        } else if (fome <= 40 && fome >= 1) {
            IO.println("Estou sem fome!");
        }else {
            IO.println("Estou saciado!");
        }
        return fome;
    }

    public void setFome(int fome){
        this.fome = fome;
    }

    public int getEnergia(){
        if (energia == 100){
            IO.println("Cheio de energia!");
        } else if (energia <= 70 && energia >= 41) {
            IO.println("Energia!");
        } else if (energia <= 40 && energia >= 1) {
            IO.println("Estou icando sem energia!");
        }else {
            IO.println("Dormindo!");
        }
        return energia;
    }

    public void setEnergia(int energia){
        this.energia = energia;
    }

    public String getHumor(){
        if (fome == 0 && energia == 0){
            IO.println("Estou muito bem!");
        } else if (fome <= 70 && energia <= 70 && fome >= 41 && energia >= 41) {
            IO.println("Estou bem!");
        } else if (fome <= 40 && fome >= 1 && energia <= 40 && energia >= 1 ) {
            IO.println("Estou ficando triste!");
        }else {
            IO.println("Estou mal!");
        }
        return humor;
    }








}
