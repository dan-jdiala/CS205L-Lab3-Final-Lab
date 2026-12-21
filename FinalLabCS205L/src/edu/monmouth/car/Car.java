package edu.monmouth.car;

public class Car implements Comparable<Car> {
	
	private int engineSize;
	private String manufacturer;
	private String model;
	
	public Car(int engineSize, String manufacturer, String model) {
		setEngineSize(engineSize);
		setManufacturer(manufacturer);
		setModel(model);
	}
	
	public int getEngineSize() {
		return this.engineSize;
	}
	
	public void setEngineSize(int engineSize) {
		this.engineSize = engineSize;
	}
	
	public String getManufacturer() {
		return this.manufacturer;
	}	
	
	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}
	
	public String getModel() {
		return this.model;
	}	
	
	public void setModel(String model) {
		this.model = model;
	}
	
	@Override
	public boolean equals(Object otherObject) {
		if (otherObject == null) {
			return false;
		}
		
		if (this.getClass() != otherObject.getClass()) {
			return false;
		}
		
		if (this == otherObject) {
			return true;
		}
		
		Car otherCar = (Car) otherObject;
		return this.getEngineSize() == otherCar.getEngineSize() && this.getManufacturer().equals(otherCar.getManufacturer()) && this.getModel().equals(otherCar.getModel());
	}
	
	@Override
	public int compareTo(Car otherCar) {
		int result = Integer.compare(this.getEngineSize(), otherCar.getEngineSize());
		
		if (result != 0) {
			return result;
		}
		
		result = this.getManufacturer().compareTo(otherCar.getManufacturer());
				
		if (result != 0) {
			return result;
		}
		
		return this.getModel().compareTo(otherCar.getModel());
	}
	
	@Override
	public int hashCode() {
		int hashCode = 31 * engineSize;
		hashCode += (manufacturer.hashCode() + model.hashCode());
		return hashCode;
	}
	
	@Override
	public String toString() {
		return "Car [Engine Size = " + getEngineSize() + ", Manufacturer = " + getManufacturer() + ", Model = " + getModel() + "]";
		
	}

}
