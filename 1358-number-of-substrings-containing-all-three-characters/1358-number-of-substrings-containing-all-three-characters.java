class Solution {
    public int numberOfSubstrings(String s) {
        int n=s.length();
        int a=0,b=0,c=0;
        int j=0;
        int count=0;
        for(int i=0;i<n;i++){
            if(s.charAt(i)=='a'){
                a++;
            }
            else if(s.charAt(i)=='b'){
                b++;
            }
            else{
                c++;
            }
            while(a>0 && b>0 && c>0)
            {
                count+=n-i;
                if(s.charAt(j)=='a'){
                    a--;
                }
                else if(s.charAt(j)=='b'){
                    b--;
                }
                else{
                    c--;
                }
                j++;
            }
        }
        return count;
    }
}
