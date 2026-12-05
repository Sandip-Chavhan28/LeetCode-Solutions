class Solution {
    public String resultingString(String s) {
       StringBuilder sd = new StringBuilder();

       for(int i=0 ; i<s.length() ; i++){
            char ch = s.charAt(i);

            if(sd.length() > 0){
                int prev = sd.charAt(sd.length()-1);

                if(Math.abs(ch-prev) == 1 || Math.abs(ch-prev) == 25){
                    sd.deleteCharAt(sd.length()-1);
                    continue;
                } 
            }
            sd.append(ch);
        }
        return sd.toString();
    }
}