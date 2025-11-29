package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.f;
import com.bumptech.glide.load.j.d;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.util.g;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SourceGenerator.java */
/* loaded from: classes.dex */
public class y implements f, f.a {
    private static final String v0 = "SourceGenerator";
    private final g<?> o0;
    private final f.a p0;
    private int q0;
    private c r0;
    private Object s0;
    private volatile n.a<?> t0;
    private d u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(g<?> gVar, f.a aVar) {
        this.o0 = gVar;
        this.p0 = aVar;
    }

    private void b(n.a<?> aVar) {
        this.t0.f3967c.a(this.o0.j(), new a(aVar));
    }

    private boolean c() {
        return this.q0 < this.o0.g().size();
    }

    @Override // com.bumptech.glide.load.engine.f
    public boolean a() {
        Object obj = this.s0;
        if (obj != null) {
            this.s0 = null;
            a(obj);
        }
        c cVar = this.r0;
        if (cVar != null && cVar.a()) {
            return true;
        }
        this.r0 = null;
        this.t0 = null;
        boolean z = false;
        while (!z && c()) {
            List<n.a<?>> g = this.o0.g();
            int i = this.q0;
            this.q0 = i + 1;
            this.t0 = g.get(i);
            if (this.t0 != null && (this.o0.e().a(this.t0.f3967c.c()) || this.o0.c(this.t0.f3967c.a()))) {
                b(this.t0);
                z = true;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.load.engine.f
    public void cancel() {
        n.a<?> aVar = this.t0;
        if (aVar != null) {
            aVar.f3967c.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SourceGenerator.java */
    /* loaded from: classes.dex */
    public class a implements d.a<Object> {
        final /* synthetic */ n.a o0;

        a(n.a aVar) {
            this.o0 = aVar;
        }

        @Override // com.bumptech.glide.load.j.d.a
        public void a(@Nullable Object obj) {
            if (y.this.a(this.o0)) {
                y.this.a(this.o0, obj);
            }
        }

        @Override // com.bumptech.glide.load.j.d.a
        public void a(@NonNull Exception exc) {
            if (y.this.a(this.o0)) {
                y.this.a(this.o0, exc);
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void b() {
        throw new UnsupportedOperationException();
    }

    boolean a(n.a<?> aVar) {
        n.a<?> aVar2 = this.t0;
        return aVar2 != null && aVar2 == aVar;
    }

    /* JADX WARN: Finally extract failed */
    private void a(Object obj) {
        long a2 = g.a();
        try {
            com.bumptech.glide.load.a<X> a3 = this.o0.a((g<?>) obj);
            e eVar = new e(a3, obj, this.o0.i());
            this.u0 = new d(this.t0.f3965a, this.o0.l());
            this.o0.d().a(this.u0, eVar);
            if (Log.isLoggable(v0, 2)) {
                Log.v(v0, "Finished encoding source to cache, key: " + this.u0 + ", data: " + obj + ", encoder: " + a3 + ", duration: " + g.a(a2));
            }
            this.t0.f3967c.b();
            this.r0 = new c(Collections.singletonList(this.t0.f3965a), this.o0, this);
        } catch (Throwable th) {
            this.t0.f3967c.b();
            throw th;
        }
    }

    void a(n.a<?> aVar, Object obj) {
        j e = this.o0.e();
        if (obj == null || !e.a(aVar.f3967c.c())) {
            f.a aVar2 = this.p0;
            c cVar = aVar.f3965a;
            d<?> dVar = aVar.f3967c;
            aVar2.a(cVar, obj, dVar, dVar.c(), this.u0);
            return;
        }
        this.s0 = obj;
        this.p0.b();
    }

    void a(n.a<?> aVar, @NonNull Exception exc) {
        f.a aVar2 = this.p0;
        d dVar = this.u0;
        d<?> dVar2 = aVar.f3967c;
        aVar2.a(dVar, exc, dVar2, dVar2.c());
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(c cVar, Object obj, d<?> dVar, DataSource dataSource, c cVar2) {
        this.p0.a(cVar, obj, dVar, this.t0.f3967c.c(), cVar);
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(c cVar, Exception exc, d<?> dVar, DataSource dataSource) {
        this.p0.a(cVar, exc, dVar, this.t0.f3967c.c());
    }
}
