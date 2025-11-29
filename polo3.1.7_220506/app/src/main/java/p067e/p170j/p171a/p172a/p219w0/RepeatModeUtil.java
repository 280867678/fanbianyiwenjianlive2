package p067e.p170j.p171a.p172a.p219w0;

/* renamed from: e.j.a.a.w0.y */
/* loaded from: classes.dex */
public final class RepeatModeUtil {
    /* renamed from: a */
    public static int m6079a(int i, int i2) {
        for (int i3 = 1; i3 <= 2; i3++) {
            int i4 = (i + i3) % 3;
            if (m6078b(i4, i2)) {
                return i4;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static boolean m6078b(int i, int i2) {
        if (i != 0) {
            return i != 1 ? i == 2 && (i2 & 2) != 0 : (i2 & 1) != 0;
        }
        return true;
    }
}
