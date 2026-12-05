package id.brayenhub;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.List;

public class BrayenClickGui extends Screen {
 private static final String[] CATS={"Combat","Movement","Player","Render","World","Misc","HUD","Systems"};
 private String selected="Combat"; private int scroll=0,left,top;
 public BrayenClickGui(){super(Text.literal("BRAYEN HUB"));}
 protected void init(){left=Math.max(5,(width-520)/2);top=Math.max(5,(height-340)/2);}
 public void render(DrawContext d,int mx,int my,float delta){
  renderBackground(d,mx,my,delta);
  d.fill(left,top,left+520,top+340,0xEE111722); d.fill(left,top,left+520,top+4,0xFF36BFFF);
  d.drawText(textRenderer,"BRAYEN HUB 2.0",left+14,top+12,0xFF55D7FF,true);
  d.drawText(textRenderer,"MINECRAFT 1.21.1 | FABRIC | RIGHT SHIFT",left+14,top+27,0xFFB9C8D8,false);
  for(int i=0;i<CATS.length;i++){int x=left+10+(i%4)*127,y=top+48+(i/4)*27;d.fill(x,y,x+120,y+22,selected.equals(CATS[i])?0xFF17658A:0xFF293444);d.drawCenteredTextWithShadow(textRenderer,CATS[i],x+60,y+7,0xFFFFFFFF);}
  d.drawText(textRenderer,"MODULES — click to toggle; mouse wheel to scroll",left+14,top+105,0xFF8EDFFF,true);
  List<HubModule> ms=ModuleRegistry.category(selected); int max=Math.max(0,ms.size()-9); scroll=Math.max(0,Math.min(scroll,max));
  for(int i=scroll;i<Math.min(ms.size(),scroll+9);i++){HubModule m=ms.get(i);int y=top+122+(i-scroll)*22;d.fill(left+14,y,left+300,y+19,m.enabled?0xFF174D42:0xFF26303D);d.drawText(textRenderer,(m.enabled?"[ON] ":"[OFF] ")+m.name,left+20,y+6,0xFFFFFFFF,false);}
  d.drawText(textRenderer,"ESC close | Scroll list | Most modules are catalog toggles/placeholders in this release",left+14,top+322,0xFF9BAABC,false);
  super.render(d,mx,my,delta);
 }
 public boolean mouseClicked(double x,double y,int b){
  if(b!=0)return super.mouseClicked(x,y,b);
  for(int i=0;i<CATS.length;i++){int tx=left+10+(i%4)*127,ty=top+48+(i/4)*27;if(x>=tx&&x<=tx+120&&y>=ty&&y<=ty+22){selected=CATS[i];scroll=0;return true;}}
  List<HubModule> ms=ModuleRegistry.category(selected);
  for(int i=scroll;i<Math.min(ms.size(),scroll+9);i++){int ry=top+122+(i-scroll)*22;if(x>=left+14&&x<=left+300&&y>=ry&&y<=ry+19){HubModule m=ms.get(i);if(m.name.equals("Panic"))ModuleRegistry.panic();else m.enabled=!m.enabled;return true;}}
  return super.mouseClicked(x,y,b);
 }
 public boolean mouseScrolled(double x,double y,double h,double v){scroll-= (int)Math.signum(v);return true;}
 public boolean shouldPause(){return false;}
}
