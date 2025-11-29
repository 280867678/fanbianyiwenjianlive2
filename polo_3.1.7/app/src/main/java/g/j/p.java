package g.j;

/* compiled from: _Ranges.kt */
/* loaded from: classes2.dex */
public class p extends o {
    public static final int a(int i2, int i3) {
        return i2 < i3 ? i3 : i2;
    }

    public static final int a(int i2, int i3, int i4) {
        if (i3 <= i4) {
            return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static final int b(int i2, int i3) {
        return i2 > i3 ? i3 : i2;
    }

    public static final h c(int i2, int i3) {
        return h.f14609e.a(i2, i3, -1);
    }

    public static final j d(int i2, int i3) {
        if (i3 <= Integer.MIN_VALUE) {
            return j.f14618g.a();
        }
        return new j(i2, i3 - 1);
    }
}
