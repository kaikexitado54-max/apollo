package apollo;

public enum Module {
    FLY("Voar", 0), SPEED("Velocidade", 0), SPRINT("Auto Sprint", 0), SPIDER("Aranha", 0),
    STEP("Subir Blocos", 0), NOFALL("Sem Dano de Queda", 0),
    KILLAURA("KillAura (mobs)", 1), ESP("ESP", 1), FULLBRIGHT("Visão Noturna", 1),
    HALO("Anel de Saturno", 2), ORBIT("Lua e Planeta", 2), WINGS("Asas Estelares", 2),
    COMET("Rastro de Cometa", 2), CONSTELLATION("Coroa de Constelação", 2), HUD("HUD Apollo", 2);

    public final String label;
    public final int category;
    public boolean on;

    Module(String label, int category) {
        this.label = label;
        this.category = category;
        this.on = label.equals("HUD Apollo");
    }
}
