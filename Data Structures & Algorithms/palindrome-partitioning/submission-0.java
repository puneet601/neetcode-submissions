class Solution {
    private List<List<String>> res = new ArrayList<>();
    private List<String> part = new ArrayList<>();

    public List<List<String>> partition(String s) {

        partition(s, 0, 0);
        return res;
        
    }
void  partition(String s, int start, int end) {

        if(end>=s.length()){
            if (start == end) {
                res.add(new ArrayList<>(part));
            }
            return;
        }

        String temp = s.substring(start,end+1);

        if(checkPalindrom(temp)){
            part.add(temp);
            partition(s,end+1,end+1);
            part.remove(part.size() - 1);
        }
        partition(s,start,end+1);
        

    }



    boolean checkPalindrom(String s){
        if(s==null || s.length()<2)
        return true;

        for(int i=0;i<s.length()/2;i++){
            if(s.charAt(i)!=s.charAt(s.length()-i-1))
            return false;
        }

        return true;
    }
}
