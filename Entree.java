package lab_exam_2;

public class Entree extends Recipe {
	private int spiceLevel;
	private String proteinType;
	
	public Entree(String name, int servings, int prepTimeMinutes, int spiceLevel, String proteinType) {
		super(name, servings, prepTimeMinutes);
		this.spiceLevel=spiceLevel;
		this.proteinType=proteinType;
	}

	@Override
	public String getCuisineType() {
		return "Entree";
	}
	
	@Override
	public String getSummary() {
		return super.getSummary()+"\nProtein: "+proteinType+", Spice: "+getSpiceDescription()+" ("+spiceLevel+"/5)";
	}
	
	public void setSpiceLevel(int level) throws InvalidSpiceLevelException {
		if (level<0||level>5) throw new InvalidSpiceLevelException(level);
		else this.spiceLevel=level;
	}
	
	public String getSpiceDescription() {
		switch(this.spiceLevel) {
			case 0:
				return "Mild";
			case 1:
			case 2:
				return "Medium";
			case 3:
			case 4:
				return "Hot";
			case 5:
				return "Extra Hot";
			default:
				return null;
		}
	}
}
