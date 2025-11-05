public class Dvd extends LibraryItem
{
	private int minutes;
	public Dvd(String itemId,String title,int minutes)
	{
		super(itemId,title);
		this.minutes=minutes;
	}
	public int calculateLateFee(int daysLate)
	{
		return daysLate*50;
	}
	
	public void displayDetails()
	{
		System.out.println("----DVD----");
		System.out.println("title of DVD:"+super.getTitle());
		System.out.println("item id:"+super.getItemid());
		System.out.println("Dvd deuration:"+minutes);
		
	}
}