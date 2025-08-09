package Librarypack;
import java.util.*;


public class Library {
    ArrayList<Book> al = new ArrayList<>();
    public void addbook(Book b) {
    	al.add(b);
    	System.out.println("The book was added successfully...!");
    }
    public void delete(int isbn) {
    	Iterator<Book> it = al.iterator();
    	boolean temp = false;
    	while(it.hasNext()) {
    		Book b = it.next();
    		
    		if(b.getisbn() == isbn) {
    			it.remove();
    			System.out.println("The book with the specified ISBN is deleted...!");
    			temp = true;
    			break;
    		}
    	}
    	if(!temp) {
    		System.out.println("The book with the specified ISBN is not found...!");
    	}
    }
    public void searchbook(int isbn,String aut) {
    	Iterator<Book> it = al.iterator();
    	boolean temp = false;
    	while(it.hasNext()) {
    		Book b = it.next();
    		if(b.getisbn() == isbn && b.getauthor().equals(aut)) {
    			System.out.println("Book found in the library...!");
    			System.out.println("The Book is "+b.getbook());
    			temp = true;
    		}
    	}
    	if(!temp) {
			System.out.println("The book with the specified ISBN and Author is not found...!");
		}
    }
    public void display() {
    	Iterator<Book> it = al.iterator();
    	while(it.hasNext()) {
    		Book b = it.next();
    		System.out.println("The book name is "+b.getbook());
    		System.out.println("The author of the book is "+b.getauthor());
    		System.out.println("The ISBN number of the book is "+b.getisbn());
    		System.out.println("Published year "+b.getyear()+"\n");
    		
    	}
  
    }
    
    
}
