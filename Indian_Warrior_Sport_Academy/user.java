package Indian_Warrior_Sport_Academy;

public class user extends CreateAccount
{
	private String adminUserName;
	private String adminPassword;
	
	public user(String adminUserName, String adminPassword)
	{
		this.adminUserName = adminUserName;
		this.adminPassword = adminPassword;
	}
	public String getAdminUserName() 
	{
		return adminUserName;
	}
	
	public String getAdminPassword() 
	{
		return adminPassword;
	}
}
