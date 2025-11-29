package com.google.zxing.pdf417.p239a;

/* renamed from: com.google.zxing.pdf417.a.d */
/* loaded from: classes.dex */
final class Codeword {

    /* renamed from: a */
    private static final int f24287a = -1;

    /* renamed from: b */
    private final int f24288b;

    /* renamed from: c */
    private final int f24289c;

    /* renamed from: d */
    private final int f24290d;

    /* renamed from: e */
    private final int f24291e;

    /* renamed from: f */
    private int f24292f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Codeword(int i, int i2, int i3, int i4) {
        this.f24288b = i;
        this.f24289c = i2;
        this.f24290d = i3;
        this.f24291e = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m12616a() {
        return m12615a(this.f24292f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m12615a(int i) {
        return i != -1 && this.f24290d == (i % 3) * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m12614b() {
        this.f24292f = ((this.f24291e / 30) * 3) + (this.f24290d / 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m12612c() {
        return this.f24289c - this.f24288b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m12611d() {
        return this.f24288b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m12610e() {
        return this.f24289c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m12609f() {
        return this.f24290d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m12608g() {
        return this.f24291e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m12607h() {
        return this.f24292f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m12613b(int i) {
        this.f24292f = i;
    }

    public String toString() {
        return this.f24292f + "|" + this.f24291e;
    }
}
