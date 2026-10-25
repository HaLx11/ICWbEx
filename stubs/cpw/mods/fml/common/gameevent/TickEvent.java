package cpw.mods.fml.common.gameevent;

public class TickEvent {
    public enum Phase {
        START,
        END
    }

    /** Real field: public final TickEvent$Phase phase (cpw.mods.fml.common.gameevent.TickEvent). */
    public Phase phase;

    public static class ClientTickEvent extends TickEvent {
    }
}
