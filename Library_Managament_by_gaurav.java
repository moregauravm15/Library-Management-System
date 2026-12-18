package Project_trial;

import java.util.*;

class Books
{
	int bookid;
	String bookname;
	String author ; 
	
	Books(int Bookid , String Bookname , String Author)
	{
		this.bookid = Bookid;
		this.bookname = Bookname;
		this.author = Author;
	}
	
	public void display()
	{
		System.out.println("ID : " + bookid + " | Book Name : " + bookname + " | Author : " + author);
	}
}

class Library2
{
	
	ArrayList<Books> obj = new ArrayList<>();
	
	public void addBook(Books b)
	{
			obj.add(b);
	}
	
	public void viewAllBooks()
	{
		if(obj.isEmpty())
		{
			System.out.println("No Book Added yet ");
			System.out.println();
		}
		else
		{
			for( Books b : obj)
			{
				b.display();
				System.out.println();
			}
		}
	}
	
	public void searchBook(String book)
	{
		boolean found = false;
		
		for(Books b : obj)
		{
			if(b.bookname.equalsIgnoreCase(book))
			{
				System.out.println("Book Found ");
				b.display();
				System.out.println();
				found = true;
				break;
			}
		}
		
		if(!found)
		{
			System.out.println("Book Not found");
			System.out.println();
		}
	}
	
	public void deleteBook(String book)
	{
		boolean found = false;
		
		for(Books b : obj)
		{
			if(b.bookname.equalsIgnoreCase(book))
			{
				obj.remove(b);
				found = true;
				System.out.println("Book Removed");
				System.out.println();
				break;
			}
		}
		
		if(!found)
		{
			System.out.println("Book Not Available to delete ");
			System.out.println();
		}
	}
}

public class Library_Managament_by_gaurav 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		Library2 ob = new Library2();
		
		while(true)
		{

			try {
				System.out.println("1 add Book");
				System.out.println("2 show all Books");
				System.out.println("3 Search Book");
				System.out.println("4 Delete Book ");
				System.out.println("5 Exit");
				
				System.out.println("================================================================");
		//		System.out.println();
				
				System.out.println("Enter Choice ");
				int choice = sc.nextInt();
				
				switch(choice)
				{
				
					case 1:
						
						try {
							System.out.println("Enter book ID ");
							int id = sc.nextInt();
						
							sc.nextLine();
							System.out.println("Enter Book Name ");
							String book = sc.nextLine();
						
							
							System.out.println("Enter Author Name");
							String author = sc.nextLine();
						
							Books bk = new Books(id , book , author);
						
							ob.addBook(bk);
							System.out.println("Book Added Successfully");
							System.out.println();
							break;
						}
						catch(Exception e)
						{
							System.out.println("Invalid Input type");
							System.out.println();
							sc.nextLine();
						}
						break;
					
					case 2:
						ob.viewAllBooks();
						System.out.println();
						break;
						
					case 3:
						
						sc.nextLine();
						System.out.println("Enter book Name to Search ");
						String name = sc.nextLine();
						
						ob.searchBook(name);
						break;
						
					case 4:
						sc.nextLine();
						System.out.println("Enter Book to delete ");
						String names = sc.nextLine();
						
						ob.deleteBook(names);
						break;
						
					case 5:
						System.out.println("Exiting ");
						System.out.println();
						return;
						
					default:
						System.out.println("Invalid Choice Enter");
						System.out.println();
						
				}
			}
			catch(Exception e)
			{
				System.out.println("Invalid input ");
				System.out.println();
				sc.nextLine();
			}
		}
	}
}
