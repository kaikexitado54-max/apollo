package apollo;

import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;

public class Cosmetics {
    private static int t;

    public static void tick(MinecraftClient mc) {
        t++;
        // só em terceira pessoa (F5), para não tapar a visão
        if (mc.options.getPerspective().isFirstPerson()) return;
        var p = mc.player;
        double yaw = Math.toRadians(p.bodyYaw);

        if (Module.HALO.on && t % 2 == 0)
            for (int i = 0; i < 16; i++) {
                double a = i * Math.PI / 8 + t * 0.05;
                add(mc, dust(0xFFD27F), Math.cos(a) * 0.55, 2.15 + Math.cos(a) * 0.12, Math.sin(a) * 0.55);
            }
        if (Module.ORBIT.on) {
            double a = t * 0.12;
            add(mc, dust(0xDDDDDD), Math.cos(a) * 1.3, 1.2, Math.sin(a) * 1.3);
            add(mc, dust(0x4F8CFF), Math.cos(-a * 0.6) * 1.8, 0.7, Math.sin(-a * 0.6) * 1.8);
        }
        if (Module.WINGS.on && t % 3 == 0)
            for (int side = -1; side <= 1; side += 2)
                for (int i = 1; i <= 8; i++) {
                    double out = side * i * 0.14, back = 0.3;
                    double x = Math.cos(yaw) * out + Math.sin(yaw) * back;
                    double z = Math.sin(yaw) * out - Math.cos(yaw) * back;
                    double top = 1.2 + Math.sin(i * 0.4) * 0.5;
                    add(mc, dust(0xB58CFF), x, top, z);
                    add(mc, dust(0x6FD8FF), x, top - 0.25 - (8 - i) * 0.04, z);
                }
        if (Module.COMET.on && p.getVelocity().horizontalLengthSquared() > 0.005)
            add(mc, ParticleTypes.END_ROD, 0, 0.2, 0);
        if (Module.CONSTELLATION.on && t % 5 == 0)
            for (int i = 0; i < 7; i++) {
                double a = i * Math.PI * 2 / 7 - t * 0.02;
                add(mc, dust(0xFFFFFF), Math.cos(a) * 0.45, 2.35 + (i % 2) * 0.25, Math.sin(a) * 0.45);
            }
    }

    private static ParticleEffect dust(int color) {
        return new DustParticleEffect(color, 0.6f);
    }

    private static void add(MinecraftClient mc, ParticleEffect fx, double x, double y, double z) {
        mc.world.addParticleClient(fx, mc.player.getX() + x, mc.player.getY() + y, mc.player.getZ() + z, 0, 0, 0);
    }
}
