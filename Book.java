package Librarypack;

public class Book {
	private String book;
	private String author;
	private int ISBN;
	private int year;
	public Book(String book,String author,int ISBN,int year) {
		this.book = book;
		this.author = author;
		this.ISBN = ISBN;
		this.year = year;				
	}
	public void setbook(String b) {
		this.book = b;
	}
	public String getbook() {
		return book;
	}
	public void setauthor(String a) {
		this.author = a;
	}
	public String getauthor() {
		return author;
	}
	public void setisbn(int isbn) {
		this.ISBN = isbn;
	}
	public int getisbn() {
		return ISBN;
	}
	public void setyear(int yr) {
		this.year = yr;
	}
	public int getyear() {
		return year;
	}
	

}
