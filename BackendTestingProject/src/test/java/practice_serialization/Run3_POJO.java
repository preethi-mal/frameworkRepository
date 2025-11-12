package practice_serialization;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import tools.jackson.databind.ObjectMapper;

class Project1
{
	   String projectName;

	   String projectstatus;

	   int teamSize;

	   List<String> teamMember;
	   ProjectManeger projectManeger;
	   
	   


	    public Project1(String projectName, String projectstatus, int teamSize, List<String> teamMember,
	        ProjectManeger projectManeger) {
	    super();
	    this.projectName = projectName;
	    this.projectstatus = projectstatus;
	    this.teamSize = teamSize;
	    this.teamMember = teamMember;
	    this.projectManeger = projectManeger;
	}
	    public void setProjectName(String projectName) {
	        this.projectName = projectName;
	    }
	    public String getProjectName() {
	        return projectName;
	    }
	    
	    public void setProjectstatus(String projectstatus) {
	        this.projectstatus = projectstatus;
	    }
	    public String getProjectstatus() {
	        return projectstatus;
	    }
	    
	    public void setTeamSize(int teamSize) {
	        this.teamSize = teamSize;
	    }
	    public int getTeamSize() {
	        return teamSize;
	    }
	    
	    public void setTeamMember(List<String> teamMember) {
	        this.teamMember = teamMember;
	    }
	    public List<String> getTeamMember() {
	        return teamMember;
	    }
	    
	    public void setProjectManeger(ProjectManeger projectManeger) {
	        this.projectManeger = projectManeger;
	    }
	    public ProjectManeger getProjectManeger() {
	        return projectManeger;
	    }
	    
}


class ProjectManeger {
	  
	   String name;
	   String empID;
	   
	    public ProjectManeger(String name, String empID) {
	    super();
	    this.name = name;
	    this.empID = empID;
	}
	    public void setName(String name) {
	        this.name = name;
	    }
	    public String getName() {
	        return name;
	    }
	    
	    public void setEmpID(String empID) {
	        this.empID = empID;
	    }
	    public String getEmpID() {
	        return empID;
	    }
	    
}
	
public class Run3_POJO
{
	
	public static void main(String[] args)
	{
		ArrayList<String> lst = new ArrayList<String>();
		lst.add("John");
		lst.add("David");
		lst.add("Stev");
		
		ProjectManeger pm = new ProjectManeger("Sagar","tp01");
		Project1 projectObj = new Project1("Preethi","created",10,lst,pm);
		//System.out.println(projectObj.projectName);
		
		ObjectMapper objM = new ObjectMapper();
		objM.writeValue(new File("./Project1.json"),projectObj);
		
	}

}
