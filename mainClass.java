package Librarypack;
import java.util.*;
public class mainClass {
public static void main(String []args) {
	Library l = new Library();
	Scanner sc = new Scanner(System.in);
	boolean res = true;
	while(res) {
		System.out.println("1. Add book to the library 2. Delete the book from the library 3. Search the book from library 4. Display all books from library: ");
		int inp = sc.nextInt();
		sc.nextLine();
		switch(inp) {
		case 1:
			System.out.println("Enter the book name: ");
			String book = sc.nextLine();
			
			System.out.println("Enter the author name: ");
			String author = sc.nextLine();
			
			System.out.println("Enter the ISBN: ");
			int isbn = sc.nextInt();
			System.out.println("Enter the Published year: ");
			int year = sc.nextInt();
			
			Book b = new Book(book,author,isbn,year);
			l.addbook(b);
			break;
			
		case 2:
			System.out.println("Enter the ISBN number of the book to be deleted: ");
			int isb = sc.nextInt();
			l.delete(isb);
		    break;
		    
		case 3:
			System.out.println("Enter the ISBN number of the book to be searched: ");
			int isBN = sc.nextInt();
			sc.nextLine();
			System.out.println("Enter the author name of the book: ");
			String auth = sc.nextLine();
			l.searchbook(isBN, auth);
	        break;
	        
		case 4:
			l.display();
		    break;
		    
		default:
			System.out.println("Error...! Select from the given option");
		    break;
		}
		sc.nextLine();
		System.out.println("Whether you want to continue (yes or no ): ");
		String n = sc.nextLine();
		
		if(n.equals("yes")) {
			res = true;
		}
		else {
			res = false;
		}
	}
	System.out.println("\nYou are now Exitted...!");
	sc.close();
}
}
