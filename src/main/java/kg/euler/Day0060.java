package kg.euler;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Day0060 {

    static Map<Long, Set<Long>> treeMapOfPrimePairs = new TreeMap<>();
    static int MAX_LEN = 5;
    static int MAX_PRIME = 10000;
    public static void main(String[] args) {

        List<Long> primes = new ArrayList<>();
        Utils.sieveBitSet(MAX_PRIME * MAX_PRIME);
        for(int i = 1; i < MAX_PRIME; i++) {
            if(Utils.isPrime(i)) {
                primes.add((long)i);
            }
        }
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
        Map<Integer, List<List<Long>>> allChains = new TreeMap<>();
        List<List<Long>> vals = new ArrayList<>();

        for(Map.Entry<Long, Set<Long>>  entry: treeMapOfPrimePairs.entrySet()) {
            Set<Long> list = new TreeSet<>();
            for (long val : entry.getValue()) {
                list.add(entry.getKey());
                list.add(val);
                vals.add(new ArrayList<>(list));
                list.clear();
            }
        }
        allChains.put(2, vals);

        for(int i = 3; i <= MAX_LEN; i++) {
            List<List<Long>> sets = allChains.get(i-1);
            List<List<Long>> copysets = new ArrayList<>();
            if (sets == null) {
                continue;
            }
            for(List<Long> set : sets) {
                Set<Long> valsConnect = treeMapOfPrimePairs.get(set.get(set.size() - 1));
                for (long perebor : valsConnect) {
                    boolean keyInListToCheck = isKeyInListToCheck(perebor, new TreeSet<>(set));
                    if(keyInListToCheck) {
                        List<Long> copy = new ArrayList<>(set);
                        copy.add(perebor);
                        copysets.add(new ArrayList<>(copy));
                    }
                }
            }
            allChains.put(i, copysets);
        }

        List<List<Long>> results = allChains.get(MAX_LEN);
        long minSumma = Integer.MAX_VALUE;
        for(List<Long> result : results) {
            minSumma = Math.min(minSumma, result.stream().reduce((a, b) -> a + b).get());
        }

        return minSumma;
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
        return Utils.isPrime(l1)
                && Utils.isPrime(l2);
    }

}
