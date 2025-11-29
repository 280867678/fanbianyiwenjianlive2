package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.i.h;
import com.bumptech.glide.Priority;
import com.bumptech.glide.e;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.engine.a0.j;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.p;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.util.g;
import com.bumptech.glide.util.n.a;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: Engine.java */
/* loaded from: classes.dex */
public class k implements m, j.a, p.a {
    private static final int j = 150;

    /* renamed from: a  reason: collision with root package name */
    private final r f3832a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3833b;

    /* renamed from: c  reason: collision with root package name */
    private final j f3834c;

    /* renamed from: d  reason: collision with root package name */
    private final b f3835d;
    private final x e;
    private final c f;
    private final a g;
    private final com.bumptech.glide.load.engine.a h;
    private static final String i = "Engine";
    private static final boolean k = Log.isLoggable(i, 2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final h.e f3836a;

        /* renamed from: b  reason: collision with root package name */
        final h.a<h<?>> f3837b = com.bumptech.glide.util.n.a.b(k.j, new C0148a());

        /* renamed from: c  reason: collision with root package name */
        private int f3838c;

        /* compiled from: Engine.java */
        /* renamed from: com.bumptech.glide.load.engine.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0148a implements a.d<h<?>> {
            C0148a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bumptech.glide.util.n.a.d
            public h<?> a() {
                a aVar = a.this;
                return new h<>(aVar.f3836a, aVar.f3837b);
            }
        }

        a(h.e eVar) {
            this.f3836a = eVar;
        }

        <R> h<R> a(e eVar, Object obj, n nVar, com.bumptech.glide.load.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, j jVar, Map<Class<?>, i<?>> map, boolean z, boolean z2, boolean z3, f fVar, h.b<R> bVar) {
            h hVar = (h) com.bumptech.glide.util.k.a(this.f3837b.a());
            int i3 = this.f3838c;
            this.f3838c = i3 + 1;
            return hVar.a(eVar, obj, nVar, cVar, i, i2, cls, cls2, priority, jVar, map, z, z2, z3, fVar, bVar, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class c implements h.e {

        /* renamed from: a  reason: collision with root package name */
        private final a.AbstractC0141a f3845a;

        /* renamed from: b  reason: collision with root package name */
        private volatile com.bumptech.glide.load.engine.a0.a f3846b;

        c(a.AbstractC0141a aVar) {
            this.f3845a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.h.e
        public com.bumptech.glide.load.engine.a0.a a() {
            if (this.f3846b == null) {
                synchronized (this) {
                    if (this.f3846b == null) {
                        this.f3846b = this.f3845a.a();
                    }
                    if (this.f3846b == null) {
                        this.f3846b = new com.bumptech.glide.load.engine.a0.b();
                    }
                }
            }
            return this.f3846b;
        }

        @VisibleForTesting
        synchronized void b() {
            if (this.f3846b != null) {
                this.f3846b.clear();
            }
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public class d {

        /* renamed from: a  reason: collision with root package name */
        private final l<?> f3847a;

        /* renamed from: b  reason: collision with root package name */
        private final com.bumptech.glide.request.h f3848b;

        d(com.bumptech.glide.request.h hVar, l<?> lVar) {
            this.f3848b = hVar;
            this.f3847a = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f3847a.c(this.f3848b);
            }
        }
    }

    public k(j jVar, a.AbstractC0141a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, com.bumptech.glide.load.engine.b0.a aVar5, boolean z) {
        this(jVar, aVar, aVar2, aVar3, aVar4, aVar5, null, null, null, null, null, null, z);
    }

    @Nullable
    private p<?> b(com.bumptech.glide.load.c cVar) {
        p<?> b2 = this.h.b(cVar);
        if (b2 != null) {
            b2.c();
        }
        return b2;
    }

    private p<?> c(com.bumptech.glide.load.c cVar) {
        p<?> a2 = a(cVar);
        if (a2 != null) {
            a2.c();
            this.h.a(cVar, a2);
        }
        return a2;
    }

    public <R> d a(e eVar, Object obj, com.bumptech.glide.load.c cVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, j jVar, Map<Class<?>, i<?>> map, boolean z, boolean z2, f fVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.request.h hVar, Executor executor) {
        long a2 = k ? g.a() : 0L;
        n a3 = this.f3833b.a(obj, cVar, i2, i3, map, cls, cls2, fVar);
        synchronized (this) {
            p<?> a4 = a(a3, z3, a2);
            if (a4 == null) {
                return a(eVar, obj, cVar, i2, i3, cls, cls2, priority, jVar, map, z, z2, fVar, z3, z4, z5, z6, hVar, executor, a3, a2);
            }
            hVar.a(a4, DataSource.MEMORY_CACHE);
            return null;
        }
    }

    @VisibleForTesting
    k(j jVar, a.AbstractC0141a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, com.bumptech.glide.load.engine.b0.a aVar5, r rVar, o oVar, com.bumptech.glide.load.engine.a aVar6, b bVar, a aVar7, x xVar, boolean z) {
        this.f3834c = jVar;
        this.f = new c(aVar);
        com.bumptech.glide.load.engine.a aVar8 = aVar6 == null ? new com.bumptech.glide.load.engine.a(z) : aVar6;
        this.h = aVar8;
        aVar8.a(this);
        this.f3833b = oVar == null ? new o() : oVar;
        this.f3832a = rVar == null ? new r() : rVar;
        this.f3835d = bVar == null ? new b(aVar2, aVar3, aVar4, aVar5, this, this) : bVar;
        this.g = aVar7 == null ? new a(this.f) : aVar7;
        this.e = xVar == null ? new x() : xVar;
        jVar.a(this);
    }

    public void b(u<?> uVar) {
        if (uVar instanceof p) {
            ((p) uVar).f();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Engine.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3840a;

        /* renamed from: b  reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3841b;

        /* renamed from: c  reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3842c;

        /* renamed from: d  reason: collision with root package name */
        final com.bumptech.glide.load.engine.b0.a f3843d;
        final m e;
        final p.a f;
        final h.a<l<?>> g = com.bumptech.glide.util.n.a.b(k.j, new a());

        /* compiled from: Engine.java */
        /* loaded from: classes.dex */
        class a implements a.d<l<?>> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bumptech.glide.util.n.a.d
            public l<?> a() {
                b bVar = b.this;
                return new l<>(bVar.f3840a, bVar.f3841b, bVar.f3842c, bVar.f3843d, bVar.e, bVar.f, bVar.g);
            }
        }

        b(com.bumptech.glide.load.engine.b0.a aVar, com.bumptech.glide.load.engine.b0.a aVar2, com.bumptech.glide.load.engine.b0.a aVar3, com.bumptech.glide.load.engine.b0.a aVar4, m mVar, p.a aVar5) {
            this.f3840a = aVar;
            this.f3841b = aVar2;
            this.f3842c = aVar3;
            this.f3843d = aVar4;
            this.e = mVar;
            this.f = aVar5;
        }

        @VisibleForTesting
        void a() {
            com.bumptech.glide.util.e.a(this.f3840a);
            com.bumptech.glide.util.e.a(this.f3841b);
            com.bumptech.glide.util.e.a(this.f3842c);
            com.bumptech.glide.util.e.a(this.f3843d);
        }

        <R> l<R> a(com.bumptech.glide.load.c cVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((l) com.bumptech.glide.util.k.a(this.g.a())).a(cVar, z, z2, z3, z4);
        }
    }

    @VisibleForTesting
    public void b() {
        this.f3835d.a();
        this.f.b();
        this.h.b();
    }

    private <R> d a(e eVar, Object obj, com.bumptech.glide.load.c cVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, j jVar, Map<Class<?>, i<?>> map, boolean z, boolean z2, f fVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.request.h hVar, Executor executor, n nVar, long j2) {
        l<?> a2 = this.f3832a.a(nVar, z6);
        if (a2 != null) {
            a2.a(hVar, executor);
            if (k) {
                a("Added to existing load", j2, nVar);
            }
            return new d(hVar, a2);
        }
        l<R> a3 = this.f3835d.a(nVar, z3, z4, z5, z6);
        h<R> a4 = this.g.a(eVar, obj, nVar, cVar, i2, i3, cls, cls2, priority, jVar, map, z, z2, z6, fVar, a3);
        this.f3832a.a((com.bumptech.glide.load.c) nVar, (l<?>) a3);
        a3.a(hVar, executor);
        a3.b(a4);
        if (k) {
            a("Started new load", j2, nVar);
        }
        return new d(hVar, a3);
    }

    @Nullable
    private p<?> a(n nVar, boolean z, long j2) {
        if (!z) {
            return null;
        }
        p<?> b2 = b(nVar);
        if (b2 != null) {
            if (k) {
                a("Loaded resource from active resources", j2, nVar);
            }
            return b2;
        }
        p<?> c2 = c(nVar);
        if (c2 == null) {
            return null;
        }
        if (k) {
            a("Loaded resource from cache", j2, nVar);
        }
        return c2;
    }

    private static void a(String str, long j2, com.bumptech.glide.load.c cVar) {
        Log.v(i, str + " in " + g.a(j2) + "ms, key: " + cVar);
    }

    private p<?> a(com.bumptech.glide.load.c cVar) {
        u<?> a2 = this.f3834c.a(cVar);
        if (a2 == null) {
            return null;
        }
        if (a2 instanceof p) {
            return (p) a2;
        }
        return new p<>(a2, true, true, cVar, this);
    }

    @Override // com.bumptech.glide.load.engine.m
    public synchronized void a(l<?> lVar, com.bumptech.glide.load.c cVar, p<?> pVar) {
        if (pVar != null) {
            if (pVar.e()) {
                this.h.a(cVar, pVar);
            }
        }
        this.f3832a.b(cVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.m
    public synchronized void a(l<?> lVar, com.bumptech.glide.load.c cVar) {
        this.f3832a.b(cVar, lVar);
    }

    @Override // com.bumptech.glide.load.engine.a0.j.a
    public void a(@NonNull u<?> uVar) {
        this.e.a(uVar, true);
    }

    @Override // com.bumptech.glide.load.engine.p.a
    public void a(com.bumptech.glide.load.c cVar, p<?> pVar) {
        this.h.a(cVar);
        if (pVar.e()) {
            this.f3834c.a(cVar, pVar);
        } else {
            this.e.a(pVar, false);
        }
    }

    public void a() {
        this.f.a().clear();
    }
}
