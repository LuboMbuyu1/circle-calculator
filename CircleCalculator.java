public class CircleCalculator {
    public static void main(String[] args) {
        // Given diameter
        double diameter = 18;
        
        // Calculate radius (radius = diameter / 2)
        double radius = diameter / 2;
        
        // Calculate area (area = π * r²)
        double area = Math.PI * radius * radius;
        
        // Calculate perimeter/circumference (circumference = π * d)
        double perimeter = Math.PI * diameter;
        
        // Display results
        System.out.println("Circle Calculator");
        System.out.println("=================");
        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Perimeter (Circumference): %.2f%n", perimeter);
    }
}
