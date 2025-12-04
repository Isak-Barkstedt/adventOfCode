public class dag1 {
    public static void main(String[] args) {
        try {
            // Skapa reader-objektet med filens sökväg
            Reader reader = new Reader("/home/isakb/Documents/Chalmers/Java/javaövning/adventOfCode/dagnr1/comb.txt");

            int zeros = 0;
            int passedzero = 0;
            int dial = 50;

            // Läs rad för rad
            while (reader.hasNext()) {
                String rad = reader.next();
                int siffra = 0;
                
                for(int i = 1; i < rad.length(); i ++){
                    char c = rad.charAt(i);
                    siffra = siffra + ((c - '0') * pow10(rad.length() - (1 + i)));
                }

                if(rad.charAt(0) == 'R'){
                    dial += siffra;
                    while(dial > 99){
                        dial -= 100;
                        passedzero ++;
                    }
                    if(dial == 0){
                       zeros ++;
                    }
                }else{
                    dial -= siffra;
                    while(dial < 0){
                        dial += 100;
                        passedzero ++;
                    }
                    if(dial == 0){
                        zeros++;
                    }
                }
                if(rad.charAt(0) == 'R') {
                    passedzero += (dial + siffra) / 100;
                    dial = (dial + siffra) % 100;
                } else {
                    int temp = dial - siffra;
                    // hur många gånger vi går under 0?
                    passedzero += (-temp + 99) / 100;
                    dial = ((dial - siffra) % 100 + 100) % 100; // säkerställ att 0-99
                }

            }

            // Stäng filen
            reader.close();
            System.out.println("number of zeros");
            System.out.println(zeros);
            System.out.println("Number of times zero was passed");
            System.out.println(passedzero);

        } catch (Exception e) {
            System.out.println("Fel: " + e.getMessage());
        }

    }

    public static int pow10(int times){
        int num = 1;
        for(int i = 0; i < times; i++ ){
            num = num * 10;
        }
        return num;
    }
}