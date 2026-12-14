import java.util.Scanner;

class Publication {
    String title;
    double price;

    void set(String title, double price) {
        this.title = title;
        this.price = price;
    }

    String getTitle() {
        return title;
    }

    double getPrice() {
        return price;
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }
}

class Book extends Publication {
    int pages;

    void set(String title, double price, int pages) {
        super.set(title, price);
        this.pages = pages;
    }

    int getPages() {
        return pages;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Pages: " + pages);
    }
}

class Tape extends Publication {
    double playingTime;

    void set(String title, double price, double playingTime) {
        super.set(title, price);
        this.playingTime = playingTime;
    }

    double getPlayingTime() {
        return playingTime;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Playing Time: " + playingTime + " minutes");
    }
}

class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Book b = new Book();

        System.out.println("Enter Book Details:");
        System.out.print("Enter title: ");
        String title = input.nextLine();

        System.out.print("Enter price: ");
        double price = input.nextDouble();

        System.out.print("Enter number of pages: ");
        int pages = input.nextInt();

        b.set(title, price, pages);

        input.nextLine();

        Tape t = new Tape();

        System.out.println("\nEnter Tape Details:");
        System.out.print("Enter title: ");
        title = input.nextLine();

        System.out.print("Enter price: ");
        price = input.nextDouble();

        System.out.print("Enter playing time in minutes: ");
        double time = input.nextDouble();

        t.set(title, price, time);

        System.out.println("\n===== BOOK DETAILS =====");
        b.display();

        System.out.println("\n===== TAPE DETAILS =====");
        t.display();

        input.close();
    }
}


