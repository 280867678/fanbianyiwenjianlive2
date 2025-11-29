package com.google.zxing.pdf417.decoder;

/* renamed from: com.google.zxing.pdf417.decoder.d */
/* loaded from: classes4.dex */
final class C7185d {

    /* renamed from: a */
    private static final int f23701a = -1;

    /* renamed from: b */
    private final int f23702b;

    /* renamed from: c */
    private final int f23703c;

    /* renamed from: d */
    private final int f23704d;

    /* renamed from: e */
    private final int f23705e;

    /* renamed from: f */
    private int f23706f = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7185d(int i, int i2, int i3, int i4) {
        this.f23702b = i;
        this.f23703c = i2;
        this.f23704d = i3;
        this.f23705e = i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m46260a() {
        return m46259a(this.f23706f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m46259a(int i) {
        return i != -1 && this.f23704d == (i % 3) * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m46258b() {
        this.f23706f = ((this.f23705e / 30) * 3) + (this.f23704d / 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46256c() {
        return this.f23703c - this.f23702b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m46255d() {
        return this.f23702b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m46254e() {
        return this.f23703c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m46253f() {
        return this.f23704d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public int m46252g() {
        return this.f23705e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m46251h() {
        return this.f23706f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m46257b(int i) {
        this.f23706f = i;
    }

    public String toString() {
        return this.f23706f + "|" + this.f23705e;
    }
}
