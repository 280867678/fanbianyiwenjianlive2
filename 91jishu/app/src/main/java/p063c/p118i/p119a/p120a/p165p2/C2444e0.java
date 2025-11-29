package p063c.p118i.p119a.p120a.p165p2;

/* renamed from: c.i.a.a.p2.e0 */
/* loaded from: classes.dex */
public final class C2444e0 {
    /* renamed from: a */
    public static int m17566a(int i, int i2) {
        for (int i3 = 1; i3 <= 2; i3++) {
            int i4 = (i + i3) % 3;
            if (m17565b(i4, i2)) {
                return i4;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static boolean m17565b(int i, int i2) {
        if (i != 0) {
            return i != 1 ? i == 2 && (i2 & 2) != 0 : (i2 & 1) != 0;
        }
        return true;
    }
}
