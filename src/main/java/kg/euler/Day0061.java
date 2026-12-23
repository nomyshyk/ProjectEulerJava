package kg.euler;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Day0061 {
    static Predicate<Integer> is4Digit = val -> val >= 1000 && val <=9999;
    static Function<Integer, Integer> fun3 = n -> n * (n + 1) / 2;
    static Function<Integer, Integer> fun4 = n -> n * n;
    static Function<Integer, Integer> fun5 = n -> n * (3 * n - 1) / 2;
    static Function<Integer, Integer> fun6 = n -> n * (2 * n - 1);
    static Function<Integer, Integer> fun7 = n -> n * (5 * n - 3) / 2;
    static Function<Integer, Integer> fun8 = n -> n * (3 * n - 2);

    static Map<Integer, List<Integer>> mapVal = new TreeMap<>();
    static Map<Integer, List<Integer>> numToFormulaMap = new TreeMap<>();
    static Set<Map<Integer, List<Integer>>> setOfPotentialSolutions = new LinkedHashSet<>();
    static Map<Integer, Set<Integer>> prefix2map = new TreeMap<>();
    public static void main(String[] args) {
        long solution = solution(0);
        System.out.println("result is = " + solution);
    }

    static BiFunction<Integer, Integer, Boolean> isEndBeginMatches =
            (a, b) ->
                a % 100 == (b - (b % 100))/100 ||
                        b % 100 == (a - (a % 100))/100;

    static BiFunction<Integer, Integer, Boolean> isPrefix =
            (a, b) -> a % 100 == (b - (b % 100))/100;

    static BiFunction<Integer, Integer, Boolean> isSuffix =
            (a, b) ->  b % 100 == (a - (a % 100))/100;
    static boolean res = false;

    // Find the lowest sum for a set of five primes for which any
    // two primes concatenate to produce another prime.
    static long solution(int max) {
        mapVal = new TreeMap<>();
        //List<Integer> allNums = new ArrayList<>();
        List<Integer> range = IntStream.range(0, 10000).mapToObj(p -> p).toList();

        // populate numToFormulaMap
        genericFunc(range, fun3, 3);
        genericFunc(range, fun4, 4);
        genericFunc(range, fun5, 5);
        genericFunc(range, fun6, 6);
        genericFunc(range, fun7, 7);
        genericFunc(range, fun8, 8);

        numToFormulaMap.keySet().stream()
                .forEach(
                        p -> {
                            Set<Integer> integers = prefix2map.getOrDefault(getPrefix(p), new TreeSet<>());
                            integers.add(p);
                            prefix2map.put(getPrefix(p), integers);
                        }
                );

        for (int i = 10; i <= 99; i++) {
            readMap(i);
        }
        System.out.println(setOfPotentialSolutions);

        for(Map<Integer, List<Integer>> map: setOfPotentialSolutions) {
            List<List<Integer>> listOfBuckets = new ArrayList<>();
            for(Map.Entry<Integer, List<Integer>> entry : map.entrySet()) {
                List<Integer> values = entry.getValue();
                listOfBuckets.add(values);
            }
            List<Integer> list = new ArrayList<>();
            checkIfUniqueInBuckets(listOfBuckets, 0, list);
            if(res) {
                int total = map.keySet().stream().reduce((a, b) -> a + b).get();
                return total;
            }
        }
        return 0;
    }

    static void readMap(int val2first) {
        Set<Integer> numsOfThis2Prefix = prefix2map.getOrDefault(val2first, null);
        if(numsOfThis2Prefix == null) {
            return;
        }

        for(int num : numsOfThis2Prefix) {
            if(val2first == getSuffix(num)) {
                return;
            }
            LinkedHashSet<Integer> set = new LinkedHashSet<>();
            Map<Integer, List<Integer>> checkedMap = new LinkedHashMap<>();
            readMap(getSuffix(num), 0, set, num, checkedMap);
        }
    }

    static void readMap(int val2first, int depth, LinkedHashSet<Integer> set, int number, Map<Integer, List<Integer>> checkedMap) {
        if(depth >= 6 || set.size() >=6 || set.contains(number)) {
            return;
        }
        List<Integer> integers = numToFormulaMap.get(number);
        if(integers.size()==1 && isInCheckedMap(checkedMap, number, integers)) {
            return;
        }

        Set<Integer> numsOfThis2Prefix = prefix2map.getOrDefault(val2first, null);
        if(numsOfThis2Prefix == null) {
            return;
        }

        depth++;
        LinkedHashSet<Integer> setNew = new LinkedHashSet<>(set);
        Map<Integer, List<Integer>> newCheckedMap = new LinkedHashMap<>(checkedMap);
        newCheckedMap.put(number, integers);

        setNew.add(number);
        for(int num : numsOfThis2Prefix) {
            if(depth == 6) {
                List<Integer> arr = new ArrayList<>(setNew);
                if (String.valueOf(arr.get(0)).substring(0, 2).equals(
                        String.valueOf(arr.get(5)).substring(2, 4))
                ) {
                    System.out.println("Bingo");
                    System.out.println(newCheckedMap);
                    System.out.println("val2first=" + val2first + ", num=" +num + ", " + numsOfThis2Prefix + " depth=" + depth +
                            ", setNew=" + setNew);
                    setOfPotentialSolutions.add(newCheckedMap);
                }

            }
            if(val2first == getSuffix(num)) {
                return;
            }

            readMap(getSuffix(num), depth, setNew, num, newCheckedMap);
        }
    }


    static void genericFunc(List<Integer> list, Function<Integer, Integer> function, int argNum) {
        list.stream().map(p -> function.apply(p))
                .filter(is4Digit).forEach(p -> {
                    List<Integer> integers = numToFormulaMap.getOrDefault(p, new ArrayList<>());
                    integers.add(argNum);
                    numToFormulaMap.put(p, integers);
                });
    }

    static int getPrefix(int num) {
        return (num - (num % 100)) / 100;
    }

    static int getSuffix(int num) {
        return num % 100;
    }

    public static boolean isInCheckedMap(Map<Integer, List<Integer>> checkedMap, int num, List<Integer> grades) {
        if (checkedMap.values().isEmpty()) {
            return false;
        }
        return checkedMap.values().stream().filter( p -> p.size()==1)
                .flatMap(p -> p.stream().filter(v -> grades.contains(v))).toList().stream().count()>0;
    }

    static void checkIfUniqueInBuckets(List<List<Integer>> listOfBuckets, int pos, List<Integer> listToCheck) {

        if(listOfBuckets.size() <= pos) {
            System.out.println("wow congrats " + listToCheck);
            res = true;
            return;
        }

        if(!listToCheck.isEmpty()) {
            Map<Integer, Integer> map = new LinkedHashMap<>();
            for(int val : listToCheck) {
                int cnt = map.getOrDefault(val, 0);
                if(cnt >= 1) {
                    return;
                }
                map.put(val, ++cnt);
            }
        }

        List<Integer> integers = listOfBuckets.get(pos);
        for(int i = 0; i < integers.size(); i++) {
            List<Integer> newListToCheck = new ArrayList<>(listToCheck);
            newListToCheck.add(integers.get(i));
            checkIfUniqueInBuckets(listOfBuckets, pos+1, newListToCheck);
        }
    }
}
