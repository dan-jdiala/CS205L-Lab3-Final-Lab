package edu.monmouth.FinalLab;

import java.util.Comparator;

import edu.monmouth.car.Car;

public class ReverseEngineSize implements Comparator<Car>{

	@Override
	public int compare(Car car1, Car car2) {
		return Integer.compare(car2.getEngineSize(), car1.getEngineSize());
	}

}
