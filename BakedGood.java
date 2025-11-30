package lab_exam_2;

public class BakedGood extends Recipe{
	private int ovenTempFahrenheit;
	private int bakeTime;
	
	public BakedGood(String name, int servings, int prepTimeMinutes, int ovenTemp, int bakeTime) {
		super(name,servings,prepTimeMinutes);
		this.ovenTempFahrenheit=ovenTemp;
		this.bakeTime=bakeTime;
	}
	
	@Override
	public String getCuisineType() {
		return "Baking";
	}
	
	@Override
	public String getSummary() {
		return super.getSummary()+"\nOven: "+ovenTempFahrenheit+"°F for "+bakeTime+" minutes";
	}
	
	public void preheatOven() {
		System.out.println("The oven is now preheating to "+ovenTempFahrenheit+"°F");
	}
	
	public void setOvenTemp(int temp) throws InvalidTemperatureException {
		if (temp<200||temp>500) throw new InvalidTemperatureException(temp);
		else this.ovenTempFahrenheit=temp;
	}
}
