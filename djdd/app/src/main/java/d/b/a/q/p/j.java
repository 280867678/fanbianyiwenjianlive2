package d.b.a.q.p;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import a.b.v.l.p;
import android.util.Log;
import d.b.a.e;
import d.b.a.i;
import d.b.a.q.h;
import d.b.a.q.k;
import d.b.a.q.n;
import d.b.a.q.p.a0.a;
import d.b.a.q.p.a0.j;
import d.b.a.q.p.g;
import d.b.a.q.p.o;
import d.b.a.w.f;
import d.b.a.w.l;
import d.b.a.w.n.a;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: Engine.java */
/* loaded from: classes.dex */
public class j implements l, j.a, o.a {

    /* renamed from: j  reason: collision with root package name */
    private static final int f6649j = 150;

    /* renamed from: a  reason: collision with root package name */
    private final r f6651a;

    /* renamed from: b  reason: collision with root package name */
    private final n f6652b;

    /* renamed from: c  reason: collision with root package name */
    private final d.b.a.q.p.a0.j f6653c;

    /* renamed from: d  reason: collision with root package name */
    private final b f6654d;

    /* renamed from: e  reason: collision with root package name */
    private final x f6655e;

    /* renamed from: f  reason: collision with root package name */
    private final c f6656f;

    /* renamed from: g  reason: collision with root package name */
    private final a f6657g;

    /* renamed from: h  reason: collision with root package name */
    private final d.b.a.q.p.a f6658h;

    /* renamed from: i  reason: collision with root package name */
    private static final String f6648i = "Engine";

    /* renamed from: k  reason: collision with root package name */
    private static final boolean f6650k = Log.isLoggable(f6648i, 2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @w0
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final g.e f6659a;

        /* renamed from: b  reason: collision with root package name */
        final p.a<g<?>> f6660b = d.b.a.w.n.a.a((int) j.f6649j, new C0173a());

        /* renamed from: c  reason: collision with root package name */
        private int f6661c;

        /* compiled from: Engine.java */
        /* renamed from: d.b.a.q.p.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0173a implements a.d<g<?>> {
            C0173a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // d.b.a.w.n.a.d
            public g<?> a() {
                a aVar = a.this;
                return new g<>(aVar.f6659a, aVar.f6660b);
            }
        }

        a(g.e eVar) {
            this.f6659a = eVar;
        }

        <R> g<R> a(e eVar, Object obj, m mVar, h hVar, int i2, int i3, Class<?> cls, Class<R> cls2, i iVar, i iVar2, Map<Class<?>, n<?>> map, boolean z, boolean z2, boolean z3, k kVar, g.b<R> bVar) {
            g gVar = (g) d.b.a.w.j.a(this.f6660b.a());
            int i4 = this.f6661c;
            this.f6661c = i4 + 1;
            return gVar.a(eVar, obj, mVar, hVar, i2, i3, cls, cls2, iVar, iVar2, map, z, z2, z3, kVar, bVar, i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class c implements g.e {

        /* renamed from: a  reason: collision with root package name */
        private final a.AbstractC0166a f6670a;

        /* renamed from: b  reason: collision with root package name */
        private volatile d.b.a.q.p.a0.a f6671b;

        c(a.AbstractC0166a aVar) {
            this.f6670a = aVar;
        }

        @Override // d.b.a.q.p.g.e
        public d.b.a.q.p.a0.a a() {
            if (this.f6671b == null) {
                synchronized (this) {
                    if (this.f6671b == null) {
                        this.f6671b = this.f6670a.a();
                    }
                    if (this.f6671b == null) {
                        this.f6671b = new d.b.a.q.p.a0.b();
                    }
                }
            }
            return this.f6671b;
        }

        @w0
        synchronized void b() {
            if (this.f6671b != null) {
                this.f6671b.clear();
            }
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private final k<?> f6672a;

        /* renamed from: b  reason: collision with root package name */
        private final d.b.a.u.h f6673b;

        d(d.b.a.u.h hVar, k<?> kVar) {
            this.f6673b = hVar;
            this.f6672a = kVar;
        }

        public void a() {
            this.f6672a.b(this.f6673b);
        }
    }

    public j(d.b.a.q.p.a0.j jVar, a.AbstractC0166a aVar, d.b.a.q.p.b0.a aVar2, d.b.a.q.p.b0.a aVar3, d.b.a.q.p.b0.a aVar4, d.b.a.q.p.b0.a aVar5, boolean z) {
        this(jVar, aVar, aVar2, aVar3, aVar4, aVar5, null, null, null, null, null, null, z);
    }

    private o<?> b(h hVar, boolean z) {
        if (!z) {
            return null;
        }
        o<?> a2 = a(hVar);
        if (a2 != null) {
            a2.d();
            this.f6658h.a(hVar, a2);
        }
        return a2;
    }

    public <R> d a(e eVar, Object obj, h hVar, int i2, int i3, Class<?> cls, Class<R> cls2, i iVar, i iVar2, Map<Class<?>, n<?>> map, boolean z, boolean z2, k kVar, boolean z3, boolean z4, boolean z5, boolean z6, d.b.a.u.h hVar2) {
        l.b();
        long a2 = f6650k ? f.a() : 0L;
        m a3 = this.f6652b.a(obj, hVar, i2, i3, map, cls, cls2, kVar);
        o<?> a4 = a(a3, z3);
        if (a4 != null) {
            hVar2.a(a4, d.b.a.q.a.MEMORY_CACHE);
            if (f6650k) {
                a("Loaded resource from active resources", a2, a3);
            }
            return null;
        }
        o<?> b2 = b(a3, z3);
        if (b2 != null) {
            hVar2.a(b2, d.b.a.q.a.MEMORY_CACHE);
            if (f6650k) {
                a("Loaded resource from cache", a2, a3);
            }
            return null;
        }
        k<?> a5 = this.f6651a.a(a3, z6);
        if (a5 != null) {
            a5.a(hVar2);
            if (f6650k) {
                a("Added to existing load", a2, a3);
            }
            return new d(hVar2, a5);
        }
        k<R> a6 = this.f6654d.a(a3, z3, z4, z5, z6);
        g<R> a7 = this.f6657g.a(eVar, obj, a3, hVar, i2, i3, cls, cls2, iVar, iVar2, map, z, z2, z6, kVar, a6);
        this.f6651a.a((h) a3, (k<?>) a6);
        a6.a(hVar2);
        a6.b(a7);
        if (f6650k) {
            a("Started new load", a2, a3);
        }
        return new d(hVar2, a6);
    }

    @w0
    j(d.b.a.q.p.a0.j jVar, a.AbstractC0166a aVar, d.b.a.q.p.b0.a aVar2, d.b.a.q.p.b0.a aVar3, d.b.a.q.p.b0.a aVar4, d.b.a.q.p.b0.a aVar5, r rVar, n nVar, d.b.a.q.p.a aVar6, b bVar, a aVar7, x xVar, boolean z) {
        this.f6653c = jVar;
        this.f6656f = new c(aVar);
        d.b.a.q.p.a aVar8 = aVar6 == null ? new d.b.a.q.p.a(z) : aVar6;
        this.f6658h = aVar8;
        aVar8.a(this);
        this.f6652b = nVar == null ? new n() : nVar;
        this.f6651a = rVar == null ? new r() : rVar;
        this.f6654d = bVar == null ? new b(aVar2, aVar3, aVar4, aVar5, this) : bVar;
        this.f6657g = aVar7 == null ? new a(this.f6656f) : aVar7;
        this.f6655e = xVar == null ? new x() : xVar;
        jVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @w0
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final d.b.a.q.p.b0.a f6663a;

        /* renamed from: b  reason: collision with root package name */
        final d.b.a.q.p.b0.a f6664b;

        /* renamed from: c  reason: collision with root package name */
        final d.b.a.q.p.b0.a f6665c;

        /* renamed from: d  reason: collision with root package name */
        final d.b.a.q.p.b0.a f6666d;

        /* renamed from: e  reason: collision with root package name */
        final l f6667e;

        /* renamed from: f  reason: collision with root package name */
        final p.a<k<?>> f6668f = d.b.a.w.n.a.a((int) j.f6649j, new a());

        /* compiled from: Engine.java */
        /* loaded from: classes.dex */
        class a implements a.d<k<?>> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // d.b.a.w.n.a.d
            public k<?> a() {
                b bVar = b.this;
                return new k<>(bVar.f6663a, bVar.f6664b, bVar.f6665c, bVar.f6666d, bVar.f6667e, bVar.f6668f);
            }
        }

        b(d.b.a.q.p.b0.a aVar, d.b.a.q.p.b0.a aVar2, d.b.a.q.p.b0.a aVar3, d.b.a.q.p.b0.a aVar4, l lVar) {
            this.f6663a = aVar;
            this.f6664b = aVar2;
            this.f6665c = aVar3;
            this.f6666d = aVar4;
            this.f6667e = lVar;
        }

        @w0
        void a() {
            a(this.f6663a);
            a(this.f6664b);
            a(this.f6665c);
            a(this.f6666d);
        }

        <R> k<R> a(h hVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((k) d.b.a.w.j.a(this.f6668f.a())).a(hVar, z, z2, z3, z4);
        }

        private static void a(ExecutorService executorService) {
            executorService.shutdown();
            try {
                if (!executorService.awaitTermination(5L, TimeUnit.SECONDS)) {
                    executorService.shutdownNow();
                    if (!executorService.awaitTermination(5L, TimeUnit.SECONDS)) {
                        throw new RuntimeException("Failed to shutdown");
                    }
                }
            } catch (InterruptedException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public void b(u<?> uVar) {
        l.b();
        if (uVar instanceof o) {
            ((o) uVar).g();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @w0
    public void b() {
        this.f6654d.a();
        this.f6656f.b();
        this.f6658h.b();
    }

    private static void a(String str, long j2, h hVar) {
        Log.v(f6648i, str + " in " + f.a(j2) + "ms, key: " + hVar);
    }

    @h0
    private o<?> a(h hVar, boolean z) {
        if (!z) {
            return null;
        }
        o<?> b2 = this.f6658h.b(hVar);
        if (b2 != null) {
            b2.d();
        }
        return b2;
    }

    private o<?> a(h hVar) {
        u<?> a2 = this.f6653c.a(hVar);
        if (a2 == null) {
            return null;
        }
        if (a2 instanceof o) {
            return (o) a2;
        }
        return new o<>(a2, true, true);
    }

    @Override // d.b.a.q.p.l
    public void a(k<?> kVar, h hVar, o<?> oVar) {
        l.b();
        if (oVar != null) {
            oVar.a(hVar, this);
            if (oVar.f()) {
                this.f6658h.a(hVar, oVar);
            }
        }
        this.f6651a.b(hVar, kVar);
    }

    @Override // d.b.a.q.p.l
    public void a(k<?> kVar, h hVar) {
        l.b();
        this.f6651a.b(hVar, kVar);
    }

    @Override // d.b.a.q.p.a0.j.a
    public void a(@g0 u<?> uVar) {
        l.b();
        this.f6655e.a(uVar);
    }

    @Override // d.b.a.q.p.o.a
    public void a(h hVar, o<?> oVar) {
        l.b();
        this.f6658h.a(hVar);
        if (oVar.f()) {
            this.f6653c.a(hVar, oVar);
        } else {
            this.f6655e.a(oVar);
        }
    }

    public void a() {
        this.f6656f.a().clear();
    }
}
