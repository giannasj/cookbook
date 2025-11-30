package lab_exam_2;

public abstract class Recipe {
	private String name;
	private int servings;
	private int prepTimeMinutes;
	
	public Recipe(String name, int servings, int prepTimeMinutes) {
		this.name=name;
		this.servings=servings;
		this.prepTimeMinutes=prepTimeMinutes;
	}
	
	public abstract String getCuisineType();
	
	public void displayRecipe() {
		System.out.println(getSummary());
	}
	
	public String getSummary() {
		return "["+getCuisineType()+"] "+name+" ("+servings+((servings==1)?" serving, ":" servings, ")+prepTimeMinutes+" min prep)";
	}
	
	public void adjustServings(int newServings) {
		this.servings=newServings;
	}
	
	public String getName() {
		return this.name;
	}
	
	public int getServings() {
		return this.servings;
	}
	
	public int getPrepTime() {
		return this.prepTimeMinutes;
	}
}
