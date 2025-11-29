package com.flurry.sdk;

/* loaded from: classes.dex */
public final class n {
    public static n q;

    /* renamed from: c  reason: collision with root package name */
    public ap f2325c = new ap();

    /* renamed from: d  reason: collision with root package name */
    public ar f2326d = new ar();

    /* renamed from: e  reason: collision with root package name */
    public bh f2327e = new bh();

    /* renamed from: f  reason: collision with root package name */
    public ab f2328f = new ab();
    public an m = new an(this.f2325c);

    /* renamed from: i  reason: collision with root package name */
    public q f2331i = new q(this.f2325c);

    /* renamed from: g  reason: collision with root package name */
    public ag f2329g = new ag(this.f2331i);

    /* renamed from: a  reason: collision with root package name */
    public at f2323a = new at(this.f2331i);

    /* renamed from: h  reason: collision with root package name */
    public ac f2330h = new ac(this.m, this.f2331i);
    public ax j = new ax(this.f2331i);

    /* renamed from: b  reason: collision with root package name */
    public av f2324b = new av(this.f2331i);
    public bb k = new bb(this.f2331i);
    public u l = new u();
    public bg n = new bg(this.k, this.m);
    public az o = new az();
    public t p = new t();

    public n() {
        this.f2323a.start();
        this.f2325c.start();
        this.f2326d.start();
        this.f2327e.start();
        this.f2328f.start();
        this.m.start();
        this.f2331i.start();
        this.f2329g.start();
        this.f2330h.start();
        this.j.start();
        this.f2324b.start();
        this.k.start();
        this.l.start();
        this.n.start();
        this.o.start();
        this.p.start();
    }

    public static synchronized n a() {
        n nVar;
        synchronized (n.class) {
            if (q == null) {
                q = new n();
            }
            nVar = q;
        }
        return nVar;
    }

    public static synchronized void b() {
        synchronized (n.class) {
            if (q != null) {
                n nVar = q;
                nVar.f2323a.destroy();
                nVar.f2325c.destroy();
                nVar.f2326d.destroy();
                nVar.f2327e.destroy();
                nVar.f2328f.destroy();
                nVar.m.destroy();
                nVar.f2331i.destroy();
                nVar.f2329g.destroy();
                nVar.f2330h.destroy();
                nVar.j.destroy();
                nVar.f2324b.destroy();
                nVar.k.destroy();
                nVar.l.destroy();
                nVar.n.destroy();
                nVar.o.destroy();
                nVar.p.destroy();
                nVar.f2323a = null;
                nVar.f2325c = null;
                nVar.f2326d = null;
                nVar.f2327e = null;
                nVar.f2328f = null;
                nVar.m = null;
                nVar.f2331i = null;
                nVar.f2329g = null;
                nVar.f2330h = null;
                nVar.j = null;
                nVar.f2324b = null;
                nVar.k = null;
                nVar.l = null;
                nVar.n = null;
                nVar.o = null;
                nVar.p = null;
                q = null;
            }
        }
    }
}
