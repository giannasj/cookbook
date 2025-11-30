package lab_exam_2;

public class InvalidSpiceLevelException extends Exception {
	public InvalidSpiceLevelException(int level) {
		super("Invalid spice level \'"+level+"\' - must be between 0 and 5");
	}
}
