
public class ShapeArray {

	public static void main(String[] args) {
		
		Sphere sphere = new Sphere(5.0);
		Cylinder cylinder = new Cylinder(1.5, 10.0);
		Cone cone = new Cone(3.0, 7.0);
		
		Shape[] shapeArray = { sphere, cylinder, cone };
		
		for (Shape s : shapeArray) {
			System.out.println(s.toString());
			System.out.println("-------------------------");
		}
	}
}