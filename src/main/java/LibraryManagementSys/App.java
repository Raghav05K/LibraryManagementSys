package LibraryManagementSys;

import java.util.Scanner;

import libarary.crud.CRUD;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	  CRUD c=new CRUD();
          
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter 1 to Add Book :");
          System.out.println("Enter 2 to Search By Author :");
          System.out.println("Enter 3 to Update Available Copies");
          System.out.println("Enter 4 to delete book by ISBN");
          int i=sc.nextInt();
          
          switch (i) {
   	case 1:{
   		c.addData();
   		break;
   	}
   	
   	case 2:{
   		c.searchByAuthor();
   		break;
   	}
   	
   	case 3:{
   		c.update();
   		break;
   	}
   	
   	case 4:{
   		c.delete();
   		break;
   	}
   		
   	}
          
       }
   }
