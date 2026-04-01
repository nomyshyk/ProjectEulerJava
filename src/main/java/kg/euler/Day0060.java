package kg.euler;

import jdk.jshell.execution.Util;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Day0060 {

    static Map<Long, Set<Long>> treeMapOfPrimePairs = new TreeMap<>();
    public static void main(String[] args) {

        List<Long> primes = Utils.generatePrimeList(10000);
        System.out.println(primes.get(primes.size()-1));
        Utils.sieveBitSet(10000000);
        long solution = solution(primes);
        System.out.println("result is = " + solution);
    }

    // Find the lowest sum for a set of five primes for which any
    // two primes concatenate to produce another prime.
    static long solution(List<Long> primes) {
        for (int i = 0; i < primes.size(); i++) {

            for (int j = 0; j < primes.size(); j++) {

                if(i >= j) {
                    continue;
                }
                if(checkChangedOrder(primes.get(i), primes.get(j))) {
                    long arr[] = new long[2];
                    arr[0] = primes.get(i);
                    arr[1] = primes.get(j);
                    Set<Long> orSetDefaultA = treeMapOfPrimePairs.getOrDefault(arr[0], new TreeSet<>());
                    Set<Long> orSetDefaultB = treeMapOfPrimePairs.getOrDefault(arr[1], new TreeSet<>());

                    orSetDefaultA.add(arr[1]);
                    orSetDefaultB.add(arr[0]);
                    treeMapOfPrimePairs.put(arr[0], orSetDefaultA);
                    treeMapOfPrimePairs.put(arr[1], orSetDefaultB);
                }
            }
        }
        return uniquePrimeList();
    }

    static long uniquePrimeList() {
        Set<Long> mapToCollectUniques = new TreeSet<>();
        for (Map.Entry<Long, Set<Long>> longs : treeMapOfPrimePairs.entrySet()) {

            boolean keyInListToCheck = isKeyInListToCheck(longs.getKey(), mapToCollectUniques);
            if(keyInListToCheck) {
                mapToCollectUniques.add(longs.getKey());
            }
            if(mapToCollectUniques.size() == 4) {
                System.out.println(mapToCollectUniques);
                return mapToCollectUniques.stream().reduce(Long::sum).get();
                //break;
            }
        }
        return 0;
    }

    static boolean isKeyInListToCheck(long key, Set<Long> values) {
        Set<Long> longs = treeMapOfPrimePairs.get(key);
        if (longs == null) {
            return false;
        }
        for(long val : values) {
            if(key == val) {
                return false;
            }
            boolean isFound = false;
            for(long prime : longs) {

                if(val == prime) {
                    isFound = true;
                }
            }
            if (!isFound) {
                return false;
            }
        }
        return true;
    }

    static boolean checkChangedOrder(long a, long b) {
        long l1 = Long.parseLong(String.format("%s%s", a, b));
        long l2 = Long.parseLong(String.format("%s%s", b, a));
//        if(l1 > Utils.getMaxCachePrimeVal()) {
//            Utils.generatePrimeList(l1);
//        }
//        if(l2 > Utils.getMaxCachePrimeVal()) {
//            Utils.generatePrimeList(l2);
//        }

        return Utils.checkPrime(l1)
                && Utils.checkPrime(l2);
    }

}
