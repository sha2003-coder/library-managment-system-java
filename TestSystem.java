public class TestSystem
{
	public static void main(String []args)
	{
		Library l1=new Library();
		Member m1=new Member("shamil","l1093");
		Member m2=new Member("ajmal","l1098");
		Member m3=new Member("malindu","l1096");
		Member m4=new Member("sasiuk","l1007");
		Book b1=new Book("bn001","htmlcss","john");
		Book b2=new Book("bn045","java","ss");
		Magazine mz1=new Magazine("mg098","sand",125343);
		Dvd d1=new Dvd("dv56","arvoice",50);
		m1.borrowItem(b1);
		m1.borrowItem(mz1);
		m1.borrowItem(d1);
		m1.borrowItem(b2);
		
		l1.addMembers(m1);
		l1.showMemberdetails();
		m1.showAllitems();
		l1.addMembers(m2);l1.addMembers(m3);l1.addMembers(m4);
		l1.showMemberdetails();
		
		
		
		
	}
}