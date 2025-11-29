package kotlin.collections;

/* access modifiers changed from: package-private */
/* renamed from: kotlin.collections.MapsKt__MapsKt */
public class Maps extends MapsJVM {
    public static int mapCapacity(int i) {
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return i + (i / 3);
        }
        return Integer.MAX_VALUE;
    }
}
