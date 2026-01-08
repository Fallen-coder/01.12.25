public class Auto{
    protected String name;
    protected int year;
    protected int totalDistance;
    private static int totalCarsCreated =0;

    public Auto(String name ,int year, int totalDistance){
        this.name = name;
        this.year = year;
        this.totalDistance = totalDistance;
        totalCarsCreated++;
    }
    public void showTotalDistance(){
        System.out.println(this.totalDistance+" km");
    }

    public void drive(int x){
        this.totalDistance +=x;
    }
    public static int getTotalCarsCreated(){
        return totalCarsCreated;
    }
    @Override
    // public String toString(){
    //     return "Car Model: "+ this.name +", Year created in: "+ this.year+", Driven: "+this.totalDistance+" km";
    // }
    public String toString(){
        return this.name +" ("+ this.year+") "+this.totalDistance+" km";
    }

    public static void main(String[] args){
        Auto BMW = new Auto("BMW", 2010,0);
        Auto Tesla = new Auto("Tesla", 2022,10000);
        BMW.drive(200);
        BMW.showTotalDistance();
        Tesla.showTotalDistance();
        System.out.println(BMW);
        System.out.println(Auto.getTotalCarsCreated());


    }
}