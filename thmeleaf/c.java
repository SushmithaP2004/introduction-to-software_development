 class c {
    //car's properties
    String make;
    String model;
    String color;
    //no argument constructor
    public c(){
        this.make = "Unknown"; // Set a placeholder make
        this.model = "Unknown"; // Set a placeholder model
        this.color = "Black"; // Set a default color
    }
     // Parameterized constructor to initialize with specific values
    public c(String make, String model, String color) {
        this.make = make;
        this.model = model;
        this.color = color;
    }
    //method to accelerate car
    public void accelerate(){
        System.out.println("the car is acclerating");

    }
    public void turn(){
        System.out.println("the car is turning");
    }
    @Override
    public String toString(){
        return "Car{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
    public static void main(String[] args) {
         // Create a red Colorado with a no-argument constructor
        c colarado=new c();
        colarado.make="chervolet";
        colarado.model="colarado";
        colarado.color="black";
        //make colarado accelerate
        colarado.accelerate();
        c mustang=new c("ford","mustang","blue");
        mustang.turn();
        System.out.println("colarado"+colarado);
        System.out.println("mustang"+mustang);
    }

    }
    

