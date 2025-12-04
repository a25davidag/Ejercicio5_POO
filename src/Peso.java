public class Peso {

    private double peso;

    public Peso(String medida,double peso) {

        if(medida.equals("G")){
            this.peso = peso/100;
        }else if(medida.equals("LB")){
            this.peso = peso*0.453;
        }else if(medida.equals("LI")){
            this.peso = peso * 14.59;
        } else if (medida.equals("OZ")) {
            this.peso = peso * 0.02835;
        } else if (medida.equals("P")) {
            this.peso = peso * 0.00155;
        } else if (medida.equals("K")) {
            this.peso = peso;
        } else if (medida.equals("Q")) {
            this.peso = peso * 43.3;
        }

    }



    public double getPeso(String unidad)throws Exception{
        if(unidad.equals("LB")){
            return peso * 0.453;
        }else if(unidad.equals("LI")){
            return peso * 14.59;
        }else if(unidad.equals("OZ")){
            return peso * 0.02835;
        }else if(unidad.equals("P")){
            return peso * 0.00155;
        }else if(unidad.equals("K")){
            return peso;
        }else if(unidad.equals("G")){
            return peso * 1000;
        }else if(unidad.equals("Q")){
            return peso * 43.3;
        }else{
            throw new Exception("Unidad deconocidos ");
        }
    }


}
