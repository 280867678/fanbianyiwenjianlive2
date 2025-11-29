package com.p168a.p169a.p171b;

/* renamed from: com.a.a.b.e */
/* loaded from: classes.dex */
public class Label {

    /* renamed from: a */
    int f7425a;

    /* renamed from: b */
    int f7426b;

    /* renamed from: c */
    private int f7427c;

    /* renamed from: d */
    private int[] f7428d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17368a(MethodWriter gVar, ByteVector aVar, int i) {
        if ((this.f7425a & 2) == 0) {
            m17370a(i, aVar.f7393b);
            aVar.m17391b(-1);
            return;
        }
        aVar.m17391b(this.f7426b - i);
    }

    /* renamed from: a */
    private void m17370a(int i, int i2) {
        if (this.f7428d == null) {
            this.f7428d = new int[6];
        }
        int i3 = this.f7427c;
        int[] iArr = this.f7428d;
        if (i3 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f7428d = iArr2;
        }
        int[] iArr3 = this.f7428d;
        int i4 = this.f7427c;
        this.f7427c = i4 + 1;
        iArr3[i4] = i;
        int i5 = this.f7427c;
        this.f7427c = i5 + 1;
        iArr3[i5] = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m17369a(MethodWriter gVar, int i, byte[] bArr) {
        this.f7425a |= 2;
        this.f7426b = i;
        int i2 = 0;
        while (i2 < this.f7427c) {
            int[] iArr = this.f7428d;
            int i3 = i2 + 1;
            int i4 = iArr[i2];
            i2 = i3 + 1;
            int i5 = iArr[i3];
            int i6 = i - i4;
            bArr[i5] = (byte) (i6 >>> 8);
            bArr[i5 + 1] = (byte) i6;
        }
    }
}
