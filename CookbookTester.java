package lab_exam_2;

public class CookbookTester {

	public static void main(String[] args) {
		Cookbook cookbook = new Cookbook();
		
		BakedGood cake = new BakedGood("Chocolate Cake",8,120,300,20);
		BakedGood bread = new BakedGood("Loaf of Bread",4,300,350,25);
		
		Beverage lemonade = new Beverage("Lemonade",1,5,false,"cold");
		Beverage coffee = new Beverage("Coffee",5,10,false,"hot");
		
		Entree taco = new Entree("Chicken Tacos",3,30,2,"chicken");
		Entree curry = new Entree("Lamb Curry",5,45,4,"Lamb");
		
		cookbook.addRecipe(cake);
		cookbook.addRecipe(bread);
		cookbook.addRecipe(lemonade);
		cookbook.addRecipe(coffee);
		cookbook.addRecipe(taco);
		cookbook.addRecipe(curry);
		
		System.out.println("Cookbook");
		cookbook.displayAllRecipes();
		
		System.out.println("\nQuickest Recipe:");
		cookbook.findQuickestRecipe().displayRecipe();
		
		System.out.println("\nTesting Temperature Setting");
		try {
			bread.setOvenTemp(1000);
		} catch (InvalidTemperatureException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("\nTesting Spice Level");
		try {
			curry.setSpiceLevel(5000);
		} catch (InvalidSpiceLevelException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("\nBeverages Only");
		cookbook.displayByCuisineType("beverage");

	}

}
