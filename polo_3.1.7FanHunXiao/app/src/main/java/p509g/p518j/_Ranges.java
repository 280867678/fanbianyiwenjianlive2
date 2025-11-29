package p509g.p518j;

/* renamed from: g.j.p */
/* loaded from: classes2.dex */
public class _Ranges extends C6256o {
    /* renamed from: a */
    public static final int m352a(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* renamed from: a */
    public static final int m351a(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* renamed from: b */
    public static final int m350b(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    /* renamed from: c */
    public static final C6245h m349c(int i, int i2) {
        return C6245h.f20889e.m361a(i, i2, -1);
    }

    /* renamed from: d */
    public static final C6248j m348d(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return C6248j.f20898g.m356a();
        }
        return new C6248j(i, i2 - 1);
    }
}
