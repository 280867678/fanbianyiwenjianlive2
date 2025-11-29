package d.b.a.q.p;

import a.b.a.g0;
import android.util.Log;
import d.b.a.q.a;
import d.b.a.q.h;
import d.b.a.q.o.d;
import d.b.a.q.p.e;
import d.b.a.q.q.n;
import d.b.a.w.f;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SourceGenerator.java */
/* loaded from: classes.dex */
public class y implements e, d.a<Object>, e.a {

    /* renamed from: h  reason: collision with root package name */
    private static final String f6745h = "SourceGenerator";

    /* renamed from: a  reason: collision with root package name */
    private final f<?> f6746a;

    /* renamed from: b  reason: collision with root package name */
    private final e.a f6747b;

    /* renamed from: c  reason: collision with root package name */
    private int f6748c;

    /* renamed from: d  reason: collision with root package name */
    private b f6749d;

    /* renamed from: e  reason: collision with root package name */
    private Object f6750e;

    /* renamed from: f  reason: collision with root package name */
    private volatile n.a<?> f6751f;

    /* renamed from: g  reason: collision with root package name */
    private c f6752g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(f<?> fVar, e.a aVar) {
        this.f6746a = fVar;
        this.f6747b = aVar;
    }

    /* JADX WARN: Finally extract failed */
    private void b(Object obj) {
        long a2 = f.a();
        try {
            d.b.a.q.d<X> a3 = this.f6746a.a((f<?>) obj);
            d dVar = new d(a3, obj, this.f6746a.i());
            this.f6752g = new c(this.f6751f.f6870a, this.f6746a.l());
            this.f6746a.d().a(this.f6752g, dVar);
            if (Log.isLoggable(f6745h, 2)) {
                Log.v(f6745h, "Finished encoding source to cache, key: " + this.f6752g + ", data: " + obj + ", encoder: " + a3 + ", duration: " + f.a(a2));
            }
            this.f6751f.f6872c.b();
            this.f6749d = new b(Collections.singletonList(this.f6751f.f6870a), this.f6746a, this);
        } catch (Throwable th) {
            this.f6751f.f6872c.b();
            throw th;
        }
    }

    private boolean c() {
        return this.f6748c < this.f6746a.g().size();
    }

    @Override // d.b.a.q.p.e
    public boolean a() {
        Object obj = this.f6750e;
        if (obj != null) {
            this.f6750e = null;
            b(obj);
        }
        b bVar = this.f6749d;
        if (bVar != null && bVar.a()) {
            return true;
        }
        this.f6749d = null;
        this.f6751f = null;
        boolean z = false;
        while (!z && c()) {
            List<n.a<?>> g2 = this.f6746a.g();
            int i2 = this.f6748c;
            this.f6748c = i2 + 1;
            this.f6751f = g2.get(i2);
            if (this.f6751f != null && (this.f6746a.e().a(this.f6751f.f6872c.c()) || this.f6746a.c(this.f6751f.f6872c.a()))) {
                this.f6751f.f6872c.a(this.f6746a.j(), this);
                z = true;
            }
        }
        return z;
    }

    @Override // d.b.a.q.p.e
    public void cancel() {
        n.a<?> aVar = this.f6751f;
        if (aVar != null) {
            aVar.f6872c.cancel();
        }
    }

    @Override // d.b.a.q.o.d.a
    public void a(Object obj) {
        i e2 = this.f6746a.e();
        if (obj == null || !e2.a(this.f6751f.f6872c.c())) {
            this.f6747b.a(this.f6751f.f6870a, obj, this.f6751f.f6872c, this.f6751f.f6872c.c(), this.f6752g);
            return;
        }
        this.f6750e = obj;
        this.f6747b.b();
    }

    @Override // d.b.a.q.p.e.a
    public void b() {
        throw new UnsupportedOperationException();
    }

    @Override // d.b.a.q.o.d.a
    public void a(@g0 Exception exc) {
        this.f6747b.a(this.f6752g, exc, this.f6751f.f6872c, this.f6751f.f6872c.c());
    }

    @Override // d.b.a.q.p.e.a
    public void a(h hVar, Object obj, d<?> dVar, a aVar, h hVar2) {
        this.f6747b.a(hVar, obj, dVar, this.f6751f.f6872c.c(), hVar);
    }

    @Override // d.b.a.q.p.e.a
    public void a(h hVar, Exception exc, d<?> dVar, a aVar) {
        this.f6747b.a(hVar, exc, dVar, this.f6751f.f6872c.c());
    }
}
