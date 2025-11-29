package p044b.p050d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.d.f */
/* loaded from: classes.dex */
public class _Ranges extends C0816e {
    /* renamed from: c */
    public static final int m21603c(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* renamed from: d */
    public static final int m21602d(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    /* renamed from: a */
    public static final Progressions m21605a(int i, int i2) {
        return Progressions.f4372a.m21610a(i, i2, -1);
    }

    /* renamed from: b */
    public static final Ranges m21604b(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return Ranges.f4380b.m21606a();
        }
        return new Ranges(i, i2 - 1);
    }
}
