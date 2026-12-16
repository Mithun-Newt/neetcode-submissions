class Solution {

    public String encode(List<String> strs) {
        StringBuilder result=new StringBuilder();
        for(String s:strs)
        {
            result.append(s.length()).append("#").append(s);
        }
        return result.toString();
        
    }

    public List<String> decode(String str) {
        List<String> result=new ArrayList<>();
int i=0;
while(i<str.length())
{
int seperator=str.indexOf("#",i);
int length=Integer.parseInt(str.substring(i,seperator));
        int start=seperator+1;
        int end=start+length;
        i=end;
        result.add(str.substring(start,end));
}       
return result;
}
    }

