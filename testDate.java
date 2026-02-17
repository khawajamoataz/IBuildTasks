
package exersise1;
import java.util.Date ;

public class testDate {
    public static void main(String[] args) {
        Date myDate = new Date();
        long[] times = {10000L, 100000L, 1000000L, 10000000L, 100000000L, 100000000L, 1000000000L, 1000000000L, 10000000000L,100000000000L};
        for (long t : times){
            myDate.setTime(t);
            System.out.println(myDate.toString());
            
        }
    }

}
