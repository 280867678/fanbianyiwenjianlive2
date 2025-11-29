package p067e.p170j.p222b.p223n.p224d;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.tencent.smtt.utils.TbsLog;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p223n.AztecDetectorResult;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p226o.GridSampler;
import p067e.p170j.p222b.p226o.p227l.MathUtils;
import p067e.p170j.p222b.p226o.p227l.WhiteRectangleDetector;
import p067e.p170j.p222b.p226o.p228m.GenericGF;
import p067e.p170j.p222b.p226o.p228m.ReedSolomonDecoder;

/* renamed from: e.j.b.n.d.a */
/* loaded from: classes.dex */
public final class Detector {

    /* renamed from: g */
    public static final int[] f16644g = {3808, 476, 2107, 1799};

    /* renamed from: a */
    public final BitMatrix f16645a;

    /* renamed from: b */
    public boolean f16646b;

    /* renamed from: c */
    public int f16647c;

    /* renamed from: d */
    public int f16648d;

    /* renamed from: e */
    public int f16649e;

    /* renamed from: f */
    public int f16650f;

    /* compiled from: Detector.java */
    /* renamed from: e.j.b.n.d.a$a */
    /* loaded from: classes.dex */
    public static final class C4671a {

        /* renamed from: a */
        public final int f16651a;

        /* renamed from: b */
        public final int f16652b;

        public C4671a(int i, int i2) {
            this.f16651a = i;
            this.f16652b = i2;
        }

        /* renamed from: a */
        public int m5879a() {
            return this.f16651a;
        }

        /* renamed from: b */
        public int m5878b() {
            return this.f16652b;
        }

        /* renamed from: c */
        public ResultPoint m5877c() {
            return new ResultPoint(m5879a(), m5878b());
        }

        public String toString() {
            return "<" + this.f16651a + ' ' + this.f16652b + '>';
        }
    }

    public Detector(BitMatrix bVar) {
        this.f16645a = bVar;
    }

    /* renamed from: a */
    public AztecDetectorResult m5886a(boolean z) throws NotFoundException {
        ResultPoint[] a = m5891a(m5882b());
        if (z) {
            ResultPoint kVar = a[0];
            a[0] = a[2];
            a[2] = kVar;
        }
        m5884a(a);
        BitMatrix bVar = this.f16645a;
        int i = this.f16650f;
        return new AztecDetectorResult(m5887a(bVar, a[i % 4], a[(i + 1) % 4], a[(i + 2) % 4], a[(i + 3) % 4]), m5880b(a), this.f16646b, this.f16648d, this.f16647c);
    }

    /* renamed from: b */
    public final C4671a m5882b() {
        ResultPoint kVar;
        ResultPoint kVar2;
        ResultPoint kVar3;
        ResultPoint kVar4;
        ResultPoint kVar5;
        ResultPoint kVar6;
        ResultPoint kVar7;
        ResultPoint kVar8;
        try {
            ResultPoint[] a = new WhiteRectangleDetector(this.f16645a).m5766a();
            kVar3 = a[0];
            kVar2 = a[1];
            kVar = a[2];
            kVar4 = a[3];
        } catch (NotFoundException unused) {
            int f = this.f16645a.m5810f() / 2;
            int d = this.f16645a.m5812d() / 2;
            int i = f + 7;
            int i2 = d - 7;
            kVar3 = m5888a(new C4671a(i, i2), false, 1, -1).m5877c();
            int i3 = d + 7;
            kVar2 = m5888a(new C4671a(i, i3), false, 1, 1).m5877c();
            int i4 = f - 7;
            kVar = m5888a(new C4671a(i4, i3), false, -1, 1).m5877c();
            kVar4 = m5888a(new C4671a(i4, i2), false, -1, -1).m5877c();
        }
        int a2 = MathUtils.m5770a((((kVar3.m5908a() + kVar4.m5908a()) + kVar2.m5908a()) + kVar.m5908a()) / 4.0f);
        int a3 = MathUtils.m5770a((((kVar3.m5904b() + kVar4.m5904b()) + kVar2.m5904b()) + kVar.m5904b()) / 4.0f);
        try {
            ResultPoint[] a4 = new WhiteRectangleDetector(this.f16645a, 15, a2, a3).m5766a();
            kVar6 = a4[0];
            kVar5 = a4[1];
            kVar7 = a4[2];
            kVar8 = a4[3];
        } catch (NotFoundException unused2) {
            int i5 = a2 + 7;
            int i6 = a3 - 7;
            kVar6 = m5888a(new C4671a(i5, i6), false, 1, -1).m5877c();
            int i7 = a3 + 7;
            kVar5 = m5888a(new C4671a(i5, i7), false, 1, 1).m5877c();
            int i8 = a2 - 7;
            kVar7 = m5888a(new C4671a(i8, i7), false, -1, 1).m5877c();
            kVar8 = m5888a(new C4671a(i8, i6), false, -1, -1).m5877c();
        }
        return new C4671a(MathUtils.m5770a((((kVar6.m5908a() + kVar8.m5908a()) + kVar5.m5908a()) + kVar7.m5908a()) / 4.0f), MathUtils.m5770a((((kVar6.m5904b() + kVar8.m5904b()) + kVar5.m5904b()) + kVar7.m5904b()) / 4.0f));
    }

    /* renamed from: a */
    public final void m5884a(ResultPoint[] kVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!m5894a(kVarArr[0]) || !m5894a(kVarArr[1]) || !m5894a(kVarArr[2]) || !m5894a(kVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.f16649e * 2;
        int[] iArr = {m5892a(kVarArr[0], kVarArr[1], i), m5892a(kVarArr[1], kVarArr[2], i), m5892a(kVarArr[2], kVarArr[3], i), m5892a(kVarArr[3], kVarArr[0], i)};
        this.f16650f = m5885a(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f16650f + i2) % 4];
            if (this.f16646b) {
                j2 = j3 << 7;
                j = (i3 >> 1) & 127;
            } else {
                j2 = j3 << 10;
                j = ((i3 >> 2) & TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE) + ((i3 >> 1) & 31);
            }
            j3 = j2 + j;
        }
        int a = m5895a(j3, this.f16646b);
        if (this.f16646b) {
            this.f16647c = (a >> 6) + 1;
            this.f16648d = (a & 63) + 1;
            return;
        }
        this.f16647c = (a >> 11) + 1;
        this.f16648d = (a & 2047) + 1;
    }

    /* renamed from: b */
    public final ResultPoint[] m5880b(ResultPoint[] kVarArr) {
        return m5883a(kVarArr, this.f16649e * 2, m5897a());
    }

    /* renamed from: b */
    public static float m5881b(C4671a aVar, C4671a aVar2) {
        return MathUtils.m5768a(aVar.m5879a(), aVar.m5878b(), aVar2.m5879a(), aVar2.m5878b());
    }

    /* renamed from: a */
    public static int m5885a(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f16644g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static int m5895a(long j, boolean z) throws NotFoundException {
        int i;
        int i2;
        if (z) {
            i = 7;
            i2 = 2;
        } else {
            i = 10;
            i2 = 4;
        }
        int i3 = i - i2;
        int[] iArr = new int[i];
        for (int i4 = i - 1; i4 >= 0; i4--) {
            iArr[i4] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new ReedSolomonDecoder(GenericGF.f16716k).m5739a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* renamed from: a */
    public final ResultPoint[] m5891a(C4671a aVar) throws NotFoundException {
        this.f16649e = 1;
        C4671a aVar2 = aVar;
        C4671a aVar3 = aVar2;
        C4671a aVar4 = aVar3;
        C4671a aVar5 = aVar4;
        boolean z = true;
        while (this.f16649e < 9) {
            C4671a a = m5888a(aVar2, z, 1, -1);
            C4671a a2 = m5888a(aVar3, z, 1, 1);
            C4671a a3 = m5888a(aVar4, z, -1, 1);
            C4671a a4 = m5888a(aVar5, z, -1, -1);
            if (this.f16649e > 2) {
                double b = (m5881b(a4, a) * this.f16649e) / (m5881b(aVar5, aVar2) * (this.f16649e + 2));
                if (b < 0.75d || b > 1.25d || !m5889a(a, a2, a3, a4)) {
                    break;
                }
            }
            z = !z;
            this.f16649e++;
            aVar5 = a4;
            aVar2 = a;
            aVar3 = a2;
            aVar4 = a3;
        }
        int i = this.f16649e;
        if (i == 5 || i == 7) {
            this.f16646b = this.f16649e == 5;
            ResultPoint[] kVarArr = {new ResultPoint(aVar2.m5879a() + 0.5f, aVar2.m5878b() - 0.5f), new ResultPoint(aVar3.m5879a() + 0.5f, aVar3.m5878b() + 0.5f), new ResultPoint(aVar4.m5879a() - 0.5f, aVar4.m5878b() + 0.5f), new ResultPoint(aVar5.m5879a() - 0.5f, aVar5.m5878b() - 0.5f)};
            int i2 = this.f16649e;
            return m5883a(kVarArr, (i2 * 2) - 3, i2 * 2);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public final BitMatrix m5887a(BitMatrix bVar, ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4) throws NotFoundException {
        GridSampler a = GridSampler.m5786a();
        int a2 = m5897a();
        float f = a2 / 2.0f;
        int i = this.f16649e;
        float f2 = f - i;
        float f3 = f + i;
        return a.mo5785a(bVar, a2, a2, f2, f2, f3, f2, f3, f3, f2, f3, kVar.m5908a(), kVar.m5904b(), kVar2.m5908a(), kVar2.m5904b(), kVar3.m5908a(), kVar3.m5904b(), kVar4.m5908a(), kVar4.m5904b());
    }

    /* renamed from: a */
    public final int m5892a(ResultPoint kVar, ResultPoint kVar2, int i) {
        float a = m5893a(kVar, kVar2);
        float f = a / i;
        float a2 = kVar.m5908a();
        float b = kVar.m5904b();
        float a3 = ((kVar2.m5908a() - kVar.m5908a()) * f) / a;
        float b2 = (f * (kVar2.m5904b() - kVar.m5904b())) / a;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f16645a.m5816b(MathUtils.m5770a((f2 * a3) + a2), MathUtils.m5770a((f2 * b2) + b))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    public final boolean m5889a(C4671a aVar, C4671a aVar2, C4671a aVar3, C4671a aVar4) {
        C4671a aVar5 = new C4671a(aVar.m5879a() - 3, aVar.m5878b() + 3);
        C4671a aVar6 = new C4671a(aVar2.m5879a() - 3, aVar2.m5878b() - 3);
        C4671a aVar7 = new C4671a(aVar3.m5879a() + 3, aVar3.m5878b() - 3);
        C4671a aVar8 = new C4671a(aVar4.m5879a() + 3, aVar4.m5878b() + 3);
        int a = m5890a(aVar8, aVar5);
        return a != 0 && m5890a(aVar5, aVar6) == a && m5890a(aVar6, aVar7) == a && m5890a(aVar7, aVar8) == a;
    }

    /* renamed from: a */
    public final int m5890a(C4671a aVar, C4671a aVar2) {
        float b = m5881b(aVar, aVar2);
        float a = (aVar2.m5879a() - aVar.m5879a()) / b;
        float b2 = (aVar2.m5878b() - aVar.m5878b()) / b;
        float a2 = aVar.m5879a();
        float b3 = aVar.m5878b();
        boolean b4 = this.f16645a.m5816b(aVar.m5879a(), aVar.m5878b());
        int ceil = (int) Math.ceil(b);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            a2 += a;
            b3 += b2;
            if (this.f16645a.m5816b(MathUtils.m5770a(a2), MathUtils.m5770a(b3)) != b4) {
                i++;
            }
        }
        float f = i / b;
        if (f > 0.1f && f < 0.9f) {
            return 0;
        }
        if (f <= 0.1f) {
            z = true;
        }
        return z == b4 ? 1 : -1;
    }

    /* renamed from: a */
    public final C4671a m5888a(C4671a aVar, boolean z, int i, int i2) {
        int a = aVar.m5879a() + i;
        int b = aVar.m5878b();
        while (true) {
            b += i2;
            if (!m5896a(a, b) || this.f16645a.m5816b(a, b) != z) {
                break;
            }
            a += i;
        }
        int i3 = a - i;
        int i4 = b - i2;
        while (m5896a(i3, i4) && this.f16645a.m5816b(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (m5896a(i5, i4) && this.f16645a.m5816b(i5, i4) == z) {
            i4 += i2;
        }
        return new C4671a(i5, i4 - i2);
    }

    /* renamed from: a */
    public static ResultPoint[] m5883a(ResultPoint[] kVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float a = kVarArr[0].m5908a() - kVarArr[2].m5908a();
        float b = kVarArr[0].m5904b() - kVarArr[2].m5904b();
        float a2 = (kVarArr[0].m5908a() + kVarArr[2].m5908a()) / 2.0f;
        float b2 = (kVarArr[0].m5904b() + kVarArr[2].m5904b()) / 2.0f;
        float f2 = a * f;
        float f3 = b * f;
        ResultPoint kVar = new ResultPoint(a2 + f2, b2 + f3);
        ResultPoint kVar2 = new ResultPoint(a2 - f2, b2 - f3);
        float a3 = kVarArr[1].m5908a() - kVarArr[3].m5908a();
        float b3 = kVarArr[1].m5904b() - kVarArr[3].m5904b();
        float a4 = (kVarArr[1].m5908a() + kVarArr[3].m5908a()) / 2.0f;
        float b4 = (kVarArr[1].m5904b() + kVarArr[3].m5904b()) / 2.0f;
        float f4 = a3 * f;
        float f5 = f * b3;
        return new ResultPoint[]{kVar, new ResultPoint(a4 + f4, b4 + f5), kVar2, new ResultPoint(a4 - f4, b4 - f5)};
    }

    /* renamed from: a */
    public final boolean m5896a(int i, int i2) {
        return i >= 0 && i < this.f16645a.m5810f() && i2 > 0 && i2 < this.f16645a.m5812d();
    }

    /* renamed from: a */
    public final boolean m5894a(ResultPoint kVar) {
        return m5896a(MathUtils.m5770a(kVar.m5908a()), MathUtils.m5770a(kVar.m5904b()));
    }

    /* renamed from: a */
    public static float m5893a(ResultPoint kVar, ResultPoint kVar2) {
        return MathUtils.m5769a(kVar.m5908a(), kVar.m5904b(), kVar2.m5908a(), kVar2.m5904b());
    }

    /* renamed from: a */
    public final int m5897a() {
        if (this.f16646b) {
            return (this.f16647c * 4) + 11;
        }
        int i = this.f16647c;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }
}
