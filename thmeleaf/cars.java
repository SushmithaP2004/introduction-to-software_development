 class cars {
    String make;
    String model;
    String color;
   

    public void accelerate() {
        System.out.println("The car is accelerating!");
    }
    
    // Method (action) to turn the Car
    public void turn() {
        System.out.println("The car is turning!");
    }
        
    public static void main(String[] args) {
        cars colarado=new cars();
        colarado.make="chervolet";
        colarado.model="colarado";
        colarado.color="red";
        //create mustang
        cars mustang=new cars();
        mustang.make="Ford";
        mustang.color="black";
        mustang.model="mustang";
        colarado.accelerate();
        mustang.turn();
    }
    

    
}
