public abstract class LibraryItem
{
	private String itemId,title;
	public LibraryItem(String itemId,String title)
	{
		this.itemId=itemId;
		this.title=title;
	}
	public String getItemid()
	{
		return itemId;
	}
	public String getTitle()
	{
		return title;
	}
	public abstract int calculateLateFee(int daysLate);
	public abstract void displayDetails();
		
	
}