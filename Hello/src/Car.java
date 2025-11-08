public class Car {
    private String model;
      private  int year;
      private  double fuel;


    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getFuel() {
        return fuel;
    }

    public void setFuel(double fuel) {
        if(fuel > 0) {
            this.fuel = fuel;
         } else {
             System.err.println("Invalid Amount");
        }

    }
}
