package p044b.p046b;

/* renamed from: b.b.a */
/* loaded from: classes.dex */
public final class progressionUtil {
    /* renamed from: a */
    private static final int m21628a(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }

    /* renamed from: b */
    private static final int m21626b(int i, int i2, int i3) {
        return m21628a(m21628a(i, i3) - m21628a(i2, i3), i3);
    }

    /* renamed from: a */
    public static final int m21627a(int i, int i2, int i3) {
        if (i3 > 0) {
            return i2 - m21626b(i2, i, i3);
        }
        if (i3 < 0) {
            return i2 + m21626b(i, i2, -i3);
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
