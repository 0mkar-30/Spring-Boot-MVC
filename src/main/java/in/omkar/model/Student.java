package in.omkar.model;

public class Student {

	
	private int roll;
	
	private String name;
	
	private float result;
	
	
	
	
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getResult() {
		return result;
	}
	public void setResult(float result) {
		this.result = result;
	}
	
	
	
	public Student(int roll, String name, float result) {
		super();
		this.roll = roll;
		this.name = name;
		this.result = result;
		
	}
	
	
	
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", name=" + name + ", result=" + result + "]";
	}
	
	
	
	
	
	
	
	
}
