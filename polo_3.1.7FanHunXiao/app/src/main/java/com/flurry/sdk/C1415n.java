package com.flurry.sdk;

/* renamed from: com.flurry.sdk.n */
/* loaded from: classes.dex */
public final class C1415n {

    /* renamed from: q */
    public static C1415n f3183q;

    /* renamed from: c */
    public ComponentCallbacks2C1012ap f3186c = new ComponentCallbacks2C1012ap();

    /* renamed from: d */
    public C1014ar f3187d = new C1014ar();

    /* renamed from: e */
    public C1060bh f3188e = new C1060bh();

    /* renamed from: f */
    public C0978ab f3189f = new C0978ab();

    /* renamed from: m */
    public C1006an f3196m = new C1006an(this.f3186c);

    /* renamed from: i */
    public C1418q f3192i = new C1418q(this.f3186c);

    /* renamed from: g */
    public C0989ag f3190g = new C0989ag(this.f3192i);

    /* renamed from: a */
    public C1018at f3184a = new C1018at(this.f3192i);

    /* renamed from: h */
    public C0979ac f3191h = new C0979ac(this.f3196m, this.f3192i);

    /* renamed from: j */
    public C1033ax f3193j = new C1033ax(this.f3192i);

    /* renamed from: b */
    public C1023av f3185b = new C1023av(this.f3192i);

    /* renamed from: k */
    public C1040bb f3194k = new C1040bb(this.f3192i);

    /* renamed from: l */
    public C1426u f3195l = new C1426u();

    /* renamed from: n */
    public C1055bg f3197n = new C1055bg(this.f3194k, this.f3196m);

    /* renamed from: o */
    public C1037az f3198o = new C1037az();

    /* renamed from: p */
    public C1425t f3199p = new C1425t();

    public C1415n() {
        this.f3184a.start();
        this.f3186c.start();
        this.f3187d.start();
        this.f3188e.start();
        this.f3189f.start();
        this.f3196m.start();
        this.f3192i.start();
        this.f3190g.start();
        this.f3191h.start();
        this.f3193j.start();
        this.f3185b.start();
        this.f3194k.start();
        this.f3195l.start();
        this.f3197n.start();
        this.f3198o.start();
        this.f3199p.start();
    }

    /* renamed from: a */
    public static synchronized C1415n m19299a() {
        C1415n nVar;
        synchronized (C1415n.class) {
            if (f3183q == null) {
                f3183q = new C1415n();
            }
            nVar = f3183q;
        }
        return nVar;
    }

    /* renamed from: b */
    public static synchronized void m19298b() {
        synchronized (C1415n.class) {
            if (f3183q != null) {
                C1415n nVar = f3183q;
                nVar.f3184a.destroy();
                nVar.f3186c.destroy();
                nVar.f3187d.destroy();
                nVar.f3188e.destroy();
                nVar.f3189f.destroy();
                nVar.f3196m.destroy();
                nVar.f3192i.destroy();
                nVar.f3190g.destroy();
                nVar.f3191h.destroy();
                nVar.f3193j.destroy();
                nVar.f3185b.destroy();
                nVar.f3194k.destroy();
                nVar.f3195l.destroy();
                nVar.f3197n.destroy();
                nVar.f3198o.destroy();
                nVar.f3199p.destroy();
                nVar.f3184a = null;
                nVar.f3186c = null;
                nVar.f3187d = null;
                nVar.f3188e = null;
                nVar.f3189f = null;
                nVar.f3196m = null;
                nVar.f3192i = null;
                nVar.f3190g = null;
                nVar.f3191h = null;
                nVar.f3193j = null;
                nVar.f3185b = null;
                nVar.f3194k = null;
                nVar.f3195l = null;
                nVar.f3197n = null;
                nVar.f3198o = null;
                nVar.f3199p = null;
                f3183q = null;
            }
        }
    }
}
