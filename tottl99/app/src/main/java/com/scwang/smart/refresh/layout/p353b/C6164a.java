package com.scwang.smart.refresh.layout.p353b;

/* renamed from: com.scwang.smart.refresh.layout.b.a */
/* loaded from: classes.dex */
public class C6164a {

    /* renamed from: a */
    public static final C6164a f22891a;

    /* renamed from: b */
    public static final C6164a f22892b;

    /* renamed from: c */
    public static final C6164a f22893c;

    /* renamed from: d */
    public static final C6164a f22894d;

    /* renamed from: e */
    public static final C6164a f22895e;

    /* renamed from: f */
    public static final C6164a f22896f;

    /* renamed from: g */
    public static final C6164a f22897g;

    /* renamed from: h */
    public static final C6164a f22898h;

    /* renamed from: i */
    public static final C6164a f22899i;

    /* renamed from: j */
    public static final C6164a f22900j;

    /* renamed from: k */
    public static final C6164a f22901k;

    /* renamed from: l */
    public static final C6164a f22902l;

    /* renamed from: m */
    public static final C6164a[] f22903m;

    /* renamed from: n */
    public final int f22904n;

    /* renamed from: o */
    public final boolean f22905o;

    static {
        C6164a c6164a = new C6164a(0, false);
        f22891a = c6164a;
        C6164a c6164a2 = new C6164a(1, true);
        f22892b = c6164a2;
        C6164a c6164a3 = new C6164a(2, false);
        f22893c = c6164a3;
        C6164a c6164a4 = new C6164a(3, true);
        f22894d = c6164a4;
        C6164a c6164a5 = new C6164a(4, false);
        f22895e = c6164a5;
        C6164a c6164a6 = new C6164a(5, true);
        f22896f = c6164a6;
        C6164a c6164a7 = new C6164a(6, false);
        f22897g = c6164a7;
        C6164a c6164a8 = new C6164a(7, true);
        f22898h = c6164a8;
        C6164a c6164a9 = new C6164a(8, false);
        f22899i = c6164a9;
        C6164a c6164a10 = new C6164a(9, true);
        f22900j = c6164a10;
        C6164a c6164a11 = new C6164a(10, false);
        f22901k = c6164a11;
        C6164a c6164a12 = new C6164a(10, true);
        f22902l = c6164a12;
        f22903m = new C6164a[]{c6164a, c6164a2, c6164a3, c6164a4, c6164a5, c6164a6, c6164a7, c6164a8, c6164a9, c6164a10, c6164a11, c6164a12};
    }

    private C6164a(int i, boolean z) {
        this.f22904n = i;
        this.f22905o = z;
    }

    /* renamed from: a */
    public boolean mo22428a(C6164a c6164a) {
        int i = this.f22904n;
        int i2 = c6164a.f22904n;
        return i < i2 || ((!this.f22905o || f22900j == this) && i == i2);
    }

    /* renamed from: b */
    public C6164a mo22429b() {
        return !this.f22905o ? f22903m[this.f22904n + 1] : this;
    }
}
