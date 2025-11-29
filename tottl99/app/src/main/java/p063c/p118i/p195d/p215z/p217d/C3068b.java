package p063c.p118i.p195d.p215z.p217d;

import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p195d.AbstractC2930r;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.p199u.C2940b;

/* renamed from: c.i.d.z.d.b */
/* loaded from: classes.dex */
final class C3068b {

    /* renamed from: a */
    private final C2940b f12805a;

    /* renamed from: c */
    private final int f12807c;

    /* renamed from: d */
    private final int f12808d;

    /* renamed from: e */
    private final int f12809e;

    /* renamed from: f */
    private final int f12810f;

    /* renamed from: g */
    private final float f12811g;

    /* renamed from: i */
    private final AbstractC2930r f12813i;

    /* renamed from: b */
    private final List<C3067a> f12806b = new ArrayList(5);

    /* renamed from: h */
    private final int[] f12812h = new int[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3068b(C2940b c2940b, int i, int i2, int i3, int i4, float f, AbstractC2930r abstractC2930r) {
        this.f12805a = c2940b;
        this.f12807c = i;
        this.f12808d = i2;
        this.f12809e = i3;
        this.f12810f = i4;
        this.f12811g = f;
        this.f12813i = abstractC2930r;
    }

    /* renamed from: a */
    private static float m14591a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        if (r2[1] <= r12) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
        if (r10 >= r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
        if (r0.mo10189d(r11, r10) != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
        if (r2[2] > r12) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
        r2[2] = r2[2] + 1;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007b, code lost:
        if (r2[2] <= r12) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
        if ((java.lang.Math.abs(((r2[0] + r2[1]) + r2[2]) - r13) * 5) < (r13 * 2)) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
        return Float.NaN;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0096, code lost:
        if (m14593d(r2) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
        return m14591a(r2, r10);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m14592b(int i, int i2, int i3, int i4) {
        C2940b c2940b = this.f12805a;
        int mo10193g = c2940b.mo10193g();
        int[] iArr = this.f12812h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i5 = i;
        while (i5 >= 0 && c2940b.mo10189d(i2, i5) && iArr[1] <= i3) {
            iArr[1] = iArr[1] + 1;
            i5--;
        }
        if (i5 >= 0 && iArr[1] <= i3) {
            while (i5 >= 0 && !c2940b.mo10189d(i2, i5) && iArr[0] <= i3) {
                iArr[0] = iArr[0] + 1;
                i5--;
            }
            if (iArr[0] > i3) {
                return Float.NaN;
            }
            int i6 = i + 1;
            while (i6 < mo10193g && c2940b.mo10189d(i2, i6) && iArr[1] <= i3) {
                iArr[1] = iArr[1] + 1;
                i6++;
            }
        }
        return Float.NaN;
    }

    /* renamed from: d */
    private boolean m14593d(int[] iArr) {
        float f = this.f12811g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    private C3067a m14594e(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float m14591a = m14591a(iArr, i2);
        float m14592b = m14592b(i, (int) m14591a, iArr[1] * 2, i3);
        if (!Float.isNaN(m14592b)) {
            float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
            for (C3067a c3067a : this.f12806b) {
                if (c3067a.mo10471f(f, m14592b, m14591a)) {
                    return c3067a.mo10472g(m14592b, m14591a, f);
                }
            }
            C3067a c3067a2 = new C3067a(m14591a, m14592b, f);
            this.f12806b.add(c3067a2);
            AbstractC2930r abstractC2930r = this.f12813i;
            if (abstractC2930r == null) {
                return null;
            }
            abstractC2930r.mo10155a(c3067a2);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C3067a mo10473c() {
        C3067a m14594e;
        C3067a m14594e2;
        int i = this.f12807c;
        int i2 = this.f12810f;
        int i3 = this.f12809e + i;
        int i4 = this.f12808d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.f12805a.mo10189d(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.f12805a.mo10189d(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 != 2) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else if (m14593d(iArr) && (m14594e2 = m14594e(iArr, i6, i7)) != null) {
                    return m14594e2;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                }
                i7++;
            }
            if (m14593d(iArr) && (m14594e = m14594e(iArr, i6, i3)) != null) {
                return m14594e;
            }
        }
        if (!this.f12806b.isEmpty()) {
            return this.f12806b.get(0);
        }
        throw C2922j.m13963a();
    }
}
