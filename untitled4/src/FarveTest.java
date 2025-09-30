public class FarveTest {
    public static void main(String[] args) {
        Farve sort = new Farve();
        System.out.println("Default contructor farve "+ sort);

        Farve brunForventet = new Farve(153, 102, 51);
        System.out.println("set contructor farve: " + brunForventet);

        Farve xeroxAfBrunAfBrun = new Farve(brunForventet);
        System.out.println("xeroxAfBrun" + xeroxAfBrunAfBrun);

        Farve blå = new Farve(0, 0, 255);
        System.out.println("set constructor farve 2 "+ blå);

        Farve lolcow = new Farve(1000, 800, -1);
        System.out.println("normSpektrum" + lolcow);


        blå.set(153, 0 , 153); // det mørklilla
        System.out.println("brugt set til at få blå til lilla: " + blå);

        Farve Groen = new Farve(0, 255, 0);
        System.out.println("Grøn er grøn? " + Groen);
        System.out.println(Groen.equals(new Farve(0, 255, 0)));




    }
}