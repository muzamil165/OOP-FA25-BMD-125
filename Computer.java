
class Computer {
    int wordsize;
    int memorysize;
    int storagesize;
    int speed;

    // Default constructor
    Computer() {
        wordsize = 0;
        memorysize = 0;
        storagesize = 0;
        speed = 0;
    }

    // Parameterized constructor
    Computer(int wordsize, int memorysize, int storagesize, int speed) {
        this.wordsize = wordsize;
        this.memorysize = memorysize;
        this.storagesize = storagesize;
        this.speed = speed;
    }

    // Display function
    void display() {
        System.out.println("Word Size: " + wordsize + " bits");
        System.out.println("Memory Size: " + memorysize + " MB");
        System.out.println("Storage Size: " + storagesize + " MB");
        System.out.println("Speed: " + speed + " MHz");
    }
}

class Laptop extends Computer {
    double length;
    double width;
    double height;
    double weight;

    // Default constructor
    Laptop() {
        super();
        length = 0;
        width = 0;
        height = 0;
        weight = 0;
    }

    // Parameterized constructor
    Laptop(int wordsize, int memorysize, int storagesize, int speed,
           double length, double width, double height, double weight) {

        super(wordsize, memorysize, storagesize, speed);

        this.length = length;
        this.width = width;
        this.height = height;
        this.weight = weight;
    }

    // Display function
    @Override
    void display() {
        super.display();

        System.out.println("Length: " + length + " inches");
        System.out.println("Width: " + width + " inches");
        System.out.println("Height: " + height + " inches");
        System.out.println("Weight: " + weight + " kg");
    }
}

 class Main {
    public static void main(String[] args) {

        // Using default constructor
        Laptop l1 = new Laptop();

        System.out.println("Default Laptop Details:");
        l1.display();

        // Using parameterized constructor
        Laptop l2 = new Laptop(64, 8192, 512000, 3000,
                15.6, 10.2, 0.8, 2.5);

        System.out.println("\nParameterized Laptop Details:");
        l2.display();
    }
}
