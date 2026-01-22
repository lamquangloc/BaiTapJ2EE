import java.util.Scanner;

public class Book {
    private int id;
    private String title;
    private String author;
    private double price;

    public Book() {
    }

    public Book(int id, String title, String author, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void input(Scanner scanner) {
        // We accept scanner as argument to avoid multiple Scanner(System.in) issues
        System.out.print("Nhập ma sach: ");
        try {
            this.id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            // Handle case where previous nextInt left a newline or invalid input
            // If empty, try one more time (simple heuristic for menu loops)
            // But simpler is to assume caller handled the newline or just parse.
            // If parsing fails 'empty string', it throws.
            // Let's assume strict usage: caller clears buffer.
            throw e;
        }

        System.out.print("Nhập ten sach: ");
        this.title = scanner.nextLine();

        System.out.print("Nhập Tac gia: ");
        this.author = scanner.nextLine();

        System.out.print("Nhập Don gia: ");
        this.price = Double.parseDouble(scanner.nextLine());
    }

    public void output() {
        // Format string matching the screenshot roughly
        // "BOOK: id= %d, title=%s, author=%s, price=%f"
        // Using text block or just string formatting
        System.out.printf("BOOK: id= %d, title=%s, author=%s, price=%.2f%n", id, title, author, price);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                '}';
    }
}
