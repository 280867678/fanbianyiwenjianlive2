package com.google.zxing.pdf417.p259a.p260a;

import com.google.zxing.pdf417.PDF417Common;

/* renamed from: com.google.zxing.pdf417.a.a.b */
/* loaded from: classes2.dex */
public final class ModulusGF {

    /* renamed from: a */
    public static final ModulusGF f26295a = new ModulusGF(PDF417Common.f26279a, 3);

    /* renamed from: b */
    private final int[] f26296b;

    /* renamed from: c */
    private final int[] f26297c;

    /* renamed from: d */
    private final ModulusPoly f26298d;

    /* renamed from: e */
    private final ModulusPoly f26299e;

    /* renamed from: f */
    private final int f26300f;

    private ModulusGF(int i, int i2) {
        this.f26300f = i;
        this.f26296b = new int[i];
        this.f26297c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f26296b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f26297c[this.f26296b[i5]] = i5;
        }
        this.f26298d = new ModulusPoly(this, new int[]{0});
        this.f26299e = new ModulusPoly(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m15235a() {
        return this.f26298d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ModulusPoly m15232b() {
        return this.f26299e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m15233a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f26298d;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new ModulusPoly(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15230b(int i, int i2) {
        return (i + i2) % this.f26300f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15227c(int i, int i2) {
        int i3 = this.f26300f;
        return ((i + i3) - i2) % i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m15234a(int i) {
        return this.f26296b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m15231b(int i) {
        if (i != 0) {
            return this.f26297c[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15228c(int i) {
        if (i != 0) {
            return this.f26296b[(this.f26300f - this.f26297c[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15226d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f26296b;
        int[] iArr2 = this.f26297c;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f26300f - 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15229c() {
        return this.f26300f;
    }
}
