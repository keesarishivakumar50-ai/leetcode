class Solution {
    public int matchPlayersAndTrainers(int[] p, int[] t) {
        Arrays.sort(p);
        Arrays.sort(t);
        int player = 0 , trainer = 0;
        while(player < p.length && trainer < t.length){
            if(t[trainer] >= p[player]) player++;
            trainer++;
        }
        return player;
    }
}