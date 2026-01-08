public class ElectricCar extends Auto {
    private int batteryCapacity;

    public ElectricCar(String name ,int year, int totalDistance,int batteryCapacity){
        super(name, year, totalDistance);
        this.batteryCapacity = batteryCapacity;
    }
    @Override
    public void drive(int x){
        this.totalDistance +=x;
        this.batteryCapacity=this.batteryCapacity - x/10;
    }
    public String toString(){
        return this.name +" ("+ this.year+") "+this.totalDistance+" km battery: "+ this.batteryCapacity;
    }



    public static void main(String[] args) {
        ElectricCar Tesla = new ElectricCar("Tesla", 2022,10000,60);
        Tesla.showTotalDistance();
        Tesla.drive(90);
        System.out.println(Tesla);
        System.out.println(Auto.getTotalCarsCreated());
    }
}