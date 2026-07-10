package backslashashley.cutecalc;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.ornithemc.osl.entrypoints.api.ModInitializer;

public class CuteCalc implements ModInitializer {
	public static String decimalFormat = "###0.##";
	public static String doubleString = " (Double Chest) + ";
	public static String doublesString = " (Double Chests) + ";
	public static String shulkerboxString = " (Shulker Box) + ";
	public static String shulkerBoxesString = " (Shulker Boxes) + ";
	public static String stackString = " (Stack) + ";
	public static String stacksString = " (Stacks) + ";
	public static String itemString = " (Item) ";
	public static String itemsString = " (Items) ";

	public static final Logger LOGGER = LogManager.getLogger("Cute-Calc");

	@Override
	public void init() {
		LOGGER.info("initializing cutecalc!");
	}
}
