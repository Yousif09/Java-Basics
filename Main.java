import java.util.Scanner; 
import java.util.Random; 
import java.util.Arrays;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // THIS IS MY FIRST JAVA PROGRAM!
        /*
          This
          is 
          a 
          multi-line
          comment!
        */
        System.out.print("Hello world!\n"); 
        System.out.print("My name is Yousif and this is the start of my JAVA programming journey\n");
        System.out.print("LETS DO THIS!!!\n"); 

        /*
        Variables: a reusable container for a value
        Primitive = simple value stored directly in memory (stack)
        Reference = memory address (stack) that points to the (heap)

        PRIMITIVE VS REFERENCE:
        int          string
        double       array
        char         object
        boolean 

        STEPS: declaration, assignment.
        */

        /* INT: 
        int age = 20; 
        int year = 2025;
        System.out.println(age);
        System.out.println("The year is " + year);  
        */

        /* DOUBLE: 
        double price = 19.99; 
        double gpa = 3.8;
        double temperature = -12.5; 
        System.out.println("$" + price);
        System.out.println(gpa);
        System.out.println(temperature); 
        */

        /* CHAR: 
        char grade = 'A';
        char symbol = '!';
        char currency = '$';
        System.out.println(grade);
        System.out.println(symbol);
        System.out.println(currency);
        */         
        
        /* BOOLEAN: 
        boolean isStudent = true;
        boolean forSale = false;
        boolean isOnline = true;
        System.out.println(isStudent);// we don't typically output booleans we use them internally
        
        if(isStudent) {
            System.out.println("You are a student!");
        }
        else {
            System.out.println("You are NOT a student!");
        }
        */


        // Reference data types:
        /* STRINGS: 
        String name = "Yousif Alboufradi";
        String food = "Dolma";
        String email = "yalboufradi55@gmail.com";
        System.out.println("Your email is " + email);
        System.out.println("Your favorite food is " + food); 
        System.out.println("Hello " + name); 
    
        System.out.println("Your email is " + email + " and your name is " + name + " \nOH and your fav food is " + food); 
        */


        //***************************************************************
        /*  USER INPUT: in order to use a scanner use 
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: "); 
        String name = scanner.nextLine();

        System.out.println("Hello " + name); 

        System.out.print("What is your gpa: ");
        double gpa = scanner.nextDouble();
        System.out.println("Your gpa is " + gpa);  

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();
        System.out.println("Student: " + isStudent);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); 
        System.out.println("You are " + age + " years old"); 

        if(isStudent) {
            System.out.println("You are enrolled as a student");
        } else {
            System.out.println("You are NOT enrolled");
        }

        scanner.close(); // if you don't close, it can lead to undefined behavior
        */

        /* COMMON PITFALLS:
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); 
        scanner.nextLine(); // this should fix it 
        // so we need to get rid of the newline character because since we are reading in
        // an int or typically double THEN a string it automatically puts a new line so let's fix it


        System.out.print("Enter your favorite color: ");
        String color = scanner.nextLine();

        System.out.println("You are " + age + " years old");
        System.out.println("You like the color " + color); 

        scanner.close();
        */


        /*  calculate the area of a rectangle:
        double width = 0;
        double height = 0;
        double area = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the width: ");
        width = scanner.nextDouble();

        System.out.print("Enter the height: ");
        height = scanner.nextDouble();

        area = width * height;

        System.out.println("The area is: " + area + "cm^2"); 

        scanner.close();
        */


        /*  MAD LIBS GAME:
        Scanner scanner = new Scanner(System.in);

        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;

       
        System.out.print("Enter an adjective (description): ");
        adjective1 = scanner.nextLine(); 
        System.out.print("Enter a noun (animal or person): ");
        noun1 = scanner.nextLine(); 
        System.out.print("Enter an adjective (description): ");
        adjective2 = scanner.nextLine(); 
        System.out.print("Enter a verb end with -ing (action): ");
        verb1 = scanner.nextLine(); 
        System.out.print("Enter an adjective (description): ");
        adjective3 = scanner.nextLine(); 

        System.out.println("Today I went to a " + adjective1 + " zoo.");
        System.out.println("In an exhibit, I saw a " + noun1 + ".");
        System.out.println(noun1 + " was " + adjective2 + " and " + verb1 + "!");
        System.out.println("I was " + adjective3 + "!");

        scanner.close(); 
        */


        /* Arithmetic operators:
        int x = 10;
        int y = 3; 
        int z;
        //z = x + y;
        //z = x - y; 
        //z = x * y; 
        //z = x / y; 
        z = x % y; // good to determine if something is even or not!

        //System.out.println(z); 

        // Augmented assignment operators:
        int x = 10;
        int y = 2;
        
        x += y;  // x = x+y
        x -= y; // x = x-y
        x *= y; // x = x * y
        x /= y; // x = x / y 
        x %= y; // x = x % y
        System.out.println(x);

        // Increment and decrement operators:
        int x = 1; 
        x++; // 2
        x--; // 0 


        // ORDER OR OPERATIONS (P-E-M-D-A-S)
        double result = 3 + 4 * (7-5) / 2.0; // will be 7.0 
        System.out.println(result);
        */


        /* SHOPPING CART PROGRAM:
        Scanner scanner = new Scanner(System.in);

        String item; 
        double price;
        int quantity;
        char currency = '$';
        double total; 

        System.out.print("What item would you like to buy?: ");
        item = scanner.nextLine();

        System.out.print("What is the price for each?: ");
        price = scanner.nextDouble();
        
        System.out.print("How many would you like?: ");
        quantity = scanner.nextInt();

        total = price * quantity;

        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("Your total is " + currency + total); 

        scanner.close();
        */ 



        /*  IF STATEMENT: performs a block of code if its condition is true
        
        Scanner scanner = new Scanner(System.in);

        String name;
        int age;
        boolean isStudent;

        System.out.print("Enter your name: ");
        name = scanner.nextLine();

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.print("Are you a student (true/false): "); 
        isStudent = scanner.nextBoolean(); 
    
        //GROUP 1 - for the name
        if(name.isEmpty()) {
            System.out.println("You didn't enter your name! :( ");
        }
        else {
            System.out.println("Hello " + name + "!");
        }



        //GROUP 2
        if(age >= 65) {
            System.out.println("You are a senior!");
        }
        else if(age >= 18) {
            System.out.println("You are an adult!");
        }
        else if(age < 0) {
            System.out.println("You haven't been born yet!"); 
        }
        else if(age == 0) {
            System.out.println("You are a baby!");
        }
        else {
            System.out.println("You are a child!"); 
        }

        // GROUP 3
        if(isStudent) {
            System.out.println("You are a student!"); 
        }
        else {
            System.out.println("You are NOT a student!");
        }

        scanner.close();

        */



        /* RANDOM CLASS: (import random class): java.util.Random;
        
        Random random = new Random();

        int number1;
        int number2;
        int number3;

        number1 = random.nextInt(1, 101); // random number between inclusive, exclusive
        number2 = random.nextInt(1, 101);
        number3 = random.nextInt(1, 101);

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);

        double number;
        number = random.nextDouble();
        System.out.println(number); 

        boolean isHeads;
        isHeads = random.nextBoolean();
        System.out.println(isHeads);

        if(isHeads) {
            System.out.println("HEADS");
        }
        else {
            System.out.println("TAILS"); 
        }
        */



        /* MATH CONCEPTS:

        System.out.println(Math.PI); // just use Math.PI to access pi
        System.out.println(Math.E); // eulers number

        double result;
        result = Math.pow(2, 3); // 2 to the power of 3! using Math.pow! 
        System.out.println(result);

        result = Math.abs(-5); // absolute value using Math.abs
        System.out.println(result);

        result = Math.sqrt(9); // sqrt!
        System.out.println(result);

        result = Math.round(3.14);
        System.out.println(result);

        result = Math.ceil(3.14); // round up! 
        System.out.println(result);

        result = Math.floor(3.99); // round down!
        System.out.println(result);

        result = Math.max(10, 20); // find the maximum number!
        System.out.println(result);

        result = Math.min(10, 20); // find the minimum number 
        System.out.println(result);
        */

        /*  Math exercise: finding the hypotenuse of a right triangle sqrt of a^2 + b^2
        Scanner scanner = new Scanner(System.in);

        double a;
        double b;
        double c;

        System.out.print("Enter the length of side a: ");
        a = scanner.nextDouble();
        System.out.print("Enter the length of side b: ");
        b = scanner.nextDouble();

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        System.out.println("The hypotenuse (side c) is: " + c + "cm");
    
        scanner.close();
        */

        /*  Math exercise 2: Given the radius of a circle we will return the circumference, area ,then volume
        // circ: 2 * Math.PI * radius;
        // area: Math.PI * Math.pow(radius, 2);
        // Volume: (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
        Scanner scanner = new Scanner(System.in);

        double radius;
        double circumference;
        double area;
        double volume;
        
        System.out.print("Enter the radius: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI * radius;
        area = Math.PI * Math.pow(radius, 2);
        volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3); 
        System.out.printf("The circumference is: %.1fcm\n", circumference);
        System.out.printf("The area is: %.1fcm^2\n", area);
        System.out.printf("The volume is: %.1fcm^3\n", volume);


        scanner.close();
        */

        
        /*  printf() = is a method used to format output
        // %[flags][width][.precision][specifier-character]

        String name = "Spongebob";
        char firstLetter = 'S';
        int age = 30;
        double height = 60.5; 
        boolean isEmployed = true;

        System.out.printf("Hello %s\n", name);
        System.out.printf("Your name starts with a %c\n", firstLetter);
        System.out.printf("You are %d years old\n", age); 
        System.out.printf("You are %.1f inches tall\n", height);
        System.out.printf("Employed: %b\n", isEmployed);

        System.out.printf("%s is %d years old\n", name, age);

        double price1 = 9.99;
        double price2 = 100.15;
        double price3 = -54.01;

        System.out.printf("%(2f\n", price1);
        System.out.printf("%(.2f\n", price2);
        System.out.printf("%(.2f\n", price3);
        // [flags]: + = output a plus, , comma, (negative number are enclosed in ()) space. 

        // [width]: 0 = zero padding, number = right justified padding, negative number = left justified padding:
        int id1 = 1;
        int id2 = 23;
        int id3 = 456;
        int id4 = 7890;

        System.out.printf("%04d\n", id1); // now everything is zero padded! and alligned. 
        System.out.printf("%04d\n", id2);
        System.out.printf("%04d\n", id3);
        System.out.printf("%04d\n", id4); 

        System.out.printf("%4d\n", id1); 
        System.out.printf("%4d\n", id2);
        System.out.printf("%4d\n", id3);
        System.out.printf("%4d\n", id4); 

        System.out.printf("%-4d\n", id1);  // everything is  left justified now! 
        System.out.printf("%-4d\n", id2);
        System.out.printf("%-4d\n", id3);
        System.out.printf("%-4d\n", id4); 
        */


        /*  Compound interest calculator project:

        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.print("Enter the principal: ");
        principal = scanner.nextDouble();

        System.out.print("Enter the interest rate: (%): ");
        rate = scanner.nextDouble() / 100;

        System.out.print("Enter the # of times compounded per year: ");
        timesCompounded = scanner.nextInt();

        System.out.print("Enter the # of years: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);

        System.out.printf("The amount after %d years is $%.2f\n", years, amount);

        scanner.close();
        */


        /*  Nested if statements:
       
        boolean isStudent = true;
        boolean isSenior = true; 
        double price = 9.99;

        if(isStudent) {
            if(isSenior) {
                System.out.println("You get a senior discount of 20%");
                System.out.println("You get a student discount of 10%"); 
                price *= 0.7; 
            }
            else {
                System.out.println("You get a student discount of 10%");
                price *= 0.9; // 10% discount

            }
            
        }
        else {
            if(isSenior) {
                System.out.println("You get a senior discount of 20%");
                price *= 0.8; 
            }
            else {
                price *= 1; 
            }
        }
        System.out.printf("The price of a ticket is: $%.2f\n", price); 
        */



        /*  STRING METHODS:
        String name = "Yousif";
        
        int length = name.length();
        char letter = name.charAt(0); // character at index 0
        int index = name.indexOf("o"); // would be at index 1
        int lastIndex = name.lastIndexOf("o");// would be at 10

        //name = name.toUpperCase(); YOUSIF ALBOUFRADI
        //name = name.toLowerCase(); // yousif alboufradi
        //name = name.trim(); // removes whitespace
        //name = name.replace("o", "a");
        
        if(name.isEmpty()) {
            System.out.println("Your name is empty");
        } 
        else {
            System.out.println("Hello " + name);
        }



        System.out.println(length);
        System.out.println(letter);
        System.out.println(index); 
        System.out.println(lastIndex);
        System.out.println(name);
        System.out.println(name.isEmpty()); // would return false!
        
        if(name.contains(" ")) {
            System.out.println("Your name contains a space");
        }
        else {
            System.out.println("Your name doesn't contain any spaces");
        }


        if(name.equalsIgnoreCase("password")) { // does not account for case sensitivity so use ignoreCase
            System.out.println("Your name can't be password"); 
        }
        else {
            System.out.println("Hello " + name);
        }

        */

       /*  .substring() = a method used to extract a portion of a string
       // .substring(start, end) -> indices

       Scanner scanner = new Scanner(System.in);

       String email;
       String username;
       String domain; 

       System.out.print("Enter your email: ");

        email = scanner.nextLine(); 
        
        if(email.contains("@")) {

        username = email.substring(0, email.indexOf("@")); 
        domain = email.substring(email.indexOf("@") + 1); // or just (7)



       System.out.println(username);
       System.out.println(domain);

        }
        else {
            System.out.println("Emails must contain @");
        }

        

    scanner.close();
    */



    /* WEIGHT CONVERSION PROGRAM:

    // declare variables
    Scanner scanner = new Scanner(System.in); 
    
    double weight;
    double newWeight;
    int choice; 

    // Welcome message
    System.out.println("Weight Conversion Program");
    System.out.println("1: Convert lbs to kgs");
    System.out.println("2: convert kgs to lbs");

    System.out.print("Choose an option: ");
    choice = scanner.nextInt(); 

    if(choice == 1) {
        System.out.print("Enter the weight in lbs: ");
        weight = scanner.nextDouble();
        newWeight = weight * 0.453592; 
        System.out.printf("The new weight in kgs is: %.2f\n",newWeight);
    }
     else if(choice == 2) {
        System.out.print("Enter the weight in kgs: ");
        weight = scanner.nextDouble();
        newWeight = weight * 2.20462; 
        System.out.printf("The new weight in lbs is: %.2f\n",newWeight);
    }
    else {
        System.out.println("That was not a valid choice!");
    }

    scanner.close();
    */



    /* ternary operator ? = Return 1 of 2 values if a condition is true

    //variable = (condition) ? ifTrue: ifFalse; 

    int score = 70;

    String passOrFail = (score >= 60) ? "PASS" : "FAIL"; // if score >= 60 then if it's true PASS else FAIL; 
    System.out.println(passOrFail);
    
    int number = 3;

    String evenOrOdd = (number % 2 == 0) ? "EVEN" : "ODD";
    System.out.println(evenOrOdd);

    int hours = 13; // also 1pm

    String timeOfDay = (hours < 12) ? "A.M" : "P.M."; // is our hours less than 12? if it is return AM otherwise return PM

    System.out.println(timeOfDay);

    int income = 60000;

    double taxRate = (income >= 40000) ? 0.25 : 0.15;

    System.out.println(taxRate);
    */


    /*  Temperature conversion program:

    Scanner scanner = new Scanner(System.in);

    double temp; 
    double newTemp;
    String unit;

    System.out.print("Enter the temperature: ");
    temp = scanner.nextDouble();

    System.out.print("Convert to Celsius or Fahrenheit? (C or F): ");
    unit = scanner.next().toUpperCase(); // method chaining!


    // (condition) ? true : false
    newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : (temp * 9 / 5) + 32;

    System.out.printf("%.1f%s", newTemp, unit);


    scanner.close(); 
    */


    /* enhanced switch = A replacement to many else if statements (Java14 feature)


    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter the day of the week: ");
    String day = scanner.nextLine();


    switch(day) {
        case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> 
            System.out.println("It is a weekday ew");
        case "Saturday", "Sunday" -> 
            System.out.println("IT IS THE WEEKEND!");
        default -> System.out.println(day + " is NOT a day"); // this is pretty much the else.

        scanner.close();
    }

    */


    /*  CALCULATOR PROGRAM!!

    Scanner scanner = new Scanner(System.in);

    double num1;
    double num2;
    char operator;
    double result = 0; 
    boolean validOperation = true; 
    
    System.out.print("Enter the first number: ");
    num1 = scanner.nextDouble();

    System.out.print("Enter an operator (+, -, *, /, ^): ");
    operator = scanner.next().charAt(0);

    System.out.print("Enter the second number: ");
    num2 = scanner.nextDouble();

    switch(operator) {
        case '+' -> result = num1 + num2;
        case '-' -> result = num1 - num2; 
        case '*' -> result = num1 * num2; 
        case '/' -> {
            if(num2 == 0) {
                System.out.println("Cannot divide by zero!");
                validOperation = false; 
            }
            else {
                result = num1 / num2; 
            }
        } 
        case '^' -> result = Math.pow(num1, num2);
        default -> {
            System.out.println("Invalid operator!");
            validOperation = false; 
        }
    }

    if(validOperation) {
        System.out.println(result);
    }
   

    scanner.close();

    */



    /* LOGICAL OPERATORS: 
    // && = AND, || = OR, // ! = NOT

    double temp = 35; 
    boolean isSunny = true;


    if(temp <= 30 && temp >= 0 && isSunny) { // ALL CONDITIONS MUST BE TRUE!
        System.out.println("The weather is good!");
        System.out.println("It is SUNNY outside");
    }
    else if(temp <= 30 && temp >= 0 && !isSunny) { // using ! here, NOT
        System.out.println("The weather is good!");
        System.out.println("It is CLOUDY outside");
    }
    else if(temp > 30 || temp < 0) { // using OR here only one needs to be true to evaluate!
        System.out.println("The weather is BAD!");
    }


    Scanner scanner = new Scanner(System.in);

    // username must be between 4-12 characters
    // username must not contain spaces or underscores!
    
    String username;

    System.out.print("Enter your new username: "); 
    username = scanner.nextLine();

    if(username.length() < 4 || username.length() > 12) {
        System.out.println("username must be between 4-12 characters!"); 
    }
    else if(username.contains(" ") || username.contains("_")) {
        System.out.println("Username must not contain spaces or underscores!");
    }
    else {
        System.out.println("Welcome " + username);
    }


    scanner.close();

    */



    /* WHILE LOOPS = repeat some code forever while some condition remains true!

    Scanner scanner = new Scanner(System.in);

    String name = "";
    while(name.isEmpty()) {
        System.out.print("Enter your name: ");
        name = scanner.nextLine();
    }
    System.out.println("Hello " + name);

    String response = ""; 
    
    while(!response.equals("Q")) { // while our response does NOT equal q, continue this loop forever!
        System.out.println("You are playing a game");
        System.out.print("Press Q to quit: ");
        response = scanner.next().toUpperCase(); 
        
    }
    System.out.println("GOODBYE!"); 

    int age = 0; 

    System.out.print("Enter your age: ");
    age = scanner.nextInt();

    while(age < 0) {
        System.out.println("Your age can't be negative");
        System.out.print("Enter your age: ");
        age = scanner.nextInt();
    }

    System.out.println("You are " + age + " years old");

    // or you can format that into a do while loop

    do {
        System.out.println("Your age can't be negative");
        System.out.print("Enter your age: ");
        age = scanner.nextInt();
    } while(age < 0);

    System.out.println("You are " + age + " years old");



    int number  = 0;

    while(number < 1 || number > 10) {
        System.out.print("Enter a number between 1-10: ");
        number = scanner.nextInt();

    }
    System.out.println("You picked " + number); 


    // now let's convert this code above into a DO while loop to help you picture it

    do {
        System.out.print("Enter a number between 1-10: ");
        number = scanner.nextInt();
    } while(number < 1 || number > 10);
    
    System.out.println("You picked " + number); 




    scanner.close();


    // // be cautious of an infinite loop
    // while(1 == 1) {
    //     System.out.println("HELP! IM STUCK IN A LOOP!");
    // }

    */


    /*  NUMBER GUESSING GAME:

    Random random = new Random();
    Scanner scanner = new Scanner(System.in);

    int guess;
    int attempts = 0; 
    int min = 1;
    int max = 100;
    int randomNumber = random.nextInt(min, max + 1); // last number is exclusive so do + 1

    System.out.println("Number Guessing Game");
    System.out.printf("Guess a number between %d-%d\n", min, max);

    do { // continue playing this game while our guess does not equal the random number

        System.out.print("Enter a guess: ");
        guess = scanner.nextInt(); 
        attempts++;
        
        if(guess < randomNumber) {
            System.out.println("TOO LOW! Try again");

        }
        else if(guess > randomNumber) {
            System.out.println("TOO HIGH! Try again");
        }
        else {
            System.out.println("CORRECT! The number was " + randomNumber); 
            System.out.println("# of attemps: " + attempts); 
        }

    } while(guess != randomNumber);

    scanner.close();
    */


    /**************************************************************************************************************************** */
    /*  FOR LOOPS = executes some code a CERTAIN amount of times!

    for(int i = 10; i > 0; i-=3) { // initialization used as a counter, Condition (when do we want to stop), then the counter upadate
        System.out.println(i);
    }

    // Scanner scanner = new Scanner(System.in);

    // System.out.print("Enter how many times you want to loop: "); 
    // int max = scanner.nextInt();

    // for(int i=1; i <= max; i++) {
    //     System.out.println(i);

    // }

    // scanner.close();

    Scanner scanner = new Scanner(System.in);

    System.out.print("How many seconds to countdown from?: ");
    int start = scanner.nextInt();


    for(int i=start; i > 0; i--) {
        System.out.println(i);
        Thread.sleep(1000);
    }
    System.out.println("HAPPY NEW YEAR!!");

    scanner.close();
    */




    /*********************************************************************************************************************************/ 
    /*  BREAK AND CONTINUE:

    // break = break out of a loop (STOP)
    // continue = skip current iteration of a loop (SKIP)

    for(int i=0; i < 10; i++) {

        if(i == 5) {
            continue; // completely skips 5 in the loop iteration!
        }

        if(i == 9) {
            break; // will only go up to 8 now
        }
        System.out.print(i + " ");
    }
    */


    /*********************************************************************************************************************** */

    /*  Nested Loop = A loop inside another loop, often used in matrices or DS&A

    for(int i=1; i<=3; i++) { // what will loop 3 times here? well the actual loop inside of it
        for(int j=1; j <= 9; j++) {
            System.out.print(j + " ");
        }
        System.out.println();
    }

    // mini project
    Scanner scanner = new Scanner(System.in);

    int rows;
    int columns;
    char symbol;
    
    System.out.print("Enter the # of rows: ");
    rows = scanner.nextInt();

    System.out.print("Enter the # of columns: ");
    columns = scanner.nextInt();

    System.out.print("Enter the symbol to use: ");
    symbol = scanner.next().charAt(0); // give me the character at index 0

    for(int i=0; i < rows; i++) { // rows and our inner for loop will do it that many times
        for(int j=0; j < columns; j++) { // columns
        System.out.print(symbol);

    }
    System.out.println();

    }
    

    scanner.close();
    */


    /**************************************************************************** */

    /*  method = a block of reusable code that is executed when called ()

   
    String name = "Patrick";
    int age = 38;

    happyBirthday(name, age); // name of our parameters can be different from arguments!
   
    double result = square(3);
    System.out.println(result); 
    double result1 = cube(3);
    System.out.println(result1);

    String fullName = getFullName("Yousif", "Alboufradi");
    System.out.println(fullName); 

    int Age = 18;
    if(ageCheck(Age)) {
        System.out.println("YOU MAY SIGN UP!");
    }
    else {
        System.out.println("YOU MUST BE 18+ ");
    }
  
    }

    // note this is outside of the main class:
    static void happyBirthday(String name, int age) {

        System.out.println("Happy birthday to you!");
        System.out.printf("Happy birthday dear %s!\n", name);
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy birthday to you!\n"); 


    }

    static double square(double number) {
        return number * number; 
    }

    static double cube(double number) {
        return number * number * number;

    }

    static String getFullName(String first, String last) {
        return first + " " + last; 

    }

    static boolean ageCheck(int age) {
        if(age >= 18) {
            return true;
                            // or you can just do return age >= 18
        }
        else {
            return false; 
        }
    */


        /**************************************************/
        /* Overloaded methods = methods that share the same name, but different paramters
        // signature = name + parameters


        System.out.println(add(1, 2, 4, 5));

        String pizza = bakePizza("flat bread", "mozzarella", "pepperoni"); 
        System.out.println(pizza);
    }

    static double add(double a, double b) {
        return a + b; 
    }
    // these two methods share the same name but have different parameters which is allowed in java!
    static double add(double a, double b, double c) {
        return a + b + c; 
    }

     static double add(double a, double b, double c, double d) {
        return a + b + c + d; 
    }

    static String bakePizza(String bread) {
        return bread + " pizza";
    }

    static String bakePizza(String bread, String cheese) {
        return cheese + " " + bread + " pizza";
    }

    static String bakePizza(String bread, String cheese, String topping) {
        return topping + " " + cheese + " " + bread + " pizza";

      
        */





        //static int x = 3; // CLASS where its inside of the class Main    
        /************************************************************** */
        /*  variable scope = where a variable can be accessed (local, class)

        int x = 1; // a variable declared inside of a method has a LOCAL scope (LOCAL VARIABLE)
        //int x = 2;// SO WE CANT DO THIS
        System.out.println(x);

        doSomething(); // so 2 prints

    }

    static void doSomething() {
        int x = 2; // this is in a different scope (LOCAL)

        System.out.println(x);
        */





        /**************************************************************** */
        /*  JAVA BANKING PROGRAM FOR BEGINNERS

        // above I made a Main static method so it's accessible to the whole program now!
        // declare variables
        double balance = 0;
        boolean isRunning = true; // continue while isRunning is true
        int choice; 

        while(isRunning) {
            System.out.println("***************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***************");
            System.out.println("1. Show balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("***************");

            // get and process users choice
            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch(choice) {
                case 1 -> showBalance(balance); 
                case 2 -> balance += deposit(); // current balance + deposit we make
                case 3 -> balance -= withdraw(balance); // from current balance we are subtracting the amount we are withdrawing. 
                case 4 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE"); 
            }
        }

        System.out.println("****************************"); 
        System.out.println("Thank you! have a nice day!"); 
        System.out.println("****************************"); 

        scanner.close();

    }

    static void showBalance(double balance) {
        System.out.println("***************");
        System.out.printf("$%.2f\n", balance);
    }

    static double deposit() {

        double amount;

        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount < 0 ) {
            System.out.println("AMOUNT CAN NOT BE NEGATIVE");
            return 0; 
        } 
        else {
            return amount; 
        }
    }


    static double withdraw(double balance) {

        double amount;

        System.out.print("Enter amount to be withdrawn: ");
        amount = scanner.nextDouble();

        if(amount > balance) {
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        }
        else if(amount < 0) {
            System.out.println("AMOUNT CAN NOT BE NEGATIVE");
            return 0;
        }
        else {
            return amount;
        }
         */

    
       /****************************************************************/
       /*  JAVA DICE ROLLER PROGRAM:

        // declare variables
       Scanner scanner = new Scanner(System.in);
       Random random = new Random();
       int numOfDice;
       int total = 0;
       


       // get # of dice from the user
       System.out.print("Enter the # of dice to roll: ");
       numOfDice = scanner.nextInt();
       
       //check if # of dice > 0
       if(numOfDice > 0) {

        for(int i=0; i < numOfDice; i++) {
            int roll = random.nextInt(1, 7); // 1-6
            printDie(roll); 
            System.out.println("You rolled: " + roll);
            total += roll;// total = total + roll; 
        }
        System.out.println("Total: " + total);

       }
       else {
        System.out.println("# of dice must be greater than 0");
       }
       

       // Display ACII of dice

       scanner.close();

    }

    static void printDie(int roll) {

        String dice1 = """
                 -------
                |       |
                |   ○   |
                |       |
                 -------
                """;


        String dice2 = """
                 -------
                | ○     |
                |   ○   |
                |       |
                 -------
                """;


        String dice3 = """
                 -------
                | ○     |
                |   ○   |
                |     ○ |
                 -------
                """;

         String dice4 = """
                 -------
                | ○   ○ |
                |       |
                | ○   ○ |
                 -------
                """;

         String dice5 = """
                 -------
                | ○   ○ |
                |   ○   |
                | ○   ○ |
                 -------
                """;


         String dice6 = """
                 -------
                | ○   ○ |
                | ○   ○ |
                | ○   ○ |
                 -------
                """;
        
        switch(roll) {
            case 1 -> System.out.print(dice1);
            case 2 -> System.out.print(dice2);
            case 3 -> System.out.print(dice3);
            case 4 -> System.out.print(dice4);
            case 5 -> System.out.print(dice5);
            case 6 -> System.out.print(dice6);
            default -> System.out.print("INVALID ROLL");
        }

        */



        /***************************************************************/
        /*  arrays = a collection of values of the same data type
        // * think of it as a variable that can store more than 1 value *

        // REMEMBER THESE ARE REFERENCE DATA TYPES!

        String[] fruits = {"apple", "orange", "banana", "coconut"};  // an array of strings

        //fruits[1] = "pineapple";
        int numOfFruits = fruits.length;  // give me the length of my array of fruits

        for(int i=0; i < fruits.length; i++) {
            System.out.print(fruits[i] + " ");  // prints all the elements in the array!
        }


        // enhanced for loop method: (for every fruit in my ARRAY of fruits) 
        // for(String fruit : fruits) { // 1. list data type of each element in the array. 2. Unique identifier for each element. 
        //     System.out.println(fruit);
        // }

        // Arrays.sort(fruits);   // make sure to import java.util.Arrays; at the top of your file
        // for(String fruit : fruits) { // 1. list data type of each element in the array. 2. Unique identifier for each element. 
        //     System.out.println(fruit);
        // }

        Arrays.fill(fruits, "pineapple");
        for(String fruit : fruits) { // 1. list data type of each element in the array. 2. Unique identifier for each element. 
            System.out.println(fruit);
        }

        System.out.println(fruits);
        System.out.println(fruits[1]);
        System.out.println(numOfFruits);

      */



     /********************************************************************************** */
     /*  Enter user input into an array:

     // before assigning values into an array the compiler needs to know the size of the array first

     Scanner scanner = new Scanner(System.in);

    //  String[] foods = new String[3]; // an empty array that has space for 3 values. 

    String[] foods; 
    int size;
    

    System.out.print("What # of food do you want?: ");
    size = scanner.nextInt();
    scanner.nextLine(); // clean the buffer

    foods = new String[size]; // user determines the size

     for(int i=0; i < foods.length; i++) {
        System.out.print("Enter a food: ");
        foods[i] = scanner.nextLine();

     }

     

     for(String food : foods) {
        System.out.println(food);
     }

     System.out.println(foods.length);


     scanner.close();
    */




     /*************************************************** */
     /*  Searching through an array

     Scanner scanner = new Scanner(System.in);

     int[] numbers = {1, 9, 2, 8, 3, 5, 4};
     String[] fruits = {"apple", "orange", "banana"};
     boolean isFound = false; 
     String targetA;

     System.out.print("Enter a fruit to search for: "); 
     targetA = scanner.nextLine(); 
     int targetB = 7;
     

     for(int i=0; i < numbers.length; i++) {
        if(targetB == numbers[i]) {
            System.out.println("Element found at index: " + i);
            isFound = true; // we have found the target!
            break; // if we find it just break the loop and end!

        }

     }
     if(!isFound) { // if isFound is NOT true
        System.out.println("Element not found in the array");
     }

     for(int i=0; i < fruits.length; i++) {
        if(fruits[i].equals(targetA)) {
            System.out.println("ELement found at index: " + i);
            isFound = true;
            break;
        }
     }
     if(!isFound) { // if isFound is NOT true
        System.out.println("Element not found in the array");
     }



     scanner.close();

     */






     /******************************************************/
     /*  varargs = al low a method to accept a varying # of arguments
     //           makes methods more flexible, no need for overloaded methods
     //           Java will pack the arguments into an array ... (ellipsis)



     
     System.out.println(add(1, 2, 3, 4)); // then send any number of arguments!, it packs it into an array as shown below

     System.out.println(average(1, 2, 3, 4, 5, 6));

    }

    
    static int add(int... numbers) { // pass in the data type, pass in an array called numbers 
        
        int sum = 0;

        for(int number : numbers) { // for every number in my array of numbers
            sum += number; // sum = sum + number add every number

        }
        return sum; 
    }


    static double average(double...floatNumbers) {
        double sum = 0;

        if(floatNumbers.length == 0) {
            return 0;
        }

        for(double number : floatNumbers) {
            sum += number; // sum = sum + number;

        }
        return sum / floatNumbers.length; // take all of the numbers, add them, then divide them by the amount of numbers we have

        */




     /********************************************************************************************/
     /*  2D array = An array where each element is an array useful for storing a matrix of data!

     String[] fruits = {"apple", "orange", "banana"};
     String[] vegetables  = {"potato", "onion", "carrot"};
     String[] meats = {"chicken", "pork", "beef", "fish"};

     String[][] groceries = {fruits, vegetables, meats};   // 2 dimensional array


     groceries[1][2] = "celery"; //replaces carrot
     groceries[2][1] = "eggs"; 

     for(String[] foods : groceries) { // every array is a string array, so for every food in our 2 dimensional grocery array...
        //System.out.println(foods); // remember arrays are a reference data type so just this would display a memory address. so use nested loop instead

        for(String food : foods) {
            System.out.print(food + " ");

        }
        System.out.println();
     }


     // mini project with 2D arrays.  

     char[][] telephone = {{'1', '2', '3'},
                           {'4', '5', '6'}, 
                           {'7', '8', '9'}, 
                           {'*', '0','#'}};

    for(char[] row : telephone) { // for every row in our telephone
        for(char number : row) { // for every number in each row
            System.out.print(number + " ");

        }
        System.out.println(); 
    }
        */


        /********************************************/

        /* QUIZ GAME!

        // QUESTIONS array[]

        String[] questions = {"What is the main function of a router?",
                              "Which part of the computer is considered the brain?",
                              "What year was Facebook launched?",
                              "Who is known as the father of computing",
                              "What was the first programming language?"};
        // OPTIONS array[][]
        String[][] options = {{"1. Storing files", "2. Encrypting data", "3. Directing Internet traffic", "4. managing passwords"},
                              {"1. CPU" , "2. Hard Drive", "3. RAM", "4. GPU",}, 
                              {"1. 2000", "2. 2004", "3. 2006", "4. 2008"}, 
                              {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"}, 
                              {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};
        // DECLARE VARIABLES
        int [] answers = {3, 1, 2, 4, 3}; // key
        int score = 0; 
        int guess; 

        Scanner scanner = new Scanner(System.in); 
        
        // WELCOME MESSGAGE
        System.out.println("*******************************");
        System.out.println("Welcome to the Java Quiz Game!");
        System.out.println("*******************************");

        for(int i=0; i < questions.length; i++) {
            System.out.println(questions[i]);

            for(String option : options[i]) { // 2D array remember so if we retrieve a value we are given an array
                System.out.println(option);
            }

            System.out.print("Enter your guess: ");
            guess = scanner.nextInt(); 

            if(guess == answers[i]) {
                System.out.println("*********");
                System.out.println("CORRECT!");
                System.out.println("*********");
                score++;
            }
            else {
                System.out.println("*********");
                System.out.println("WRONG!");
                System.out.println("*********");
                
            }
        }
        System.out.println("Your final score is: " + score + " out of " + questions.length);
        // QUESTION (loop)
        //     OPTIONS
        //     GET GUESS FROM USER
        //     CHECK OUR GUESS
        // DISPLAY FINAL SCORE



        scanner.close();
        */  




        /*  Rock paper and scissors game!

        // Declare variables

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;

        String playAgain = "yes";
        // get choice from the user

        do {
            System.out.print("Enter your move (rock, paper, scissors): ");
        playerChoice = scanner.nextLine().toLowerCase();

        if(!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) { // get the inverse
            System.out.println("Invalid choice"); 
            continue; // go back to the beginning
        }               

        // get random choice for the computer
        computerChoice = choices[random.nextInt(3)]; // returns a number 0-2 in our choice index array! 
        System.out.println("Computer choice: " + computerChoice);

        // check win conditions
        if(playerChoice.equals(computerChoice)) {
            System.out.println("TIE!");
        } 
        else if(playerChoice.equals("rock") && computerChoice.equals("scissors")
                || playerChoice.equals("paper") && computerChoice.equals("rock")
                || playerChoice.equals("Scissors") && computerChoice.equals("paper")) {
            System.out.println("YOU WIN!");
        } 
        else {
            System.out.println("YOU LOSE!");

        }
        // ask to play again
        System.out.print("Play again (yes/no): ");
        playAgain = scanner.nextLine().toLowerCase(); 
        // goodbye message 
        }while(playAgain.equals("yes")); 
        
        System.out.println("Thanks for playing");

        scanner.close();

        */


        /*  SLOT MACHINE PROGRAM

        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet;
        String playAgain;  // remember to remove the next line input buffer! when scanning
        int payout;
        String[] row; 

        // Declare variables
        // welcome message 
        System.out.println("************************************");
        System.out.println("WELCOME TO THE GAMBLING DEGEN LOUNGE");
        System.out.println("Symbols: 🍓  🍉  🍋  🔔  ⭐");
        System.out.println("************************************");
        // play if balance > 0
        while(balance > 0) {
            System.out.println("Current balance: $" + balance);
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();  // getting rid of the new line character

            if(bet > balance) {
            System.out.println("INSUFFICIENT FUNDS"); 
            continue;
            }
            else if(bet <= 0) {
                System.out.println("Bet must be greater than 0");
                continue;

            } else {
                balance -= bet; // balance = balance - bet; 
                
            }
            System.out.println("Spinning....");
            row = spinRow(); 
            printRow(row);
            payout = getPayout(row, bet);



            if(payout > 0) {
                System.out.println("You won $" + payout);
                balance += payout; // balance = balance + payout
            }
            else {
                System.out.println("Sorry you lost this round"); 
            }
            System.out.print("Do you want to play again? (Y/N) ");
            playAgain = scanner.nextLine().toUpperCase();

            if(!playAgain.equals("Y")) { // does not equal 
                break; // break out of the loop

            }
        }
   
      
        // spin row
        // print row 
        // get payout
        // ask to play again
        // exit message 
        System.out.println("GAME OVER! Your final balance is $" + balance); 

        scanner.close(); 
    }

    static String[] spinRow() {

        String[] symbols = {"🍓",  "🍉",  "🍋",  "🔔",  "⭐"};
        String[] row = new String[3]; // since we want to display 3 symbols
        Random random = new Random(); 

        
        
        for(int i=0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)]; 
        }

        return row;
    }


    static void printRow(String[] row) {

        System.out.println("*************");
        System.out.println(" " + String.join(" | ", row)); // for every string in my string array of rows
        System.out.println("*************");
    }

    static int getPayout(String[] row, int bet) {

        if(row[0].equals(row[1]) && row[1].equals(row[2])) { // full match so big payout!
            return switch(row[0]) {
                case "🍓" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5; 
                case "🔔" -> bet * 10;
                case "⭐" -> bet * 20; 
                default -> 0; 
            }; 
        }
        else if(row[0].equals(row[1])) { // 2 symbols match so slightly decreased payout
            return switch(row[0]) {
                case "🍓" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4; 
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 10; 
                default -> 0; 
            }; 

        }
        else if(row[1].equals(row[2])) {
            return switch(row[1]) {
                case "🍓" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4; 
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 10; 
                default -> 0; 
            }; 
        }
        return 0;


        */





        /*  Object Oriented Programming (OOP) (see Car.java file)

        // Object = An entirt that holds data (attributes)
        //          and can perform actions (methods)
        //          It is a reference data type 
        

        // Scanner scanner = new Scanner(System.in);
        // Random random = new Random();

        // see Car.java

        Car car = new Car();

        // System.out.println(car.make); 
        // System.out.println(car.model); // use the dot operator to access the class 
        // System.out.println(car.year);
        // System.out.println(car.price);
        // System.out.println(car.isRunning); 

        
        System.out.println(car.isRunning); 
        car.start(); // start the car object
        System.out.println(car.isRunning); 
        car.stop();
        System.out.println(car.isRunning);

        car.drive();
        car.brake(); 

        Car car1 = new Car();
        Car car2 = new Car();

        System.out.println(car1.make + " " + car1.model); 
        System.out.println(car2.make + " " + car2.model);

        */




        /* Constructor = A special method to initialize objects
        //               You can pass arguments to a constructor
        //               and set up initial values'
        // go see (Student.java class)

        Student student1 = new Student("Spongebob", 30, 3.2); 
        Student student2 = new Student("Patrick", 34, 1.5); 
        Student student3 = new Student("Sandy", 27, 4.0);

        // System.out.println(student1.name);
        // System.out.println(student1.age);
        // System.out.println(student1.gpa);
        // System.out.println(student1.isEnrolled); 
        // System.out.println(student2.name);
        // System.out.println(student2.age);
        // System.out.println(student2.gpa);
        // System.out.println(student2.isEnrolled);
        // System.out.println(student3.name);
        // System.out.println(student3.age);
        // System.out.println(student3.gpa);
        // System.out.println(student3.isEnrolled);

        student1.study();
        student2.study();
        student3.study();


     */  


        /* overloaded constructors = Allow a class to have multiple constructors
        //                           with different parameter lists
        //                           Enable objects to be initalized in various ways

        // see (User.java)


        User user1 = new User("Spongebob"); 

        User user2 = new User("Patrick", "Pstar@aol.com");

        User user3 = new User("Sandy", "SCheeks@gmail.com", 27);

        User user4 = new User();

        System.out.println(user1.username); 
        System.out.println(user1.email); 
        System.out.println(user1.age); 

        System.out.println(user2.username); 
        System.out.println(user2.email); 
        System.out.println(user2.age); 

        System.out.println(user3.username); 
        System.out.println(user3.email); 
        System.out.println(user3.age); 

        System.out.println(user4.username); 
        System.out.println(user4.email); 
        System.out.println(user4.age); 

        */



        // Array Of Objects.... contuing onto Java2 Directory!


    }
}



