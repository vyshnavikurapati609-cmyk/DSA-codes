package CodeForces;
import java.util.*;

public class GuessNumber {
    

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int l=1;
        int r=1000000;
        while(l<r){
            int mid=(l+r+1)/2;

            System.out.println(mid);
            System.out.flush();
            String response=sc.next();

            if(response.equals("<")){
                r=mid-1;
            }else{
                l=mid;
            }
        }
        System.out.println("! " +l);
        System.out.flush();
        sc.close();
    }

}
