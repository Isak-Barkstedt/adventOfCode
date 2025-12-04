public class dag2 {
    public static void main(String[] args) {
        String testids = "5959566378-5959623425,946263-1041590,7777713106-7777870316,35289387-35394603,400-605,9398763-9592164,74280544-74442206,85684682-85865536,90493-179243,202820-342465,872920-935940,76905692-76973065,822774704-822842541,642605-677786,3759067960-3759239836,1284-3164,755464-833196,52-128,3-14,30481-55388,844722790-844967944,83826709-83860070,9595933151-9595993435,4216-9667,529939-579900,1077949-1151438,394508-486310,794-1154,10159-17642,5471119-5683923,16-36,17797-29079,187-382";

        String[] ids = testids.split(",");
        long sumInvs = 0;

        for(int i = 0; i < ids.length ; i ++){
            sumInvs += invSumOfSpan(ids[i]);
        }
        System.out.println(sumInvs);

    }

    public static long invSumOfSpan(String ids){
        long min,max;
        long invSum = 0;
        String[] minMax = ids.split("-");
        min = Long.parseLong(minMax[0]);
        max = Long.parseLong(minMax[1]);

        for(long i = min; i <max+1;i++){
            String numString = Long.toString(i);
            if(numString.length() % 2 == 0){
                int middle = numString.length()/2;
                String fsthalf = numString.substring(0,middle);
                String sndhalf = numString.substring(middle);
                
                long pt1 = Long.parseLong(fsthalf);
                long pt2 = Long.parseLong(sndhalf);
                if(pt1 == pt2){
                    invSum = invSum + i;
                };
            }
        }
        return invSum;
    }
}