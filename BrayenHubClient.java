package id.brayenhub;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class BrayenHubClient implements ClientModInitializer {
 public void onInitializeClient(){
  ModuleRegistry.init();
  KeyBinding key=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.brayenhub.gui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,"category.brayenhub"));
  ClientTickEvents.END_CLIENT_TICK.register(c->{while(key.wasPressed())if(c.currentScreen==null)c.setScreen(new BrayenClickGui());});
  HudRenderCallback.EVENT.register((d,t)->{
   MinecraftClient c=MinecraftClient.getInstance(); if(c.player==null||c.options.hudHidden)return; int y=8;
   if(ModuleRegistry.on("Watermark HUD")){d.drawText(c.textRenderer,"BRAYEN HUB 2.0",8,y,0xFF55D7FF,true);y+=12;}
   if(ModuleRegistry.on("Coordinates HUD")){d.drawText(c.textRenderer,String.format("XYZ: %.1f %.1f %.1f",c.player.getX(),c.player.getY(),c.player.getZ()),8,y,0xFFFFFFFF,true);y+=12;}
   if(ModuleRegistry.on("Nether Coords HUD")){double s=c.world!=null&&c.world.getRegistryKey().getValue().getPath().equals("the_nether")?8.0:0.125;d.drawText(c.textRenderer,String.format("Nether XYZ: %.1f %.1f",c.player.getX()*s,c.player.getZ()*s),8,y,0xFFB7D9FF,true);y+=12;}
   if(ModuleRegistry.on("FPS HUD")){d.drawText(c.textRenderer,"FPS: "+c.getCurrentFps(),8,y,0xFFFFFFFF,true);y+=12;}
   if(ModuleRegistry.on("Speed HUD")){double s=Math.hypot(c.player.getVelocity().x,c.player.getVelocity().z)*20;d.drawText(c.textRenderer,String.format("Speed: %.2f",s),8,y,0xFFFFFFFF,true);}
  });
 }
}
