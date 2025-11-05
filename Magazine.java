public class Magazine extends LibraryItem
{
	private int issueNumber;
	public Magazine(String itemId,String title,int issueNumber)
	{
		super(itemId,title);
		this.issueNumber=issueNumber;
	}
	public int calculateLateFee(int daysLate)
	{
		return daysLate*10;
	}
	
	public void displayDetails()
	{
		System.out.println("----Magazine----");
		System.out.println("title of magazine:"+super.getTitle());
		System.out.println("item id:"+super.getItemid());
		System.out.println("magazine issueNumber:"+issueNumber);
		
	}
}