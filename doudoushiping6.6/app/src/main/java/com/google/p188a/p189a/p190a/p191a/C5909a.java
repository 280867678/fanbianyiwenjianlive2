package com.google.p188a.p189a.p190a.p191a;

/* renamed from: com.google.a.a.a.a.a */
/* loaded from: classes4.dex */
public class C5909a {

    /* renamed from: a */
    private static final float f16970a = 1.0f;

    /* renamed from: b */
    private static final float f16971b = 10.0f;

    /* renamed from: c */
    private static final float f16972c = 0.15f;

    /* renamed from: d */
    private static final int f16973d = 30;

    /* renamed from: e */
    private static final int f16974e = 100;

    /* renamed from: i */
    private static final float f16975i = 0.5f;

    /* renamed from: j */
    private static final float f16976j = 0.008f;

    /* renamed from: m */
    private static final float f16977m = 0.35f;

    /* renamed from: n */
    private static final int f16978n = 10;

    /* renamed from: f */
    private C5911b f16979f;

    /* renamed from: g */
    private C5911b f16980g;

    /* renamed from: h */
    private C5911b f16981h;

    /* renamed from: k */
    private C5916g f16982k;

    /* renamed from: l */
    private C5916g f16983l;

    /* renamed from: o */
    private C5910a f16984o;

    /* renamed from: p */
    private C5910a f16985p;

    public C5909a() {
        m51308a();
    }

    /* renamed from: a */
    public void m51308a() {
        this.f16982k = new C5916g();
        this.f16983l = new C5916g();
        this.f16979f = new C5911b(1.0d);
        this.f16980g = new C5911b(10.0d);
        this.f16981h = new C5911b(0.15000000596046448d);
        this.f16984o = new C5910a(10);
        this.f16985p = new C5910a(10);
    }

    /* renamed from: a */
    public void m51306a(C5916g gVar, long j) {
        this.f16980g.m51300a(gVar, j);
        C5916g.m51239b(gVar, this.f16980g.m51298b(), this.f16982k);
        this.f16985p.m51302a(this.f16982k.m51238c() < 0.00800000037997961d);
        if (this.f16985p.m51303a() && this.f16984o.m51303a()) {
            m51304c(gVar, j);
        }
    }

    /* renamed from: b */
    public void m51305b(C5916g gVar, long j) {
        this.f16979f.m51300a(gVar, j);
        C5916g.m51239b(gVar, this.f16979f.m51298b(), this.f16983l);
        this.f16984o.m51302a(this.f16983l.m51238c() < 0.5d);
    }

    /* renamed from: a */
    public void m51307a(C5916g gVar) {
        if (this.f16981h.m51301a() < 30) {
            gVar.m51249a();
            return;
        }
        gVar.m51245a(this.f16981h.m51298b());
        double a = this.f16981h.m51301a() - 30;
        Double.isNaN(a);
        gVar.m51248a(Math.min(1.0d, a / 100.0d));
    }

    /* renamed from: c */
    private void m51304c(C5916g gVar, long j) {
        if (gVar.m51238c() < 0.3499999940395355d) {
            double max = Math.max(0.0d, 1.0d - (gVar.m51238c() / 0.3499999940395355d));
            this.f16981h.m51299a(this.f16980g.m51298b(), j, max * max);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.a.a.a.a.a$a */
    /* loaded from: classes4.dex */
    public static class C5910a {

        /* renamed from: a */
        private final int f16986a;

        /* renamed from: b */
        private int f16987b;

        C5910a(int i) {
            this.f16986a = i;
        }

        /* renamed from: a */
        void m51302a(boolean z) {
            if (!z) {
                this.f16987b = 0;
            } else {
                this.f16987b++;
            }
        }

        /* renamed from: a */
        boolean m51303a() {
            return this.f16987b >= this.f16986a;
        }
    }
}
