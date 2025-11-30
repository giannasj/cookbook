package lab_exam_2;

public class Beverage extends Recipe{
	private boolean isAlcoholic;
	private String temperaturePreference;
	
	public Beverage(String name, int servings, int prepTimeMinutes, boolean isAlcoholic, String temperaturePref) {
		super(name, servings, prepTimeMinutes);
		this.isAlcoholic=isAlcoholic;
		this.temperaturePreference=temperaturePref;
	}
	
	@Override
	public String getCuisineType() {
		return "Beverage";
	}
	
	@Override
	public String getSummary() {
		return super.getSummary()+"\nServe "+temperaturePreference+". This drink is "+((isAlcoholic)?"alcoholic.":"non-alcoholic.");
	}
	
	public void serve() {
		System.out.println("This drink should be served "+temperaturePreference);
	}

}
