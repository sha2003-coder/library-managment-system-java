public class Book extends LibraryItem
{
	private String author;
	public Book(String itemId,String title,String author)
	{
		super(itemId,title);
		this.author=author;
	}
	public int calculateLateFee(int daysLate)
	{
		return daysLate*20;
	}
	
	public void displayDetails()
	{
		System.out.println("----book----");
		System.out.println("title of book:"+super.getTitle());
		System.out.println("item id:"+super.getItemid());
		System.out.println("book author:"+author);
		
	}
}