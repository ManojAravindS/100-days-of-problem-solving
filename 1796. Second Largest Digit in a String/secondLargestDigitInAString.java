class Solution {
    public int secondHighest(String s) {
        int large = -1;
        int slarge = -3;
        for(int i = 0; i < s.length(); i++){
            int number;
            if((int)s.charAt(i) >= 48 && (int)s.charAt(i) <= 57){
                number = (int)(s.charAt(i) - '0');
            }else continue;
            
            if(number > large && slarge != large){
                slarge = large;
                large = number;
            }else if(slarge < number && number < large){
                slarge = number;
            }
        }
        return slarge == -2 ? -1 : slarge;
    }
}