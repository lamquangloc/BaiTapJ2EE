import java.util.*;
import java.util.stream.Collectors;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        List<Book> listBook = new ArrayList<>();
        int chon = -1;

        do {
            System.out.print("""

                    Chuong trinh quan ly sach
                    1. Them 1 cuon sach
                    2. Xoa 1 cuon sach
                    3. Thay doi cuon sach
                    4. Xuat thong tin tat ca cac cuon sach
                    5. Tim sach Lap trinh
                    6. Lay sach toi da theo gia
                    7. Tim kiem theo tac gia
                    0. Thoat
                    Chon chuc nang: """);

            try {
                chon = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
                continue;
            }

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input(scanner);
                    listBook.add(newBook);
                }
                case 2 -> {
                    System.out.print("Nhap ma sach can xoa: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        Book b = listBook.stream()
                                .filter(x -> x.getId() == id)
                                .findFirst()
                                .orElseThrow(() -> new RuntimeException("Khong tim thay sach!"));
                        listBook.remove(b);
                        System.out.println("Da xoa sach thanh cong.");
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                }
                case 3 -> {
                    System.out.print("Nhap ma sach can chinh sua: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        Book b = listBook.stream()
                                .filter(x -> x.getId() == id)
                                .findFirst()
                                .orElseThrow(() -> new RuntimeException("Khong tim thay sach!"));
                        b.input(scanner);
                        System.out.println("Cap nhat thanh cong.");
                    } catch (Exception e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                }
                case 4 -> {
                    if (listBook.isEmpty())
                        System.out.println("Danh sach trong.");
                    else
                        listBook.forEach(Book::output);
                }
                case 5 -> {
                    System.out.println("Sach co tieu de chua 'Lap trinh':");
                    listBook.stream()
                            .filter(b -> b.getTitle().toLowerCase().contains("lap trinh"))
                            .forEach(Book::output);
                }
                case 6 -> {
                    try {
                        System.out.print("Nhap so luong : ");
                        int k = Integer.parseInt(scanner.nextLine());
                        System.out.print("Nhap gia : ");
                        double p = Double.parseDouble(scanner.nextLine());

                        listBook.stream()
                                .filter(b -> b.getPrice() <= p)
                                .limit(k)
                                .forEach(Book::output);
                    } catch (Exception e) {
                        System.out.println("Du lieu khong hop le.");
                    }
                }
                case 7 -> {
                    System.out.print("Nhap danh sach tac gia (phan cach bang dau phay): ");
                    Set<String> authors = Arrays.stream(scanner.nextLine().split(","))
                            .map(String::trim)
                            .map(String::toLowerCase)
                            .collect(Collectors.toSet());

                    listBook.stream()
                            .filter(b -> authors.contains(b.getAuthor().toLowerCase()))
                            .forEach(Book::output);
                }
                case 0 -> System.out.println("Thoat chuong trinh.");
                default -> System.out.println("Chuc nang khong ton tai.");
            }
        } while (chon != 0);
    }
}
