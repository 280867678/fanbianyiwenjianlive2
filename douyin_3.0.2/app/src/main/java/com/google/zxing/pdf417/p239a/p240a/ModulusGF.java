package com.google.zxing.pdf417.p239a.p240a;

import com.google.zxing.pdf417.PDF417Common;

/* renamed from: com.google.zxing.pdf417.a.a.b */
/* loaded from: classes.dex */
public final class ModulusGF {

    /* renamed from: a */
    public static final ModulusGF f24269a = new ModulusGF(PDF417Common.f24253a, 3);

    /* renamed from: b */
    private final int[] f24270b;

    /* renamed from: c */
    private final int[] f24271c;

    /* renamed from: d */
    private final ModulusPoly f24272d;

    /* renamed from: e */
    private final ModulusPoly f24273e;

    /* renamed from: f */
    private final int f24274f;

    private ModulusGF(int i, int i2) {
        this.f24274f = i;
        this.f24270b = new int[i];
        this.f24271c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f24270b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f24271c[this.f24270b[i5]] = i5;
        }
        this.f24272d = new ModulusPoly(this, new int[]{0});
        this.f24273e = new ModulusPoly(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m12650a() {
        return this.f24272d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ModulusPoly m12647b() {
        return this.f24273e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ModulusPoly m12648a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f24272d;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new ModulusPoly(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12645b(int i, int i2) {
        return (i + i2) % this.f24274f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m12642c(int i, int i2) {
        int i3 = this.f24274f;
        return ((i + i3) - i2) % i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m12649a(int i) {
        return this.f24270b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m12646b(int i) {
        if (i != 0) {
            return this.f24271c[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m12643c(int i) {
        if (i != 0) {
            return this.f24270b[(this.f24274f - this.f24271c[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m12641d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f24270b;
        int[] iArr2 = this.f24271c;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f24274f - 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m12644c() {
        return this.f24274f;
    }
}
