package apollo;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import net.minecraft.text.Text;
import java.util.Random;

public class SpaceScreen extends Screen {
    private static final String[] CATS = {"☄ Movimento", "★ Combate / Visão", "♄ Cosméticos"};
    private static final int W = 128, ROW = 18, TOP = 48;

    private boolean waiting;

    public SpaceScreen() {
        super(Text.literal("Apollo Client"));
    }

    private int left(int cat) {
        return width / 2 - (W * 3 + 16) / 2 + cat * (W + 8);
    }

    @Override
    public void render(DrawContext c, int mx, int my, float delta) {
        c.fillGradient(0, 0, width, height, 0xF0050614, 0xF01B1040);
        Random r = new Random(7);
        long now = System.currentTimeMillis();
        for (int i = 0; i < 220; i++) {
            int x = r.nextInt(width), y = r.nextInt(height);
            int a = 100 + (int) (150 * Math.abs(Math.sin(now / 900.0 + i)));
            c.fill(x, y, x + 1, y + 1, (a << 24) | 0xFFFFFF);
        }
        // estrela cadente
        int sx = (int) (now / 4 % (width + 400)) - 200;
        for (int i = 0; i < 30; i++)
            c.fill(sx - i * 2, 14 - i / 2, sx - i * 2 + 2, 15 - i / 2, ((255 - i * 8) << 24) | 0xAEE6FF);

        c.drawCenteredTextWithShadow(textRenderer, "☾  A P O L L O  ☽", width / 2, 24, 0xFFE8DFFF);

        int[] count = new int[3];
        for (int i = 0; i < 3; i++) {
            c.fill(left(i), TOP, left(i) + W, TOP + ROW, 0xCC3A2A7A);
            c.drawCenteredTextWithShadow(textRenderer, CATS[i], left(i) + W / 2, TOP + 5, 0xFFFFFFFF);
        }
        for (Module m : Module.values()) {
            int x = left(m.category), y = TOP + ROW * ++count[m.category];
            boolean hover = mx >= x && mx < x + W && my >= y && my < y + ROW;
            c.fill(x, y, x + W, y + ROW, m.on ? 0xCC5B46C9 : hover ? 0xAA2A2458 : 0x99101028);
            c.drawTextWithShadow(textRenderer, (m.on ? "✦ " : "· ") + m.label, x + 6, y + 5,
                    m.on ? 0xFFFFF3B0 : 0xFFB9B9D6);
        }
        c.fill(width / 2 - 90, height - 28, width / 2 + 90, height - 10,
                waiting || overKeyButton(mx, my) ? 0xCC5B46C9 : 0xCC3A2A7A);
        String label = waiting ? "Aperte uma tecla (Esc cancela)"
                : "Tecla do menu: " + Apollo.menu.getBoundKeyLocalizedText().getString();
        c.drawCenteredTextWithShadow(textRenderer, label, width / 2, height - 23, 0xFFFFFFFF);
    }

    private boolean overKeyButton(double mx, double my) {
        return mx >= width / 2 - 90 && mx < width / 2 + 90 && my >= height - 28 && my < height - 10;
    }

    private void bind(InputUtil.Key key) {
        Apollo.menu.setBoundKey(key);
        KeyBinding.updateKeysByCode();
        client.options.write();
        waiting = false;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (!waiting) return super.keyPressed(input);
        if (input.key() == GLFW.GLFW_KEY_ESCAPE) waiting = false;
        else bind(InputUtil.fromKeyCode(input));
        return true;
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mx = click.x(), my = click.y();
        int button = click.button();
        if (button == 0 && overKeyButton(mx, my)) {
            waiting = !waiting;
            return true;
        }
        int[] count = new int[3];
        for (Module m : Module.values()) {
            int x = left(m.category), y = TOP + ROW * ++count[m.category];
            if (button == 0 && mx >= x && mx < x + W && my >= y && my < y + ROW) {
                m.on = !m.on;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
