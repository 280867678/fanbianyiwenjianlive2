package p063c.p120j.p121a.p122a.p167p2;

/* renamed from: c.j.a.a.p2.e0 */
/* loaded from: classes.dex */
public final class C2468e0 {
    /* renamed from: a */
    public static int m18573a(int i, int i2) {
        for (int i3 = 1; i3 <= 2; i3++) {
            int i4 = (i + i3) % 3;
            if (m18572b(i4, i2)) {
                return i4;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static boolean m18572b(int i, int i2) {
        if (i != 0) {
            return i != 1 ? i == 2 && (i2 & 2) != 0 : (i2 & 1) != 0;
        }
        return true;
    }
}
