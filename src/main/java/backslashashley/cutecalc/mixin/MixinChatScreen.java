package backslashashley.cutecalc.mixin;

import backslashashley.cutecalc.util.EventHandler;
import backslashashley.cutecalc.util.StackCalculators;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public class MixinChatScreen extends Screen {
	@Shadow protected TextFieldWidget chatField;

	@Inject(at = @At("HEAD"), method = "keyPressed", cancellable = true)
	protected void keyTyped(char typedChar, int keyCode, CallbackInfo info) {
		if (keyCode == 15) {
			String str = chatField.getText();
			if(str.endsWith("s")) {
				str = str.substring(0, str.length() - 1);
				if (!isNumeric(str)) {return;}
				chatField.setText(StackCalculators.calculateStack(str));
			}
			if (str.endsWith("sb")) {
				str = str.substring(0, str.length() - 2);
				if (!isNumeric(str)) {return;}
				chatField.setText(StackCalculators.calculateShulker(str));
			}
			if (str.endsWith("dc")) {
				str = str.substring(0, str.length() - 2);
				if (!isNumeric(str)) {return;}
				chatField.setText(StackCalculators.calculateDouble(str));
			} else {
				if(EventHandler.runExpression(this.chatField)) {
					info.cancel();
				}
			}
		}
	}

	private static boolean isNumeric(String str) {
		return str.matches("^[0-9]+$");
	}
}
