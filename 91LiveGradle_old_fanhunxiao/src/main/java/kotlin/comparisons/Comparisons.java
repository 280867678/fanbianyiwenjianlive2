package kotlin.comparisons;

/* access modifiers changed from: package-private */
/* renamed from: kotlin.comparisons.ComparisonsKt__ComparisonsKt */
public class Comparisons {
    public static <T extends Comparable<?>> int compareValues(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }
}
