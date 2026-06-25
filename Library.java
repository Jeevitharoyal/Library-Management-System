import java.io.FileWriter; // lets assume FileWriter as a pen ,without pen we can't write on paper. In the same way java also can't write to a file without this FileWriter.
import java.io.IOException;// Input/Output Exceptions. java forces us to handle them using try-catch.
import java.io.FileReader;// Opens the file for reading.
import java.io.BufferedReader;// reads the file one line at a time.
import java.util.ArrayList;// using Arraylist.

public class Library {
	ArrayList<Book> books = new ArrayList<>();
	
	public void addBook(Book book) {
		books.add(book);// this stores the book in the arraylist.
		saveBook(book);// this is the method we create below,now java calls this method.so the book stored in two places like arraylist and books.txt
		System.out.println("Book added sucessfully.");
	}
	
	public void displayBooks() {
		for(Book book : books) {
			System.out.println(book);
		}
	}
	
	public void issueBook(int id) {
		for(Book book : books) {
			if(book.getid() == id && !book.isIssued()) {
				book.setIssued(true);
				System.out.println("Book issued successfully.");
				return;
			}
		}
		System.out.println("Book not available.");
	}
	public void returnBook(int id) {
		for(Book book : books) {
			if(book.getid() == id && book.isIssued()) {
				book.setIssued(false);
				System.out.println("Book returned successfully.");
				return;
			}
		}
		System.out.println("Invalid bookID.");
	}
	
	public void searchBook(int id) {
		for(Book book : books) {
			if(book.getid() == id) {
				System.out.println(book);
				return;
			}
		}
		System.out.println("Book not found. ");
	}
	
	public void deleteBook(int id) {
		for(Book book : books) {
			if(book.getid() == id) {
				books.remove(book);
				System.out.println("Book deleted successfully.");
				return;
			}
		}
		System.out.println("Book not found.");
	}
	
	public void totalBooks() {
		System.out.println("Total Books: " + books.size());
	}
	
	public void saveBook(Book book) {
		try {
			FileWriter writer = new FileWriter("books.txt", true);// books.txt is the file name.if it doesn't exist java creates it.if it already there java opens it.without true old data is deleted.with true nothing is deleted.java appends the new data to the previous data.
			writer.write(book.toString());// it gives the readable format instead of the default memory address.
			writer.write("\n");// new line
			writer.close();// closing the file, without closing file data may not be saved properly. resources remain occupied.
			
		}catch(IOException e) {
			System.out.println("Error while writing file");
		}
	}
	public void readBooks() {
		try {
			BufferedReader reader = new BufferedReader(new FileReader("books.txt"));// filereader--> opens the file, then BufferedReader--> read the file line by line.
			String line;// this variable stored one line from the file.
			while((line = reader.readLine()) != null) {// first iteration--> java reads and stores it in line variable and prints it.same second iteration also,if no more lines then it returns null and stops loop. 
				String[] data = line.split(","); // creating an array.
				int id = Integer.parseInt(data[0]); // converting id because split() always return String values.But the Book expects an int for id.(ex: "101" ---> 101).
				String title = data[1];
				String author = data[2];
				boolean issued = Boolean.parseBoolean(data[3]);// converting boolean also.(ex: "false" ----> false).
				Book book = new Book(id, title, author); // creating Book object.
				book.setIssued(issued); // this sets the correct issue status from the file.
				books.add(book); // add to ArrayList. now the ArrayList contains the book again.
			}
			
			reader.close();// close the file after reading.
			
		}catch(IOException e) {
			
			System.out.println("File not found.");
		}
	}

}

           /* books.txt
            *      |
            *      
            * Read one line
            *      |
            * 
            *split using comma
            *      |
            *
            *Create Book Object
            *       |
            *
            *Add to ArrayList
            *       |
            *
            *displayBooks() works correctly.
            */

















