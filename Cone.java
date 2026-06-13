public class Cone extends Shape {
	
	private double radius;
	private double height;
	
	public Cone(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}
	
	private double slantHeight() {
		return Math.sqrt(radius * radius + height * height);
	}
	
	@Override
	public double surface_area() {
		double l = slantHeight();
		return Math.PI * radius * radius + Math.PI * radius * l;
	}
	
	@Override
	public double volume() {
		return (1.0 / 3.0) * Math.PI * radius * radius * height;
	}
	
	@Override
	public String toString() {
		return "Cone:" +
	"\n Radius = " + radius +
	"\n Height = " + height +
	"\n Surface Area = " + String.format("%.2f", surface_area()) +
	"\n Volume = " + String.format("%.2f", volume());
	}
}