class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();
        for(int x : bulbs){
            if(!res.contains(x)) res.add(x);
            else res.remove(Integer.valueOf(x));
        }
        Collections.sort(res);
        return res;
    }
}