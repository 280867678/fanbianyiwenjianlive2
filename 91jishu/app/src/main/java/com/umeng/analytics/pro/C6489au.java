package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.au */
/* loaded from: classes.dex */
public class C6489au extends C6501bb {

    /* renamed from: a */
    public static final int f26296a = 0;

    /* renamed from: b */
    public static final int f26297b = 1;

    /* renamed from: c */
    public static final int f26298c = 2;

    /* renamed from: d */
    public static final int f26299d = 3;

    /* renamed from: e */
    public static final int f26300e = 4;

    /* renamed from: f */
    public static final int f26301f = 5;

    /* renamed from: g */
    public static final int f26302g = 6;

    /* renamed from: h */
    public static final int f26303h = 7;

    /* renamed from: j */
    private static final C6533bz f26304j = new C6533bz("TApplicationException");

    /* renamed from: k */
    private static final C6523bp f26305k = new C6523bp("message", (byte) 11, 1);

    /* renamed from: l */
    private static final C6523bp f26306l = new C6523bp("type", (byte) 8, 2);

    /* renamed from: m */
    private static final long f26307m = 1;

    /* renamed from: i */
    protected int f26308i;

    public C6489au() {
        this.f26308i = 0;
    }

    public C6489au(int i) {
        this.f26308i = 0;
        this.f26308i = i;
    }

    public C6489au(int i, String str) {
        super(str);
        this.f26308i = 0;
        this.f26308i = i;
    }

    public C6489au(String str) {
        super(str);
        this.f26308i = 0;
    }

    /* renamed from: a */
    public static C6489au m3879a(AbstractC6528bu abstractC6528bu) {
        abstractC6528bu.mo3744j();
        String str = null;
        int i = 0;
        while (true) {
            C6523bp mo3742l = abstractC6528bu.mo3742l();
            byte b = mo3742l.f26390b;
            if (b == 0) {
                abstractC6528bu.mo3743k();
                return new C6489au(i, str);
            }
            short s = mo3742l.f26391c;
            if (s != 1) {
                if (s == 2 && b == 8) {
                    i = abstractC6528bu.mo3731w();
                    abstractC6528bu.mo3741m();
                }
                C6531bx.m3725a(abstractC6528bu, b);
                abstractC6528bu.mo3741m();
            } else {
                if (b == 11) {
                    str = abstractC6528bu.mo3728z();
                    abstractC6528bu.mo3741m();
                }
                C6531bx.m3725a(abstractC6528bu, b);
                abstractC6528bu.mo3741m();
            }
        }
    }

    /* renamed from: a */
    public int m3880a() {
        return this.f26308i;
    }

    /* renamed from: b */
    public void m3878b(AbstractC6528bu abstractC6528bu) {
        abstractC6528bu.mo3757a(f26304j);
        if (getMessage() != null) {
            abstractC6528bu.mo3762a(f26305k);
            abstractC6528bu.mo3756a(getMessage());
            abstractC6528bu.mo3751c();
        }
        abstractC6528bu.mo3762a(f26306l);
        abstractC6528bu.mo3764a(this.f26308i);
        abstractC6528bu.mo3751c();
        abstractC6528bu.mo3750d();
        abstractC6528bu.mo3752b();
    }
}
