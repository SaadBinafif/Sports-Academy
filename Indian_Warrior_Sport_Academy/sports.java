package Indian_Warrior_Sport_Academy;

public class sports
{
	private  String sportName;
	private  double fees;
	private  String timing;
	private  String days;
	
	public sports(String sportName, double fees, String timing, String days) 
	{
		this.sportName = sportName;
		this.fees = fees;
		this.timing = timing;
		this.days = days;
	}
	
	public String getSportName() 
	{
		return sportName;
	}
	public double getFees() 
	{
		return fees;
	}
	public String getTiming() 
	{
		return timing;
	}
	public String getDays() 
	{
		return days;
	}
}
