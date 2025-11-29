package kotlin.internal;

import kotlin.PublishedApi;

/* renamed from: kotlin.internal.ProgressionUtilKt */
/* loaded from: classes.dex */
public final class progressionUtil {
    /* renamed from: a */
    public static final int m3992a(int i, int i2) {
        int i3 = i % i2;
        return i3 >= 0 ? i3 : i3 + i2;
    }

    @PublishedApi
    /* renamed from: b */
    public static final int m3988b(int i, int i2, int i3) {
        if (i3 > 0) {
            return i >= i2 ? i2 : i2 - m3991a(i2, i, i3);
        }
        if (i3 < 0) {
            return i <= i2 ? i2 : i2 + m3991a(i, i2, -i3);
        }
        throw new IllegalArgumentException("Step is zero.");
    }

    /* renamed from: a */
    public static final long m3990a(long j, long j2) {
        long j3 = j % j2;
        return j3 >= 0 ? j3 : j3 + j2;
    }

    /* renamed from: a */
    public static final int m3991a(int i, int i2, int i3) {
        return m3992a(m3992a(i, i3) - m3992a(i2, i3), i3);
    }

    /* renamed from: a */
    public static final long m3989a(long j, long j2, long j3) {
        return m3990a(m3990a(j, j3) - m3990a(j2, j3), j3);
    }

    @PublishedApi
    /* renamed from: b */
    public static final long m3987b(long j, long j2, long j3) {
        int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if (i > 0) {
            return j >= j2 ? j2 : j2 - m3989a(j2, j, j3);
        }
        if (i < 0) {
            return j <= j2 ? j2 : j2 + m3989a(j, j2, -j3);
        }
        throw new IllegalArgumentException("Step is zero.");
    }
}
