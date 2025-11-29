package com.flurry.sdk;

/* renamed from: com.flurry.sdk.hu */
/* loaded from: classes.dex */
public final class C1344hu {

    /* renamed from: a */
    public static C1344hu f3028a;

    /* renamed from: b */
    public C1333hk f3029b = new C1333hk();

    /* renamed from: c */
    public C1346hw f3030c = new C1346hw();

    /* renamed from: d */
    public C1337hn f3031d = new C1337hn();

    /* renamed from: e */
    public C1338ho f3032e = new C1338ho();

    /* renamed from: f */
    public C1339hp f3033f = new C1339hp();

    /* renamed from: g */
    public C1340hq f3034g = new C1340hq();

    /* renamed from: h */
    public C1341hr f3035h = new C1341hr();

    /* renamed from: i */
    public C1342hs f3036i = new C1342hs();

    /* renamed from: j */
    public C1343ht f3037j = new C1343ht();

    /* renamed from: k */
    public C1347hx f3038k = new C1347hx();

    /* renamed from: l */
    public C1349hz f3039l = new C1349hz();

    /* renamed from: m */
    public C1336hm f3040m = new C1336hm();

    /* renamed from: n */
    public C1348hy f3041n = new C1348hy();

    /* renamed from: o */
    public C1345hv f3042o = new C1345hv();

    /* renamed from: p */
    public C1334hl f3043p = new C1334hl();

    /* renamed from: a */
    public static synchronized C1344hu m19350a() {
        C1344hu huVar;
        synchronized (C1344hu.class) {
            if (f3028a == null) {
                f3028a = new C1344hu();
            }
            huVar = f3028a;
        }
        return huVar;
    }

    /* renamed from: b */
    public static synchronized void m19349b() {
        synchronized (C1344hu.class) {
            if (f3028a != null) {
                C1344hu huVar = f3028a;
                C1415n a = C1415n.m19299a();
                if (a != null) {
                    a.f3184a.unsubscribe(huVar.f3035h);
                    a.f3185b.unsubscribe(huVar.f3036i);
                    a.f3186c.unsubscribe(huVar.f3033f);
                    a.f3187d.unsubscribe(huVar.f3034g);
                    a.f3188e.unsubscribe(huVar.f3039l);
                    a.f3189f.unsubscribe(huVar.f3031d);
                    a.f3190g.unsubscribe(huVar.f3032e);
                    a.f3191h.unsubscribe(huVar.f3038k);
                    a.f3192i.unsubscribe(huVar.f3029b);
                    a.f3193j.unsubscribe(huVar.f3037j);
                    a.f3194k.unsubscribe(huVar.f3030c);
                    a.f3195l.unsubscribe(huVar.f3040m);
                    a.f3197n.unsubscribe(huVar.f3041n);
                    a.f3198o.unsubscribe(huVar.f3042o);
                    a.f3199p.unsubscribe(huVar.f3043p);
                }
                f3028a = null;
            }
        }
    }
}
