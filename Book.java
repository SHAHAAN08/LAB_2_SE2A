class Book {

    // Data Members
    String title;
    String author;
    double price;

    // Method to display book details
    void displayDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        // First Book Object
        Book book1 = new Book();
        book1.title = "The Holy Quran";
        book1.author = "Allah (Revelation)";
        book1.price = 500;

        // Second Book Object
        Book book2 = new Book();
        book2.title = "Peer-e-Kamil";
        book2.author = "Umera Ahmed";
        book2.price = 1200;

        // Display Details
        System.out.println("===== BOOK DETAILS =====");

        book1.displayDetails();
        book2.displayDetails();
    }
}
