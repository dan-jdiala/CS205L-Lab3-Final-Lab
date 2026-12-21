package edu.monmouth.FinalLab;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Arrays;
import edu.monmouth.car.*;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class FinalLab {

    public static void main(String[] args) {
	// validate there is 1 and only 1 cmd arg
    	if (args.length != FinalLabConstants.REQUIREDARGS) {
			System.err.println("Give the name of your file.");
			System.exit(FinalLabConstants.BADARGS);
		}
	
	// redirect stdout & stderr to cmd arg provided
    	try {
			PrintStream redirectStream = new PrintStream(args[0]);
			System.setOut(redirectStream);
			System.setErr(redirectStream);
		} catch (FileNotFoundException ioe) {
			System.err.println("Cannot redirect stderr and stdout " + ioe.getMessage());
			ioe.printStackTrace();
			System.exit(FinalLabConstants.BADREDIRECT);
		}
	
	// create Car objects for later use
	Car car1 = new Car(5, "Ford", "F-150");
	Car car2 = new Car(2, "Ford", "Mustang");
	Car car3 = new Car(3, "Honda", "Civic");
	Car car4 = new Car(4, "Honda", "Accord");
	Car car5 = new Car(6, "Chevy", "Silverado");
	Car car6 = new Car(5, "Dodge", "Ram");
	Car car7 = new Car(4, "GMC", "Sierra");
	Car car8 = new Car(2, "Toyota", "Rav-4");
	Car car9 = new Car(5, "Toyota", "Tacoma");
	Car car10 = new Car(7, "Honda", "CR-V");
	
	Car findMe = new Car(99, "Toyota", "Camry");
	Car findMeToo = new Car(5, "Toyota", "Tacoma");
	
	// Verify hashCode, equals & compareTo methods are consistent using
	
	// Car objects that are the same and different
	
	Car same1 = new Car(57, "Dodge", "Charger");
	Car same2 = new Car(57, "Dodge", "Charger");
	boolean sameEquals = same1.equals(same2);
	boolean sameHash = same1.hashCode() == same2.hashCode();
	boolean sameCompare = same1.compareTo(same2) == 0;
	System.out.println("Same (equals / hashCode / compareTo): "
	        + (sameEquals ? "Yes" : "No") + " / "
	        + (sameHash ? "Yes" : "No") + " / "
	        + (sameCompare ? "Yes" : "No"));

	Car different1 = new Car(57, "Dodge", "Charger");
	Car different2 = new Car(10, "Dodge", "Cherokee");
	boolean diffEquals = !different1.equals(different2);
	boolean diffCompare = different1.compareTo(different2) != 0;
	System.out.println("Different (equals / compareTo): "
	        + (diffEquals ? "Yes" : "No") + " / "
	        + (diffCompare ? "Yes" : "No"));
	
	// create an array to house 10 Car objects-fill the array with 
	Car[] cars = new Car[10];
	
	// the 10 Car objects above (all except the findMe & findMeToo objects)
	cars[0] = car1;
	cars[1] = car2;
	cars[2] = car3;
	cars[3] = car4;
	cars[4] = car5;
	cars[5] = car6;
	cars[6] = car7;
	cars[7] = car8;
	cars[8] = car9;
	cars[9] = car10;
	
	// print all elements in the array
	System.out.println();
	for (int i = 0; i < cars.length; i++) {
		System.out.println("Car " + (i+1) + ":" + cars[i]);
	}
	
	// order the array using Car's natural ordering
	Arrays.sort(cars);
	
	// print the array proving the elements are ordered ascendingly
	
	System.out.println("\n========= Ascending Order =========");
	for (int i = 0; i < cars.length; i++) {
		System.out.println("Car " + (i+1) + ":" + cars[i]);
	}
	
	// Create a HashSet that can house Car objects
	
	Set<Car> cars2 = new HashSet<>();
	
	// fill the HashSet with all objects in the array
	for (int i = 0; i < cars.length; i++) {
		cars2.add(cars[i]);
	}
	
	// using a HashSet method print whether the findMe and 
	//    findMeToo objects are in the HashSet
	
	System.out.println("\nfindMe: " + (cars2.contains(findMe) ? "Yes" : "No"));
	System.out.println("findMeToo: " + (cars2.contains(findMeToo) ? "Yes" : "No"));
		
	// create a PriorityQueue that can house Car objects
	//  pass in the HashSet to the PriorityQueue constructor
	PriorityQueue<Car> cars3 = new PriorityQueue<>(cars2);
	
	// print the return value from PriorityQueue's poll()
	System.out.println("\npoll(): " + cars3.poll());
	
	// create a class named ReverseEngineSize that implements Comparator
	//  this class will order engineSize in reverse
	
	// create another PriorityQueue specifying ReverseEngineSize
	PriorityQueue<Car> cars3reverse = new PriorityQueue<>(new ReverseEngineSize());
	cars3reverse.addAll(cars2);
	
	// print the return value from PriorityQueue's poll()
	System.out.println("\nreverse poll(): " + cars3reverse.poll());
	
    }

}

