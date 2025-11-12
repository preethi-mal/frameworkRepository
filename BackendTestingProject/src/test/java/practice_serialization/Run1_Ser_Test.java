package practice_serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable
{
	String name;
	int level;
	long score;
	int life;
	
	public NFSGame(String name, int level, long score, int life)
	{
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
	
}
public class Run1_Ser_Test
{
	public static void main(String[] args) throws IOException
	{
		NFSGame userObj1 = new NFSGame("Preethi",10,50000,2);
		FileOutputStream fos = new FileOutputStream("./f.txt");
		ObjectOutputStream oos =  new ObjectOutputStream(fos);
		oos.writeObject(userObj1);
		System.out.println("End");
		
	}
}
