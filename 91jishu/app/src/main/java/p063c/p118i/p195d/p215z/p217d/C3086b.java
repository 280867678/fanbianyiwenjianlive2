package p063c.p118i.p195d.p215z.p217d;

import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p195d.AbstractC2948r;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.p199u.C2958b;

/* renamed from: c.i.d.z.d.b */
/* loaded from: classes.dex */
final class C3086b {

    /* renamed from: a */
    private final C2958b f12811a;

    /* renamed from: c */
    private final int f12813c;

    /* renamed from: d */
    private final int f12814d;

    /* renamed from: e */
    private final int f12815e;

    /* renamed from: f */
    private final int f12816f;

    /* renamed from: g */
    private final float f12817g;

    /* renamed from: i */
    private final AbstractC2948r f12819i;

    /* renamed from: b */
    private final List<C3085a> f12812b = new ArrayList(5);

    /* renamed from: h */
    private final int[] f12818h = new int[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3086b(C2958b c2958b, int i, int i2, int i3, int i4, float f, AbstractC2948r abstractC2948r) {
        this.f12811a = c2958b;
        this.f12813c = i;
        this.f12814d = i2;
        this.f12815e = i3;
        this.f12816f = i4;
        this.f12817g = f;
        this.f12819i = abstractC2948r;
    }

    /* renamed from: a */
    private static float m15168a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        if (r2[1] <= r12) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
        if (r10 >= r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
        if (r0.m15675d(r11, r10) != false) goto L52;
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
        if (m15165d(r2) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
        return m15168a(r2, r10);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m15167b(int i, int i2, int i3, int i4) {
        C2958b c2958b = this.f12811a;
        int m15672g = c2958b.m15672g();
        int[] iArr = this.f12818h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i5 = i;
        while (i5 >= 0 && c2958b.m15675d(i2, i5) && iArr[1] <= i3) {
            iArr[1] = iArr[1] + 1;
            i5--;
        }
        if (i5 >= 0 && iArr[1] <= i3) {
            while (i5 >= 0 && !c2958b.m15675d(i2, i5) && iArr[0] <= i3) {
                iArr[0] = iArr[0] + 1;
                i5--;
            }
            if (iArr[0] > i3) {
                return Float.NaN;
            }
            int i6 = i + 1;
            while (i6 < m15672g && c2958b.m15675d(i2, i6) && iArr[1] <= i3) {
                iArr[1] = iArr[1] + 1;
                i6++;
            }
        }
        return Float.NaN;
    }

    /* renamed from: d */
    private boolean m15165d(int[] iArr) {
        float f = this.f12817g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    private C3085a m15164e(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float m15168a = m15168a(iArr, i2);
        float m15167b = m15167b(i, (int) m15168a, iArr[1] * 2, i3);
        if (!Float.isNaN(m15167b)) {
            float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
            for (C3085a c3085a : this.f12812b) {
                if (c3085a.m15170f(f, m15167b, m15168a)) {
                    return c3085a.m15169g(m15167b, m15168a, f);
                }
            }
            C3085a c3085a2 = new C3085a(m15168a, m15167b, f);
            this.f12812b.add(c3085a2);
            AbstractC2948r abstractC2948r = this.f12819i;
            if (abstractC2948r == null) {
                return null;
            }
            abstractC2948r.m15732a(c3085a2);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C3085a m15166c() {
        C3085a m15164e;
        C3085a m15164e2;
        int i = this.f12813c;
        int i2 = this.f12816f;
        int i3 = this.f12815e + i;
        int i4 = this.f12814d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.f12811a.m15675d(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.f12811a.m15675d(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 != 2) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else if (m15165d(iArr) && (m15164e2 = m15164e(iArr, i6, i7)) != null) {
                    return m15164e2;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                }
                i7++;
            }
            if (m15165d(iArr) && (m15164e = m15164e(iArr, i6, i3)) != null) {
                return m15164e;
            }
        }
        if (!this.f12812b.isEmpty()) {
            return this.f12812b.get(0);
        }
        throw C2940j.m15749a();
    }
}
