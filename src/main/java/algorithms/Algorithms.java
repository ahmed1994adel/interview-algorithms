package algorithms;

import lombok.extern.slf4j.Slf4j;

import java.util.*;

@Slf4j
public class Algorithms {

    public void compressCahr(String characters){
        String output="";

        char[] cArray = characters.toCharArray();
        char[] tempArray = new char[cArray.length];

        for(int j=0;j<cArray.length;j++){
            Integer count = 0;
            Integer index = 0;
            for(int i=j;i<cArray.length-1;i++){
                //int last = i;
                if(cArray[j] == cArray[i]){
                    count ++;
                    index=i;
                    if(cArray[j] != cArray[i+1]){
                        break;
                    }
                }
            }
            if(count>0){
                tempArray[j] = cArray[j];
                tempArray[index] = cArray[count];
            }
            else{
                tempArray[j] = cArray[j];
            }

        }

        output = String.valueOf(tempArray);
        log.info("input: "+characters);
        log.info("output: "+output);
        log.info("++++++++++++++++++++++++++++++++");

    }

    public void findBigestTwoNumbers(ArrayList<Integer> list)
    {
        int bigest = 0;
        int seconedBigest = 0;

        for(int i = 0;i<list.size();i++)
        {
            if(i == 0){
                bigest =list.get(i);
                seconedBigest = list.get(i+1);
            }
            if(bigest<seconedBigest){
                int temp = bigest;

                bigest = seconedBigest;
                seconedBigest = temp;
            }
            if(bigest< list.get(i)){
                bigest = list.get(i);
            }
            if(seconedBigest<list.get(i) && (bigest != list.get(i))){
                seconedBigest = list.get(i);

            }
        }
        log.info("first bigest: "+bigest);
        log.info("seconed bigest: "+seconedBigest);
        log.info("++++++++++++++++++++++++++++++++");

    }

    public int solution(int[] A) {
        // write your code in Java SE 8
        int N = A.length;
        Set<Integer> set = new HashSet<>();
        for (int a : A) {
            if (a > 0) {
                set.add(a);
            }
        }
        for (int i = 1; i <= N + 1; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }
        return 0;
    }

    public String solution(String[] A, String[] B, String P) {
        //Get search results from the save contacts for the number you entered.
        TreeSet<String> sortedContacts = new TreeSet<>();
        for (int i = 0; i < B.length; i++){
            if (B[i].contains(P)) {
                sortedContacts.add(A[i]);
            }
        }


        return sortedContacts.isEmpty() ? "NO CONTACT" :
                sortedContacts.first();
    }

    private static Map<Integer, Integer> findSquare(int A, int B, int sqr, int power, Map<Integer, Integer> map) {
        power = new Double(Math.pow(sqr, 2)).intValue();
        int count = 1;
        while (power <= A || power <= B ) {
            power = new Double(Math.pow(power, 2)).intValue();
            if(power >= A && power >= B) {
                findSquare(A, B, ++sqr, new Double(Math.pow(sqr, 2)).intValue(), map);
            }
            count++;
            if(power >= A && power <= B) {
                map.put(sqr, count);
            }

        }
        return map;
    }
    public void sum() {
        //calculate-the-sum-of-all-two-digits-integers-in-an-array**
        int[] arr = {1, 23, 4, 55};
        int sum = 0;
        for (int i : arr) {
            if (Math.abs(i) > 9 && Math.abs(i) < 100) {
                sum += i;
            }
        }
        log.info("sum: "+sum);

    }
    public int solution(int[] A, int X) {
        int N = A.length;
        if (N == 0) {
            return -1;
        }
        int l = 0;
        int r = N - 1;
        while (l < r) {
            int m = (l + r) / 2;
            if (A[m] > X) {
                r = m - 1;
            } else {
                l = m;
            }
        }

        if (A[l] == X) {
            return l;
        }
        return -1;
    }

    public int solution(String[] E) {
        // write your code in Java SE 8
        int[] nums = new int[E.length];
        int i =0;

        for (String e : E) {
            nums[i] = Integer.parseInt(e);
            i++;

        }
        final double BASE_VALUE = ((double) Integer.MIN_VALUE) - 1;
        double firstMax = BASE_VALUE;
        double secMax = BASE_VALUE;
        double thirdMax = BASE_VALUE;
        for (int num : nums) {
            if (num > firstMax) {
                thirdMax = secMax;
                secMax = firstMax;
                firstMax = num;
            }
            else if (num > secMax && num < firstMax) {
                thirdMax = secMax;
                secMax = num;
            }
            else if (num > thirdMax && num < firstMax && num < secMax) {
                thirdMax = num;
            }
        }
        return thirdMax == BASE_VALUE ? (int) firstMax : (int) thirdMax;

    }

    public static int filledOrders(List<Integer> order, int k) {
        // Write your code here
        int count=0;
        Collections.sort(order);

        for(int i=0;i<order.size();i++){

            if(order.get(i)<=k){
                count++;
                k=k-order.get(i);
            }


        }
        return count;

    }

    public static long nearlySimilarRectangles(List<List<Long>> sides) {
        // Write your code here
        long res = 0;
        for(int i = 0; i < sides.size(); i++)
        {
            for(int j = i + 1; j < sides.size(); j++)
            {

                if (sides.get(i).get(0) * sides.get(j).get(1) ==
                        sides.get(i).get(1) * sides.get(j).get(0))
                {
                    res++;
                }
            }
        }
        return res;

    }

    /*
     * Complete the 'minOperations' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER_ARRAY arr
     *  2. INTEGER threshold
     *  3. INTEGER d
     */

    public static int minOperations(List<Integer> arr, int threshold, int d) {
        // Write your code here
        int MAX = 100000;
        int n = arr.size();

        Vector<Integer> []v = new Vector[MAX];
        for(int i = 0; i < v.length; i++){
            v[i] = new Vector<Integer>();
        }

        for(int i = 0; i < n; i++)
        {
            int cnt = 0;
            v[arr.get(i)].add(0);
            while (arr.get(i) > 0)
            {
                arr.set(i ,arr.get(i)/d);
                cnt++;
                v[arr.get(i)].add(cnt);
            }
        }

        int ans = Integer.MAX_VALUE;

        for(int i = 0; i < MAX; i++)
        {
            if (v[i].size() >= threshold)
            {
                int move = 0;
                Collections.sort(v[i]);
                for(int j = 0; j < threshold; j++)
                {
                    move += v[i].get(j);
                }
                ans = Math.min(ans, move);
            }
        }

        return ans;





    }


}
