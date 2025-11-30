package lab_exam_2;

public class InvalidTemperatureException extends Exception {
	public InvalidTemperatureException(int temp) {
		super("Invalid oven temperature \'"+temp+"°F\' - must be between 200°F and 500°F");
	}
}
