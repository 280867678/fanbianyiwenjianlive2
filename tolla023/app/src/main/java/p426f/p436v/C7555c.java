package p426f.p436v;

/* renamed from: f.v.c */
/* loaded from: classes2.dex */
public final class C7555c {
    /* renamed from: a */
    private static final int m2011a(int i, int i2, int i3) {
        return m2009c(m2009c(i, i3) - m2009c(i2, i3), i3);
    }

    /* renamed from: b */
    public static final int m2010b(int i, int i2, int i3) {
        if (i3 > 0) {
            return i >= i2 ? i2 : i2 - m2011a(i2, i, i3);
        } else if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else {
            return i <= i2 ? i2 : i2 + m2011a(i, i2, -i3);
        }
    }

    /* renamed from: c */
    private static final int m2009c(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }
}
