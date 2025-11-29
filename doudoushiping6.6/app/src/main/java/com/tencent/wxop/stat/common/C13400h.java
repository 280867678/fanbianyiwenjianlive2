package com.tencent.wxop.stat.common;

/* renamed from: com.tencent.wxop.stat.common.h */
/* loaded from: classes5.dex */
public class C13400h {

    /* renamed from: a */
    static final /* synthetic */ boolean f46884a = !C13400h.class.desiredAssertionStatus();

    private C13400h() {
    }

    /* renamed from: a */
    public static byte[] m26264a(byte[] bArr, int i) {
        return m26263a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static byte[] m26263a(byte[] bArr, int i, int i2, int i3) {
        C13402j jVar = new C13402j(i3, new byte[(i2 * 3) / 4]);
        if (!jVar.m26260a(bArr, i, i2, true)) {
            throw new IllegalArgumentException("bad base-64");
        } else if (jVar.f46886b == jVar.f46885a.length) {
            return jVar.f46885a;
        } else {
            byte[] bArr2 = new byte[jVar.f46886b];
            System.arraycopy(jVar.f46885a, 0, bArr2, 0, jVar.f46886b);
            return bArr2;
        }
    }

    /* renamed from: b */
    public static byte[] m26262b(byte[] bArr, int i) {
        return m26261b(bArr, 0, bArr.length, i);
    }

    /* renamed from: b */
    public static byte[] m26261b(byte[] bArr, int i, int i2, int i3) {
        C13403k kVar = new C13403k(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!kVar.f46896d) {
            int i6 = i2 % 3;
            if (i6 != 0) {
                if (i6 == 1) {
                    i4 += 2;
                } else if (i6 == 2) {
                    i4 += 3;
                }
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (kVar.f46897e && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!kVar.f46898f) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        kVar.f46885a = new byte[i4];
        kVar.m26259a(bArr, i, i2, true);
        if (f46884a || kVar.f46886b == i4) {
            return kVar.f46885a;
        }
        throw new AssertionError();
    }
}
