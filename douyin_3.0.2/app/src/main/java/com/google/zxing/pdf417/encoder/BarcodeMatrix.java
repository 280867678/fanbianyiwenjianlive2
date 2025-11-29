package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

/* renamed from: com.google.zxing.pdf417.encoder.a */
/* loaded from: classes.dex */
public final class BarcodeMatrix {

    /* renamed from: a */
    private final BarcodeRow[] f24372a;

    /* renamed from: b */
    private int f24373b;

    /* renamed from: c */
    private final int f24374c;

    /* renamed from: d */
    private final int f24375d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BarcodeMatrix(int i, int i2) {
        this.f24372a = new BarcodeRow[i];
        int length = this.f24372a.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f24372a[i3] = new BarcodeRow(((i2 + 4) * 17) + 1);
        }
        this.f24375d = i2 * 17;
        this.f24374c = i;
        this.f24373b = -1;
    }

    /* renamed from: a */
    void m12497a(int i, int i2, byte b) {
        this.f24372a[i2].m12493a(i, b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12499a() {
        this.f24373b++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public BarcodeRow m12496b() {
        return this.f24372a[this.f24373b];
    }

    /* renamed from: c */
    public byte[][] m12495c() {
        return m12498a(1, 1);
    }

    /* renamed from: a */
    public byte[][] m12498a(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance(byte.class, this.f24374c * i2, this.f24375d * i);
        int i3 = this.f24374c * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.f24372a[i4 / i2].m12494a(i);
        }
        return bArr;
    }
}
