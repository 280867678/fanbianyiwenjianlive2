package g.f;

/* compiled from: ArraysJVM.kt */
/* loaded from: classes2.dex */
public class b {
    public static final void a(int i2, int i3) {
        if (i2 > i3) {
            throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + i3 + ").");
        }
    }
}
