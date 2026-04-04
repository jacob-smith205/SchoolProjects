// implement the Tortoise class here

public class Tortoise extends Racer{
	public Tortoise(String name) {
		super(name, 2, 3);
	}
	
	public void run(double timeIntervalInSeconds) {
		double minSpeed = super.minSpeedInMetersPerSecond;
		double maxSpeed = super.maxSpeedInMetersPerSecond;
		double speed = minSpeed + Math.random() * (maxSpeed - minSpeed);
		double distCovered = speed * timeIntervalInSeconds;
		super.distanceCoveredInMeters += distCovered;
		System.out.printf("%s walks %.2f meters; now at marker %.2f\n", super.name, distCovered, super.getDistanceCoveredInMeters());	
	}
}