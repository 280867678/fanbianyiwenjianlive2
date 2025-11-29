package p114io.reactivex.internal.util;

/* renamed from: io.reactivex.internal.util.Pow2 */
public final class Pow2 {
    public static int roundToPowerOfTwo(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
