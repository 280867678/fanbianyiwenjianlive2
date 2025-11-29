package com.flurry.sdk;

/* loaded from: classes.dex */
public final class hu {

    /* renamed from: a  reason: collision with root package name */
    public static hu f2208a;

    /* renamed from: b  reason: collision with root package name */
    public hk f2209b = new hk();

    /* renamed from: c  reason: collision with root package name */
    public hw f2210c = new hw();

    /* renamed from: d  reason: collision with root package name */
    public hn f2211d = new hn();

    /* renamed from: e  reason: collision with root package name */
    public ho f2212e = new ho();

    /* renamed from: f  reason: collision with root package name */
    public hp f2213f = new hp();

    /* renamed from: g  reason: collision with root package name */
    public hq f2214g = new hq();

    /* renamed from: h  reason: collision with root package name */
    public hr f2215h = new hr();

    /* renamed from: i  reason: collision with root package name */
    public hs f2216i = new hs();
    public ht j = new ht();
    public hx k = new hx();
    public hz l = new hz();
    public hm m = new hm();
    public hy n = new hy();
    public hv o = new hv();
    public hl p = new hl();

    public static synchronized hu a() {
        hu huVar;
        synchronized (hu.class) {
            if (f2208a == null) {
                f2208a = new hu();
            }
            huVar = f2208a;
        }
        return huVar;
    }

    public static synchronized void b() {
        synchronized (hu.class) {
            if (f2208a != null) {
                hu huVar = f2208a;
                n a2 = n.a();
                if (a2 != null) {
                    a2.f2323a.unsubscribe(huVar.f2215h);
                    a2.f2324b.unsubscribe(huVar.f2216i);
                    a2.f2325c.unsubscribe(huVar.f2213f);
                    a2.f2326d.unsubscribe(huVar.f2214g);
                    a2.f2327e.unsubscribe(huVar.l);
                    a2.f2328f.unsubscribe(huVar.f2211d);
                    a2.f2329g.unsubscribe(huVar.f2212e);
                    a2.f2330h.unsubscribe(huVar.k);
                    a2.f2331i.unsubscribe(huVar.f2209b);
                    a2.j.unsubscribe(huVar.j);
                    a2.k.unsubscribe(huVar.f2210c);
                    a2.l.unsubscribe(huVar.m);
                    a2.n.unsubscribe(huVar.n);
                    a2.o.unsubscribe(huVar.o);
                    a2.p.unsubscribe(huVar.p);
                }
                f2208a = null;
            }
        }
    }
}
