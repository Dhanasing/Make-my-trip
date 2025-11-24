package oops;



public class Marks {
	
	String name;
	int rollnum;
	int marks;
	Marks(String name,int rollnum,int marks)
	{
		this.name=name;
		this.rollnum=rollnum;
		this.marks=marks;
	}
	
	void students()
	{
		if(marks>=90)
		{
			System.out.println("You are acquired A grade");
		}
		else if(marks>=80 & marks<90)
		{
			System.out.println("You are acquired B grade");
		}
		else if(marks>=50 & marks<80)
		{
			System.out.println("You are acquired C grade");
		}
		else
		{
			System.out.println("You are acquired D grade");
		}
	}

	

}
