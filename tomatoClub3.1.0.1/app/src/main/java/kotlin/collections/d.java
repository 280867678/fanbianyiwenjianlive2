package kotlin.collections;

/* compiled from: ArraysJVM.kt */
/* loaded from: classes2.dex */
class d {
    public static final void a(int i, int i2) {
        if (i > i2) {
            throw new IndexOutOfBoundsException("toIndex (" + i + ") is greater than size (" + i2 + ").");
        }
    }
}
