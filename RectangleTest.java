
package exersise1;


public class RectangleTest {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle() ;
        Rectangle r2 = new Rectangle() ;
        
        r1.width = 4 ;
        r1.height = 40 ; 
        
        r2.width = 3.5 ; 
        r2.height = 35.9 ;
        
        System.out.println("r1 area = " + r1.getArea());
        System.out.println("r1 Perimeter " + r1.getPerimeter() ); 
        System.out.println("r1 width =" + r1.width);
        System.out.println("r1 height = " + r1.height);
        
        System.out.println("r2 area = " + r1.getArea());
        System.out.println("r2 Perimeter " + r1.getPerimeter() ); 
        System.out.println("r2 width =" + r1.width);
        System.out.println("r2 height = " + r1.height);
    }
    
    
    
    
}
