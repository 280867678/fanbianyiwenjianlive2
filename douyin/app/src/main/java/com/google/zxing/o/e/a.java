package com.google.zxing.o.e;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.h;
import com.google.zxing.common.l.c;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.google.zxing.l;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.m;

/* compiled from: Detector.java */
/* loaded from: classes.dex */
public final class a {
    private static final int[] g = {3808, 476, 2107, 1799};

    /* renamed from: a  reason: collision with root package name */
    private final b f7429a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f7430b;

    /* renamed from: c  reason: collision with root package name */
    private int f7431c;

    /* renamed from: d  reason: collision with root package name */
    private int f7432d;
    private int e;
    private int f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Detector.java */
    /* renamed from: com.google.zxing.o.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0251a {

        /* renamed from: a  reason: collision with root package name */
        private final int f7433a;

        /* renamed from: b  reason: collision with root package name */
        private final int f7434b;

        C0251a(int i, int i2) {
            this.f7433a = i;
            this.f7434b = i2;
        }

        int a() {
            return this.f7433a;
        }

        int b() {
            return this.f7434b;
        }

        l c() {
            return new l(a(), b());
        }

        public String toString() {
            return "<" + this.f7433a + ' ' + this.f7434b + Typography.greater;
        }
    }

    public a(b bVar) {
        this.f7429a = bVar;
    }

    private l[] b(l[] lVarArr) {
        return a(lVarArr, this.e * 2, b());
    }

    private C0251a c() {
        l lVar;
        l lVar2;
        l lVar3;
        l lVar4;
        l lVar5;
        l lVar6;
        l lVar7;
        l lVar8;
        try {
            l[] a2 = new c(this.f7429a).a();
            lVar3 = a2[0];
            lVar2 = a2[1];
            lVar = a2[2];
            lVar4 = a2[3];
        } catch (NotFoundException unused) {
            int i = this.f7429a.i() / 2;
            int f = this.f7429a.f() / 2;
            int i2 = i + 7;
            int i3 = f - 7;
            lVar3 = a(new C0251a(i2, i3), false, 1, -1).c();
            int i4 = f + 7;
            lVar2 = a(new C0251a(i2, i4), false, 1, 1).c();
            int i5 = i - 7;
            lVar = a(new C0251a(i5, i4), false, -1, 1).c();
            lVar4 = a(new C0251a(i5, i3), false, -1, -1).c();
        }
        int a3 = com.google.zxing.common.l.a.a((((lVar3.a() + lVar4.a()) + lVar2.a()) + lVar.a()) / 4.0f);
        int a4 = com.google.zxing.common.l.a.a((((lVar3.b() + lVar4.b()) + lVar2.b()) + lVar.b()) / 4.0f);
        try {
            l[] a5 = new c(this.f7429a, 15, a3, a4).a();
            lVar6 = a5[0];
            lVar5 = a5[1];
            lVar7 = a5[2];
            lVar8 = a5[3];
        } catch (NotFoundException unused2) {
            int i6 = a3 + 7;
            int i7 = a4 - 7;
            lVar6 = a(new C0251a(i6, i7), false, 1, -1).c();
            int i8 = a4 + 7;
            lVar5 = a(new C0251a(i6, i8), false, 1, 1).c();
            int i9 = a3 - 7;
            lVar7 = a(new C0251a(i9, i8), false, -1, 1).c();
            lVar8 = a(new C0251a(i9, i7), false, -1, -1).c();
        }
        return new C0251a(com.google.zxing.common.l.a.a((((lVar6.a() + lVar8.a()) + lVar5.a()) + lVar7.a()) / 4.0f), com.google.zxing.common.l.a.a((((lVar6.b() + lVar8.b()) + lVar5.b()) + lVar7.b()) / 4.0f));
    }

    public com.google.zxing.o.a a() throws NotFoundException {
        return a(false);
    }

    private int b(C0251a aVar, C0251a aVar2) {
        float a2 = a(aVar, aVar2);
        float a3 = (aVar2.a() - aVar.a()) / a2;
        float b2 = (aVar2.b() - aVar.b()) / a2;
        float a4 = aVar.a();
        float b3 = aVar.b();
        boolean b4 = this.f7429a.b(aVar.a(), aVar.b());
        int ceil = (int) Math.ceil(a2);
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < ceil; i2++) {
            a4 += a3;
            b3 += b2;
            if (this.f7429a.b(com.google.zxing.common.l.a.a(a4), com.google.zxing.common.l.a.a(b3)) != b4) {
                i++;
            }
        }
        float f = i / a2;
        if (f > 0.1f && f < 0.9f) {
            return 0;
        }
        if (f <= 0.1f) {
            z = true;
        }
        return z == b4 ? 1 : -1;
    }

    public com.google.zxing.o.a a(boolean z) throws NotFoundException {
        l[] a2 = a(c());
        if (z) {
            l lVar = a2[0];
            a2[0] = a2[2];
            a2[2] = lVar;
        }
        a(a2);
        b bVar = this.f7429a;
        int i = this.f;
        return new com.google.zxing.o.a(a(bVar, a2[i % 4], a2[(i + 1) % 4], a2[(i + 2) % 4], a2[(i + 3) % 4]), b(a2), this.f7430b, this.f7432d, this.f7431c);
    }

    private int b() {
        if (this.f7430b) {
            return (this.f7431c * 4) + 11;
        }
        int i = this.f7431c;
        return i <= 4 ? (i * 4) + 15 : (i * 4) + ((((i - 4) / 8) + 1) * 2) + 15;
    }

    private void a(l[] lVarArr) throws NotFoundException {
        long j;
        long j2;
        if (!a(lVarArr[0]) || !a(lVarArr[1]) || !a(lVarArr[2]) || !a(lVarArr[3])) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i = this.e * 2;
        int[] iArr = {a(lVarArr[0], lVarArr[1], i), a(lVarArr[1], lVarArr[2], i), a(lVarArr[2], lVarArr[3], i), a(lVarArr[3], lVarArr[0], i)};
        this.f = a(iArr, i);
        long j3 = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[(this.f + i2) % 4];
            if (this.f7430b) {
                j2 = j3 << 7;
                j = (i3 >> 1) & m.f10251c;
            } else {
                j2 = j3 << 10;
                j = ((i3 >> 2) & 992) + ((i3 >> 1) & 31);
            }
            j3 = j2 + j;
        }
        int a2 = a(j3, this.f7430b);
        if (this.f7430b) {
            this.f7431c = (a2 >> 6) + 1;
            this.f7432d = (a2 & 63) + 1;
            return;
        }
        this.f7431c = (a2 >> 11) + 1;
        this.f7432d = (a2 & 2047) + 1;
    }

    private static int a(int[] iArr, int i) throws NotFoundException {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 = (i2 << 3) + ((i3 >> (i - 2)) << 1) + (i3 & 1);
        }
        int i4 = ((i2 & 1) << 11) + (i2 >> 1);
        for (int i5 = 0; i5 < 4; i5++) {
            if (Integer.bitCount(g[i5] ^ i4) <= 2) {
                return i5;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int a(long j, boolean z) throws NotFoundException {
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
            new com.google.zxing.common.reedsolomon.c(com.google.zxing.common.reedsolomon.a.k).a(iArr, i3);
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 = (i5 << 4) + iArr[i6];
            }
            return i5;
        } catch (ReedSolomonException unused) {
            throw NotFoundException.getNotFoundInstance();
        }
    }

    private l[] a(C0251a aVar) throws NotFoundException {
        this.e = 1;
        C0251a aVar2 = aVar;
        C0251a aVar3 = aVar2;
        C0251a aVar4 = aVar3;
        C0251a aVar5 = aVar4;
        boolean z = true;
        while (this.e < 9) {
            C0251a a2 = a(aVar2, z, 1, -1);
            C0251a a3 = a(aVar3, z, 1, 1);
            C0251a a4 = a(aVar4, z, -1, 1);
            C0251a a5 = a(aVar5, z, -1, -1);
            if (this.e > 2) {
                double a6 = (a(a5, a2) * this.e) / (a(aVar5, aVar2) * (this.e + 2));
                if (a6 < 0.75d || a6 > 1.25d || !a(a2, a3, a4, a5)) {
                    break;
                }
            }
            z = !z;
            this.e++;
            aVar5 = a5;
            aVar2 = a2;
            aVar3 = a3;
            aVar4 = a4;
        }
        int i = this.e;
        if (i == 5 || i == 7) {
            this.f7430b = this.e == 5;
            l[] lVarArr = {new l(aVar2.a() + 0.5f, aVar2.b() - 0.5f), new l(aVar3.a() + 0.5f, aVar3.b() + 0.5f), new l(aVar4.a() - 0.5f, aVar4.b() + 0.5f), new l(aVar5.a() - 0.5f, aVar5.b() - 0.5f)};
            int i2 = this.e;
            return a(lVarArr, (i2 * 2) - 3, i2 * 2);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private b a(b bVar, l lVar, l lVar2, l lVar3, l lVar4) throws NotFoundException {
        h a2 = h.a();
        int b2 = b();
        float f = b2 / 2.0f;
        int i = this.e;
        float f2 = f - i;
        float f3 = f + i;
        return a2.a(bVar, b2, b2, f2, f2, f3, f2, f3, f3, f2, f3, lVar.a(), lVar.b(), lVar2.a(), lVar2.b(), lVar3.a(), lVar3.b(), lVar4.a(), lVar4.b());
    }

    private int a(l lVar, l lVar2, int i) {
        float a2 = a(lVar, lVar2);
        float f = a2 / i;
        float a3 = lVar.a();
        float b2 = lVar.b();
        float a4 = ((lVar2.a() - lVar.a()) * f) / a2;
        float b3 = (f * (lVar2.b() - lVar.b())) / a2;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            float f2 = i3;
            if (this.f7429a.b(com.google.zxing.common.l.a.a((f2 * a4) + a3), com.google.zxing.common.l.a.a((f2 * b3) + b2))) {
                i2 |= 1 << ((i - i3) - 1);
            }
        }
        return i2;
    }

    private boolean a(C0251a aVar, C0251a aVar2, C0251a aVar3, C0251a aVar4) {
        C0251a aVar5 = new C0251a(aVar.a() - 3, aVar.b() + 3);
        C0251a aVar6 = new C0251a(aVar2.a() - 3, aVar2.b() - 3);
        C0251a aVar7 = new C0251a(aVar3.a() + 3, aVar3.b() - 3);
        C0251a aVar8 = new C0251a(aVar4.a() + 3, aVar4.b() + 3);
        int b2 = b(aVar8, aVar5);
        return b2 != 0 && b(aVar5, aVar6) == b2 && b(aVar6, aVar7) == b2 && b(aVar7, aVar8) == b2;
    }

    private C0251a a(C0251a aVar, boolean z, int i, int i2) {
        int a2 = aVar.a() + i;
        int b2 = aVar.b();
        while (true) {
            b2 += i2;
            if (!a(a2, b2) || this.f7429a.b(a2, b2) != z) {
                break;
            }
            a2 += i;
        }
        int i3 = a2 - i;
        int i4 = b2 - i2;
        while (a(i3, i4) && this.f7429a.b(i3, i4) == z) {
            i3 += i;
        }
        int i5 = i3 - i;
        while (a(i5, i4) && this.f7429a.b(i5, i4) == z) {
            i4 += i2;
        }
        return new C0251a(i5, i4 - i2);
    }

    private static l[] a(l[] lVarArr, int i, int i2) {
        float f = i2 / (i * 2.0f);
        float a2 = lVarArr[0].a() - lVarArr[2].a();
        float b2 = lVarArr[0].b() - lVarArr[2].b();
        float a3 = (lVarArr[0].a() + lVarArr[2].a()) / 2.0f;
        float b3 = (lVarArr[0].b() + lVarArr[2].b()) / 2.0f;
        float f2 = a2 * f;
        float f3 = b2 * f;
        l lVar = new l(a3 + f2, b3 + f3);
        l lVar2 = new l(a3 - f2, b3 - f3);
        float a4 = lVarArr[1].a() - lVarArr[3].a();
        float b4 = lVarArr[1].b() - lVarArr[3].b();
        float a5 = (lVarArr[1].a() + lVarArr[3].a()) / 2.0f;
        float b5 = (lVarArr[1].b() + lVarArr[3].b()) / 2.0f;
        float f4 = a4 * f;
        float f5 = f * b4;
        return new l[]{lVar, new l(a5 + f4, b5 + f5), lVar2, new l(a5 - f4, b5 - f5)};
    }

    private boolean a(int i, int i2) {
        return i >= 0 && i < this.f7429a.i() && i2 > 0 && i2 < this.f7429a.f();
    }

    private boolean a(l lVar) {
        return a(com.google.zxing.common.l.a.a(lVar.a()), com.google.zxing.common.l.a.a(lVar.b()));
    }

    private static float a(C0251a aVar, C0251a aVar2) {
        return com.google.zxing.common.l.a.a(aVar.a(), aVar.b(), aVar2.a(), aVar2.b());
    }

    private static float a(l lVar, l lVar2) {
        return com.google.zxing.common.l.a.a(lVar.a(), lVar.b(), lVar2.a(), lVar2.b());
    }
}
