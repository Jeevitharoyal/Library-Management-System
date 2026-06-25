
public class Book {
	private int id;
	private String title;
	private String author;
	private boolean issued;
	
	public Book(int id, String title, String author) {
		this.id = id;
		this.title = title;
		this.author = author;
		this.issued = false;
		
	}
	public int getid() {
		return id;
	}
	public boolean isIssued() {
		return issued;
	}
	public void setIssued(boolean issued) {
		this.issued = issued;
	}
	
	@Override
	public String toString() {
		return id + "," + title + "," + author + "," + issued;// each value is separated by comma.
	}

}
