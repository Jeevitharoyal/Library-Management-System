import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Library library = new Library();
		while(true) {
			System.out.println("\n1.Add Book");
			System.out.println("\n2.Display Books");
			System.out.println("\n3.Issue Book");
			System.out.println("\n4.Return Book");
			System.out.println("\n5.Search Book");
			System.out.println("\n6.Dlete Book");
			System.out.println("\n7.Total Books");
			System.out.println("\n8.Exit");
			
			try {
				int choice = sc.nextInt();
				switch (choice) {
				case 1:
					System.out.println("Enter Book ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					
					System.out.println("Enter Title: ");
					String title = sc.nextLine();
					
					System.out.println("Enter Author: ");
					String author = sc.nextLine();
					
					library.addBook(new Book(id, title, author));
					break;
				
				case 2:
					library.displayBooks();
					break;
					
				case 3:
					System.out.println("Enter Book ID to issue: ");
					library.issueBook(sc.nextInt());
					break;
					
				case 4:
					System.out.println("Enter Book ID to return: ");
					library.returnBook(sc.nextInt());
					break;
					
				case 5:
					System.out.println("Enter Book ID to search: ");
					library.searchBook(sc.nextInt());
					break;
					
				case 6:
					System.out.println("Enter Book ID to delete: ");
					library.deleteBook(sc.nextInt());
					break;
					
				case 7:
					library.totalBooks();
					break;
						
				case 8:
					System.exit(0);
					
				
				}
			}catch (Exception e) {
				System.out.println("Invalid input!");
				sc.nextLine();
				
			}
			
			
		}

	}

}
