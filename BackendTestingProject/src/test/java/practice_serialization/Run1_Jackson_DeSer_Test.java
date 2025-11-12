package practice_serialization;

import java.io.File;

import tools.jackson.databind.ObjectMapper;

public class Run1_Jackson_DeSer_Test
{

	public static void main(String[] args)
	{
		ObjectMapper objM = new ObjectMapper();
		Project pObj = objM.readValue(new File("./project.json"), Project.class);
		System.out.println(pObj.getProjectName());
		System.out.println(pObj.getCreatedBy());
		System.out.println(pObj.getStatus());
		System.out.println(pObj.getTeamSize());

	}

}
