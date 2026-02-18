/*

    Check if list contains a prime number or not??

 */

import java.util.Arrays;
import java.util.List;

public class CheckIfListContainsPrimeNumber {

    public static void main(String[] args) {

        List<Integer>  wordList = Arrays.asList(5,6,8,3,9,17);

        List<Integer> ans = wordList.stream().filter(CheckIfListContainsPrimeNumber::isPrime).toList();
        System.out.println(ans);

    }

    public static boolean isPrime(int num){
        if(num <= 1) return false;

        for(int i=2 ; i<= Math.sqrt(num); i++){
            if(num % i ==0) return false;
        }
        return true;
    }


}
