public class Main {

	public static void main(String[] args) {
		System.out.println("--- 1. Testing Default Constructor ---");
		Book unknownBook = new Book();
		System.out.println(unknownBook.getDetails());

		System.out.println("\n--- 2. Testing Parameterized Constructor ---");
		Book hp1Book = new Book("978-0-7475-3269-9",
				"Harry Potter (1st Edition)",
				"J.K. Rowling", 350.00, 1997);

		Book hp1Duplicate = new Book("978-0-7475-3269-9",
				"Harry Potter (Special)",
			"J.K. Rowling", 500.00, 1997);

		System.out.println(hp1Book.getDetails());
		System.out.println(hp1Duplicate.getDetails());

		System.out.println("\n--- 3. Testing Comparison (isSameBook) ---");
		System.out.println(hp1Book.isSameBook(hp1Duplicate));
		System.out.println(hp1Book.isSameBook(unknownBook));

		System.out.println("\n--- 4. Testing Valid Price Update ---");
		hp1Book.updatePrice(3000.00);
		System.out.println(hp1Book.getDetails());

		System.out.println("\n--- 5. Testing Invalid Price Update (Should Not Change) ---");
		hp1Book.updatePrice(-2000.00);
		System.out.println(hp1Book.getDetails());
	}
}
