package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.au */
/* loaded from: classes2.dex */
public class C6831au extends C6843bb {

    /* renamed from: a */
    public static final int f27054a = 0;

    /* renamed from: b */
    public static final int f27055b = 1;

    /* renamed from: c */
    public static final int f27056c = 2;

    /* renamed from: d */
    public static final int f27057d = 3;

    /* renamed from: e */
    public static final int f27058e = 4;

    /* renamed from: f */
    public static final int f27059f = 5;

    /* renamed from: g */
    public static final int f27060g = 6;

    /* renamed from: h */
    public static final int f27061h = 7;

    /* renamed from: j */
    private static final C6875bz f27062j = new C6875bz("TApplicationException");

    /* renamed from: k */
    private static final C6865bp f27063k = new C6865bp("message", (byte) 11, 1);

    /* renamed from: l */
    private static final C6865bp f27064l = new C6865bp("type", (byte) 8, 2);

    /* renamed from: m */
    private static final long f27065m = 1;

    /* renamed from: i */
    protected int f27066i;

    public C6831au() {
        this.f27066i = 0;
    }

    public C6831au(int i) {
        this.f27066i = 0;
        this.f27066i = i;
    }

    public C6831au(int i, String str) {
        super(str);
        this.f27066i = 0;
        this.f27066i = i;
    }

    public C6831au(String str) {
        super(str);
        this.f27066i = 0;
    }

    /* renamed from: a */
    public static C6831au m4008a(AbstractC6870bu abstractC6870bu) {
        abstractC6870bu.mo3873j();
        String str = null;
        int i = 0;
        while (true) {
            C6865bp mo3871l = abstractC6870bu.mo3871l();
            byte b = mo3871l.f27148b;
            if (b == 0) {
                abstractC6870bu.mo3872k();
                return new C6831au(i, str);
            }
            short s = mo3871l.f27149c;
            if (s != 1) {
                if (s == 2 && b == 8) {
                    i = abstractC6870bu.mo3860w();
                    abstractC6870bu.mo3870m();
                }
                C6873bx.m3854a(abstractC6870bu, b);
                abstractC6870bu.mo3870m();
            } else {
                if (b == 11) {
                    str = abstractC6870bu.mo3857z();
                    abstractC6870bu.mo3870m();
                }
                C6873bx.m3854a(abstractC6870bu, b);
                abstractC6870bu.mo3870m();
            }
        }
    }

    /* renamed from: a */
    public int m4009a() {
        return this.f27066i;
    }

    /* renamed from: b */
    public void m4007b(AbstractC6870bu abstractC6870bu) {
        abstractC6870bu.mo3886a(f27062j);
        if (getMessage() != null) {
            abstractC6870bu.mo3891a(f27063k);
            abstractC6870bu.mo3885a(getMessage());
            abstractC6870bu.mo3880c();
        }
        abstractC6870bu.mo3891a(f27064l);
        abstractC6870bu.mo3893a(this.f27066i);
        abstractC6870bu.mo3880c();
        abstractC6870bu.mo3879d();
        abstractC6870bu.mo3881b();
    }
}
