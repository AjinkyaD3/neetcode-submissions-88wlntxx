class Solution {

    public boolean isValid(String s) {
        HashMap<Character,Character> map = new HashMap<>();
        map.put('(',')');
        map.put('[',']');
        map.put('{','}');

    Deque<Character> dq = new ArrayDeque<>();

    for(char c : s.toCharArray()){
        if(map.keySet().contains(c)){
            dq.offerFirst(c);
        }
        else {
            if(dq.isEmpty() || map.get(dq.pollFirst()) != c){
                return false;
            }
        }

    }
        return dq.isEmpty();
        
    }
}
