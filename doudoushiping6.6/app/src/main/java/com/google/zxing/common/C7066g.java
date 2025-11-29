package com.google.zxing.common;

import com.google.zxing.AbstractC7000a;
import com.google.zxing.AbstractC7100e;
import com.google.zxing.NotFoundException;

/* renamed from: com.google.zxing.common.g */
/* loaded from: classes4.dex */
public class C7066g extends AbstractC7000a {

    /* renamed from: a */
    private static final int f23240a = 5;

    /* renamed from: b */
    private static final int f23241b = 3;

    /* renamed from: c */
    private static final int f23242c = 32;

    /* renamed from: d */
    private static final byte[] f23243d = new byte[0];

    /* renamed from: e */
    private byte[] f23244e = f23243d;

    /* renamed from: f */
    private final int[] f23245f = new int[32];

    public C7066g(AbstractC7100e eVar) {
        super(eVar);
    }

    @Override // com.google.zxing.AbstractC7000a
    /* renamed from: a */
    public C7057a mo46750a(int i, C7057a aVar) throws NotFoundException {
        AbstractC7100e a = m47100a();
        int g = a.m46565g();
        if (aVar == null || aVar.m46826a() < g) {
            aVar = new C7057a(g);
        } else {
            aVar.m46815c();
        }
        m46751a(g);
        byte[] a2 = a.mo22356a(i, this.f23244e);
        int[] iArr = this.f23245f;
        for (int i2 = 0; i2 < g; i2++) {
            int i3 = (a2[i2] & 255) >> 3;
            iArr[i3] = iArr[i3] + 1;
        }
        int a3 = m46749a(iArr);
        if (g < 3) {
            for (int i4 = 0; i4 < g; i4++) {
                if ((a2[i4] & 255) < a3) {
                    aVar.m46818b(i4);
                }
            }
        } else {
            int i5 = a2[0] & 255;
            int i6 = a2[1] & 255;
            int i7 = 1;
            while (i7 < g - 1) {
                int i8 = i7 + 1;
                int i9 = a2[i8] & 255;
                if ((((i6 << 2) - i5) - i9) / 2 < a3) {
                    aVar.m46818b(i7);
                }
                i5 = i6;
                i7 = i8;
                i6 = i9;
            }
        }
        return aVar;
    }

    @Override // com.google.zxing.AbstractC7000a
    /* renamed from: b */
    public C7061b mo46738b() throws NotFoundException {
        AbstractC7100e a = m47100a();
        int g = a.m46565g();
        int h = a.m46564h();
        C7061b bVar = new C7061b(g, h);
        m46751a(g);
        int[] iArr = this.f23245f;
        for (int i = 1; i < 5; i++) {
            byte[] a2 = a.mo22356a((h * i) / 5, this.f23244e);
            int i2 = (g << 2) / 5;
            for (int i3 = g / 5; i3 < i2; i3++) {
                int i4 = (a2[i3] & 255) >> 3;
                iArr[i4] = iArr[i4] + 1;
            }
        }
        int a3 = m46749a(iArr);
        byte[] a4 = a.mo22357a();
        for (int i5 = 0; i5 < h; i5++) {
            int i6 = i5 * g;
            for (int i7 = 0; i7 < g; i7++) {
                if ((a4[i6 + i7] & 255) < a3) {
                    bVar.m46785b(i7, i5);
                }
            }
        }
        return bVar;
    }

    @Override // com.google.zxing.AbstractC7000a
    /* renamed from: a */
    public AbstractC7000a mo46742a(AbstractC7100e eVar) {
        return new C7066g(eVar);
    }

    /* renamed from: a */
    private void m46751a(int i) {
        if (this.f23244e.length < i) {
            this.f23244e = new byte[i];
        }
        for (int i2 = 0; i2 < 32; i2++) {
            this.f23245f[i2] = 0;
        }
    }

    /* renamed from: a */
    private static int m46749a(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (iArr[i4] > i) {
                i = iArr[i4];
                i3 = i4;
            }
            if (iArr[i4] > i2) {
                i2 = iArr[i4];
            }
        }
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            int i8 = i7 - i3;
            int i9 = iArr[i7] * i8 * i8;
            if (i9 > i6) {
                i5 = i7;
                i6 = i9;
            }
        }
        if (i3 > i5) {
            i5 = i3;
            i3 = i5;
        }
        if (i5 - i3 > length / 16) {
            int i10 = i5 - 1;
            int i11 = i10;
            int i12 = -1;
            while (i10 > i3) {
                int i13 = i10 - i3;
                int i14 = i13 * i13 * (i5 - i10) * (i2 - iArr[i10]);
                if (i14 > i12) {
                    i11 = i10;
                    i12 = i14;
                }
                i10--;
            }
            return i11 << 3;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
