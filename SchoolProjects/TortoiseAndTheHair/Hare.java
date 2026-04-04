// implement the Hare class here

public class Hare extends Racer{
	private double arrogance = 0.0;
	
	public Hare(String name, double arrogance) {
		super(name, 10, 15);
		this.arrogance = arrogance;
	}
	
	public void run(double timeIntervalInSeconds) {
		double napChance = Math.random();
		double minSpeed = super.minSpeedInMetersPerSecond;
		double maxSpeed = super.maxSpeedInMetersPerSecond;
		
		if(napChance < this.arrogance) {
			System.out.println(super.name + " takes a nap");
		} else {
			double speed = minSpeed + Math.random() * (maxSpeed - minSpeed);
			double distCovered = speed * timeIntervalInSeconds;
			super.distanceCoveredInMeters += distCovered;
			System.out.printf("%s hops %.2f meters; now at marker %.2f\n", super.name, distCovered, super.getDistanceCoveredInMeters());
		}
		
	}
}