public class Book {
    private String title;
     private static int bookCount;

    public Book(String title) {
        this.title = title;
        bookCount++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public static int getBookCount() {
        return bookCount;
    }

    public static void setBookCount(int bookCount) {
        Book.bookCount = bookCount;
    }
 public static void bookCountPrint () {
     System.out.println("Kоличество книг: "+bookCount);
 }
}
