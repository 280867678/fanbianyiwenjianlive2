package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

/* compiled from: BarcodeMatrix.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final b[] f7483a;

    /* renamed from: b  reason: collision with root package name */
    private int f7484b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7485c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7486d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(int i, int i2) {
        this.f7483a = new b[i];
        int length = this.f7483a.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f7483a[i3] = new b(((i2 + 4) * 17) + 1);
        }
        this.f7486d = i2 * 17;
        this.f7485c = i;
        this.f7484b = -1;
    }

    void a(int i, int i2, byte b2) {
        this.f7483a[i2].a(i, b2);
    }

    public byte[][] b() {
        return a(1, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f7484b++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b a() {
        return this.f7483a[this.f7484b];
    }

    public byte[][] a(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance(byte.class, this.f7485c * i2, this.f7486d * i);
        int i3 = this.f7485c * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.f7483a[i4 / i2].a(i);
        }
        return bArr;
    }
}
