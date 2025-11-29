package com.google.zxing.p243a.p245b;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.GridSampler;
import com.google.zxing.common.p252a.C4629a;
import com.google.zxing.common.p252a.WhiteRectangleDetector;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.p243a.AztecDetectorResult;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.C7427n;

/* renamed from: com.google.zxing.a.b.a */
/* loaded from: classes2.dex */
public final class Detector {

    /* renamed from: a */
    private static final int[] f25681a = {3808, 476, 2107, 1799};

    /* renamed from: b */
    private final BitMatrix f25682b;

    /* renamed from: c */
    private boolean f25683c;

    /* renamed from: d */
    private int f25684d;

    /* renamed from: e */
    private int f25685e;

    /* renamed from: f */
    private int f25686f;

    /* renamed from: g */
    private int f25687g;

    public Detector(BitMatrix bVar) {
        this.f25682b = bVar;
    }

    /* renamed from: a */
    public AztecDetectorResult m15988a() throws NotFoundException {
        return m15977a(false);
    }

    /* renamed from: a */
    public AztecDetectorResult m15977a(boolean z) throws NotFoundException {
        ResultPoint[] a = m15985a(m15973b());
        if (z) {
            ResultPoint lVar = a[0];
            a[0] = a[2];
            a[2] = lVar;
        }
        m15975a(a);
        BitMatrix bVar = this.f25682b;
        int i = this.f25687g;
        return new AztecDetectorResult(m15981a(bVar, a[i % 4], a[(i + 1) % 4], a[(i + 2) % 4], a[(i + 3) % 4]), m15971b(a), this.f25683c, this.f25685e, this.f25684d);
    }

    /* renamed from: a */
    private void m15975a(ResultPoint[] lVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!m15980a(lVarArr[0]) || !m15980a(lVarArr[1]) || !m15980a(lVarArr[2]) || !m15980a(lVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.f25686f * 2;
        int[] iArr = {m15978a(lVarArr[0], lVarArr[1], i), m15978a(lVarArr[1], lVarArr[2], i), m15978a(lVarArr[2], lVarArr[3], i), m15978a(lVarArr[3], lVarArr[0], i)};
        this.f25687g = m15976a(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f25687g + i2) % 4];
            if (this.f25683c) {
                j2 = j3 << 7;
                j = (i3 >> 1) & C7427n.f36217c;
            } else {
                j2 = j3 << 10;
                j = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j2 + j;
        }
        int a = m15986a(j3, this.f25683c);
        if (this.f25683c) {
            this.f25684d = (a >> 6) + 1;
            this.f25685e = (a & 63) + 1;
            return;
        }
        this.f25684d = (a >> 11) + 1;
        this.f25685e = (a & 2047) + 1;
    }

    /* renamed from: a */
    private static int m15976a(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f25681a[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static int m15986a(long j, boolean z) throws NotFoundException {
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
            new ReedSolomonDecoder(GenericGF.f25944d).m15602a(iArr, i3);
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
    private ResultPoint[] m15985a(C4621a aVar) throws NotFoundException {
        this.f25686f = 1;
        C4621a aVar2 = aVar;
        C4621a aVar3 = aVar2;
        C4621a aVar4 = aVar3;
        C4621a aVar5 = aVar4;
        boolean z = true;
        while (this.f25686f < 9) {
            C4621a a = m15982a(aVar2, z, 1, -1);
            C4621a a2 = m15982a(aVar3, z, 1, 1);
            C4621a a3 = m15982a(aVar4, z, -1, 1);
            C4621a a4 = m15982a(aVar5, z, -1, -1);
            if (this.f25686f > 2) {
                double b = (m15972b(a4, a) * this.f25686f) / (m15972b(aVar5, aVar2) * (this.f25686f + 2));
                if (b < 0.75d || b > 1.25d || !m15983a(a, a2, a3, a4)) {
                    break;
                }
            }
            z = !z;
            this.f25686f++;
            aVar5 = a4;
            aVar2 = a;
            aVar3 = a2;
            aVar4 = a3;
        }
        int i = this.f25686f;
        if (i == 5 || i == 7) {
            this.f25683c = this.f25686f == 5;
            ResultPoint[] lVarArr = {new ResultPoint(aVar2.m15968b() + 0.5f, aVar2.m15967c() - 0.5f), new ResultPoint(aVar3.m15968b() + 0.5f, aVar3.m15967c() + 0.5f), new ResultPoint(aVar4.m15968b() - 0.5f, aVar4.m15967c() + 0.5f), new ResultPoint(aVar5.m15968b() - 0.5f, aVar5.m15967c() - 0.5f)};
            int i2 = this.f25686f;
            return m15974a(lVarArr, (i2 * 2) - 3, i2 * 2);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private C4621a m15973b() {
        ResultPoint lVar;
        ResultPoint lVar2;
        ResultPoint lVar3;
        ResultPoint lVar4;
        ResultPoint lVar5;
        ResultPoint lVar6;
        ResultPoint lVar7;
        ResultPoint lVar8;
        try {
            ResultPoint[] a = new WhiteRectangleDetector(this.f25682b).m15694a();
            lVar3 = a[0];
            lVar2 = a[1];
            lVar = a[2];
            lVar4 = a[3];
        } catch (NotFoundException unused) {
            int f = this.f25682b.m15672f() / 2;
            int g = this.f25682b.m15671g() / 2;
            int i = f + 7;
            int i2 = g - 7;
            lVar3 = m15982a(new C4621a(i, i2), false, 1, -1).m15969a();
            int i3 = g + 7;
            lVar2 = m15982a(new C4621a(i, i3), false, 1, 1).m15969a();
            int i4 = f - 7;
            lVar = m15982a(new C4621a(i4, i3), false, -1, 1).m15969a();
            lVar4 = m15982a(new C4621a(i4, i2), false, -1, -1).m15969a();
        }
        int a2 = C4629a.m15701a((((lVar3.m15253a() + lVar4.m15253a()) + lVar2.m15253a()) + lVar.m15253a()) / 4.0f);
        int a3 = C4629a.m15701a((((lVar3.m15249b() + lVar4.m15249b()) + lVar2.m15249b()) + lVar.m15249b()) / 4.0f);
        try {
            ResultPoint[] a4 = new WhiteRectangleDetector(this.f25682b, 15, a2, a3).m15694a();
            lVar6 = a4[0];
            lVar5 = a4[1];
            lVar7 = a4[2];
            lVar8 = a4[3];
        } catch (NotFoundException unused2) {
            int i5 = a2 + 7;
            int i6 = a3 - 7;
            lVar6 = m15982a(new C4621a(i5, i6), false, 1, -1).m15969a();
            int i7 = a3 + 7;
            lVar5 = m15982a(new C4621a(i5, i7), false, 1, 1).m15969a();
            int i8 = a2 - 7;
            lVar7 = m15982a(new C4621a(i8, i7), false, -1, 1).m15969a();
            lVar8 = m15982a(new C4621a(i8, i6), false, -1, -1).m15969a();
        }
        return new C4621a(C4629a.m15701a((((lVar6.m15253a() + lVar8.m15253a()) + lVar5.m15253a()) + lVar7.m15253a()) / 4.0f), C4629a.m15701a((((lVar6.m15249b() + lVar8.m15249b()) + lVar5.m15249b()) + lVar7.m15249b()) / 4.0f));
    }

    /* renamed from: b */
    private ResultPoint[] m15971b(ResultPoint[] lVarArr) {
        return m15974a(lVarArr, this.f25686f * 2, m15970c());
    }

    /* renamed from: a */
    private BitMatrix m15981a(BitMatrix bVar, ResultPoint lVar, ResultPoint lVar2, ResultPoint lVar3, ResultPoint lVar4) throws NotFoundException {
        GridSampler a = GridSampler.m15644a();
        int c = m15970c();
        float f = c / 2.0f;
        int i = this.f25686f;
        float f2 = f - i;
        float f3 = f + i;
        return a.mo15643a(bVar, c, c, f2, f2, f3, f2, f3, f3, f2, f3, lVar.m15253a(), lVar.m15249b(), lVar2.m15253a(), lVar2.m15249b(), lVar3.m15253a(), lVar3.m15249b(), lVar4.m15253a(), lVar4.m15249b());
    }

    /* renamed from: a */
    private int m15978a(ResultPoint lVar, ResultPoint lVar2, int i) {
        float a = m15979a(lVar, lVar2);
        float f = a / i;
        float a2 = lVar.m15253a();
        float b = lVar.m15249b();
        float a3 = ((lVar2.m15253a() - lVar.m15253a()) * f) / a;
        float b2 = (f * (lVar2.m15249b() - lVar.m15249b())) / a;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f25682b.m15689a(C4629a.m15701a((f2 * a3) + a2), C4629a.m15701a((f2 * b2) + b))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    private boolean m15983a(C4621a aVar, C4621a aVar2, C4621a aVar3, C4621a aVar4) {
        C4621a aVar5 = new C4621a(aVar.m15968b() - 3, aVar.m15967c() + 3);
        C4621a aVar6 = new C4621a(aVar2.m15968b() - 3, aVar2.m15967c() - 3);
        C4621a aVar7 = new C4621a(aVar3.m15968b() + 3, aVar3.m15967c() - 3);
        C4621a aVar8 = new C4621a(aVar4.m15968b() + 3, aVar4.m15967c() + 3);
        int a = m15984a(aVar8, aVar5);
        return a != 0 && m15984a(aVar5, aVar6) == a && m15984a(aVar6, aVar7) == a && m15984a(aVar7, aVar8) == a;
    }

    /* renamed from: a */
    private int m15984a(C4621a aVar, C4621a aVar2) {
        float b = m15972b(aVar, aVar2);
        float b2 = (aVar2.m15968b() - aVar.m15968b()) / b;
        float c = (aVar2.m15967c() - aVar.m15967c()) / b;
        float b3 = aVar.m15968b();
        float c2 = aVar.m15967c();
        boolean a = this.f25682b.m15689a(aVar.m15968b(), aVar.m15967c());
        int ceil = (int) Math.ceil(b);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            b3 += b2;
            c2 += c;
            if (this.f25682b.m15689a(C4629a.m15701a(b3), C4629a.m15701a(c2)) != a) {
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
    private C4621a m15982a(C4621a aVar, boolean z, int i, int i2) {
        int b = aVar.m15968b() + i;
        int c = aVar.m15967c();
        while (true) {
            c += i2;
            if (!m15987a(b, c) || this.f25682b.m15689a(b, c) != z) {
                break;
            }
            b += i;
        }
        int i3 = b - i;
        int i4 = c - i2;
        while (m15987a(i3, i4) && this.f25682b.m15689a(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (m15987a(i5, i4) && this.f25682b.m15689a(i5, i4) == z) {
            i4 += i2;
        }
        return new C4621a(i5, i4 - i2);
    }

    /* renamed from: a */
    private static ResultPoint[] m15974a(ResultPoint[] lVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float a = lVarArr[0].m15253a() - lVarArr[2].m15253a();
        float b = lVarArr[0].m15249b() - lVarArr[2].m15249b();
        float a2 = (lVarArr[0].m15253a() + lVarArr[2].m15253a()) / 2.0f;
        float b2 = (lVarArr[0].m15249b() + lVarArr[2].m15249b()) / 2.0f;
        float f2 = a * f;
        float f3 = b * f;
        ResultPoint lVar = new ResultPoint(a2 + f2, b2 + f3);
        ResultPoint lVar2 = new ResultPoint(a2 - f2, b2 - f3);
        float a3 = lVarArr[1].m15253a() - lVarArr[3].m15253a();
        float b3 = lVarArr[1].m15249b() - lVarArr[3].m15249b();
        float a4 = (lVarArr[1].m15253a() + lVarArr[3].m15253a()) / 2.0f;
        float b4 = (lVarArr[1].m15249b() + lVarArr[3].m15249b()) / 2.0f;
        float f4 = a3 * f;
        float f5 = f * b3;
        return new ResultPoint[]{lVar, new ResultPoint(a4 + f4, b4 + f5), lVar2, new ResultPoint(a4 - f4, b4 - f5)};
    }

    /* renamed from: a */
    private boolean m15987a(int i, int i2) {
        return i >= 0 && i < this.f25682b.m15672f() && i2 > 0 && i2 < this.f25682b.m15671g();
    }

    /* renamed from: a */
    private boolean m15980a(ResultPoint lVar) {
        return m15987a(C4629a.m15701a(lVar.m15253a()), C4629a.m15701a(lVar.m15249b()));
    }

    /* renamed from: b */
    private static float m15972b(C4621a aVar, C4621a aVar2) {
        return C4629a.m15699a(aVar.m15968b(), aVar.m15967c(), aVar2.m15968b(), aVar2.m15967c());
    }

    /* renamed from: a */
    private static float m15979a(ResultPoint lVar, ResultPoint lVar2) {
        return C4629a.m15700a(lVar.m15253a(), lVar.m15249b(), lVar2.m15253a(), lVar2.m15249b());
    }

    /* renamed from: c */
    private int m15970c() {
        if (this.f25683c) {
            return (this.f25684d * 4) + 11;
        }
        int i = this.f25684d;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Detector.java */
    /* renamed from: com.google.zxing.a.b.a$a */
    /* loaded from: classes2.dex */
    public static final class C4621a {

        /* renamed from: a */
        private final int f25688a;

        /* renamed from: b */
        private final int f25689b;

        /* renamed from: a */
        ResultPoint m15969a() {
            return new ResultPoint(m15968b(), m15967c());
        }

        C4621a(int i, int i2) {
            this.f25688a = i;
            this.f25689b = i2;
        }

        /* renamed from: b */
        int m15968b() {
            return this.f25688a;
        }

        /* renamed from: c */
        int m15967c() {
            return this.f25689b;
        }

        public String toString() {
            return "<" + this.f25688a + ' ' + this.f25689b + Typography.greater;
        }
    }
}
