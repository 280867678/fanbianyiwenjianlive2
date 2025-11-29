package com.google.zxing.aztec.p221a;

import com.google.zxing.C7108l;
import com.google.zxing.NotFoundException;
import com.google.zxing.aztec.C7005a;
import com.google.zxing.common.AbstractC7067h;
import com.google.zxing.common.C7061b;
import com.google.zxing.common.p223a.C7058a;
import com.google.zxing.common.p223a.C7060c;
import com.google.zxing.common.reedsolomon.C7071a;
import com.google.zxing.common.reedsolomon.C7073c;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.smtt.utils.TbsLog;
import kotlin.text.C19749ac;

/* renamed from: com.google.zxing.aztec.a.a */
/* loaded from: classes4.dex */
public final class C7006a {

    /* renamed from: a */
    private static final int[] f23038a = {3808, 476, TXLiveConstants.PLAY_WARNING_VIDEO_DISCONTINUITY, 1799};

    /* renamed from: b */
    private final C7061b f23039b;

    /* renamed from: c */
    private boolean f23040c;

    /* renamed from: d */
    private int f23041d;

    /* renamed from: e */
    private int f23042e;

    /* renamed from: f */
    private int f23043f;

    /* renamed from: g */
    private int f23044g;

    public C7006a(C7061b bVar) {
        this.f23039b = bVar;
    }

    /* renamed from: a */
    public C7005a m47080a() throws NotFoundException {
        return m47069a(false);
    }

    /* renamed from: a */
    public C7005a m47069a(boolean z) throws NotFoundException {
        C7108l[] a = m47077a(m47065b());
        if (z) {
            C7108l lVar = a[0];
            a[0] = a[2];
            a[2] = lVar;
        }
        m47067a(a);
        C7061b bVar = this.f23039b;
        int i = this.f23044g;
        return new C7005a(m47073a(bVar, a[i % 4], a[(i + 1) % 4], a[(i + 2) % 4], a[(i + 3) % 4]), m47063b(a), this.f23040c, this.f23042e, this.f23041d);
    }

    /* renamed from: a */
    private void m47067a(C7108l[] lVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!m47072a(lVarArr[0]) || !m47072a(lVarArr[1]) || !m47072a(lVarArr[2]) || !m47072a(lVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.f23043f * 2;
        int[] iArr = {m47070a(lVarArr[0], lVarArr[1], i), m47070a(lVarArr[1], lVarArr[2], i), m47070a(lVarArr[2], lVarArr[3], i), m47070a(lVarArr[3], lVarArr[0], i)};
        this.f23044g = m47068a(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f23044g + i2) % 4];
            if (this.f23040c) {
                j2 = j3 << 7;
                j = (i3 >> 1) & 127;
            } else {
                j2 = j3 << 10;
                j = ((i3 >> 2) & TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE) + ((i3 >> 1) & 31);
            }
            j3 = j2 + j;
        }
        int a = m47078a(j3, this.f23040c);
        if (this.f23040c) {
            this.f23041d = (a >> 6) + 1;
            this.f23042e = (a & 63) + 1;
            return;
        }
        this.f23041d = (a >> 11) + 1;
        this.f23042e = (a & 2047) + 1;
    }

    /* renamed from: a */
    private static int m47068a(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(f23038a[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    private static int m47078a(long j, boolean z) throws NotFoundException {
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
            new C7073c(C7071a.f23272d).m46706a(iArr, i3);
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
    private C7108l[] m47077a(C7007a aVar) throws NotFoundException {
        this.f23043f = 1;
        C7007a aVar2 = aVar;
        C7007a aVar3 = aVar2;
        C7007a aVar4 = aVar3;
        C7007a aVar5 = aVar4;
        boolean z = true;
        while (this.f23043f < 9) {
            C7007a a = m47074a(aVar2, z, 1, -1);
            C7007a a2 = m47074a(aVar3, z, 1, 1);
            C7007a a3 = m47074a(aVar4, z, -1, 1);
            C7007a a4 = m47074a(aVar5, z, -1, -1);
            if (this.f23043f > 2) {
                double b = (m47064b(a4, a) * this.f23043f) / (m47064b(aVar5, aVar2) * (this.f23043f + 2));
                if (b < 0.75d || b > 1.25d || !m47075a(a, a2, a3, a4)) {
                    break;
                }
            }
            z = !z;
            this.f23043f++;
            aVar5 = a4;
            aVar2 = a;
            aVar3 = a2;
            aVar4 = a3;
        }
        int i = this.f23043f;
        if (i == 5 || i == 7) {
            this.f23040c = this.f23043f == 5;
            C7108l[] lVarArr = {new C7108l(aVar2.m47060b() + 0.5f, aVar2.m47059c() - 0.5f), new C7108l(aVar3.m47060b() + 0.5f, aVar3.m47059c() + 0.5f), new C7108l(aVar4.m47060b() - 0.5f, aVar4.m47059c() + 0.5f), new C7108l(aVar5.m47060b() - 0.5f, aVar5.m47059c() - 0.5f)};
            int i2 = this.f23043f;
            return m47066a(lVarArr, (i2 * 2) - 3, i2 * 2);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: b */
    private C7007a m47065b() {
        C7108l lVar;
        C7108l lVar2;
        C7108l lVar3;
        C7108l lVar4;
        C7108l lVar5;
        C7108l lVar6;
        C7108l lVar7;
        C7108l lVar8;
        try {
            C7108l[] a = new C7060c(this.f23039b).m46798a();
            lVar3 = a[0];
            lVar2 = a[1];
            lVar = a[2];
            lVar4 = a[3];
        } catch (NotFoundException unused) {
            int f = this.f23039b.m46776f() / 2;
            int g = this.f23039b.m46775g() / 2;
            int i = f + 7;
            int i2 = g - 7;
            lVar3 = m47074a(new C7007a(i, i2), false, 1, -1).m47061a();
            int i3 = g + 7;
            lVar2 = m47074a(new C7007a(i, i3), false, 1, 1).m47061a();
            int i4 = f - 7;
            lVar = m47074a(new C7007a(i4, i3), false, -1, 1).m47061a();
            lVar4 = m47074a(new C7007a(i4, i2), false, -1, -1).m47061a();
        }
        int a2 = C7058a.m46805a((((lVar3.m46545a() + lVar4.m46545a()) + lVar2.m46545a()) + lVar.m46545a()) / 4.0f);
        int a3 = C7058a.m46805a((((lVar3.m46541b() + lVar4.m46541b()) + lVar2.m46541b()) + lVar.m46541b()) / 4.0f);
        try {
            C7108l[] a4 = new C7060c(this.f23039b, 15, a2, a3).m46798a();
            lVar6 = a4[0];
            lVar5 = a4[1];
            lVar7 = a4[2];
            lVar8 = a4[3];
        } catch (NotFoundException unused2) {
            int i5 = a2 + 7;
            int i6 = a3 - 7;
            lVar6 = m47074a(new C7007a(i5, i6), false, 1, -1).m47061a();
            int i7 = a3 + 7;
            lVar5 = m47074a(new C7007a(i5, i7), false, 1, 1).m47061a();
            int i8 = a2 - 7;
            lVar7 = m47074a(new C7007a(i8, i7), false, -1, 1).m47061a();
            lVar8 = m47074a(new C7007a(i8, i6), false, -1, -1).m47061a();
        }
        return new C7007a(C7058a.m46805a((((lVar6.m46545a() + lVar8.m46545a()) + lVar5.m46545a()) + lVar7.m46545a()) / 4.0f), C7058a.m46805a((((lVar6.m46541b() + lVar8.m46541b()) + lVar5.m46541b()) + lVar7.m46541b()) / 4.0f));
    }

    /* renamed from: b */
    private C7108l[] m47063b(C7108l[] lVarArr) {
        return m47066a(lVarArr, this.f23043f * 2, m47062c());
    }

    /* renamed from: a */
    private C7061b m47073a(C7061b bVar, C7108l lVar, C7108l lVar2, C7108l lVar3, C7108l lVar4) throws NotFoundException {
        AbstractC7067h a = AbstractC7067h.m46748a();
        int c = m47062c();
        float f = c / 2.0f;
        int i = this.f23043f;
        float f2 = f - i;
        float f3 = f + i;
        return a.mo46747a(bVar, c, c, f2, f2, f3, f2, f3, f3, f2, f3, lVar.m46545a(), lVar.m46541b(), lVar2.m46545a(), lVar2.m46541b(), lVar3.m46545a(), lVar3.m46541b(), lVar4.m46545a(), lVar4.m46541b());
    }

    /* renamed from: a */
    private int m47070a(C7108l lVar, C7108l lVar2, int i) {
        float a = m47071a(lVar, lVar2);
        float f = a / i;
        float a2 = lVar.m46545a();
        float b = lVar.m46541b();
        float a3 = ((lVar2.m46545a() - lVar.m46545a()) * f) / a;
        float b2 = (f * (lVar2.m46541b() - lVar.m46541b())) / a;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f23039b.m46793a(C7058a.m46805a((f2 * a3) + a2), C7058a.m46805a((f2 * b2) + b))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    /* renamed from: a */
    private boolean m47075a(C7007a aVar, C7007a aVar2, C7007a aVar3, C7007a aVar4) {
        C7007a aVar5 = new C7007a(aVar.m47060b() - 3, aVar.m47059c() + 3);
        C7007a aVar6 = new C7007a(aVar2.m47060b() - 3, aVar2.m47059c() - 3);
        C7007a aVar7 = new C7007a(aVar3.m47060b() + 3, aVar3.m47059c() - 3);
        C7007a aVar8 = new C7007a(aVar4.m47060b() + 3, aVar4.m47059c() + 3);
        int a = m47076a(aVar8, aVar5);
        return a != 0 && m47076a(aVar5, aVar6) == a && m47076a(aVar6, aVar7) == a && m47076a(aVar7, aVar8) == a;
    }

    /* renamed from: a */
    private int m47076a(C7007a aVar, C7007a aVar2) {
        float b = m47064b(aVar, aVar2);
        float b2 = (aVar2.m47060b() - aVar.m47060b()) / b;
        float c = (aVar2.m47059c() - aVar.m47059c()) / b;
        float b3 = aVar.m47060b();
        float c2 = aVar.m47059c();
        boolean a = this.f23039b.m46793a(aVar.m47060b(), aVar.m47059c());
        int ceil = (int) Math.ceil(b);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            b3 += b2;
            c2 += c;
            if (this.f23039b.m46793a(C7058a.m46805a(b3), C7058a.m46805a(c2)) != a) {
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
    private C7007a m47074a(C7007a aVar, boolean z, int i, int i2) {
        int b = aVar.m47060b() + i;
        int c = aVar.m47059c();
        while (true) {
            c += i2;
            if (!m47079a(b, c) || this.f23039b.m46793a(b, c) != z) {
                break;
            }
            b += i;
        }
        int i3 = b - i;
        int i4 = c - i2;
        while (m47079a(i3, i4) && this.f23039b.m46793a(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (m47079a(i5, i4) && this.f23039b.m46793a(i5, i4) == z) {
            i4 += i2;
        }
        return new C7007a(i5, i4 - i2);
    }

    /* renamed from: a */
    private static C7108l[] m47066a(C7108l[] lVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float a = lVarArr[0].m46545a() - lVarArr[2].m46545a();
        float b = lVarArr[0].m46541b() - lVarArr[2].m46541b();
        float a2 = (lVarArr[0].m46545a() + lVarArr[2].m46545a()) / 2.0f;
        float b2 = (lVarArr[0].m46541b() + lVarArr[2].m46541b()) / 2.0f;
        float f2 = a * f;
        float f3 = b * f;
        C7108l lVar = new C7108l(a2 + f2, b2 + f3);
        C7108l lVar2 = new C7108l(a2 - f2, b2 - f3);
        float a3 = lVarArr[1].m46545a() - lVarArr[3].m46545a();
        float b3 = lVarArr[1].m46541b() - lVarArr[3].m46541b();
        float a4 = (lVarArr[1].m46545a() + lVarArr[3].m46545a()) / 2.0f;
        float b4 = (lVarArr[1].m46541b() + lVarArr[3].m46541b()) / 2.0f;
        float f4 = a3 * f;
        float f5 = f * b3;
        return new C7108l[]{lVar, new C7108l(a4 + f4, b4 + f5), lVar2, new C7108l(a4 - f4, b4 - f5)};
    }

    /* renamed from: a */
    private boolean m47079a(int i, int i2) {
        return i >= 0 && i < this.f23039b.m46776f() && i2 > 0 && i2 < this.f23039b.m46775g();
    }

    /* renamed from: a */
    private boolean m47072a(C7108l lVar) {
        return m47079a(C7058a.m46805a(lVar.m46545a()), C7058a.m46805a(lVar.m46541b()));
    }

    /* renamed from: b */
    private static float m47064b(C7007a aVar, C7007a aVar2) {
        return C7058a.m46803a(aVar.m47060b(), aVar.m47059c(), aVar2.m47060b(), aVar2.m47059c());
    }

    /* renamed from: a */
    private static float m47071a(C7108l lVar, C7108l lVar2) {
        return C7058a.m46804a(lVar.m46545a(), lVar.m46541b(), lVar2.m46545a(), lVar2.m46541b());
    }

    /* renamed from: c */
    private int m47062c() {
        if (this.f23040c) {
            return (this.f23041d * 4) + 11;
        }
        int i = this.f23041d;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.zxing.aztec.a.a$a */
    /* loaded from: classes4.dex */
    public static final class C7007a {

        /* renamed from: a */
        private final int f23045a;

        /* renamed from: b */
        private final int f23046b;

        /* renamed from: a */
        C7108l m47061a() {
            return new C7108l(m47060b(), m47059c());
        }

        C7007a(int i, int i2) {
            this.f23045a = i;
            this.f23046b = i2;
        }

        /* renamed from: b */
        int m47060b() {
            return this.f23045a;
        }

        /* renamed from: c */
        int m47059c() {
            return this.f23046b;
        }

        public String toString() {
            return "<" + this.f23045a + ' ' + this.f23046b + C19749ac.f60355e;
        }
    }
}
