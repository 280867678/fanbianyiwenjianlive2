package com.scwang.smart.refresh.layout.p357b;

/* renamed from: com.scwang.smart.refresh.layout.b.a */
/* loaded from: classes.dex */
public class C6533a {

    /* renamed from: a */
    public static final C6533a f25801a;

    /* renamed from: b */
    public static final C6533a f25802b;

    /* renamed from: c */
    public static final C6533a f25803c;

    /* renamed from: d */
    public static final C6533a f25804d;

    /* renamed from: e */
    public static final C6533a f25805e;

    /* renamed from: f */
    public static final C6533a f25806f;

    /* renamed from: g */
    public static final C6533a f25807g;

    /* renamed from: h */
    public static final C6533a f25808h;

    /* renamed from: i */
    public static final C6533a f25809i;

    /* renamed from: j */
    public static final C6533a f25810j;

    /* renamed from: k */
    public static final C6533a f25811k;

    /* renamed from: l */
    public static final C6533a f25812l;

    /* renamed from: m */
    public static final C6533a[] f25813m;

    /* renamed from: n */
    public final int f25814n;

    /* renamed from: o */
    public final boolean f25815o;

    static {
        C6533a c6533a = new C6533a(0, false);
        f25801a = c6533a;
        C6533a c6533a2 = new C6533a(1, true);
        f25802b = c6533a2;
        C6533a c6533a3 = new C6533a(2, false);
        f25803c = c6533a3;
        C6533a c6533a4 = new C6533a(3, true);
        f25804d = c6533a4;
        C6533a c6533a5 = new C6533a(4, false);
        f25805e = c6533a5;
        C6533a c6533a6 = new C6533a(5, true);
        f25806f = c6533a6;
        C6533a c6533a7 = new C6533a(6, false);
        f25807g = c6533a7;
        C6533a c6533a8 = new C6533a(7, true);
        f25808h = c6533a8;
        C6533a c6533a9 = new C6533a(8, false);
        f25809i = c6533a9;
        C6533a c6533a10 = new C6533a(9, true);
        f25810j = c6533a10;
        C6533a c6533a11 = new C6533a(10, false);
        f25811k = c6533a11;
        C6533a c6533a12 = new C6533a(10, true);
        f25812l = c6533a12;
        f25813m = new C6533a[]{c6533a, c6533a2, c6533a3, c6533a4, c6533a5, c6533a6, c6533a7, c6533a8, c6533a9, c6533a10, c6533a11, c6533a12};
    }

    private C6533a(int i, boolean z) {
        this.f25814n = i;
        this.f25815o = z;
    }

    /* renamed from: a */
    public boolean m5230a(C6533a c6533a) {
        int i = this.f25814n;
        int i2 = c6533a.f25814n;
        return i < i2 || ((!this.f25815o || f25810j == this) && i == i2);
    }

    /* renamed from: b */
    public C6533a m5229b() {
        return !this.f25815o ? f25813m[this.f25814n + 1] : this;
    }
}
