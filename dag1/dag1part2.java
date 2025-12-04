public class dag1part2 {
    public static void main(String[] args) {
        try {
            Reader reader = new Reader("/home/isakb/Documents/Chalmers/Java/javaövning/adventOfCode/dagnr1/comb.txt");

            int passedZero = 0;
            int dial = 50;

            while (reader.hasNext()) {
                String rad = reader.next();

                int siffra = 0;
                for (int i = 1; i < rad.length(); i++) {
                    char c = rad.charAt(i);
                    siffra = siffra * 10 + (c - '0');
                }

                int tempDial = dial;
                int step = (rad.charAt(0) == 'R') ? 1 : -1;

                for (int i = 0; i < siffra; i++) {
                    tempDial += step;
                    if (tempDial > 99) tempDial = 0;
                    if (tempDial < 0) tempDial = 99;
                    if (tempDial == 0) passedZero++;
                }

                if (rad.charAt(0) == 'R') {
                    dial = (dial + siffra) % 100;
                } else {
                    dial = ((dial - siffra) % 100 + 100) % 100;
                }
            }

            reader.close();
            System.out.println("Number of times zero was passed: " + passedZero);

        } catch (Exception e) {
            System.out.println("Fel: " + e.getMessage());
        }
    }
}
