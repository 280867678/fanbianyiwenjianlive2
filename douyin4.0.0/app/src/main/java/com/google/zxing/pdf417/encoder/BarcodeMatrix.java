package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

/* renamed from: com.google.zxing.pdf417.encoder.a */
/* loaded from: classes2.dex */
public final class BarcodeMatrix {

    /* renamed from: a */
    private final BarcodeRow[] f26398a;

    /* renamed from: b */
    private int f26399b;

    /* renamed from: c */
    private final int f26400c;

    /* renamed from: d */
    private final int f26401d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BarcodeMatrix(int i, int i2) {
        this.f26398a = new BarcodeRow[i];
        int length = this.f26398a.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f26398a[i3] = new BarcodeRow(((i2 + 4) * 17) + 1);
        }
        this.f26401d = i2 * 17;
        this.f26400c = i;
        this.f26399b = -1;
    }

    /* renamed from: a */
    void m15082a(int i, int i2, byte b) {
        this.f26398a[i2].m15078a(i, b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15084a() {
        this.f26399b++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public BarcodeRow m15081b() {
        return this.f26398a[this.f26399b];
    }

    /* renamed from: c */
    public byte[][] m15080c() {
        return m15083a(1, 1);
    }

    /* renamed from: a */
    public byte[][] m15083a(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance(byte.class, this.f26400c * i2, this.f26401d * i);
        int i3 = this.f26400c * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.f26398a[i4 / i2].m15079a(i);
        }
        return bArr;
    }
}
