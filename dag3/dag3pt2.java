public class dag3pt2{
    
    public static void main(String[] args) {
        long joltsum = 0;
        try {

            Reader reader = new Reader("/home/isakb/Documents/Chalmers/Java/javaövning/adventOfCode/dag3/batterys.txt");
            while (reader.hasNext()) {
                String rad = reader.next();

                joltsum += jolts(rad);

            }
        } catch (Exception e) {
            System.out.println("Fel: " + e.getMessage());
        }

        System.out.println(joltsum);

    }

    public static int joltssss(String s){
        int bigIndex = 0;
        int sndIndex = 0;
        Character sndChar = '0';
        Character biggest = '0';
        for(int i = 0 ; i < s.length() - 1; i ++){
            if(biggest - (s.charAt(i)) < 0){
                bigIndex = i;
                biggest = s.charAt(i);
            }
        }

        for(int i = bigIndex + 1; i < s.length(); i ++ ){
            if(sndChar - s.charAt(i) < 0){
                sndIndex = i;
                sndChar = s.charAt(i);
            }
        }
        if(sndChar == '0'){
            sndIndex = bigIndex + 1;
        }
        int jolts = 0;
        jolts += (s.charAt(bigIndex) - '0') * 10 + (s.charAt(sndIndex) - '0');

        return jolts;
    }

    public static long jolts(String s){
        String joltsStr = "000000000000";
        int innerborder = s.length() - 11;
        int startindex = 0;
        
        for(int j = 0; j < 12 ; j ++){
            for(int i = startindex; i < innerborder;i++){
                if(joltsStr.charAt(j) - s.charAt(i) < 0){
                    joltsStr = replaceCharAt(joltsStr, j, s.charAt(i));
                    startindex = i + 1;
                }
            }
            innerborder ++;
        }

        long jolts = Long.parseLong(joltsStr);
        return jolts;
    }

    public static String replaceCharAt(String s, int index, char newChar) {
        return s.substring(0, index) + newChar + s.substring(index + 1);
    }


}