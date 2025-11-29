package tencent.p679v4;

import java.util.UUID;

/* renamed from: tencent.v4.k0 */
/* loaded from: classes.dex */
public final class C {

    /* renamed from: a */
    public static final UUID f21912a = new UUID(0, 0);

    /* renamed from: b */
    public static final UUID f21913b = new UUID(1186680826959645954L, -5988876978535335093L);

    /* renamed from: c */
    public static final UUID f21914c = new UUID(-2129748144642739255L, 8654423357094679310L);

    /* renamed from: d */
    public static final UUID f21915d = new UUID(-1301668207276963122L, -6645017420763422227L);

    /* renamed from: e */
    public static final UUID f21916e = new UUID(-7348484286925749626L, -6083546864340672619L);

    /* renamed from: a */
    public static String m2789a(int i) {
        if (i == 0) {
            return "NO";
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public static long m2788b(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    /* renamed from: c */
    public static long m2787c(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
    }
}
