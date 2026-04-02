import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        /*
        //q1
        System.out.print("Input first number: ");
        int firstNum = input.nextInt();
        System.out.print("Input second number: ");
        int secondNum = input.nextInt();
        System.out.println(firstNum+" + "+secondNum+" = "+(firstNum+secondNum));
        System.out.println(firstNum+" - "+secondNum+" = "+(firstNum-secondNum));
        System.out.println(firstNum+" x "+secondNum+" = "+(firstNum*secondNum));
        System.out.println(firstNum+" / "+secondNum+" = "+(firstNum/secondNum));
        System.out.println(firstNum+" mod "+secondNum+" = "+(firstNum%secondNum));
        // the code take two input and then do the operation on them and  print it
         */
        /*
        //q2
        System.out.print("Input a number : ");
        int num = input.nextInt();
        for (int i = 1; i <=10 ; i++) {
            System.out.println(num+" x "+i+" = "+(num*i));

        }
        //using for loop to print the multiplication table for the input

         */
        /*
        //q3
        System.out.print("Input the Radius : ");
        double radius = input.nextDouble();
        System.out.println("Perimeter is = "+(2*Math.PI*radius));
        System.out.println("Area is = "+ (Math.PI*(radius*radius)));
        // used math class to get the value of pi and then printed the output of the formula

         */
        /*
        //q4
        System.out.println("Enter the count of numbers:");
        int count = input.nextInt();
        double sum =0;
        for (int i = 0; i <count ; i++) {
            System.out.println("Enter an integer:");
            int num = input.nextInt();
            sum+=num;

        }
        System.out.println("The average is: "+(sum/count));
        //the code take the count and then enter for loop to get the number an sum them up

         */
        /*
        //q5
        System.out.print("Input the first number : ");
        int firstNum =input.nextInt();
        System.out.print("Input the second number : ");
        int secondNum = input.nextInt();
        System.out.print("Input the third number : ");
        int thirdNum = input.nextInt();
        boolean isBigger ;
        if ((firstNum+secondNum)==thirdNum) {
            isBigger=true;
        }else isBigger=false;
        System.out.println("The result is: "+isBigger);
        //used if to check the if sum of them bigger or not and then printed the output

         */
        /*
        //q6
        System.out.print("Input a word: ");
        String reversed = input.nextLine();
        boolean done=false;

        int wordLength = reversed.length();
        System.out.print("Reverse word:");
        while (!(wordLength==0)){
            char hold = reversed.charAt(wordLength-1);
            System.out.print(hold);
            wordLength--;
        }
        //took input from the user then used while to print the word from the last index to 0


         */
        /*
        //q7
        System.out.println("Enter a number:");
        int num = input.nextInt();
        if((num%2)==0){
            System.out.println("The number is Even");
        }else System.out.println("The number is Odd");
        // used the mod to see if it 0 then it is even and the revers

         */
        /*
        //q8
        System.out.println("Enter temperature in Centigrade:");
        double Celsius =input.nextDouble();
        System.out.println("Temperature in Fahrenheit is: "+((Celsius*1.8)+32));
        //used the formula to convert C to F

         */
        /*
        //q9
        System.out.print("Input a string: ");
        String text = input.nextLine();
        System.out.print("Input a number: ");
        int num = input.nextInt();
        System.out.println(text.charAt(num));
        //using the method charAt to git it

         */
        /*
        //q10
        System.out.print("Enter Width:" );
        double width= input.nextDouble();
        System.out.print("Enter Height:" );
        double height= input.nextDouble();
        System.out.println("Area is "+width+" * "+height+"= "+(width*height));
        System.out.println("Perimeter is 2 * ( "+width+" +  "+height+") = "+(2*(width+height)));
        //took input and print the formula and output

         */
        /*
        //q11
        System.out.print("Input first integer: " );
        int firstNum = input.nextInt();
        System.out.print("Input second integer: " );
        int secondNum = input.nextInt();
        if ((firstNum ==secondNum)) {
            System.out.println(firstNum+" == "+secondNum);

        }else  System.out.println(firstNum+" != "+secondNum);

        if (firstNum<=secondNum) {
            System.out.println(firstNum+" <= "+secondNum);
        }else  System.out.println(firstNum+" >"+secondNum);
        if (firstNum>=secondNum) {
            System.out.println(firstNum+" >= "+secondNum);
        }else  System.out.println(firstNum+" < "+secondNum);
       // used if and else to check

         */
        /*
        //q12
        System.out.print("Input seconds: ");
        int secondsInput = input.nextInt();
        int  hours = secondsInput / 3600;
        int minutes = (secondsInput % 3600) / 60;
        int seconds = secondsInput % 60;
        System.out.println(hours+":"+minutes+":"+seconds);
        //we take input of seconds and then we dived it by how many seconds in an hours to get the hours and then we take the input and see the mod of dividing it by the total seconds in the hours  to use the mod (the minutes left )and multiply it by 60 to get the minutes lastly we see the mod of the input with 60 the result will be the seconds left


         *//*
        //q13
        System.out.print("Input first number: ");
        int first = input.nextInt();
        System.out.print("Input second number: ");
        int second= input.nextInt();
        System.out.print("Input third number: ");
        int third= input.nextInt();
        System.out.print("Input fourth number: ");
        int fourth = input.nextInt();
        String output="Numbers are not equal!" ;
        if(first==second){
            if (second==third){
                if(third==fourth){
                    output="Numbers are equal!" ;

                }
            }
        }
        System.out.println(output);
        // if the numbers equal then it will print Numbers are equal otherwise it will not
        */
        /*
        //q14
        System.out.print("Enter a number: ");
        int num = input.nextInt();
        if (num >0) {
            System.out.println("Number is positive");
        } else if (num==0) {
            System.out.println("Number is zero");

        }else System.out.println("Number is negative");
        // used an if to check

         */
        /*
        //q15
        System.out.print("Enter a numbers : ");

        int positive =0 ;
        int zero =0 ;
        int negatives =0 ;
        boolean check = false;

        while (!check){
            int num = input.nextInt();
            if (num >0) {
                positive++;
            } else if (num==0) {
                zero++;

            } else if (num==-1) {
                check=true;

            }else  negatives++ ;
        }
        System.out.println(positive+" positive\n"+zero+" zero\n"+negatives+" negatives");
        //the while check the numbers then add it to the counters then if the user enter -1 then print the output


         */
        //q16
        /*
        System.out.print("Enter a numbers : ");
        int num = input.nextInt();
        int length = String.valueOf(num).length();
        while (length!=0){
            System.out.print(String.valueOf(num).charAt(length-1));
            length--;
        }
        // printing the numbers by taking the length  of the number and then printing  them from last to start


         */
        /*
        //q17
        boolean check = false;
        int max=0, min=0;
        System.out.println("note if you want to break enter -99999999");
        while (!check){
            System.out.println("enter the number : ");
            int num = input.nextInt();
            if(num==-99999999){
                check=!check;
            }else if (num >max){
                max=num;
            }else if(min>num){
                min=num;
            }
        }
        System.out.println("the large number :"+max);
        System.out.println("the small number :"+min);
        //used while and if to check to ether break or compare it to see if it will be max or min then printed out


         */
        //q18
        System.out.println("Enter String:");
        String text = input.nextLine();
        int counter = 0;
        for (int i = 0; i < text.length() ; i++) {
            if((text.charAt(i)=='a')||(text.charAt(i)=='A')){
                counter++;
            }

        }
        System.out.println("Number of a's:"+counter);
        //using for loop to check the number of a's



    }

}