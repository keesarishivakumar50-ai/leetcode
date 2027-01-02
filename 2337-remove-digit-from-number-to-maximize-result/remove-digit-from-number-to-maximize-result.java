class Solution {
    public String removeDigit(String number, char digit) {
        String best = "";
        for(int i = 0 ; i < number.length() ; i++){
            if(number.charAt(i) == digit){
                String num = number.substring(0 , i) + number.substring(i + 1);
                if(best.isEmpty() || num.compareTo(best) > 0){
                    best = num;
                }
            }
        }
        return best;
    }
}