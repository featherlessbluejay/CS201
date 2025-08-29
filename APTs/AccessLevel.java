public class AccessLevel {
    public String canAccess(int[] rights, int minPermission) {
        StringBuilder access = new StringBuilder();
        
        for (int a : rights) 
        {
            if (a >= minPermission) 
            {
                access.append('A');  
            }
            else 
            {
                access.append('D');  
            }
        }
        
        return access.toString();
    }
}
