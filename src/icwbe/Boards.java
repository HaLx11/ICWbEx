/*
 * M3: one place that knows the shape of a saved IC board tag.
 *
 * A board tag is `{name: String, sw: Byte, sh: Byte, parts: List<Compound>}`.
 * Three classes used to decode it independently -- Replay (diffing), Sync (the
 * echo watch) and Blueprints (load/save) -- and they had already drifted once:
 * Sync was still reading the list with a raw `10` while Blueprints used a named
 * constant. The failure mode of a wrong tag type is silent (getTagList returns
 * an empty list rather than throwing), which is exactly the kind of bug that
 * shows up as "the board came back empty" three releases later.
 */
package icwbe;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

public final class Boards {

    /** NBT tag type of TAG_Compound. */
    private static final int TAG_COMPOUND = 10;

    private Boards() {
    }

    /**
     * Number of parts stored in a board tag.
     *
     * @return the count, or 0 when the tag is malformed -- callers treat "no parts"
     *         as "nothing to do", and the load path validates the shape again before
     *         it touches a live board.
     */
    public static int partCount(NBTTagCompound tag) {
        if (tag == null) {
            return 0;
        }
        try {
            NBTTagList list = tag.func_150295_c("parts", TAG_COMPOUND);
            return list == null ? 0 : list.func_74745_c();
        }
        catch (Throwable t) {
            return 0;
        }
    }

    /** Board width in cells, or 0 when the tag has no usable {@code sw}. */
    public static int width(NBTTagCompound tag) {
        if (tag == null) {
            return 0;
        }
        try {
            return tag.func_74771_c("sw") & 0xFF;
        }
        catch (Throwable t) {
            return 0;
        }
    }

    /** Board height in cells, or 0 when the tag has no usable {@code sh}. */
    public static int height(NBTTagCompound tag) {
        if (tag == null) {
            return 0;
        }
        try {
            return tag.func_74771_c("sh") & 0xFF;
        }
        catch (Throwable t) {
            return 0;
        }
    }

    /** Board name, or {@code ""} when absent. */
    public static String name(NBTTagCompound tag) {
        if (tag == null) {
            return "";
        }
        try {
            String s = tag.func_74779_i("name");
            return s == null ? "" : s;
        }
        catch (Throwable t) {
            return "";
        }
    }
}
