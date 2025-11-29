package p423f.p433v;

/* renamed from: f.v.c */
/* loaded from: classes2.dex */
public final class C7186c {
    /* renamed from: a */
    private static final int m30581a(int i, int i2, int i3) {
        return m30583c(m30583c(i, i3) - m30583c(i2, i3), i3);
    }

    /* renamed from: b */
    public static final int m30582b(int i, int i2, int i3) {
        if (i3 > 0) {
            return i >= i2 ? i2 : i2 - m30581a(i2, i, i3);
        } else if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else {
            return i <= i2 ? i2 : i2 + m30581a(i, i2, -i3);
        }
    }

    /* renamed from: c */
    private static final int m30583c(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }
}
