package kotlin.collections;

/* access modifiers changed from: package-private */
/* renamed from: kotlin.collections.ArraysKt__ArraysJVMKt */
public class ArraysJVM {
    public static final void copyOfRangeToIndexCheck(int i, int i2) {
        if (i > i2) {
            throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
        }
    }
}
