// implement the Racer class here
public abstract class Racer {
	protected String name = "";
	protected double distanceCoveredInMeters = 0.0;
	protected double minSpeedInMetersPerSecond = 0.0;
	protected double maxSpeedInMetersPerSecond = 0.0;
	
	public Racer(String name, double minSpeed, double maxSpeed) {
		this.name = name; 
		this.minSpeedInMetersPerSecond = minSpeed;
		this.maxSpeedInMetersPerSecond = maxSpeed;
	}
	
	public double getDistanceCoveredInMeters() {
		return distanceCoveredInMeters;
	}
	
	public abstract void run(double timeIntervalInSeconds);
	
	
	public String toString() {
		String result = "Racer {name: " + this.name + "}";
		return result;
	}
	
}