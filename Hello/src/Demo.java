void main(){

     System.out.println("Hello World");

     Car car = new Car();

     car.setModel("BmW");
     car.setYear(2010);
     car.setFuel(-510);
     System.out.println(car.getModel()+" "+car.getYear()+"\n"+car.getFuel());

     Horn();
     Run();

     Student student = new Student(1,"Hamza",3.77);
     System.out.println(student);


}
void Horn(){
    System.out.println("Beep Beep");
}
void Run()
{
    System.out.println("Car is Running.....");
}