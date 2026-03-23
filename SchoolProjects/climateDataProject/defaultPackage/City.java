package defaultPackage;
// Implement your City class in this file
public class City {
	private String name;
	private String state;
	private double highTemp;
	private double lowTemp;
	
	public City() {
		this.name = "No Name";
		this.state = "None";
		this.highTemp = 0.0;
		this.lowTemp = 0.0;
	}
	
	public City(String ititName, String initState, double initHighTemp, double initLowTemp) {
		this.name = ititName;
		this.state = initState;
		this.highTemp = initHighTemp;
		this.lowTemp = initLowTemp;
	}
	
	public void setName(String newName) {this.name = newName;}
	
	public void setState(String newState) {this.state = newState;}
	
	public void setHighTemp(double newHigh) {this.highTemp = newHigh;}
	
	public void setLowTemp(double newLow) {this.lowTemp = newLow;}
	
	public String getName() {return this.name;}
	
	public String getState() {return this.state;}
	
	public double getHighTemp() {return this.highTemp;}
	
	public double getLowTemp() {return this.lowTemp;}
	
	public void printInfo() {
		System.out.printf("%s, %s (High = %.2f, Low = %.2f)\n", this.name, this.state, this.highTemp, this.lowTemp);
	}
}