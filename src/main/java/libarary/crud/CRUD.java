package libarary.crud;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import org.hibernate.query.Query;

import libarary.utility.Library_Utility;
import library.entity.Library;

public class CRUD {
public void addData() {
		
		SessionFactory factory =Library_Utility.getSessionFactory();
		Session session= factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Library r=new Library();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Book title :");
		String s=sc.next();
		r.setTitle(s);
		
		System.out.println("Enter Book Author :");
		String m= sc.next();
		r.setAuthor(m);
		
		System.out.println("Enter ISBN :");
		String n=sc.next();
		r.setIsbn(n);
		
		System.out.println("Enter Copies :");
		int c=sc.nextInt();
		r.setAvaCopy(c);
		
		session.persist(r);
		transaction.commit();
		session.close();
	}
	
	public void searchByAuthor() {
		
		SessionFactory factory =Library_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Author Name :");
		String a=sc.next();
		Library r= session.createQuery("select f FROM Library f where author=:authorName",Library.class) .setParameter("authorName", a).getSingleResult();
		
		System.out.println(r.toString());
		
		
		transaction.commit();
		session.close();
	}
	
	public void update() {
		
		SessionFactory factory=Library_Utility.getSessionFactory();
		Session session =factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter id to update copies :");
		int i=sc.nextInt();
		Library r=session.find(Library.class, i);
		
		System.out.println("Enter Copies to Update :");
		int c=sc.nextInt();
		r.setAvaCopy(c);

}
	public void delete() {
		SessionFactory factory=Library_Utility.getSessionFactory();
		Session session =factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter isbn number to Delete the record :");
		String in=sc.next();
		
		Library l=session.createQuery("select f from Library f where isbn =:k",Library.class).setParameter("k", in).getSingleResult();
		session.remove(l);
		
		transaction.commit();
		session.close();
		
		
	}
}
