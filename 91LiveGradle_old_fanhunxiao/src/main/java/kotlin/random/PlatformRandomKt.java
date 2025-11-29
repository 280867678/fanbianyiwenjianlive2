package kotlin.random;

/* compiled from: PlatformRandom.kt */
public final class PlatformRandomKt {
    public static final double doubleFromParts(int i, int i2) {
        return ((double) ((((long) i) << 27) + ((long) i2))) / ((double) 9007199254740992L);
    }
}
