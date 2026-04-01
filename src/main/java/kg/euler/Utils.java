package kg.euler;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

public class Utils {

    public static List<Long> primeCache = new ArrayList<>();
    public static BitSet primeSieve = new BitSet();

    static List<Long> generatePrimeList(long num) {
        //sieveBitSet(100);
        int size = primeCache.size();
        long lastVal = size == 0 ? 1 : primeCache.get(size - 1);
        for(long i = lastVal + 1; i <= num; i++) {
            if(checkPrime(i)) {
                primeCache.add(i);
            }
        }
        return primeCache;
    }

    public static void sieveBitSet(int size) {
        primeSieve = new BitSet(size);
        primeSieve.set(0, size-1);
        primeSieve.clear(0);
        int i = 2;
        while (true) {
            int val = i * i;
            for(int j = val; j < size; j+=i) {
                primeSieve.clear(j);
            }
            if(i > Math.sqrt(size)-1) {
                break;
            }
            i++;
        }
        System.out.println(primeSieve);
    }

    static boolean isPrime(int number) {
        return primeSieve.get(number);
    }

    static boolean checkPrime(long num) {
        if(num == 1) {
            return false;
        }
        for(int i = 0; i < primeCache.size(); i++) {
            long iValue = primeCache.get(i);
            if(!(iValue < (num/2) + 1)) {
                break;
            }
            if(num % iValue == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean checkPrimeNonCache(long num) {
        if(num == 1) {
            return false;
        }
        if(primeCache.get(primeCache.size()-1) < num) {

            for(int i = 2; i < num/2 + 1 ; i++) {
                if (num % i == 0) {
                    return false;
                }
            }
            System.out.println("another prime " + num);
            return true;
        }
        for(int i = 0; i < primeCache.size(); i++) {
            long iValue = primeCache.get(i);
            if(!(iValue < (num/2) + 1)) {
                break;
            }
            if(num % iValue == 0) {
                return false;
            }
        }
        return true;
    }

    record Pair<L, R>(L left, R right){};
}
