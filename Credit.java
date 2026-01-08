public class Credit{
    public static void main(String[] args){
        boolean isEligable = false;
        boolean hasHighIncome= true;
        boolean hasGoodCredit= true;
        boolean hasCriminalRecord= false;
            if((hasHighIncome||hasGoodCredit) && (!hasCriminalRecord)){
                System.out.println("Yes");
                   isEligable = true;
            }else{
                System.out.println("No");

            }
    }
}