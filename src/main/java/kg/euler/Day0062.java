package kg.euler;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class Day0062 {

    public static void main(String[] args) {
        long solution = solution(10000, 5);

        System.out.println("result is = " + BigInteger.valueOf(solution).pow(3));
    }

    // Find the smallest cube for which exactly five permutations of its digits are cube.
    static long solution(int max, int numsAwait) {

        Map<String, Integer> numOfOccurencesMapHash = new TreeMap<>();
        Map<String, List<Integer>> numOfOccurencesListMap = new TreeMap<>();
        for(int i = 100; i <= max; i++) {
            BigInteger pow3 = BigInteger.valueOf(i).pow(3);
            Map<Integer, Integer> countsOfDigitsMap = countNumsInBigInteger(pow3);
            //
            String hashOfMap = getHashOfMap(countsOfDigitsMap);
            int occursPerMap = numOfOccurencesMapHash
                    .getOrDefault(hashOfMap, 0)+1;

            List<Integer> list = numOfOccurencesListMap
                    .getOrDefault(hashOfMap, new ArrayList<>());


            numOfOccurencesMapHash.put(hashOfMap, occursPerMap);
            list.add(i);
            numOfOccurencesListMap.put(hashOfMap, list);

            if(numsAwait == occursPerMap) {
                System.out.println();
                List<Integer> resultList = numOfOccurencesListMap.get(hashOfMap);
                System.out.println("oops we found numbers " + resultList);
                return resultList.stream().min(Integer::compareTo).get();
            }
        }

        return 0;
    }

    static Map<Integer, Integer> countNumsInBigInteger(BigInteger number) {
        String stringNum = number.toString();
        Map<Integer, Integer> map = new TreeMap<>();
        for(int i = 0; i < stringNum.length(); i++) {
            int c = Character.getNumericValue(stringNum.charAt(i));
            int cnt = map.getOrDefault(c, 0);
            map.put(c, ++cnt);
        }
        return map;
    }

    static String getHashOfMap(Map<Integer, Integer> map) {
        Set<Map.Entry<Integer, Integer>> entries = map.entrySet();
        StringBuffer sb = new StringBuffer();
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            sb.append(entry.getKey()).append("-").append(entry.getValue()).append(",");
        }
        return sb.toString();
    }
}
