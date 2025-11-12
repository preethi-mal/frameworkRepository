package practice_serialization;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Run1_DeSerTest
{
	public static void main(String[] args) throws IOException, ClassNotFoundException
	{
		FileInputStream fis = new FileInputStream("./f.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		NFSGame userObj1 = (NFSGame) ois.readObject();
		System.out.println(userObj1.name);
		System.out.println(userObj1.level);
		System.out.println(userObj1.score);
		System.out.println(userObj1.life);
		
	}

}
