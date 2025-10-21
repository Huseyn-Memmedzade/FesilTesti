package map;

public class FesilTesti {

    public static void main(String[] args) {


        Fesil cariFesil = Fesil.PAYIZ;


        switch (cariFesil) {
            case YAY -> {
                System.out.println("İstirahət vaxtıdır");


            }
            case QIS -> {
                System.out.println("Qar topu oynamaq olar");

            }
            case YAZ, PAYIZ -> {
                System.out.println("Hava sərindir");

            }

        }


    }


}
