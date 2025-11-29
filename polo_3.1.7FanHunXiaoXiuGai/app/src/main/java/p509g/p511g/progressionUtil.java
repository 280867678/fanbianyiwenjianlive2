package p509g.p511g;

/* renamed from: g.g.c */
/* loaded from: classes2.dex */
public final class progressionUtil {
    /* renamed from: a */
    public static final int m392a(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }

    /* renamed from: b */
    public static final int m388b(int i, int i2, int i3) {
        if (i3 > 0) {
            return i >= i2 ? i2 : i2 - m391a(i2, i, i3);
        }
        if (i3 < 0) {
            return i <= i2 ? i2 : i2 + m391a(i, i2, -i3);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* renamed from: a */
    public static final long m390a(long j, long j2) {
        long j3 = j % j2;
        return j3 >= 0 ? j3 : j3 + j2;
    }

    /* renamed from: a */
    public static final int m391a(int i, int i2, int i3) {
        return m392a(m392a(i, i3) - m392a(i2, i3), i3);
    }

    /* renamed from: a */
    public static final long m389a(long j, long j2, long j3) {
        return m390a(m390a(j, j3) - m390a(j2, j3), j3);
    }

    /* renamed from: b */
    public static final long m387b(long j, long j2, long j3) {
        if (j3 > 0) {
            return j >= j2 ? j2 : j2 - m389a(j2, j, j3);
        }
        if (j3 < 0) {
            return j <= j2 ? j2 : j2 + m389a(j, j2, -j3);
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
