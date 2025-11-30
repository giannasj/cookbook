package lab_exam_2;

public class Cookbook {
	private Recipe[] recipes;
	private int recipeCount;
	
	public Cookbook() {
		this.recipes = new Recipe[15];
		this.recipeCount = 0;
	}
	
	public void addRecipe(Recipe recipe) {
		if (recipeCount<15) {
			recipes[recipeCount++]=recipe;
		} else {
			System.out.println("Could not add recipe - your cookbook is full");
		}
	}
	
	public void displayAllRecipes() {
		for (int i=0;i<recipeCount;i++) {
			recipes[i].displayRecipe();
		}
	}
	
	public void displayByCuisineType(String type) {
		for (int i=0;i<recipeCount;i++) {
			if (recipes[i].getCuisineType().equalsIgnoreCase(type))recipes[i].displayRecipe();
		}
	}
	
	public Recipe findQuickestRecipe() {
		Recipe quickest = recipes[0];
		for (int i=1;i<recipeCount;i++) {
			if (recipes[i].getPrepTime()<quickest.getPrepTime()) quickest = recipes[i];
		}
		return quickest;
	}
	
	public void displayRecipesUnderTime(int maxMinutes) {
		for (int i=0;i<recipeCount;i++) {
			if (recipes[i].getPrepTime()<=maxMinutes) recipes[i].displayRecipe();
		}
	}
	
	public int getTotalRecipes() {
		return recipeCount;
	}
}
