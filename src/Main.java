public class Main {
    public static void main(String[] args) {
        // Composition: Library owns Books
        Book book1 = new Book("The Fall of Berlin", "Robert C. Martin");
        Book book2 = new Book("Eighty's Century", "Joshua Bloch");

        Library library = new Library();
        library.addbook(book1);
        library.addbook(book2);
        library.showLibrary();

        System.out.println();

        // Aggregation: Student has an Address
        Address address = new Address("Jl. Z.A. Pagar Alam", "Bandar Lampung");
        Student student = new Student("Starleght", address);
        student.displayStudent();
    }

}
