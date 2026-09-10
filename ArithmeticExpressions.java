public class ArithmeticExpressions {
    public static void main(String[] args) {
        System.out.println("--- Part 1: Time Breakdown ---");

        int totalSeconds = 7384;
        int hrs = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        System.out.println("Hours: " + hrs);
        System.out.println("Minutes: " + minutes);
        System.out.println("Seconds: " + seconds);


        System.out.println("--- Part 2: Triangle Calculator ---");
/*
Compute the hypotenuse, area, and perimeter of the right triangle formed by sideA and sideB, then print the three results on separate lines with these exact labels: Hypotenuse:, Area:, and Perimeter:.

Use Math.sqrt() and Math.pow(). The hypotenuse formula is:

Math.sqrt(Math.pow(sideA, 2) + Math.pow(sideB, 2))
The area of a right triangle is sideA * sideB / 2. The perimeter is the sum of all three sides, so it includes the hypotenuse you just calculated.
*/

        double sideA = 9.0;
        double sideB = 12.0;

        double hypotenuse = Math.sqrt(Math.pow(sideA, 2) + Math.pow(sideB, 2));
        double area = sideA * sideB / 2;
        double perimeter = hypotenuse + sideA + sideB;

        System.out.println("Hypotenuse: " + hypotenuse);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
        

        System.out.println("--- Part 3: Score Tracker ---");

        int score = 200;
        score += 150;
        score *= 2;
        score -= 50;
        score /= 5;

        System.out.println("Final Score: " + score);

/*
Apply these updates in order using compound assignment operators:

Add 150 to score.
Multiply score by 2.
Subtract 50 from score.
Divide score by 5.
Print the final value of score with the label Final Score:.
*/

        System.out.println("--- Part 4: Increment and Absolute Value ---");
        int counter = 10;
        int elevation = -300;

        counter++;
        counter++;
        counter--;
        int depth = Math.abs(elevation);

        System.out.println("Counter: " + counter);
        System.out.println("Depth: " + depth);


    }
}