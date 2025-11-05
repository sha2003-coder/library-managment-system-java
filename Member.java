import java.util.ArrayList;
import java.util.List;

public class Member
{
	private String memberName,memberId;
	private List<LibraryItem> libraryitems;
	public Member(String memberName,String memberId)
	{
		this.memberName=memberName;
		this.memberId=memberId;
		this.libraryitems=new ArrayList<>();
	}
	public void  borrowItem(LibraryItem l)
	{
		int max=3;
		if(libraryitems.size()<max)
		{
			libraryitems.add(l);
		}
		else
		{
			System.out.println("one member has barrow maxium 3 item");
		}
		
	}
	public void showAllitems()
	{
		for (LibraryItem l:libraryitems)
		{
			l.displayDetails();
		}
	}
	public void memberDetails()
	{
		System.out.println("----member----");
		System.out.println("member name:"+memberName);
		System.out.println("member id:"+memberId);
		
	}
}