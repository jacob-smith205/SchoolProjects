package defaultPackage;
import java.util.*;
import java.io.*;

// Implement your ClimateZone class in this file
public class ClimateZone {
	private ArrayList<City> cityList;
	private FileInputStream zoneFile;
	private Scanner fileReader;
	private City currCity;
	
	public ClimateZone() {cityList = new ArrayList<City>();}
	
	public ClimateZone(String name) throws IOException {
		zoneFile = new FileInputStream(name);
		fileReader = new Scanner(zoneFile);
		
		cityList = new ArrayList<City>();
		
		while (fileReader.hasNextLine()) {
			currCity = new City(fileReader.next(), fileReader.next(), fileReader.nextDouble(), fileReader.nextDouble());
			cityList.add(currCity);
			fileReader.nextLine();
		}
	}
	
	public void addCity(String cityName, String cityState, double high, double low) {
		currCity = new City(cityName, cityState, high, low);
		cityList.add(currCity);
	}
	
	public int getCityCount() {
		return cityList.size();
	}
	
	public City getCityByName(String name, String state) {
		currCity = null;
		for (int i = 0; i < cityList.size(); i++) {
			if (cityList.get(i).getName().equals(name) && cityList.get(i).getState().equals(state)) {
				currCity = cityList.get(i);
			}
		}
		return currCity;
	}
	
	public void printHottestCities() {
		double max = cityList.get(0).getHighTemp();
		double second = max;
		City hottest = null;
		City secondHottest = null;
		
		for (int i = 0; i < cityList.size(); i++) {
			double num = cityList.get(i).getHighTemp();
			if (num > max) {
				max = num;
				hottest = cityList.get(i);
			}
		}
		
		for (int i = 0; i < cityList.size(); i++) {
			double num = cityList.get(i).getHighTemp();
			if (num > second && num < max) {
				second = num;
				secondHottest = cityList.get(i);
			}
		}
		
		hottest.printInfo();
		secondHottest.printInfo();
	}
	
	public void printColdestCities() {
		double min = cityList.get(0).getLowTemp();
		double second = min;
		City coldest = null;
		City secondColdest = null;
		
		for (int i = 0; i < cityList.size(); i++) {
			double num = cityList.get(i).getLowTemp();
			if (num < min) {
				min = num;
				coldest = cityList.get(i);
			}
		}
		
		for (int i = 0; i < cityList.size(); i++) {
			double num = cityList.get(i).getLowTemp();
			if (num < second && num > min) {
				second = num;
				secondColdest = cityList.get(i);
			}
		}
		
		coldest.printInfo();
		secondColdest.printInfo();
	}
	
	public void printAllCities() {
		for (int i = 0; i < cityList.size(); i++) {
			cityList.get(i).printInfo();
		}
	}
	
}