package com.google.zxing.pdf417.p259a;

/* renamed from: com.google.zxing.pdf417.a.d */
/* loaded from: classes2.dex */
final class Codeword {

    /* renamed from: a */
    private static final int f26313a = -1;

    /* renamed from: b */
    private final int f26314b;

    /* renamed from: c */
    private final int f26315c;

    /* renamed from: d */
    private final int f26316d;

    /* renamed from: e */
    private final int f26317e;

    /* renamed from: f */
    private int f26318f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Codeword(int i, int i2, int i3, int i4) {
        this.f26314b = i;
        this.f26315c = i2;
        this.f26316d = i3;
        this.f26317e = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m15201a() {
        return m15200a(this.f26318f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m15200a(int i) {
        return i != -1 && this.f26316d == (i % 3) * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15199b() {
        this.f26318f = ((this.f26317e / 30) * 3) + (this.f26316d / 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m15197c() {
        return this.f26315c - this.f26314b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m15196d() {
        return this.f26314b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m15195e() {
        return this.f26315c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m15194f() {
        return this.f26316d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m15193g() {
        return this.f26317e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m15192h() {
        return this.f26318f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m15198b(int i) {
        this.f26318f = i;
    }

    public String toString() {
        return this.f26318f + "|" + this.f26317e;
    }
}
