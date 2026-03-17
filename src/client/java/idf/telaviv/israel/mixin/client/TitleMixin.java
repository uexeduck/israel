package idf.telaviv.israel.mixin.client;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.lwjgl.glfw.GLFW;

@Mixin(MinecraftClient.class)
public class TitleMixin {
    @Inject(method = "updateWindowTitle", at = @At("TAIL"))
    private void changeTitle(CallbackInfo ci) {
        MinecraftClient mc = (MinecraftClient) (Object) this;
        GLFW.glfwSetWindowTitle(mc.getWindow().getHandle(), "Israel Mod");
    }
}