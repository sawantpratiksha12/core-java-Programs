package system;

import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class RecommendationSystem {


		public static void main(String[] args) {

	        // Sample product data
	        List<Product> products = new ArrayList<>();
	        products.add(new Product(1, "Java Programming Book", "Education"));
	        products.add(new Product(2, "Python Programming Book", "Education"));
	        products.add(new Product(3, "Wireless Mouse", "Electronics"));
	        products.add(new Product(4, "Bluetooth Headphones", "Electronics"));
	        products.add(new Product(5, "Fitness Tracker", "Fitness"));

	        Scanner sc= new Scanner(System.in);
	        System.out.println("enter your prefer category:");
	        String userPreference = sc.nextLine();

	       
	        System.out.println("Recommended Products:");

	        // Recommendation logic
	        for (Product product : products) {
	            if (product.category.equalsIgnoreCase(userPreference)) {
	                System.out.println("- " + product.name);
	            }
	        }
	    }
	

	}


