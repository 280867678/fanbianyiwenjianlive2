package e.j.b.n.d;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.tencent.smtt.utils.TbsLog;
import e.j.b.k;
import e.j.b.o.b;
import e.j.b.o.h;
import e.j.b.o.m.c;

/* compiled from: Detector.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f11022g = {3808, 476, 2107, 1799};

    /* renamed from: a  reason: collision with root package name */
    public final b f11023a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f11024b;

    /* renamed from: c  reason: collision with root package name */
    public int f11025c;

    /* renamed from: d  reason: collision with root package name */
    public int f11026d;

    /* renamed from: e  reason: collision with root package name */
    public int f11027e;

    /* renamed from: f  reason: collision with root package name */
    public int f11028f;

    /* compiled from: Detector.java */
    /* renamed from: e.j.b.n.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0110a {

        /* renamed from: a  reason: collision with root package name */
        public final int f11029a;

        /* renamed from: b  reason: collision with root package name */
        public final int f11030b;

        public C0110a(int i2, int i3) {
            this.f11029a = i2;
            this.f11030b = i3;
        }

        public int a() {
            return this.f11029a;
        }

        public int b() {
            return this.f11030b;
        }

        public k c() {
            return new k(a(), b());
        }

        public String toString() {
            return "<" + this.f11029a + ' ' + this.f11030b + '>';
        }
    }

    public a(b bVar) {
        this.f11023a = bVar;
    }

    public e.j.b.n.a a(boolean z) throws NotFoundException {
        k[] a2 = a(b());
        if (z) {
            k kVar = a2[0];
            a2[0] = a2[2];
            a2[2] = kVar;
        }
        a(a2);
        b bVar = this.f11023a;
        int i2 = this.f11028f;
        return new e.j.b.n.a(a(bVar, a2[i2 % 4], a2[(i2 + 1) % 4], a2[(i2 + 2) % 4], a2[(i2 + 3) % 4]), b(a2), this.f11024b, this.f11026d, this.f11025c);
    }

    public final C0110a b() {
        k kVar;
        k kVar2;
        k kVar3;
        k kVar4;
        k kVar5;
        k kVar6;
        k kVar7;
        k kVar8;
        try {
            k[] a2 = new e.j.b.o.l.b(this.f11023a).a();
            kVar3 = a2[0];
            kVar2 = a2[1];
            kVar = a2[2];
            kVar4 = a2[3];
        } catch (NotFoundException unused) {
            int f2 = this.f11023a.f() / 2;
            int d2 = this.f11023a.d() / 2;
            int i2 = f2 + 7;
            int i3 = d2 - 7;
            kVar3 = a(new C0110a(i2, i3), false, 1, -1).c();
            int i4 = d2 + 7;
            kVar2 = a(new C0110a(i2, i4), false, 1, 1).c();
            int i5 = f2 - 7;
            kVar = a(new C0110a(i5, i4), false, -1, 1).c();
            kVar4 = a(new C0110a(i5, i3), false, -1, -1).c();
        }
        int a3 = e.j.b.o.l.a.a((((kVar3.a() + kVar4.a()) + kVar2.a()) + kVar.a()) / 4.0f);
        int a4 = e.j.b.o.l.a.a((((kVar3.b() + kVar4.b()) + kVar2.b()) + kVar.b()) / 4.0f);
        try {
            k[] a5 = new e.j.b.o.l.b(this.f11023a, 15, a3, a4).a();
            kVar6 = a5[0];
            kVar5 = a5[1];
            kVar7 = a5[2];
            kVar8 = a5[3];
        } catch (NotFoundException unused2) {
            int i6 = a3 + 7;
            int i7 = a4 - 7;
            kVar6 = a(new C0110a(i6, i7), false, 1, -1).c();
            int i8 = a4 + 7;
            kVar5 = a(new C0110a(i6, i8), false, 1, 1).c();
            int i9 = a3 - 7;
            kVar7 = a(new C0110a(i9, i8), false, -1, 1).c();
            kVar8 = a(new C0110a(i9, i7), false, -1, -1).c();
        }
        return new C0110a(e.j.b.o.l.a.a((((kVar6.a() + kVar8.a()) + kVar5.a()) + kVar7.a()) / 4.0f), e.j.b.o.l.a.a((((kVar6.b() + kVar8.b()) + kVar5.b()) + kVar7.b()) / 4.0f));
    }

    public final void a(k[] kVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!a(kVarArr[0]) || !a(kVarArr[1]) || !a(kVarArr[2]) || !a(kVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i2 = this.f11027e * 2;
        int[] iArr = {a(kVarArr[0], kVarArr[1], i2), a(kVarArr[1], kVarArr[2], i2), a(kVarArr[2], kVarArr[3], i2), a(kVarArr[3], kVarArr[0], i2)};
        this.f11028f = a(iArr, i2);
        long j3 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = iArr[(this.f11028f + i3) % 4];
            if (this.f11024b) {
                j2 = j3 << 7;
                j = (i4 >> 1) & 127;
            } else {
                j2 = j3 << 10;
                j = ((i4 >> 2) & TbsLog.TBSLOG_CODE_SDK_UNAVAIL_X5CORE) + ((i4 >> 1) & 31);
            }
            j3 = j2 + j;
        }
        int a2 = a(j3, this.f11024b);
        if (this.f11024b) {
            this.f11025c = (a2 >> 6) + 1;
            this.f11026d = (a2 & 63) + 1;
            return;
        }
        this.f11025c = (a2 >> 11) + 1;
        this.f11026d = (a2 & 2047) + 1;
    }

    public final k[] b(k[] kVarArr) {
        return a(kVarArr, this.f11027e * 2, a());
    }

    public static float b(C0110a aVar, C0110a aVar2) {
        return e.j.b.o.l.a.a(aVar.a(), aVar.b(), aVar2.a(), aVar2.b());
    }

    public static int a(int[] iArr, int i2) throws NotFoundException {
        int i3 = 0;
        for (int i4 : iArr) {
            i3 = (i3 << 3) + ((i4 >> (i2 - 2)) << 1) + (i4 & 1);
        }
        int i5 = ((i3 & 1) << 11) + (i3 >> 1);
        for (int i6 = 0; i6 < 4; i6++) {
            if (Integer.bitCount(f11022g[i6] ^ i5) <= 2) {
                return i6;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int a(long j, boolean z) throws NotFoundException {
        int i2;
        int i3;
        if (z) {
            i2 = 7;
            i3 = 2;
        } else {
            i2 = 10;
            i3 = 4;
        }
        int i4 = i2 - i3;
        int[] iArr = new int[i2];
        for (int i5 = i2 - 1; i5 >= 0; i5--) {
            iArr[i5] = ((int) j) & 15;
            j >>= 4;
        }
        try {
            new c(e.j.b.o.m.a.k).a(iArr, i4);
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                i6 = (i6 << 4) + iArr[i7];
            }
            return i6;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    public final k[] a(C0110a aVar) throws NotFoundException {
        this.f11027e = 1;
        C0110a aVar2 = aVar;
        C0110a aVar3 = aVar2;
        C0110a aVar4 = aVar3;
        C0110a aVar5 = aVar4;
        boolean z = true;
        while (this.f11027e < 9) {
            C0110a a2 = a(aVar2, z, 1, -1);
            C0110a a3 = a(aVar3, z, 1, 1);
            C0110a a4 = a(aVar4, z, -1, 1);
            C0110a a5 = a(aVar5, z, -1, -1);
            if (this.f11027e > 2) {
                double b2 = (b(a5, a2) * this.f11027e) / (b(aVar5, aVar2) * (this.f11027e + 2));
                if (b2 < 0.75d || b2 > 1.25d || !a(a2, a3, a4, a5)) {
                    break;
                }
            }
            z = !z;
            this.f11027e++;
            aVar5 = a5;
            aVar2 = a2;
            aVar3 = a3;
            aVar4 = a4;
        }
        int i2 = this.f11027e;
        if (i2 == 5 || i2 == 7) {
            this.f11024b = this.f11027e == 5;
            k[] kVarArr = {new k(aVar2.a() + 0.5f, aVar2.b() - 0.5f), new k(aVar3.a() + 0.5f, aVar3.b() + 0.5f), new k(aVar4.a() - 0.5f, aVar4.b() + 0.5f), new k(aVar5.a() - 0.5f, aVar5.b() - 0.5f)};
            int i3 = this.f11027e;
            return a(kVarArr, (i3 * 2) - 3, i3 * 2);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final b a(b bVar, k kVar, k kVar2, k kVar3, k kVar4) throws NotFoundException {
        h a2 = h.a();
        int a3 = a();
        float f2 = a3 / 2.0f;
        int i2 = this.f11027e;
        float f3 = f2 - i2;
        float f4 = f2 + i2;
        return a2.a(bVar, a3, a3, f3, f3, f4, f3, f4, f4, f3, f4, kVar.a(), kVar.b(), kVar2.a(), kVar2.b(), kVar3.a(), kVar3.b(), kVar4.a(), kVar4.b());
    }

    public final int a(k kVar, k kVar2, int i2) {
        float a2 = a(kVar, kVar2);
        float f2 = a2 / i2;
        float a3 = kVar.a();
        float b2 = kVar.b();
        float a4 = ((kVar2.a() - kVar.a()) * f2) / a2;
        float b3 = (f2 * (kVar2.b() - kVar.b())) / a2;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            float f3 = i4;
            if (this.f11023a.b(e.j.b.o.l.a.a((f3 * a4) + a3), e.j.b.o.l.a.a((f3 * b3) + b2))) {
                i3 |= 1 << ((i2 - i4) - 1);
            }
        }
        return i3;
    }

    public final boolean a(C0110a aVar, C0110a aVar2, C0110a aVar3, C0110a aVar4) {
        C0110a aVar5 = new C0110a(aVar.a() - 3, aVar.b() + 3);
        C0110a aVar6 = new C0110a(aVar2.a() - 3, aVar2.b() - 3);
        C0110a aVar7 = new C0110a(aVar3.a() + 3, aVar3.b() - 3);
        C0110a aVar8 = new C0110a(aVar4.a() + 3, aVar4.b() + 3);
        int a2 = a(aVar8, aVar5);
        return a2 != 0 && a(aVar5, aVar6) == a2 && a(aVar6, aVar7) == a2 && a(aVar7, aVar8) == a2;
    }

    public final int a(C0110a aVar, C0110a aVar2) {
        float b2 = b(aVar, aVar2);
        float a2 = (aVar2.a() - aVar.a()) / b2;
        float b3 = (aVar2.b() - aVar.b()) / b2;
        float a3 = aVar.a();
        float b4 = aVar.b();
        boolean b5 = this.f11023a.b(aVar.a(), aVar.b());
        int ceil = (int) Math.ceil(b2);
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < ceil; i3++) {
            a3 += a2;
            b4 += b3;
            if (this.f11023a.b(e.j.b.o.l.a.a(a3), e.j.b.o.l.a.a(b4)) != b5) {
                i2++;
            }
        }
        float f2 = i2 / b2;
        if (f2 > 0.1f && f2 < 0.9f) {
            return 0;
        }
        if (f2 <= 0.1f) {
            z = true;
        }
        return z == b5 ? 1 : -1;
    }

    public final C0110a a(C0110a aVar, boolean z, int i2, int i3) {
        int a2 = aVar.a() + i2;
        int b2 = aVar.b();
        while (true) {
            b2 += i3;
            if (!a(a2, b2) || this.f11023a.b(a2, b2) != z) {
                break;
            }
            a2 += i2;
        }
        int i4 = a2 - i2;
        int i5 = b2 - i3;
        while (a(i4, i5) && this.f11023a.b(i4, i5) == z) {
            i4 += i2;
        }
        int i6 = i4 - i2;
        while (a(i6, i5) && this.f11023a.b(i6, i5) == z) {
            i5 += i3;
        }
        return new C0110a(i6, i5 - i3);
    }

    public static k[] a(k[] kVarArr, int i2, int i3) {
        float f2 = i3 / (i2 * 2.0f);
        float a2 = kVarArr[0].a() - kVarArr[2].a();
        float b2 = kVarArr[0].b() - kVarArr[2].b();
        float a3 = (kVarArr[0].a() + kVarArr[2].a()) / 2.0f;
        float b3 = (kVarArr[0].b() + kVarArr[2].b()) / 2.0f;
        float f3 = a2 * f2;
        float f4 = b2 * f2;
        k kVar = new k(a3 + f3, b3 + f4);
        k kVar2 = new k(a3 - f3, b3 - f4);
        float a4 = kVarArr[1].a() - kVarArr[3].a();
        float b4 = kVarArr[1].b() - kVarArr[3].b();
        float a5 = (kVarArr[1].a() + kVarArr[3].a()) / 2.0f;
        float b5 = (kVarArr[1].b() + kVarArr[3].b()) / 2.0f;
        float f5 = a4 * f2;
        float f6 = f2 * b4;
        return new k[]{kVar, new k(a5 + f5, b5 + f6), kVar2, new k(a5 - f5, b5 - f6)};
    }

    public final boolean a(int i2, int i3) {
        return i2 >= 0 && i2 < this.f11023a.f() && i3 > 0 && i3 < this.f11023a.d();
    }

    public final boolean a(k kVar) {
        return a(e.j.b.o.l.a.a(kVar.a()), e.j.b.o.l.a.a(kVar.b()));
    }

    public static float a(k kVar, k kVar2) {
        return e.j.b.o.l.a.a(kVar.a(), kVar.b(), kVar2.a(), kVar2.b());
    }

    public final int a() {
        if (this.f11024b) {
            return (this.f11025c * 4) + 11;
        }
        int i2 = this.f11025c;
        return i2 <= 4 ? (i2 * 4) + 15 : (i2 * 4) + ((((i2 - 4) / 8) + 1) * 2) + 15;
    }
}
