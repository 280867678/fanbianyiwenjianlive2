package com.google.zxing.pdf417.decoder.p226a;

import com.google.zxing.pdf417.C7172a;

/* renamed from: com.google.zxing.pdf417.decoder.a.b */
/* loaded from: classes4.dex */
public final class C7181b {

    /* renamed from: a */
    public static final C7181b f23683a = new C7181b(C7172a.f23608a, 3);

    /* renamed from: b */
    private final int[] f23684b;

    /* renamed from: c */
    private final int[] f23685c;

    /* renamed from: d */
    private final C7182c f23686d;

    /* renamed from: e */
    private final C7182c f23687e;

    /* renamed from: f */
    private final int f23688f;

    private C7181b(int i, int i2) {
        this.f23688f = i;
        this.f23684b = new int[i];
        this.f23685c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f23684b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f23685c[this.f23684b[i5]] = i5;
        }
        this.f23686d = new C7182c(this, new int[]{0});
        this.f23687e = new C7182c(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7182c m46294a() {
        return this.f23686d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C7182c m46291b() {
        return this.f23687e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C7182c m46292a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f23686d;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new C7182c(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46289b(int i, int i2) {
        return (i + i2) % this.f23688f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46286c(int i, int i2) {
        int i3 = this.f23688f;
        return ((i + i3) - i2) % i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46293a(int i) {
        return this.f23684b[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46290b(int i) {
        if (i != 0) {
            return this.f23685c[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46287c(int i) {
        if (i != 0) {
            return this.f23684b[(this.f23688f - this.f23685c[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m46285d(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f23684b;
        int[] iArr2 = this.f23685c;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.f23688f - 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46288c() {
        return this.f23688f;
    }
}
