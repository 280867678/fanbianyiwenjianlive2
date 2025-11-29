package com.scwang.smart.refresh.layout.p352b;

/* renamed from: com.scwang.smart.refresh.layout.b.a */
/* loaded from: classes.dex */
public class C6191a {

    /* renamed from: a */
    public static final C6191a f25043a;

    /* renamed from: b */
    public static final C6191a f25044b;

    /* renamed from: c */
    public static final C6191a f25045c;

    /* renamed from: d */
    public static final C6191a f25046d;

    /* renamed from: e */
    public static final C6191a f25047e;

    /* renamed from: f */
    public static final C6191a f25048f;

    /* renamed from: g */
    public static final C6191a f25049g;

    /* renamed from: h */
    public static final C6191a f25050h;

    /* renamed from: i */
    public static final C6191a f25051i;

    /* renamed from: j */
    public static final C6191a f25052j;

    /* renamed from: k */
    public static final C6191a f25053k;

    /* renamed from: l */
    public static final C6191a f25054l;

    /* renamed from: m */
    public static final C6191a[] f25055m;

    /* renamed from: n */
    public final int f25056n;

    /* renamed from: o */
    public final boolean f25057o;

    static {
        C6191a c6191a = new C6191a(0, false);
        f25043a = c6191a;
        C6191a c6191a2 = new C6191a(1, true);
        f25044b = c6191a2;
        C6191a c6191a3 = new C6191a(2, false);
        f25045c = c6191a3;
        C6191a c6191a4 = new C6191a(3, true);
        f25046d = c6191a4;
        C6191a c6191a5 = new C6191a(4, false);
        f25047e = c6191a5;
        C6191a c6191a6 = new C6191a(5, true);
        f25048f = c6191a6;
        C6191a c6191a7 = new C6191a(6, false);
        f25049g = c6191a7;
        C6191a c6191a8 = new C6191a(7, true);
        f25050h = c6191a8;
        C6191a c6191a9 = new C6191a(8, false);
        f25051i = c6191a9;
        C6191a c6191a10 = new C6191a(9, true);
        f25052j = c6191a10;
        C6191a c6191a11 = new C6191a(10, false);
        f25053k = c6191a11;
        C6191a c6191a12 = new C6191a(10, true);
        f25054l = c6191a12;
        f25055m = new C6191a[]{c6191a, c6191a2, c6191a3, c6191a4, c6191a5, c6191a6, c6191a7, c6191a8, c6191a9, c6191a10, c6191a11, c6191a12};
    }

    private C6191a(int i, boolean z) {
        this.f25056n = i;
        this.f25057o = z;
    }

    /* renamed from: a */
    public boolean m5103a(C6191a c6191a) {
        int i = this.f25056n;
        int i2 = c6191a.f25056n;
        return i < i2 || ((!this.f25057o || f25052j == this) && i == i2);
    }

    /* renamed from: b */
    public C6191a m5102b() {
        return !this.f25057o ? f25055m[this.f25056n + 1] : this;
    }
}
