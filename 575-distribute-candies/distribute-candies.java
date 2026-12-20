class Solution {
    public int distributeCandies(int[] candyType) {
        HashSet<Integer> hash = new HashSet<>();
        for(int x : candyType){
            hash.add(x);
            if(hash.size() >= candyType.length / 2){
                return candyType.length / 2;
            }
        }
        return hash.size();
    }
}