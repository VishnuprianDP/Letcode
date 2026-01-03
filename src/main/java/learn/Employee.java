package learn;

public class Employee{

	
	
	Employee(String name,int id,int salary){
		this.name=name;
		this.id=id;
		this.salary=salary;
		
	}
	String name;
	int id;
	int salary;
public void showDetails() {
	System.out.println(name);
	System.out.println(id);
	System.out.println(salary);
}

	public static void main(String[] args) {
	
Employee details=new Employee("vishnu",2078428,48000);
details.showDetails();
}
}