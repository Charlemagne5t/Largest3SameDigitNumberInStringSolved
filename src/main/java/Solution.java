class Solution {
    public String largestGoodInteger(String num) {
        String res = "";
        String str = String.valueOf(num);
        for(int i = 2; i < str.length(); i++) {
            if(str.charAt(i) == str.charAt(i - 1) && str.charAt(i - 1) ==  str.charAt(i - 2)) {
                if(res.compareTo("" + str.charAt(i) + str.charAt(i) + str.charAt(i)) < 0){
                    res = "" + str.charAt(i) + str.charAt(i) + str.charAt(i);
                }
            }
        }
        return res;
    }
}