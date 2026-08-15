package lib ;

public class Exception {

    public void MismatchArraySizeException(){
        System.out.println(" Caution : The array size input does not match with each other ! ") ;
    }

    public void EmptyElementException(){
        System.out.println(" Caution : The input consistes of empty elements or is missing elements ! ") ;
    }

    public void InvalidInputException(){
        System.out.println(" Caution : The input is invalid ! ") ;
    }
    public void DivisibilityException(){
        System.out.println(" Caution : Number is not divisible!") ;
    }
    private void PerfectSquareException(){
        System.out.println(" Caution : The input is not a perfect square ! ") ;
    }
    private void PerfectCubeException(){
        System.out.println(" Caution : The input is not a perfect cube ! ") ;
    }
}