package p063c.p120j.p197d.p217z.p219d;

import java.util.ArrayList;
import java.util.List;
import p063c.p120j.p197d.AbstractC2972r;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.p201u.C2982b;

/* renamed from: c.j.d.z.d.b */
/* loaded from: classes.dex */
final class C3110b {

    /* renamed from: a */
    private final C2982b f12839a;

    /* renamed from: c */
    private final int f12841c;

    /* renamed from: d */
    private final int f12842d;

    /* renamed from: e */
    private final int f12843e;

    /* renamed from: f */
    private final int f12844f;

    /* renamed from: g */
    private final float f12845g;

    /* renamed from: i */
    private final AbstractC2972r f12847i;

    /* renamed from: b */
    private final List<C3109a> f12840b = new ArrayList(5);

    /* renamed from: h */
    private final int[] f12846h = new int[3];

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3110b(C2982b c2982b, int i, int i2, int i3, int i4, float f, AbstractC2972r abstractC2972r) {
        this.f12839a = c2982b;
        this.f12841c = i;
        this.f12842d = i2;
        this.f12843e = i3;
        this.f12844f = i4;
        this.f12845g = f;
        this.f12847i = abstractC2972r;
    }

    /* renamed from: a */
    private static float m16175a(int[] iArr, int i) {
        return (i - iArr[2]) - (iArr[1] / 2.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        if (r2[1] <= r12) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
        if (r10 >= r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
        if (r0.m16682d(r11, r10) != false) goto L52;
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
        if (m16172d(r2) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
        return m16175a(r2, r10);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private float m16174b(int i, int i2, int i3, int i4) {
        C2982b c2982b = this.f12839a;
        int m16679g = c2982b.m16679g();
        int[] iArr = this.f12846h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i5 = i;
        while (i5 >= 0 && c2982b.m16682d(i2, i5) && iArr[1] <= i3) {
            iArr[1] = iArr[1] + 1;
            i5--;
        }
        if (i5 >= 0 && iArr[1] <= i3) {
            while (i5 >= 0 && !c2982b.m16682d(i2, i5) && iArr[0] <= i3) {
                iArr[0] = iArr[0] + 1;
                i5--;
            }
            if (iArr[0] > i3) {
                return Float.NaN;
            }
            int i6 = i + 1;
            while (i6 < m16679g && c2982b.m16682d(i2, i6) && iArr[1] <= i3) {
                iArr[1] = iArr[1] + 1;
                i6++;
            }
        }
        return Float.NaN;
    }

    /* renamed from: d */
    private boolean m16172d(int[] iArr) {
        float f = this.f12845g;
        float f2 = f / 2.0f;
        for (int i = 0; i < 3; i++) {
            if (Math.abs(f - iArr[i]) >= f2) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    private C3109a m16171e(int[] iArr, int i, int i2) {
        int i3 = iArr[0] + iArr[1] + iArr[2];
        float m16175a = m16175a(iArr, i2);
        float m16174b = m16174b(i, (int) m16175a, iArr[1] * 2, i3);
        if (!Float.isNaN(m16174b)) {
            float f = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
            for (C3109a c3109a : this.f12840b) {
                if (c3109a.m16177f(f, m16174b, m16175a)) {
                    return c3109a.m16176g(m16174b, m16175a, f);
                }
            }
            C3109a c3109a2 = new C3109a(m16175a, m16174b, f);
            this.f12840b.add(c3109a2);
            AbstractC2972r abstractC2972r = this.f12847i;
            if (abstractC2972r == null) {
                return null;
            }
            abstractC2972r.m16739a(c3109a2);
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C3109a m16173c() {
        C3109a m16171e;
        C3109a m16171e2;
        int i = this.f12841c;
        int i2 = this.f12844f;
        int i3 = this.f12843e + i;
        int i4 = this.f12842d + (i2 / 2);
        int[] iArr = new int[3];
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = ((i5 & 1) == 0 ? (i5 + 1) / 2 : -((i5 + 1) / 2)) + i4;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i7 = i;
            while (i7 < i3 && !this.f12839a.m16682d(i7, i6)) {
                i7++;
            }
            int i8 = 0;
            while (i7 < i3) {
                if (!this.f12839a.m16682d(i7, i6)) {
                    if (i8 == 1) {
                        i8++;
                    }
                    iArr[i8] = iArr[i8] + 1;
                } else if (i8 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i8 != 2) {
                    i8++;
                    iArr[i8] = iArr[i8] + 1;
                } else if (m16172d(iArr) && (m16171e2 = m16171e(iArr, i6, i7)) != null) {
                    return m16171e2;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i8 = 1;
                }
                i7++;
            }
            if (m16172d(iArr) && (m16171e = m16171e(iArr, i6, i3)) != null) {
                return m16171e;
            }
        }
        if (!this.f12840b.isEmpty()) {
            return this.f12840b.get(0);
        }
        throw C2964j.m16756a();
    }
}
