import java.util.Scanner;		// Import the Scanner class
import java.util.ArrayList;
public class Main
{
  public static void main (String[]args)
  {

	Scanner scnr = new Scanner (System.in);	// creates scanner object


	int price = 100000;			//declared and initialized
	String carModel;			// Ex: Mercedes, Lexus, BMW
	int carYear;
	  System.out.println ("Enter a car model (Options are Lexus,Mercedes, or BMW):");	// output
	  carModel = scnr.nextLine ();	// gets carModel from input
	  System.out.println ("Enter a year:");	//output
	  carYear = scnr.nextInt ();	//gets carYear from input
	//FOR MERCEDES
	if ((carModel.equalsIgnoreCase ("Mercedes")) && (carYear == 2024))
	  {							// If the car is a mercedes and the year is 2024, the price is 120k
		price = 120000;
		System.out.println ("Car price: $" + price + ".");
	  }
	 else if ((carModel.equalsIgnoreCase ("Mercedes")) && ((carYear <= 2023))
			 && (carYear >= 2020))
	  {
		price = price - 20000;	/* if the car is mercedes and the year is less than or equal to 2023
								   and greater than or equal to 2020,the price is around 80k */
		System.out.println ("Car price is around $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("Mercedes")) && ((carYear < 2020))
			 && (carYear >= 2016))
	  {
		price = price - 40000;	/* if the car is mercedes and the year is less than 2020 
								   and greater than or equal to 2016, the price is around 60k */
		System.out.println ("Car price is around $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("Mercedes")) && ((carYear < 2016))
			 && (carYear >= 2012))
	  {
		price = price - 70000;	/* if the car is mercedes and the year is less than 2016
								   and greater than or equal to 2012, the price is 30k or more */
		System.out.println ("Car price is $" + price + " or more.");
	  }
	else if ((carModel.equalsIgnoreCase ("Mercedes")) && ((carYear < 2012))
			 && (carYear >= 2000))
	  {
		price = price - 75000;	/*  if the car is mercedes and the year is less than 2012 
								   and greater than or equal to 2000, the price is less than 25k */
		System.out.println ("Car price is $" + price + " or less.");
	  }
	else if ((carModel.equalsIgnoreCase ("Mercedes")) && ((carYear > 2024)))
	  {							/* if the car is mercedes and the year is more than 2024,
								   output unknown, car has not been released yet. */

		System.out.println ("Unknown, car has not been released yet.");
	  }



	//FOR LEXUS

	else if((carModel.equalsIgnoreCase ("Lexus")) && (carYear == 2024))
	  {							// if the car is Lexus and the year is 2024, car price is 100k
		price = 100000;
		System.out.println ("Car price: $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("Lexus")) && ((carYear <= 2023))
			 && (carYear >= 2020))
	  {							/* if the car is Lexus and the year is less than
								   or equal to 2023 and greater than or equal to 2020,
								   car price is around 60k */
		price = price - 40000;
		System.out.println ("Car price is around $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("Lexus")) && ((carYear < 2020))
			 && (carYear >= 2016))
	  {							/* if the car is Lexus and the year is less than 2020,
								   and greater than or equal to 2016. Car price is around
								   40k */
		price = price - 60000;
		System.out.println ("Car price is around $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("Lexus")) && ((carYear < 2016))
			 && (carYear >= 2012))
	  {							/*if the car is Lexus and the year is less than 2016
								   and greater than or equal to 2012, car price is
								   25k or more. */
		price = price - 75000;
		System.out.println ("Car price is $" + price + " or more.");
	  }
	else if ((carModel.equalsIgnoreCase ("Lexus")) && ((carYear < 2012))
			 && (carYear >= 2000))
	  {							/* if the car is Lexus and the year is less than 2012 
								   and greater than or equal to 2000, price is 20k or less. */
		price = price - 80000;
		System.out.println ("Car price is $" + price + " or less.");
	  }
	else if ((carModel.equalsIgnoreCase ("Lexus")) && ((carYear > 2024)))
	  {							/* if the car Model is Lexus and the year is more than 2024, output
								   Unknown, car has not been released yet. */
		System.out.println ("Unknown, car has not been released yet.");
	  }


	// FOR BMW

	else if ((carModel.equalsIgnoreCase ("BMW")) && (carYear == 2024))
	  {							//if the car model is BMW and the year is 2024, car price is 110k
		price = 110000;
		System.out.println ("Car price: $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("BMW")) && ((carYear <= 2023))
			 && (carYear >= 2020))
	  {							/* if the car model is BMW and the year is less than
								   or equal to 2023 and greater than or equal to 2020, car price is 
								   70k */
		price = price - 30000;
		System.out.println ("Car price is around $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("BMW")) && ((carYear < 2020))
			 && (carYear >= 2016))
	  {							/* if the model is BMW and car is less than 2020 and
								   more than or or equal to 2016, car price is around 55k. */
		price = price - 45000;
		System.out.println ("Car price is around $" + price + ".");
	  }
	else if ((carModel.equalsIgnoreCase ("BMW")) && ((carYear < 2016))
			 && (carYear >= 2012))
	  {							/* if the car is BMW and the year is less than 2016 and 
								   greater than or equal to 2012, car price is 35k or more. */
		price = price - 65000;
		System.out.println ("Car price is $" + price + " or more.");
	  }
	else if ((carModel.equalsIgnoreCase ("BMW")) && ((carYear < 2012))
			 && (carYear >= 2000))
	  {							/* if the car is a BMW and the year is less than 2012 and
								   more than or equal to 2000, car price is 30k or less */
		price = price - 70000;
		System.out.println ("Car price is $" + price + " or less.");
	  }
	else if ((carModel.equalsIgnoreCase ("BMW")) && ((carYear > 2024)))
	  {							// if car is BMW and is more than 2024, Unknown car has not been releases yet
		System.out.println ("Unknown, car has not been released yet.");
	  }


	else 
	  {
		System.out.println ("Unknown to program...");
		return;
	  }

//array

 ArrayList<String> features = new ArrayList<>();
        
        features.add("Engine Type");
        features.add("Interior");

      
       
            System.out.println("Would you like Heated seats ? (Options are Yes or No):");
            String answer = scnr.next();
            if (answer.equalsIgnoreCase("Yes")) {
                 features.add("Heated seats");
                price += 500; 
            }
            
            System.out.println("Would you like to add lane assist? (yes/no)");
            String answer2 = scnr.next();
            if (answer2.equalsIgnoreCase("Yes")) {
                features.add("Lane assist");
                price += 500;
            }
   
            
        
        

  System.out.println("Select Interior (Options are Leather, Polyester, or Vinyl):");
        String interior = scnr.next();
        while (!(interior.equalsIgnoreCase("Leather") || interior.equalsIgnoreCase("Vinyl") || interior.equalsIgnoreCase("Polyester"))) {
            System.out.println("Invalid Input...Please try again..");
            interior = scnr.next();
        }
        if (interior.equalsIgnoreCase("Leather")) {
            price += 2000;
        } else if (interior.equalsIgnoreCase("Vinyl")) {
            price += 1000;
        }
        else if (interior.equalsIgnoreCase("Polyester")) {
            price +=500;
        }
        
       

        System.out.println("Choose an Engine Type: (Options are Gasoline or Electric):");
        String engine = scnr.next();
        while (!(engine.equalsIgnoreCase("Gasoline") || engine.equalsIgnoreCase("Electric"))) {
            System.out.println("Invalid Input..Please try again..");
            engine = scnr.next();
        }

        if (engine.equalsIgnoreCase("Electric")) {
            price += 5000;
        } else if (engine.equalsIgnoreCase("Gasoline")) {
            price += 3000;
        }

        
    

        System.out.println("Car price before removal: $" + price + ".");

        System.out.println("Do you want to remove any of the options you've selected? (Options are Yes or No):");
        String eraseFeatures = scnr.next();
        if (eraseFeatures.equalsIgnoreCase("Yes")) {
            System.out.println("Which one would you like it remove specifically? (Write it exactly as written");
            String eraseFeature = scnr.next();
            boolean found = false;
            for (String feature : features) {
                if (feature.replaceAll("\\s", "").equalsIgnoreCase(eraseFeature.replaceAll("\\s", ""))) {
                    features.remove(feature);
                    if (eraseFeature.equalsIgnoreCase("HeatedSeats") || eraseFeature.equalsIgnoreCase("EngineType") || eraseFeature.equalsIgnoreCase("Interior")) {
                        price -= 500;
                    }
                    System.out.println("Feature has been '" + eraseFeature + "' removed successfully.");
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println(" The Feature '" + eraseFeature + " has not been found.");
            }
        }

      System.out.println("Car Details:");
        for (String feature : features) {
            if (feature.equals("Engine Type")) {
                System.out.println("Engine Type - " + engine);
            } else if (feature.equals("Interior")) {
                System.out.println("Interior - " + interior);
            } else {
                System.out.println(feature);
        }
        }
        System.out.println("Final Price: $" + price + ".");
    }
}