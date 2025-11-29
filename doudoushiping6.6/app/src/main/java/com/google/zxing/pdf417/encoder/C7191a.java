package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

/* renamed from: com.google.zxing.pdf417.encoder.a */
/* loaded from: classes4.dex */
public final class C7191a {

    /* renamed from: a */
    private final C7192b[] f23722a;

    /* renamed from: b */
    private int f23723b;

    /* renamed from: c */
    private final int f23724c;

    /* renamed from: d */
    private final int f23725d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7191a(int i, int i2) {
        this.f23722a = new C7192b[i];
        int length = this.f23722a.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f23722a[i3] = new C7192b(((i2 + 4) * 17) + 1);
        }
        this.f23725d = i2 * 17;
        this.f23724c = i;
        this.f23723b = -1;
    }

    /* renamed from: a */
    void m46189a(int i, int i2, byte b) {
        this.f23722a[i2].m46185a(i, b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m46191a() {
        this.f23723b++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7192b m46188b() {
        return this.f23722a[this.f23723b];
    }

    /* renamed from: c */
    public byte[][] m46187c() {
        return m46190a(1, 1);
    }

    /* renamed from: a */
    public byte[][] m46190a(int i, int i2) {
        byte[][] bArr = (byte[][]) Array.newInstance(byte.class, this.f23724c * i2, this.f23725d * i);
        int i3 = this.f23724c * i2;
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[(i3 - i4) - 1] = this.f23722a[i4 / i2].m46186a(i);
        }
        return bArr;
    }
}
