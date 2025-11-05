import java.util.ArrayList;
import java.util.List;
public class Library
{
	private List <Member> members;
	public Library()
	{
		this.members=new ArrayList<>();
	}
	public void addMembers(Member m)
	{
		members.add(m);
	}
	public void showMemberdetails()
	{
		for(Member m:members)
		{
			m.memberDetails();
		}
	}
}