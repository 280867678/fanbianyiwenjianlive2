package com.umeng.analytics.pro;

/* renamed from: com.umeng.analytics.pro.au */
/* loaded from: classes.dex */
public class C6462au extends C6474bb {

    /* renamed from: a */
    public static final int f24135a = 0;

    /* renamed from: b */
    public static final int f24136b = 1;

    /* renamed from: c */
    public static final int f24137c = 2;

    /* renamed from: d */
    public static final int f24138d = 3;

    /* renamed from: e */
    public static final int f24139e = 4;

    /* renamed from: f */
    public static final int f24140f = 5;

    /* renamed from: g */
    public static final int f24141g = 6;

    /* renamed from: h */
    public static final int f24142h = 7;

    /* renamed from: j */
    private static final C6506bz f24143j = new C6506bz("TApplicationException");

    /* renamed from: k */
    private static final C6496bp f24144k = new C6496bp("message", (byte) 11, 1);

    /* renamed from: l */
    private static final C6496bp f24145l = new C6496bp("type", (byte) 8, 2);

    /* renamed from: m */
    private static final long f24146m = 1;

    /* renamed from: i */
    protected int f24147i;

    public C6462au() {
        this.f24147i = 0;
    }

    public C6462au(int i) {
        this.f24147i = 0;
        this.f24147i = i;
    }

    public C6462au(int i, String str) {
        super(str);
        this.f24147i = 0;
        this.f24147i = i;
    }

    public C6462au(String str) {
        super(str);
        this.f24147i = 0;
    }

    /* renamed from: a */
    public static C6462au m28260a(AbstractC6501bu abstractC6501bu) {
        abstractC6501bu.mo23706j();
        String str = null;
        int i = 0;
        while (true) {
            C6496bp mo23708l = abstractC6501bu.mo23708l();
            byte b = mo23708l.f24229b;
            if (b == 0) {
                abstractC6501bu.mo23707k();
                return new C6462au(i, str);
            }
            short s = mo23708l.f24230c;
            if (s != 1) {
                if (s == 2 && b == 8) {
                    i = abstractC6501bu.mo23719w();
                    abstractC6501bu.mo23709m();
                }
                C6504bx.m28514a(abstractC6501bu, b);
                abstractC6501bu.mo23709m();
            } else {
                if (b == 11) {
                    str = abstractC6501bu.mo23722z();
                    abstractC6501bu.mo23709m();
                }
                C6504bx.m28514a(abstractC6501bu, b);
                abstractC6501bu.mo23709m();
            }
        }
    }

    /* renamed from: a */
    public int mo23621a() {
        return this.f24147i;
    }

    /* renamed from: b */
    public void mo23622b(AbstractC6501bu abstractC6501bu) {
        abstractC6501bu.mo23690a(f24143j);
        if (getMessage() != null) {
            abstractC6501bu.mo23685a(f24144k);
            abstractC6501bu.mo23691a(getMessage());
            abstractC6501bu.mo23697c();
        }
        abstractC6501bu.mo23685a(f24145l);
        abstractC6501bu.mo23683a(this.f24147i);
        abstractC6501bu.mo23697c();
        abstractC6501bu.mo23699d();
        abstractC6501bu.mo23696b();
    }
}
