import java.util.ArrayList;

public class Starter {
     public int begins(String[] words, String first) {
        int count = 0;
        ArrayList<String> list = new ArrayList<String>();
        for(String s: words){
            boolean same = false;
            if(s.substring(0,1).equals(first)){
                for(String p: list)
                {
                    if(p.equals(s))
                    {
                        same = true;
                    }
                }
                if(!same)
                {
                    count++;
                    list.add(s);
                }
            }
        }
         return count;
     }
 }