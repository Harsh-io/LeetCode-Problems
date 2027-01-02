class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();

        for(int i=0; i<s.length(); i++){
            int temp = s.charAt(i) - '0';
            if(temp >=0 && temp <= 25){
                set.add(temp);   
            }
        }

        if(set.size() <= 1) return -1;
        else return set.lower(set.last());
    }
}