package com.google.zxing.p223a.p225b;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.p232a.C4266a;
import com.google.zxing.common.p232a.WhiteRectangleDetector;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.p223a.AztecDetectorResult;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.C6359n;

/* renamed from: com.google.zxing.a.b.a */
/* loaded from: classes.dex */
public final class Detector {

    /* renamed from: a */
    private static final int[] f23655a = {3808, 476, 2107, 1799};

    /* renamed from: b */
    private final BitMatrix f23656b;

    /* renamed from: c */
    private boolean f23657c;

    /* renamed from: d */
    private int f23658d;

    /* renamed from: e */
    private int f23659e;

    /* renamed from: f */
    private int f23660f;

    /* renamed from: g */
    private int f23661g;

    public Detector(BitMatrix bVar) {
        this.f23656b = bVar;
    }

    /* renamed from: a */
    public AztecDetectorResult m13403a() throws NotFoundException {
        return m13392a(false);
    }

    /* renamed from: a */
    public AztecDetectorResult m13392a(boolean z) throws NotFoundException {
        ResultPoint[] a = m13400a(m13388b());
        if (z) {
            ResultPoint lVar = a[0];
            a[0] = a[2];
            a[2] = lVar;
        }
        m13390a(a);
        BitMatrix bVar = this.f23656b;
        int i = this.f23661g;
        return new AztecDetectorResult(m13396a(bVar, a[i % 4], a[(i + 1) % 4], a[(i + 2) % 4], a[(i + 3) % 4]), m13386b(a), this.f23657c, this.f23659e, this.f23658d);
    }

    /* renamed from: a */
    private void m13390a(ResultPoint[] lVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!m13395a(lVarArr[0]) || !m13395a(lVarArr[1]) || !m13395a(lVarArr[2]) || !m13395a(lVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.f23660f * 2;
        int[] iArr = {m13393a(lVarArr[0], lVarArr[1], i), m13393a(lVarArr[1], lVarArr[2], i), m13393a(lVarArr[2], lVarArr[3], i), m13393a(lVarArr[3], lVarArr[0], i)};
        this.f23661g = m13391a(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f23661g + i2) % 4];
            if (this.f23657c) {
                j2 = j3 << 7;
                j = (i3 >> 1) & C6359n.f32699c;
            } else {
                j2 = j3 << 10;
                j = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j2 + j;
        }
        int a = m13401a(j3, this.f23657c);
        if (this.f23657c) {
            this.f23658d = (a >> 6) + 1;
            this.f23659e = (a & 63) + 1;
            return;
        }
        this.f23658d = (a >> 11) + 1;
        this.f23659e = (a & 2047) + 1;
    }

    /* renamed from: a */
    private static int m13391a(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f23655a[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static int m13401a(long j, boolean z) throws NotFoundException {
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
            new ReedSolomonDecoder(GenericGF.f23918d).m13017a(iArr, i3);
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
    private ResultPoint[] m13400a(C4258a aVar) throws NotFoundException {
        this.f23660f = 1;
        C4258a aVar2 = aVar;
        C4258a aVar3 = aVar2;
        C4258a aVar4 = aVar3;
        C4258a aVar5 = aVar4;
        boolean z = true;
        while (this.f23660f < 9) {
            C4258a a = m13397a(aVar2, z, 1, -1);
            C4258a a2 = m13397a(aVar3, z, 1, 1);
            C4258a a3 = m13397a(aVar4, z, -1, 1);
            C4258a a4 = m13397a(aVar5, z, -1, -1);
            if (this.f23660f > 2) {
                double b = (m13387b(a4, a) * this.f23660f) / (m13387b(aVar5, aVar2) * (this.f23660f + 2));
                if (b < 0.75d || b > 1.25d || !m13398a(a, a2, a3, a4)) {
                    break;
                }
            }
            z = !z;
            this.f23660f++;
            aVar5 = a4;
            aVar2 = a;
            aVar3 = a2;
            aVar4 = a3;
        }
        int i = this.f23660f;
        if (i == 5 || i == 7) {
            this.f23657c = this.f23660f == 5;
            ResultPoint[] lVarArr = {new ResultPoint(aVar2.m13383b() + 0.5f, aVar2.m13382c() - 0.5f), new ResultPoint(aVar3.m13383b() + 0.5f, aVar3.m13382c() + 0.5f), new ResultPoint(aVar4.m13383b() - 0.5f, aVar4.m13382c() + 0.5f), new ResultPoint(aVar5.m13383b() - 0.5f, aVar5.m13382c() - 0.5f)};
            int i2 = this.f23660f;
            return m13389a(lVarArr, (i2 * 2) - 3, i2 * 2);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private C4258a m13388b() {
        ResultPoint lVar;
        ResultPoint lVar2;
        ResultPoint lVar3;
        ResultPoint lVar4;
        ResultPoint lVar5;
        ResultPoint lVar6;
        ResultPoint lVar7;
        ResultPoint lVar8;
        try {
            ResultPoint[] a = new WhiteRectangleDetector(this.f23656b).m13109a();
            lVar3 = a[0];
            lVar2 = a[1];
            lVar = a[2];
            lVar4 = a[3];
        } catch (NotFoundException unused) {
            int f = this.f23656b.m13087f() / 2;
            int g = this.f23656b.m13086g() / 2;
            int i = f + 7;
            int i2 = g - 7;
            lVar3 = m13397a(new C4258a(i, i2), false, 1, -1).m13384a();
            int i3 = g + 7;
            lVar2 = m13397a(new C4258a(i, i3), false, 1, 1).m13384a();
            int i4 = f - 7;
            lVar = m13397a(new C4258a(i4, i3), false, -1, 1).m13384a();
            lVar4 = m13397a(new C4258a(i4, i2), false, -1, -1).m13384a();
        }
        int a2 = C4266a.m13116a((((lVar3.m12668a() + lVar4.m12668a()) + lVar2.m12668a()) + lVar.m12668a()) / 4.0f);
        int a3 = C4266a.m13116a((((lVar3.m12664b() + lVar4.m12664b()) + lVar2.m12664b()) + lVar.m12664b()) / 4.0f);
        try {
            ResultPoint[] a4 = new WhiteRectangleDetector(this.f23656b, 15, a2, a3).m13109a();
            lVar6 = a4[0];
            lVar5 = a4[1];
            lVar7 = a4[2];
            lVar8 = a4[3];
        } catch (NotFoundException unused2) {
            int i5 = a2 + 7;
            int i6 = a3 - 7;
            lVar6 = m13397a(new C4258a(i5, i6), false, 1, -1).m13384a();
            int i7 = a3 + 7;
            lVar5 = m13397a(new C4258a(i5, i7), false, 1, 1).m13384a();
            int i8 = a2 - 7;
            lVar7 = m13397a(new C4258a(i8, i7), false, -1, 1).m13384a();
            lVar8 = m13397a(new C4258a(i8, i6), false, -1, -1).m13384a();
        }
        return new C4258a(C4266a.m13116a((((lVar6.m12668a() + lVar8.m12668a()) + lVar5.m12668a()) + lVar7.m12668a()) / 4.0f), C4266a.m13116a((((lVar6.m12664b() + lVar8.m12664b()) + lVar5.m12664b()) + lVar7.m12664b()) / 4.0f));
    }

    /* renamed from: b */
    private ResultPoint[] m13386b(ResultPoint[] lVarArr) {
        return m13389a(lVarArr, this.f23660f * 2, m13385c());
    }

    /* renamed from: a */
    private BitMatrix m13396a(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4) throws NotFoundException {
        GridSampler a = GridSampler.m13059a();
        int c = m13385c();
        float f = c / 2.0f;
        int i = this.f23660f;
        float f2 = f - i;
        float f3 = f + i;
        return a.mo13058a(bVar, c, c, f2, f2, f3, f2, f3, f3, f2, f3, lVar.m12668a(), lVar.m12664b(), lVar2.m12668a(), lVar2.m12664b(), lVar3.m12668a(), lVar3.m12664b(), lVar4.m12668a(), lVar4.m12664b());
    }

    /* renamed from: a */
    private int m13393a(ResultPoint lVar, ResultPoint lVar2, int i) {
        float a = m13394a(lVar, lVar2);
        float f = a / i;
        float a2 = lVar.m12668a();
        float b = lVar.m12664b();
        float a3 = ((lVar2.m12668a() - lVar.m12668a()) * f) / a;
        float b2 = (f * (lVar2.m12664b() - lVar.m12664b())) / a;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f23656b.m13104a(C4266a.m13116a((f2 * a3) + a2), C4266a.m13116a((f2 * b2) + b))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    private boolean m13398a(C4258a aVar, C4258a aVar2, C4258a aVar3, C4258a aVar4) {
        C4258a aVar5 = new C4258a(aVar.m13383b() - 3, aVar.m13382c() + 3);
        C4258a aVar6 = new C4258a(aVar2.m13383b() - 3, aVar2.m13382c() - 3);
        C4258a aVar7 = new C4258a(aVar3.m13383b() + 3, aVar3.m13382c() - 3);
        C4258a aVar8 = new C4258a(aVar4.m13383b() + 3, aVar4.m13382c() + 3);
        int a = m13399a(aVar8, aVar5);
        return a != 0 && m13399a(aVar5, aVar6) == a && m13399a(aVar6, aVar7) == a && m13399a(aVar7, aVar8) == a;
    }

    /* renamed from: a */
    private int m13399a(C4258a aVar, C4258a aVar2) {
        float b = m13387b(aVar, aVar2);
        float b2 = (aVar2.m13383b() - aVar.m13383b()) / b;
        float c = (aVar2.m13382c() - aVar.m13382c()) / b;
        float b3 = aVar.m13383b();
        float c2 = aVar.m13382c();
        boolean a = this.f23656b.m13104a(aVar.m13383b(), aVar.m13382c());
        int ceil = (int) Math.ceil(b);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            b3 += b2;
            c2 += c;
            if (this.f23656b.m13104a(C4266a.m13116a(b3), C4266a.m13116a(c2)) != a) {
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
        return z == a ? 1 : -1;
    }

    /* renamed from: a */
    private C4258a m13397a(C4258a aVar, boolean z, int i, int i2) {
        int b = aVar.m13383b() + i;
        int c = aVar.m13382c();
        while (true) {
            c += i2;
            if (!m13402a(b, c) || this.f23656b.m13104a(b, c) != z) {
                break;
            }
            b += i;
        }
        int i3 = b - i;
        int i4 = c - i2;
        while (m13402a(i3, i4) && this.f23656b.m13104a(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (m13402a(i5, i4) && this.f23656b.m13104a(i5, i4) == z) {
            i4 += i2;
        }
        return new C4258a(i5, i4 - i2);
    }

    /* renamed from: a */
    private static ResultPoint[] m13389a(ResultPoint[] lVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float a = lVarArr[0].m12668a() - lVarArr[2].m12668a();
        float b = lVarArr[0].m12664b() - lVarArr[2].m12664b();
        float a2 = (lVarArr[0].m12668a() + lVarArr[2].m12668a()) / 2.0f;
        float b2 = (lVarArr[0].m12664b() + lVarArr[2].m12664b()) / 2.0f;
        float f2 = a * f;
        float f3 = b * f;
        ResultPoint lVar = new ResultPoint(a2 + f2, b2 + f3);
        ResultPoint lVar2 = new ResultPoint(a2 - f2, b2 - f3);
        float a3 = lVarArr[1].m12668a() - lVarArr[3].m12668a();
        float b3 = lVarArr[1].m12664b() - lVarArr[3].m12664b();
        float a4 = (lVarArr[1].m12668a() + lVarArr[3].m12668a()) / 2.0f;
        float b4 = (lVarArr[1].m12664b() + lVarArr[3].m12664b()) / 2.0f;
        float f4 = a3 * f;
        float f5 = f * b3;
        return new ResultPoint[]{lVar, new ResultPoint(a4 + f4, b4 + f5), lVar2, new ResultPoint(a4 - f4, b4 - f5)};
    }

    /* renamed from: a */
    private boolean m13402a(int i, int i2) {
        return i >= 0 && i < this.f23656b.m13087f() && i2 > 0 && i2 < this.f23656b.m13086g();
    }

    /* renamed from: a */
    private boolean m13395a(ResultPoint lVar) {
        return m13402a(C4266a.m13116a(lVar.m12668a()), C4266a.m13116a(lVar.m12664b()));
    }

    /* renamed from: b */
    private static float m13387b(C4258a aVar, C4258a aVar2) {
        return C4266a.m13114a(aVar.m13383b(), aVar.m13382c(), aVar2.m13383b(), aVar2.m13382c());
    }

    /* renamed from: a */
    private static float m13394a(ResultPoint lVar, ResultPoint lVar2) {
        return C4266a.m13115a(lVar.m12668a(), lVar.m12664b(), lVar2.m12668a(), lVar2.m12664b());
    }

    /* renamed from: c */
    private int m13385c() {
        if (this.f23657c) {
            return (this.f23658d * 4) + 11;
        }
        int i = this.f23658d;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Detector.java */
    /* renamed from: com.google.zxing.a.b.a$a */
    /* loaded from: classes.dex */
    public static final class C4258a {

        /* renamed from: a */
        private final int f23662a;

        /* renamed from: b */
        private final int f23663b;

        /* renamed from: a */
        ResultPoint m13384a() {
            return new ResultPoint(m13383b(), m13382c());
        }

        C4258a(int i, int i2) {
            this.f23662a = i;
            this.f23663b = i2;
        }

        /* renamed from: b */
        int m13383b() {
            return this.f23662a;
        }

        /* renamed from: c */
        int m13382c() {
            return this.f23663b;
        }

        public String toString() {
            return "<" + this.f23662a + ' ' + this.f23663b + Typography.greater;
        }
    }
}
