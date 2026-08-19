package cse_CSD;
public class App{
	publi int userlogin(String in_user,String in_pwd)
	{
		ResourceBundle rb=ResourceBundle.getBundle("config");
		String userName=rb..getString("username");
		String password=rb.getString("password");
		if(in_user.eqals(username)&& in_pwd.eqal(password))
			return 1;
		else return 0;
	}
}