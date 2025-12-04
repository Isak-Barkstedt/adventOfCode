public class dag4pt2{
    public static void main(String[] args) {
        int numrows = 138;
        String[] rows = new String[numrows];
    
        try {
            // Skapa reader-objektet med filens sökväg
            Reader reader = new Reader("/home/isakb/Documents/Chalmers/Java/javaövning/adventOfCode/dag4/diagram.txt");

            int counter = 0;

            // Läs rad för rad
            while (reader.hasNext()) {
                String rad = reader.next();
                rows[counter] = rad;
                counter ++;
            }

            // Stäng filen
            reader.close();

        } catch (Exception e) {
            System.out.println("Fel: " + e.getMessage());
        }

        int rowlength = rows[0].length();
        int accessable = 0;
        boolean change = true;
        int lastAccessable = 0;

        while(change){

        
            for(int i = 1; i < numrows - 1; i++){
                for(int j = 0; j < rowlength;j++ ){
                    int adjcount = 0;
                        
                    
                    
                    if(j != 0){
                        if(rows[i-1].charAt(j-1) == '@'){
                            adjcount++;
                        }
                        if(rows[i+1].charAt(j-1) == '@'){
                            adjcount++;
                        }
                        if(rows[i].charAt(j-1) == '@'){
                            adjcount++;
                        }
                    }

                    if(rows[i-1].charAt(j) == '@'){
                        adjcount++;
                    }
                    if(rows[i+1].charAt(j) == '@'){
                        adjcount++;
                    }
                    
                    if(j != rowlength -1){
                        if(rows[i-1].charAt(j+1) == '@'){
                            adjcount++;
                        }
                        if(rows[i].charAt(j+1) == '@'){
                            adjcount++;
                        }
                        if(rows[i+1].charAt(j+1) == '@'){
                            adjcount++;
                        }
                    }
                    

                    if(adjcount <4 && rows[i].charAt(j) == '@'){
                        accessable++;
                        rows[i] = replaceCharAt(rows[i], j, '.');
                    }
                }
            }

            if(accessable == lastAccessable){
                change = false;
            } else{
                lastAccessable = accessable;
            }
        }

        System.out.println(accessable);
    }

    public static String replaceCharAt(String s, int index, char newChar) {
        return s.substring(0, index) + newChar + s.substring(index + 1);
    }

}