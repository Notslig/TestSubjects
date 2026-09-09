package lib;

import lib.Exception.* ;

public class Maths {
    

    public int[] matrixadd1D(int[] matrixA, int[] matrixB) {

        if (matrixA == null || matrixB == null){
            throw new EmptyElementException() ;
        }

        if (matrixA.length!=matrixB.length){
            throw new MismatchArraySizeException() ;
        }

        int rows=matrixA.length;
        int[] resultMatrix = new int[rows];
        for( int iteration = 0 ; iteration <= matrixA.length ; iteration++){
            resultMatrix[iteration] = matrixA[iteration] + matrixB[iteration] ;
        }

        return resultMatrix ;

    }



    public int[] matrixsub1D(int[] matrixA, int[] matrixB) {

        if (matrixA == null || matrixB == null){
            throw new EmptyElementException() ;
        }

        if (matrixA.length!=matrixB.length){
            throw new MismatchArraySizeException() ;
        }

        int rows=matrixA.length;
        int[] resultMatrix = new int[rows];
        for( int iteration = 0 ; iteration <= matrixA.length ; iteration++){
            resultMatrix[iteration] = matrixA[iteration] - matrixB[iteration] ;
        }

        return resultMatrix ;

    }




    public int[][] matrixadd2D(int[][] matrixA, int[][] matrixB){

        int rowA = matrixA.length ;
        int colA = matrixA[rowA].length ;
        int rowB = matrixB.length ;
        int colB = matrixB[rowB].length ;

        if (matrixA == null || matrixB == null){
            throw new EmptyElementException() ;
            return null ;
        }

        if (rowA != rowB && colA != colB){
            throw new MismatchArraySizeException() ;
            return null ;
        }

        int row = matrixA.length ;
        int col = matrixA[row].length ;
        int[][] resultMatrix = new int[row][col] ;


        for (int i = 0 ; i <= row ; i++ ){
            for (int j = 0 ; j <= col ; j++ ){
                resultMatrix[row][col] = matrixA[row][col] + matrixB[row][col] ;
            }
        }


        return resultMatrix ;
    }


    public int[][] matrixsub2D(int[][] matrixA, int[][] matrixB){

        int rowA = matrixA.length ;
        int colA = matrixA[rowA].length ;
        int rowB = matrixB.length ;
        int colB = matrixB[rowB].length ;

        if (matrixA == null || matrixB == null){
            throw new EmptyElementException() ;
            return null ;
        }

        if (rowA != rowB && colA != colB){
            throw new MismatchArraySizeException() ;
            return null ;
        }

        int row = matrixA.length ;
        int col = matrixA[row].length ;
        int[][] resultMatrix = new int[row][col] ;


        for (int i = 0 ; i <= row ; i++ ){
            for (int j = 0 ; j <= col ; j++ ){
                resultMatrix[row][col] = matrixA[row][col] - matrixB[row][col] ;
            }
        }


        return resultMatrix ;
    }


    public void divisibleBy3(arr[]){

        for (int i = 0 ; i < arr.length ; i++){
            Double sum += arr[i] ;
        }

        
            try {
                if (sum % 3 == 0) {
                    System.out.println("True") ;
                }
            } catch (DivisibilityException e) {
                System.out.println("False") ;
            }
        
    }

    public void divisibleBy2(arr[]){

        for (int i = 0; i< arr.length ; i++){
            Double lastDigit = arr[arr.length-1] ;
        }
        if (lastDigit % 2 == 0 || lastDigit == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy4(arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastTwoDigits = arr[arr.length-2] ;
        }
        if (lastTwoDigits % 4 == 0 || lastTwoDigits == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }


    public void divisibleBy5(arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastDigit = arr[arr.length-1] ;
        }
        if (lastDigit == 0 || lastDigit == 5)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy6(Double num){
        if (num % 2 == 0 && num % 3 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy7(arr[]){
        for (int i =0 ; i< arr.length ; i++){
            Double LastDigit = arr[arr.length-1] *  2 ;
            Double remainingDigits = arr[arr.length-2] - LastDigit ;
            if (remainingDigits % 7 == 0 && remainingDigits < 100)
                System.out.println("True") ;
            else
                System.out.println("False") ;
        }
    }

    public void divisibleBy8(arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastThreeDigits = arr[arr.length-3] ;
        }

        if (lastThreeDigits % 8 == 0 || lastThreeDigits == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }


    public void divisibleBy9(){
        for (int i = 0 ; i< arr.length ; i++){
            Double sum = 0 ;
            sum += arr[i] ;
        }
        if (sum % 9 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy10(){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastDigit = arr[arr.length-1] ;
        }
        if (lastDigit == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy11(){
        for (int i = 0 ; i< arr.length ; i++){
            Double sumOdd = 0 ;
            Double sumEven = 0 ;
            if (i % 2 == 0){
                sumEven += arr[i] ;
            }
            else{
                sumOdd += arr[i] ;
            }
        }
        if (Math.abs(sumEven - sumOdd) % 11 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy12(){
        if (num % 3 == 0 && num % 4 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy13(){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastDigit = arr[arr.length-1] ;
            Double remainingDigits = arr[arr.length-2] - lastDigit * 9 ;
            if (remainingDigits % 13 == 0 && remainingDigits < 100)
                System.out.println("True") ;
            else
                System.out.println("False") ;
        }
    }

    public void divisibleBy14(){
        if (num % 2 == 0 && num % 7 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy15(){
        if (num % 3 == 0 && num % 5 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }
    public void divisibleBy16(){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastFourDigits = arr[arr.length-4] ;
        }
        if (lastFourDigits % 16 == 0 || lastFourDigits == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy17(){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastDigit = arr[arr.length-1] * 5 ;
            Double remainingDigits = arr[arr.length-2] - lastDigit ;
            if (remainingDigits % 17 == 0 && remainingDigits < 100)
                System.out.println("True") ;
            else
                System.out.println("False") ;
        }
    }
    
    public void divisibleBy18(){
        if (num % 2 == 0 && num % 9 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void divisibleBy19(){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastDigit = arr[arr.length-1] * 2 ;
            Double remainingDigits = arr[arr.length-2] + lastDigit ;
            if (remainingDigits % 19 == 0 && remainingDigits < 100)
                System.out.println("True") ;
            else
                System.out.println("False") ;
        }
    }

    public void divisibleBy20(){
        for (int i = 0 ; i< arr.length ; i++){
            Double lastTwoDigits = arr[arr.length-2] ;
        }
        if (lastTwoDigits == 0 || lastTwoDigits % 20 == 0)
            System.out.println("True") ;
        else
            System.out.println("False") ;
    }

    public void sumofNaturalNumbers(arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            Double sum = 0 ;
            sum += arr[i] ;
        }
    }

    public void sumofEvenNumbers(arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            Double sum = 0 ;
            if (arr[i] % 2 == 0)
                sum += arr[i] ;
        }
    }
    public void sumofOddNumbers(arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            Double sum = 0 ;
            if (arr[i] % 2 != 0)
                sum += arr[i] ;
        }
    }

    public void sumofPrimeNumbers(arr[]){
        for (int i = 0 ; i< arr.length ; i++){
            Double sum = 0 ;
            if (arr[i] % 2 != 0 && arr[i] % 3 != 0)
                sum += arr[i] ;
        }
    }

    public void sumofFirstNaturalNumbers(Double n ,int n ){
        try {
            Double sum = n * (n + 1) / 2 ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for n. Please provide a positive integer.") ;
        }
    }

    public void sumofFirstEvenNumbers(Double n ,int n ){
        try {
            Double sum = n * (n + 1) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for n. Please provide a positive integer.") ;
        }
    }

    public void sumofFirstOddNumbers(Double n ,int n ){
        try {
            Double sum = n * n ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for n. Please provide a positive integer.") ;
        }
    }

    public void sumofFirstPrimeNumbers(Double n ,int n ){
        try {
            Double sum = 0 ;
            for (int i = 2 ; i <= n ; i++){
                if (isPrime(i)){
                    sum += i ;
                }
            }
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for n. Please provide a positive integer.") ;
        }
    }

    public void sumofSquaresofFirstNaturalNumbers(Double n ,int n ){
        try {
            Double sum = (Double)n;
            sum = n * (n + 1) * (2 * n + 1) / 6 ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for n. Please provide a positive integer.") ;
        }
    }

    public void sumofCubesofFirstNaturalNumbers(Double n ,int n ){
        try {
            Double sum = (Double)n;
            sum = n * (n + 1) / 2 ^ 2;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for n. Please provide a positive integer.") ;
        }
    }

    public void unitDigitOfNumberFromPower(Double base, Double exponent){
        try {
            Double result = base ^ exponent ;
            Double unitDigit = result % 10 ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for base or exponent. Please provide valid numbers.") ;
        }
    }

    public void unitDigitOfMultipleNumberFromPower(double[] bases, double[] exponents){
        try{
            for (int i = 0; i < bases.length; i++){
                Double result = bases[i] ^ exponents[i];
                Double unitDigit = result % 10 ;
            }
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for base or exponent. Please provide valid numbers.") ;
        }
    }

    public void HCFPrimeFactorization(Double num){
        try {
            for (int i = 2 ; i <= num ; i++){
                while (num % i == 0){
                    System.out.println(i) ;
                    num /= i ;
                }
            }
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for num. Please provide a positive integer.") ;
        }
    }

    public void HCFMultiplePrimeFactorization(Double[] nums){
        try {
            for (Double num : nums){
                for (int i = 2 ; i <= num ; i++){
                while (num % i == 0){
                    System.out.println(i) ;
                    num /= i ;
                }
                }
            }
        } catch (InvalidInputException e) {
            System.out.println("Invalid input in the array. Please provide valid numbers.") ;
        }
    }

    public void HCFLongDivision(Double num1, Double num2){
        try {
            while (num2 != 0){
                Double temp = num2 ;
                num2 = num1 % num2 ;
                num1 = temp ;
            }
            System.out.println(num1) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for num1 or num2. Please provide valid numbers.") ;
        }
    }

    public void HCFMultipleLongDivision(Double[] nums){
        try {
            Double hcf = nums[0] ;
            for (int i = 1 ; i < nums.length ; i++){
                while (nums[i] != 0){
                    Double temp = nums[i] ;
                    nums[i] = hcf % nums[i] ;
                    hcf = temp ;
                }
            }
            System.out.println(hcf) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input in the array. Please provide valid numbers.") ;
        }
    }

    public void HCFEuclideanAlgorithm(Double num1, Double num2){
        try {
            while (num2 != 0){
                Double temp = num2 ;
                num2 = num1 % num2 ;
                num1 = temp ;
            }
            System.out.println(num1) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for num1 or num2. Please provide valid numbers.") ;
        }
    }

    public void HCFEuclideanAlgorithmMultiple(Double[] nums){
        try {
            Double hcf = nums[0] ;
            for (int i = 1 ; i < nums.length ; i++){
                while (nums[i] != 0){
                    Double temp = nums[i] ;
                    nums[i] = hcf % nums[i] ;
                    hcf = temp ;
                }
            }
            System.out.println(hcf) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input in the array. Please provide valid numbers.") ;
        }
    }
    //pending implementation for polynomial multiplication
    public void polynomialMultiplication(String poly1, String poly2){
        try {
            // Implementation for polynomial multiplication
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for polynomials. Please provide valid polynomial strings.") ;
        }
    }

    public void polynomialDivision(String poly1, String poly2){
        try {
            // Implementation for polynomial division
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for polynomials. Please provide valid polynomial strings.") ;
        }
    }

    public void polynomialAddition(String poly1, String poly2){
        try {
            // Implementation for polynomial addition
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for polynomials. Please provide valid polynomial strings.") ;
        }
    }

    public void polynomialSubtraction(String poly1, String poly2){
        try {
            // Implementation for polynomial subtraction
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for polynomials. Please provide valid polynomial strings.") ;
        }
    }

    public void LCMPrimeFactorization(Double num){
        try {
            Double lcm = 1 ;
            for (int i = 2 ; i <= num ; i++){
                while (num % i == 0){
                    lcm *= i ;
                    num /= i ;
                }
            }
            System.out.println(lcm) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for num. Please provide a positive integer.") ;
        }
    }

    public void LCMMultiplePrimeFactorization(Double[] nums){
        try {
            Double lcm = 1 ;
            for (Double num : nums){
                for (int i = 2 ; i <= num ; i++){
                    while (num % i == 0){
                        lcm *= i ;
                        num /= i ;
                    }
                }
            }
            System.out.println(lcm) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input in the array. Please provide valid numbers.") ;
        }
    }

    public void BODMAS(String expression){
        try {
            // Implementation for BODMAS evaluation
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for expression. Please provide a valid mathematical expression.") ;
        }
    }

    public void factorial(Double num){
        try {
            Double result = 1 ;
            for (int i = 2 ; i <= num ; i++){
                result *= i ;
            }
            System.out.println(result) ;
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for num. Please provide a non-negative integer.") ;
        }
    }

    public void fibonacciSeries(Double n){
        try {
            Double a = 0, b = 1, c ;
            System.out.print(a + " " + b + " ") ;
            for (int i = 2 ; i < n ; i++){
                c = a + b ;
                System.out.print(c + " ") ;
                a = b ;
                b = c ;
            }
        } catch (InvalidInputException e) {
            System.out.println("Invalid input for n. Please provide a positive integer.") ;
        }
    }

    public Double findPerfectSquare(Double num){
        try{
            Double required = 0 ;
            for (Double i = 2 ; i <= num ; i++){
                if (i * i == num){
                    return i ;
                }
                if (i * i > num){
                    required = num - (i * i);
                }
                return required ;
            }

            throw new PerfectSquareException("Number required to make it a perfect square is: " + required) ;
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage()) ;
            return null ;
        }
    }

    public Double findPerfectCube(Double num){
        try{
            Double required = 0 ;
            for (Double i = 2 ; i <= num ; i++){
                if (i * i * i == num){
                    return i ;
                }
                if (i * i * i > num){
                    required = num - (i * i * i);
                }
                return required ;
            }

            throw new PerfectCubeException("Number required to make it a perfect cube is: " + required) ;
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage()) ;
            return null ;
        }
    }

    public Double findExpressionOfAplusBSquared(Double a, Double b){
        try{
            Double result = a^2 + 2 * a * b + b^2 ;
            return result ;
            //return (a + b) * (a + b);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage()) ;
            return null ;
        }
    }

    public Double findExpressionOfAminusBSquared(Double a, Double b){
        try{
            Double result = a^2 - 2 * a * b + b^2 ;
            return result ;
            //return (a - b) * (a - b);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage()) ;
            return null ;
        }
    }

    public Double findExpressionOfAplusBCube(Double a, Double b){
        try{
            Double result = a^3 + 3 * a^2 * b + 3 * a * b^2 + b^3 ;
            return result ;
            //return (a + b) * (a + b) * (a + b);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage()) ;
            return null ;
        }
    }

    public Double findExpressionOfAminusBCube(Double a, Double b){
        try{
            Double result = a^3 - 3 * a^2 * b + 3 * a * b^2 - b^3 ;
            return result ;
            //return (a - b) * (a - b) * (a - b);
        } catch (InvalidInputException e) {
            System.out.println(e.getMessage()) ;
            return null ;
        }
    }

    public Double findCubeRoot(Double num){
        try{
            for (Double i = 2 ; i <= num ; i++){
                if (i * i * i == num){
                    return i ;
                }
            }
            throw new PerfectCubeException("The number is not a perfect cube.") ;
        }catch (InvalidInputException e) {
            System.out.println(e.getMessage()) ;
            return null ;
        }
    }

}

