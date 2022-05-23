package algorithms;

import algorithms.oop.ListNode;
import lombok.extern.slf4j.Slf4j;
import lombok.val;

import java.math.BigInteger;
import java.util.*;

@Slf4j
public class Algorithms {

    public void compressCahr(String s) {
//        String: aaccbbaa
//        compress: a2c2b2a2
//        decompress: aaccbbaa

        String ans = "";
        for (int i = 0 ; i < s.length(); i++) {
            int count = 1;
            while (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
                count++;
                i++;
            }
            ans += s.charAt(i);
            if (count > 1) {
                ans += count;
            }
        }
        System.out.println("String: "+s);
        System.out.println("compress: "+ans);
        System.out.println("decompress: "+decompress(ans));

    }

    public String decompress(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); ) {
            char c = '\0';
            for (; i < str.length() && !Character.isDigit(str.charAt(i)); ++i){
                sb.append(c = str.charAt(i));
            }
            int n = 0;
            for (; i < str.length() && Character.isDigit(str.charAt(i)); ++i){
                n = n * 10 + str.charAt(i) - '0';
            }
            for (; n > 1; n--){
                sb.append(c);
            }
        }
        return sb.toString();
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
        //Collections.sort(order, Collections.reverseOrder());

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

    public static List<String> processLogs(List<String> logs, int threshold) {
        // Write your code here
        List<String> senderList = new ArrayList<>();
        List<String> recipientList = new ArrayList<>();
        List<String> amountList = new ArrayList<>();
        for(String log:logs){
            String[] splites = log.split(" ");
            senderList.add(splites[0]);
            recipientList.add(splites[1]);
            amountList.add(splites[2]);

        }

        Map<String,Integer> map = new HashMap<>();
        for(String x:senderList){
            if (map.containsKey(x)) {
                map.put(x, map.get(x) + 1);
            } else {
                map.put(x, 1);
            }

        }

        List<Integer> list = new ArrayList<>(map.values());
        //Collections.sort(list);
        Collections.sort(list, Collections.reverseOrder());


        //System.out.println("employeeByKey:"+list);
        //System.out.println("map:"+map);
        //System.out.println(senderList);
        //System.out.println(recipientList);
        //System.out.println(amountList);

        List<String> output = new ArrayList<>();
        int size = 0;
        while(size < threshold){

            Integer value = list.get(size);
            for (Map.Entry<String, Integer> pair : map.entrySet()) {
                if(pair.getValue() == value){
                    output.add(pair.getKey());
                }
            }

            size++;
        }



        return output;

    }

    public static int getMinimumDays(List<Integer> parcels) {
        int days=0;
        // Write your code here

        days = recursion(parcels,days);


        return days;
    }
    public static int recursion(List<Integer> parcels,int days){
        int small = Integer.MAX_VALUE;
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<parcels.size();i++){
            if( ( small > parcels.get(i) ) && ( parcels.get(i) !=0 ) ){
                small = parcels.get(i);
            }
        }
        for(Integer parcel:parcels){
            if(small <= parcel){
                int value = parcel - small;
                list.add(value);
            }
            else{
                list.add(parcel);
            }
        }
        List<Integer> sorted = new ArrayList<>(list);
        Collections.sort(sorted);
        if(sorted.get(sorted.size()-1) == 0){
            days++;
            return days;
        }
        else{
            for(Integer l:list){
                if(l>0){
                    days++;
                    recursion(list,days);
                }
            }
        }
        return days;

    }

    public static int findTotalPower(List<Integer> power) {
        // Write your code here
        int result = 0;
        List<Integer> sums = new ArrayList<>();
        for(int i=0;i<power.size();i++){
            for(int j=i;j<power.size();j++){
                if((i == 0 && j == 0) || (i == power.size()-1)){
                    result += power.get(i)*power.get(j);
                    sums.add(power.get(i)*power.get(j));
                }
                else{
                    int min = 0;
                    if(power.get(i) <= power.get(j)){
                        min = power.get(i);
                    }
                    else{
                        min = power.get(j);
                    }
                    int sum = power.get(i) + power.get(j);
                    result += min*sum;
                    sums.add(min*sum);

                }

            }
        }

        return result;

    }

//    STDIN    FUNCTION
//-----    --------
//        3     →  power[] size n = 3
//            2     →  power = [2, 1, 3]
//            1
//            3

//    Power[0,0] = min([2]) * sum([2])             = 2 * 2 = 4
//    Power[0,1] = min([2, 1]) * sum([2, 1])       = 1 * 3 = 3
//    Power[0,2] = min([2, 1, 3]) * sum([2, 1, 3]) = 1 * 6 = 6
//    Power[1,1] = min([1]) * sum([1])             = 1 * 1 = 1
//    Power[1,2] = min([1, 3]) * sum([1, 3])       = 1 * 4 = 4
//    Power[2,2] = min([3]) * sum([3])             = 3 * 3 = 9
//    Overall sum: 27

    public static int display(int n, int[] a) {
    {
        int sum = 0;
        for (int i = 0; i < n; i++)
            sum = (int) (sum + Math.pow(a[i], i));
            return sum;
        }
    }

    // Function to count the number of ways
    //Count possible combinations of pairs with adjacent elements from first N numbers
    public int ways(int n)
    {
        // If there is a single number left
        // it will form singleton
        if (n == 1)
        {
            return 1;
        }

        // if there are just 2 numbers left,
        // they will form a pair
        if (n == 2)
        {
            return 2;
        }
        else
        {
            return ways(n - 1) + ways(n - 2);
        }
    }

    public static boolean hasPairWithSum(int[] intArray, int sum) {

        //Google Example
        HashSet<Integer> mySet = new HashSet<Integer>();
        for(int x:intArray){
            if (mySet.contains(x)) {
                return true;
            }
            mySet.add(sum - x);
        }
        return false;
    }

    public int getMaxProfit(int[] stockPrices) {

        if (stockPrices.length < 2) {
            throw new IllegalArgumentException("Getting a profit requires at least 2 prices");
        }

        // we'll greedily update minPrice and maxProfit, so we initialize
        // them to the first price and the first possible profit
        int minPrice = stockPrices[0];
        int maxProfit = stockPrices[1] - stockPrices[0];

        // start at the second (index 1) time
        // we can't sell at the first time, since we must buy first,
        // and we can't buy and sell at the same time!
        // if we started at index 0, we'd try to buy *and* sell at time 0.
        // this would give a profit of 0, which is a problem if our
        // maxProfit is supposed to be *negative*--we'd return 0.
        for (int i = 1; i < stockPrices.length; i++) {
            int currentPrice = stockPrices[i];

            // see what our profit would be if we bought at the
            // min price and sold at the current price
            int potentialProfit = currentPrice - minPrice;

            // update maxProfit if we can do better
            maxProfit = Math.max(maxProfit, potentialProfit);

            // update minPrice so it's always
            // the lowest price we've seen so far
            minPrice = Math.min(minPrice, currentPrice);
        }

        return maxProfit;
    }

    // Function to return the sum of a
    // triplet which is closest to x
    public int sumX(int arr[], int x)
    {

        // To store the closest sum
        int closestSum = Integer.MAX_VALUE;

        // Run three nested loops each loop
        // for each element of triplet
        for(int i = 0; i < arr.length ; i++)
        {
            for(int j = i + 1; j < arr.length; j++)
            {
                for(int k = j + 1; k < arr.length; k++)
                {

                    // Update the closestSum
                    if (Math.abs(x - closestSum) >
                            Math.abs(x - (arr[i] + arr[j] + arr[k])))
                        closestSum = (arr[i] + arr[j] + arr[k]);
                }
            }
        }

        // Return the closest sum found
        return closestSum;
    }

    public int[] twoSum(int[] nums, int target) {

        int[] result = new int[2];

        for (int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if((nums[i]+nums[j])==target){
                    result[0]=i;
                    result[1]=j;
                }
            }
        }

        return result;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        //Input: l1 = [2,4,3], l2 = [5,6,4]
        //Output: [7,0,8]
        //Explanation: 342 + 465 = 807.
        int sum = 0, carry = 0;

        ListNode node = new ListNode(0);
        ListNode head = node;

        while(l1 != null || l2 != null)
        {
            sum = carry;
            int l1_val = (l1 != null) ? l1.val:0;
            int l2_val = (l2 != null) ? l2.val:0;
            sum += l1_val + l2_val;
            if(l1 != null) l1 = l1.next;
            if(l2 != null) l2 = l2.next;
            carry = sum / 10;
            sum  = sum % 10;
            node.next = new ListNode(sum);
            node = node.next;
        }

        if(carry > 0)
        {
            node.next = new ListNode(carry);
        }

        return head.next;
    }

    public int lengthOfLongestSubstring(String s) {

        //Input: s = "abcabcbb"
        //Output: 3
        //Explanation: The answer is "abc", with the length of 3.

        String comp="";
        Map<String, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(comp.length() > 1){
                if( comp.indexOf(s.charAt(i)) == -1 ){

                    if(map.containsKey(comp)){
                        map.put(comp ,map.get(comp) + 1 );
                    }
                    else{
                        map.put(comp ,1 );
                    }
                    comp = "";
                }
                else{
                    comp += String.valueOf(s.charAt(i));
                    map.put(comp ,1 );
                }
            }
            else{
                comp += String.valueOf(s.charAt(i));

            }
        }
        int len = 0;
        for(Map.Entry<String,Integer> entry:map.entrySet()){
            if(entry.getValue() > len){
                comp = entry.getKey();
            }

        }

        return comp.length();

    }

    public String removeDuplicates(String s, int k) {

        Map<Character,Integer> map = new HashMap<Character, Integer>();
        char[] chars = s.toCharArray();

        for(int i=0;i<s.length();i++){

            if(map.containsKey( s.charAt(i) )){
                map.put(s.charAt(i),map.get(s.charAt(i))+1);
            }
            else{
                map.put(s.charAt(i),1);
            }


        }
        String word="";

        for(int j=0;j<chars.length;j++){
            System.out.println(word);
            System.out.println(map);
            for (Map.Entry<Character, Integer> entry : map.entrySet()){
                if(entry.getValue() >= k) {
                    map.put(entry.getKey(),entry.getValue()-k);
                }
                if(chars[j] == entry.getKey()){
                    if(entry.getValue() < k && entry.getValue() != 0 ) {
                        word  += String.valueOf(entry.getKey());
                        map.put(entry.getKey(),entry.getValue()-1);
                    }
                }

            }
        }

        return word;
    }

    public boolean isPalindrome(int x) {

        String word1 = String.valueOf(x);
        char[] word = word1.toCharArray();
        String word2 = "";

        for(int i=word.length-1;i>=0;i--){
            word2 +=word[i];
        }

        if(word1.equals(word2)){
            return true;
        }

        return false;

    }

    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<Character, Integer>();

        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int total = map.get(s.charAt(s.length()-1));
        for(int i=s.length()-2; i>=0; i--){
            if(map.get(s.charAt(i)) < map.get(s.charAt(i+1))){
                total -= map.get(s.charAt(i));
            }
            else{
                total += map.get(s.charAt(i));
            }

        }

        return total;

    }

    int add2digits(int n) {

        if(n >=10 && n<=99){
            char[] chars = ("" + n).toCharArray();
            int sum = 0;
            for(char x:chars){
                int value =  Character.getNumericValue(x);
                sum +=value;
            }
            return sum;

        }

        return 0;



    }

    String solution(String st) {
        String output = "";
        int len = st.length() -1;
        while(!check(st + output )){
            System.out.println(output);

            output = output + st.charAt(len);
            len --;
        }
        return st + output;
    }

    boolean check(String word){

        int half =0;
        String first ="";
        String second ="";
        if(word.length()%2 == 0){
            half = word.length()/2;
            first = word.substring(0, half);
            second = word.substring(half);
        }
        else{
            half = word.length()/2 +1;
            first = word.substring(0, half-1);
            second = word.substring(half);
        }

        word = first + second ;

        for(int i=0;i<word.length()/2;i++){
            if(word.charAt(i) != word.charAt(word.length()-i-1)){
                return false;
            }
        }



        return true;
    }

    public List<List<Integer>> combinationSum3(int k, int n) {

        int sum = n;
        int nums = k;
        List<List<Integer>> list = new ArrayList<>();

        /*
        Input: k = 3, n = 9
        Output: [[1,2,6],[1,3,5],[2,3,4]]
        Explanation:
        1 + 2 + 6 = 9
        1 + 3 + 5 = 9
        2 + 3 + 4 = 9
        There are no other valid combinations.
        */
        if( 2 <= nums && nums<= 9 && 1 <= sum && sum<= 60 ){



        }
        return list;
    }


    public String longestsequense(String[] strs) {
        //get sequence any where
        //Input: strs = ["flower","flow","flight"]
        //Output: "fl"
        String output="";
        int len = strs.length;
        List<List<String>> list = new ArrayList<>();
        for(String word:strs){
            List<String> strings = new ArrayList<>();
            char[] letters = word.toCharArray();
            strings.add(word);
            for(int i=0;i<letters.length;i++){
                for(int j=i;j<letters.length-1;j++){
                    String s = word.substring(i , j);
                    if(!s.equals("")){
                        strings.add(s);
                    }

                }

            }
            list.add(strings);
        }
        List<String> out = new ArrayList<>();

        if(list.size() > 0){
            out = list.get(0);
            for(int i=1;i<list.size();i++){
                out.retainAll(list.get(i));
            }
        }
        for(String x:out){
            if(x.length() > output.length()){
                output =x;
            }
        }
        return output;
    }

    public void reverse(){

        String word= "ahmeddfsa_tt";
        System.out.println("input: "+word);

        char[] charArray = word.toCharArray();
        int length = charArray.length - 1;
        int i = 0;
        while (i < length) {
            if (!Character.isAlphabetic(charArray[i])){
                i++;

            }
            else if (!Character.isAlphabetic(charArray[length])){
                length--;

            }
            else {
                char tmp = charArray[i];
                charArray[i] = charArray[length];
                charArray[length] = tmp;
                i++;
                length--;
            }
        }
        String output= String.valueOf(charArray);
        System.out.println("output: "+output);

    }

    public static String longestCommonPrefix(String[] a)
    {
        int size = a.length;

        /* if size is 0, return empty string */
        if (size == 0){
            return "";
        }
        if (size == 1){
            return a[0];
        }

        /* sort the array of strings */
        Arrays.sort(a);
        //Arrays.sort(a, Collections.reverseOrder());
        /* find the minimum length from first and last string */
        //int end = Math.min(a[0].length(), a[size-1].length());
        int end =a[0].length();
        /* find the common prefix between the first and
           last string */
        int i = 0;
        while (i < end && a[0].charAt(i) == a[size-1].charAt(i) ){
            i++;
        }
        String pre = a[0].substring(0, i);
        return pre;
    }

    public boolean isValid(String s) {
        //Input: s = "()[]{}"
        //Output: true
        Stack<Character> stack = new Stack();

        if (s.length() % 2 != 0) return false;

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop();
            } else if (c == ']' && !stack.isEmpty() && stack.peek() == '[') {
                stack.pop();
            } else if (c == '}' && !stack.isEmpty() && stack.peek() == '{') {
                stack.pop();
            } else {
                stack.push(c);
            }
        }
        return stack.isEmpty();

    }



    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        /**
         * Definition for singly-linked list.
         * public class ListNode {
         *     int val;
         *     ListNode next;
         *     ListNode() {}
         *     ListNode(int val) { this.val = val; }
         *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
         * }
         */
        //Input: list1 = [1,2,4], list2 = [1,3,4]
        //Output: [1,1,2,3,4,4]


        ListNode newNode=new ListNode(-500);
        ListNode curr=newNode;

        while(list1!=null || list2!=null)
        {
            if(list1==null)
            {
                curr.next=list2;
                break;
            }
            if(list2==null)
            {
                curr.next=list1;
                break;
            }
            if(list1.val<=list2.val)
            {
                curr.next=list1;
                list1=list1.next;
            }
            else if(list2.val<list1.val)
            {
                curr.next=list2;
                list2=list2.next;
            }

            curr=curr.next;
        }
        return newNode.next;


    }

    public int removeDuplicates(int[] nums) {

        //Input: nums = [0,0,1,1,1,2,2,3,3,4]
        //Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
        //Explanation: Your function should return k = 5,
        //with the first five elements of nums being 0, 1, 2, 3, and 4 respectively.
        //It does not matter what you leave beyond the returned k (hence they are underscores).

        int k = 0;
        for(int i = 0 ; i < nums.length; i++){
            if(k==0 || nums[k-1] != nums[i]){
                nums[k] = nums[i];
                k+=1;
            }
        }
        return k;

    }


    public int removeElement(int[] nums, int val) {
        //Input: nums = [3,2,2,3], val = 3
        //Output: 2, nums = [2,2,_,_]
        //Explanation: Your function should return k = 2, with the first two elements of nums being 2.
        //It does not matter what you leave beyond the returned k (hence they are underscores).

        int k = 0;
        for(int i = 0 ; i < nums.length; i++){
            if(nums[i] != val ){
                nums[k] = nums[i];
                k+=1;
            }
        }
        return k;
    }

    public int strStr(String haystack, String needle) {

        //Input: haystack = "hello", needle = "ll"
        //Output: 2

        //"mississippi"
        //"issip"

        return haystack.indexOf(needle);

    }

    public int searchInsert(int[] nums, int target) {

        //Input: nums = [1,3,5,6], target = 2
        //Output: 1
        int index = -1;
        for(int i=0;i<nums.length;i++){
            if(nums[i] >= target){
                System.out.println(nums[i]);
                index = i;
                break;
            }

        }
        if(index == -1){
            index = nums.length;
        }

        return index;
    }

    public static String StringChallenge(String str) {

        // code goes here

        String reverse = "";
        for(int i=str.length()-1;i>=0;i--){
            reverse += str.charAt(i);
        }

        if(str.equals(reverse)){
            return "true";
        }

        return "false";

    }

    public static String SearchingChallenge(String str) {
        // code goes here
        // greates has reapeted
        //Input: "Hello apple pie"
        //Output: Hello
        String[] oldStr = str.split("\\s+");

        str = str.toLowerCase();
        String[] arr = str.split("\\s+");

        int count = 0;
        String word = "-1";
        int itr = 0;

        for (String s :arr) {

            char[] ch = s.toCharArray();
            for (int a = 0; a < ch.length; a++) {
                int countNew = 0;
                for (int b = a + 1; b < ch.length; b++) {
                    if (ch[a] == ch[b]){
                        countNew += 1;
                    }
                }
                if (countNew > count) {
                    count = countNew;
                    word = oldStr[itr];
                    itr++;
                }
            }

        }
        return word;
    }

}
