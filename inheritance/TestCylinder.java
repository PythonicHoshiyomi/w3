public class TestCylinder { // save as "TestCylinder.java"
    public static void main(String[] args) {
        
        // Declare and allocate a new instance of cylinder
        // with default color, radius, and height
        Cylinder c1 = new Cylinder();
        System.out.println("Cylinder:" 
            + " radius=" + c1.getRadius() 
            + " height=" + c1.getHeight() 
            + " base area=" + c1.getArea() 
            + " color=" + c1.getColor()
            + " volume=" + c1.getVolume());

        // Declare and allocate a new instance of cylinder
        // specifying height, with default color and radius
        Cylinder c2 = new Cylinder(10.0);
        System.out.println("Cylinder:" 
            + " radius=" + c2.getRadius() 
            + " height=" + c2.getHeight() 
            + " base area=" + c2.getArea() 
            + " color=" + c2.getColor()
            + " volume=" + c2.getVolume());

        // Declare and allocate a new instance of cylinder
        // specifying radius and height, with default color
        Cylinder c3 = new Cylinder(2.0, 10.0);
        System.out.println("Cylinder:" 
            + " radius=" + c3.getRadius() 
            + " height=" + c3.getHeight() 
            + " base area=" + c3.getArea() 
            + " color=" + c3.getColor()
            + " volume=" + c3.getVolume());

        // Declare and allocate a new instance of cylinder
        // specifying radius, height, and color
        Cylinder c4 = new Cylinder(5.0,10.0, "blue");
        System.out.println("Cylinder:" 
            + " radius=" + c4.getRadius() 
            + " height=" + c4.getHeight() 
            + " base area=" + c4.getArea() 
            + " color=" + c4.getColor()
            + " volume=" + c4.getVolume());
        c4.setRadius(4.0);
        System.out.println(c4.toString());
    }
}
