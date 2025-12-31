


public  class Car {

            String make = "Honda";
            String model = "Accord";
            int year = 2011;
            double price = 10056.99;
            boolean isRunning = false; 

            
            void start() { // method
                isRunning = true; 
                System.out.println("You start the engine");

            }

            void stop() {
                isRunning = false;
                System.out.println("You stop the engine"); 
            }

            void drive() {
                System.out.println("You drive the " + model);
            }

            void brake() {
                System.out.println("You brake the " + model); 
            }
        }
