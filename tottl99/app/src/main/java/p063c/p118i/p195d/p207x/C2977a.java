package p063c.p118i.p195d.p207x;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Arrays;
import java.util.Map;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.a */
/* loaded from: classes.dex */
public final class C2977a extends AbstractC2987k {

    /* renamed from: a */
    static final char[] f12602a = "0123456789-$:/.+ABCD".toCharArray();

    /* renamed from: b */
    static final int[] f12603b = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: c */
    private static final char[] f12604c = {'A', 'B', 'C', 'D'};

    /* renamed from: d */
    private final StringBuilder f12605d = new StringBuilder(20);

    /* renamed from: e */
    private int[] f12606e = new int[80];

    /* renamed from: f */
    private int f12607f = 0;

    /* renamed from: g */
    static boolean m14196g(char[] cArr, char c) {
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
    private void m14197h(int i) {
        int[] iArr = this.f12606e;
        int i2 = this.f12607f;
        iArr[i2] = i;
        int i3 = i2 + 1;
        this.f12607f = i3;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[i3 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i3);
            this.f12606e = iArr2;
        }
    }

    /* renamed from: i */
    private int m14198i() {
        for (int i = 1; i < this.f12607f; i += 2) {
            int m14200k = m14200k(i);
            if (m14200k != -1 && m14196g(f12604c, f12602a[m14200k])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.f12606e[i3];
                }
                if (i == 1 || this.f12606e[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw C2922j.m13963a();
    }

    /* renamed from: j */
    private void m14199j(C2939a c2939a) {
        int i = 0;
        this.f12607f = 0;
        int mo10176j = c2939a.mo10176j(0);
        int mo10177k = c2939a.mo10177k();
        if (mo10176j < mo10177k) {
            boolean z = true;
            while (mo10176j < mo10177k) {
                if (c2939a.mo10172g(mo10176j) != z) {
                    i++;
                } else {
                    m14197h(i);
                    z = !z;
                    i = 1;
                }
                mo10176j++;
            }
            m14197h(i);
            return;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: k */
    private int m14200k(int i) {
        int i2 = i + 7;
        if (i2 >= this.f12607f) {
            return -1;
        }
        int[] iArr = this.f12606e;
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
            int[] iArr2 = f12603b;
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
        throw p063c.p118i.p195d.C2922j.m13963a();
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m14201l(int i) {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f12605d.length() - 1;
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (true) {
            int i5 = f12603b[this.f12605d.charAt(i4)];
            for (int i6 = 6; i6 >= 0; i6--) {
                int i7 = (i6 & 1) + ((i5 & 1) << 1);
                iArr[i7] = iArr[i7] + this.f12606e[i3 + i6];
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
            int i10 = f12603b[this.f12605d.charAt(i2)];
            for (int i11 = 6; i11 >= 0; i11--) {
                int i12 = (i11 & 1) + ((i10 & 1) << 1);
                float f = this.f12606e[i + i11];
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

    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        Arrays.fill(this.f12606e, 0);
        m14199j(c2939a);
        int m14198i = m14198i();
        this.f12605d.setLength(0);
        int i2 = m14198i;
        do {
            int m14200k = m14200k(i2);
            if (m14200k == -1) {
                throw C2922j.m13963a();
            }
            this.f12605d.append((char) m14200k);
            i2 += 8;
            if (this.f12605d.length() > 1 && m14196g(f12604c, f12602a[m14200k])) {
                break;
            }
        } while (i2 < this.f12607f);
        int i3 = i2 - 1;
        int i4 = this.f12606e[i3];
        int i5 = 0;
        for (int i6 = -8; i6 < -1; i6++) {
            i5 += this.f12606e[i2 + i6];
        }
        if (i2 >= this.f12607f || i4 >= i5 / 2) {
            m14201l(m14198i);
            for (int i7 = 0; i7 < this.f12605d.length(); i7++) {
                StringBuilder sb = this.f12605d;
                sb.setCharAt(i7, f12602a[sb.charAt(i7)]);
            }
            char charAt = this.f12605d.charAt(0);
            char[] cArr = f12604c;
            if (!m14196g(cArr, charAt)) {
                throw C2922j.m13963a();
            }
            StringBuilder sb2 = this.f12605d;
            if (!m14196g(cArr, sb2.charAt(sb2.length() - 1))) {
                throw C2922j.m13963a();
            }
            if (this.f12605d.length() <= 3) {
                throw C2922j.m13963a();
            }
            if (map == null || !map.containsKey(EnumC2917e.RETURN_CODABAR_START_END)) {
                StringBuilder sb3 = this.f12605d;
                sb3.deleteCharAt(sb3.length() - 1);
                this.f12605d.deleteCharAt(0);
            }
            int i8 = 0;
            for (int i9 = 0; i9 < m14198i; i9++) {
                i8 += this.f12606e[i9];
            }
            float f = i8;
            while (m14198i < i3) {
                i8 += this.f12606e[m14198i];
                m14198i++;
            }
            float f2 = i;
            return new C2927o(this.f12605d.toString(), null, new C2929q[]{new C2929q(f, f2), new C2929q(i8, f2)}, EnumC2913a.CODABAR);
        }
        throw C2922j.m13963a();
    }
}
