public class Farve{
    private int r;
        int g;
        int b;
        //Normalize bruges til at holde spektrum indefor 0-255 her er vores lolcow farve
    private static int normalize (int spektrum) {
        if (spektrum < 0)
            return 0;
        if (spektrum > 255)
            return 255;
        return spektrum;
                        //Den sidste return er der fordi
                        // Du skal return spektrum i tilfælde
                        //af det hverken er <0 eller >255.
    }
    //set metode kan ændre farvens RBG værdier.
    public void set (int r, int g, int b) {
        /* This.() betyder den pågældende int variable,
         Ellers ville den prøve at snakke med public void set metoden og dens integers.
         */
        this.r = normalize(r);
        this.g = normalize(g);
        this.b = normalize(b);

    }
    //sort
    public Farve() {
        set(0, 0, 0);
    }
    // set kon.
    public Farve(int r, int g, int b){
        set(r, g, b);
    }
    //kopi kon. // sætter Farven til at være den samme farve, som den Farve, der gives med som parameter
    public Farve(Farve andreFarver){
        this(andreFarver.r, andreFarver.g, andreFarver.b);

    }

    public String toString(){
        if (r == 0 && g == 0 && b == 0) return "Sort";
        if (r == 255 && g == 0 && b == 0) return "RØD";
        if (r == 0 && g == 255 && b == 0) return "GRØN";
        if (r == 0 && g == 0 && b == 255) return "BLÅ";
        return r + "," + g + "," + b;

    }
    public boolean equals(Farve X){
        return X != null && r == X.r && g == X.g && b == X.b;}
        // returner vores true/false farve hvis;
        //X ikke er null og r er det samme som x.r osv.

}