import java.util.ArrayList;
import java.security.cert.TrustAnchor;

public class CirclesCountry {
    public int leastBorders(int[] x, int[] y, int[] r, int x1, int y1, int x2, int y2) 
    {
        int borders = 0;
        for(int i = 0; i < x.length; i++)
        {
            int j = 0;
            int dx1 = x[i]-x1;
            int dy1 = y[i]-y1;
            int dx2 = x[i]-x2;
            int dy2 = y[i]-y2;
            double d1 = Math.sqrt(Math.pow(dx1,2) + Math.pow(dy1,2)); 
            double d2 = Math.sqrt(Math.pow(dx2,2) + Math.pow(dy2,2)); 

            if((d1 > (double)r[i]) != (d2 > (double)r[i]))
            {
                borders++; 
            }
        }
        return borders;  
    }     
}