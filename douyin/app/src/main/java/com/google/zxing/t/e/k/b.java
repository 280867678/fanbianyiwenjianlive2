package com.google.zxing.t.e.k;

import com.google.zxing.t.a;

/* compiled from: ModulusGF.java */
/* loaded from: classes2.dex */
public final class b {
    public static final b f = new b(a.f7646a, 3);

    /* renamed from: a  reason: collision with root package name */
    private final int[] f7688a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f7689b;

    /* renamed from: c  reason: collision with root package name */
    private final c f7690c;

    /* renamed from: d  reason: collision with root package name */
    private final c f7691d;
    private final int e;

    private b(int i, int i2) {
        this.e = i;
        this.f7688a = new int[i];
        this.f7689b = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f7688a[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f7689b[this.f7688a[i5]] = i5;
        }
        this.f7690c = new c(this, new int[]{0});
        this.f7691d = new c(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a() {
        return this.f7691d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.f7690c;
        } else {
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new c(this, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c() {
        return this.f7690c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d(int i, int i2) {
        int i3 = this.e;
        return ((i + i3) - i2) % i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i, int i2) {
        return (i + i2) % this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i) {
        if (i != 0) {
            return this.f7689b[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i) {
        return this.f7688a[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.f7688a;
        int[] iArr2 = this.f7689b;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.e - 1)];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b(int i) {
        if (i != 0) {
            return this.f7688a[(this.e - this.f7689b[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.e;
    }
}
