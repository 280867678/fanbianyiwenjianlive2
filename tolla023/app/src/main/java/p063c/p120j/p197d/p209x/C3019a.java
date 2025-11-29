package p063c.p120j.p197d.p209x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Arrays;
import java.util.Map;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2969o;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.EnumC2955a;
import p063c.p120j.p197d.EnumC2959e;
import p063c.p120j.p197d.p201u.C2981a;

/* renamed from: c.j.d.x.a */
/* loaded from: classes.dex */
public final class C3019a extends AbstractC3029k {

    /* renamed from: a */
    static final char[] f12636a = "0123456789-$:/.+ABCD".toCharArray();

    /* renamed from: b */
    static final int[] f12637b = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: c */
    private static final char[] f12638c = {'A', 'B', 'C', 'D'};

    /* renamed from: d */
    private final StringBuilder f12639d = new StringBuilder(20);

    /* renamed from: e */
    private int[] f12640e = new int[80];

    /* renamed from: f */
    private int f12641f = 0;

    /* renamed from: g */
    static boolean m16533g(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    private void m16532h(int i) {
        int[] iArr = this.f12640e;
        int i2 = this.f12641f;
        iArr[i2] = i;
        int i3 = i2 + 1;
        this.f12641f = i3;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.f12640e = iArr2;
        }
    }

    /* renamed from: i */
    private int m16531i() {
        for (int i = 1; i < this.f12641f; i += 2) {
            int m16529k = m16529k(i);
            if (m16529k != -1 && m16533g(f12638c, f12636a[m16529k])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.f12640e[i3];
                }
                if (i == 1 || this.f12640e[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw C2964j.m16756a();
    }

    /* renamed from: j */
    private void m16530j(C2981a c2981a) {
        int i = 0;
        this.f12641f = 0;
        int m16695j = c2981a.m16695j(0);
        int m16694k = c2981a.m16694k();
        if (m16695j < m16694k) {
            boolean z = true;
            while (m16695j < m16694k) {
                if (c2981a.m16698g(m16695j) != z) {
                    i++;
                } else {
                    m16532h(i);
                    z = !z;
                    i = 1;
                }
                m16695j++;
            }
            m16532h(i);
            return;
        }
        throw C2964j.m16756a();
    }

    /* renamed from: k */
    private int m16529k(int i) {
        int i2 = i + 7;
        if (i2 >= this.f12641f) {
            return -1;
        }
        int[] iArr = this.f12640e;
        int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i4 = 0;
        int i5 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        int i6 = 0;
        for (int i7 = i; i7 < i2; i7 += 2) {
            int i8 = iArr[i7];
            if (i8 < i5) {
                i5 = i8;
            }
            if (i8 > i6) {
                i6 = i8;
            }
        }
        int i9 = (i5 + i6) / 2;
        int i10 = 0;
        for (int i11 = i + 1; i11 < i2; i11 += 2) {
            int i12 = iArr[i11];
            if (i12 < i3) {
                i3 = i12;
            }
            if (i12 > i10) {
                i10 = i12;
            }
        }
        int i13 = (i3 + i10) / 2;
        int i14 = 128;
        int i15 = 0;
        for (int i16 = 0; i16 < 7; i16++) {
            i14 >>= 1;
            if (iArr[i + i16] > ((i16 & 1) == 0 ? i9 : i13)) {
                i15 |= i14;
            }
        }
        while (true) {
            int[] iArr2 = f12637b;
            if (i4 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i4] == i15) {
                return i4;
            }
            i4++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
        throw p063c.p120j.p197d.C2964j.m16756a();
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m16528l(int i) {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f12639d.length() - 1;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (true) {
            int i5 = f12637b[this.f12639d.charAt(i4)];
            for (int i6 = 6; i6 >= 0; i6--) {
                int i7 = (i6 & 1) + ((i5 & 1) << 1);
                iArr[i7] = iArr[i7] + this.f12640e[i3 + i6];
                iArr2[i7] = iArr2[i7] + 1;
                i5 >>= 1;
            }
            if (i4 >= length) {
                break;
            }
            i3 += 8;
            i4++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i8 = 0; i8 < 2; i8++) {
            fArr2[i8] = 0.0f;
            int i9 = i8 + 2;
            fArr2[i9] = ((iArr[i8] / iArr2[i8]) + (iArr[i9] / iArr2[i9])) / 2.0f;
            fArr[i8] = fArr2[i9];
            fArr[i9] = ((iArr[i9] * 2.0f) + 1.5f) / iArr2[i9];
        }
        loop3: while (true) {
            int i10 = f12637b[this.f12639d.charAt(i2)];
            for (int i11 = 6; i11 >= 0; i11--) {
                int i12 = (i11 & 1) + ((i10 & 1) << 1);
                float f = this.f12640e[i + i11];
                if (f < fArr2[i12] || f > fArr[i12]) {
                    break loop3;
                }
                i10 >>= 1;
            }
            if (i2 < length) {
                i += 8;
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // p063c.p120j.p197d.p209x.AbstractC3029k
    /* renamed from: b */
    public C2969o mo16431b(int i, C2981a c2981a, Map<EnumC2959e, ?> map) {
        Arrays.fill(this.f12640e, 0);
        m16530j(c2981a);
        int m16531i = m16531i();
        this.f12639d.setLength(0);
        int i2 = m16531i;
        do {
            int m16529k = m16529k(i2);
            if (m16529k == -1) {
                throw C2964j.m16756a();
            }
            this.f12639d.append((char) m16529k);
            i2 += 8;
            if (this.f12639d.length() > 1 && m16533g(f12638c, f12636a[m16529k])) {
                break;
            }
        } while (i2 < this.f12641f);
        int i3 = i2 - 1;
        int i4 = this.f12640e[i3];
        int i5 = 0;
        for (int i6 = -8; i6 < -1; i6++) {
            i5 += this.f12640e[i2 + i6];
        }
        if (i2 >= this.f12641f || i4 >= i5 / 2) {
            m16528l(m16531i);
            for (int i7 = 0; i7 < this.f12639d.length(); i7++) {
                StringBuilder sb = this.f12639d;
                sb.setCharAt(i7, f12636a[sb.charAt(i7)]);
            }
            char charAt = this.f12639d.charAt(0);
            char[] cArr = f12638c;
            if (!m16533g(cArr, charAt)) {
                throw C2964j.m16756a();
            }
            StringBuilder sb2 = this.f12639d;
            if (!m16533g(cArr, sb2.charAt(sb2.length() - 1))) {
                throw C2964j.m16756a();
            }
            if (this.f12639d.length() <= 3) {
                throw C2964j.m16756a();
            }
            if (map == null || !map.containsKey(EnumC2959e.RETURN_CODABAR_START_END)) {
                StringBuilder sb3 = this.f12639d;
                sb3.deleteCharAt(sb3.length() - 1);
                this.f12639d.deleteCharAt(0);
            }
            int i8 = 0;
            for (int i9 = 0; i9 < m16531i; i9++) {
                i8 += this.f12640e[i9];
            }
            float f = i8;
            while (m16531i < i3) {
                i8 += this.f12640e[m16531i];
                m16531i++;
            }
            float f2 = i;
            return new C2969o(this.f12639d.toString(), null, new C2971q[]{new C2971q(f, f2), new C2971q(i8, f2)}, EnumC2955a.CODABAR);
        }
        throw C2964j.m16756a();
    }
}
