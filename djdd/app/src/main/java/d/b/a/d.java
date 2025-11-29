package d.b.a;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import d.b.a.q.p.a0.a;
import d.b.a.q.p.a0.h;
import d.b.a.q.p.a0.i;
import d.b.a.q.p.a0.l;
import d.b.a.q.p.b0.a;
import d.b.a.q.p.j;
import d.b.a.q.p.z.b;
import d.b.a.q.p.z.e;
import d.b.a.q.p.z.k;
import d.b.a.r.f;
import d.b.a.r.l;
import d.b.a.u.g;
import java.util.Map;

/* compiled from: GlideBuilder.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    private j f6244b;

    /* renamed from: c  reason: collision with root package name */
    private e f6245c;

    /* renamed from: d  reason: collision with root package name */
    private b f6246d;

    /* renamed from: e  reason: collision with root package name */
    private d.b.a.q.p.a0.j f6247e;

    /* renamed from: f  reason: collision with root package name */
    private a f6248f;

    /* renamed from: g  reason: collision with root package name */
    private a f6249g;

    /* renamed from: h  reason: collision with root package name */
    private a.AbstractC0166a f6250h;

    /* renamed from: i  reason: collision with root package name */
    private l f6251i;

    /* renamed from: j  reason: collision with root package name */
    private d.b.a.r.d f6252j;
    @h0
    private l.b m;
    private d.b.a.q.p.b0.a n;
    private boolean o;

    /* renamed from: a  reason: collision with root package name */
    private final Map<Class<?>, m<?, ?>> f6243a = new a.b.v.l.a();

    /* renamed from: k  reason: collision with root package name */
    private int f6253k = 4;
    private g l = new g();

    @g0
    public d a(@h0 e eVar) {
        this.f6245c = eVar;
        return this;
    }

    @g0
    public d b(@h0 d.b.a.q.p.b0.a aVar) {
        this.f6249g = aVar;
        return this;
    }

    @Deprecated
    public d c(@h0 d.b.a.q.p.b0.a aVar) {
        return d(aVar);
    }

    @g0
    public d d(@h0 d.b.a.q.p.b0.a aVar) {
        this.f6248f = aVar;
        return this;
    }

    @g0
    public d a(@h0 b bVar) {
        this.f6246d = bVar;
        return this;
    }

    @g0
    public d a(@h0 d.b.a.q.p.a0.j jVar) {
        this.f6247e = jVar;
        return this;
    }

    @g0
    public d a(@h0 a.AbstractC0166a aVar) {
        this.f6250h = aVar;
        return this;
    }

    @g0
    public d a(@h0 d.b.a.q.p.b0.a aVar) {
        this.n = aVar;
        return this;
    }

    @g0
    public d a(@h0 g gVar) {
        this.l = gVar;
        return this;
    }

    @g0
    public <T> d a(@g0 Class<T> cls, @h0 m<?, T> mVar) {
        this.f6243a.put(cls, mVar);
        return this;
    }

    @g0
    public d a(@g0 l.a aVar) {
        return a(aVar.a());
    }

    @g0
    public d a(@h0 d.b.a.q.p.a0.l lVar) {
        this.f6251i = lVar;
        return this;
    }

    @g0
    public d a(@h0 d.b.a.r.d dVar) {
        this.f6252j = dVar;
        return this;
    }

    @g0
    public d a(int i2) {
        if (i2 < 2 || i2 > 6) {
            throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
        }
        this.f6253k = i2;
        return this;
    }

    @g0
    public d a(boolean z) {
        this.o = z;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@h0 l.b bVar) {
        this.m = bVar;
    }

    d a(j jVar) {
        this.f6244b = jVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @g0
    public c a(@g0 Context context) {
        if (this.f6248f == null) {
            this.f6248f = d.b.a.q.p.b0.a.d();
        }
        if (this.f6249g == null) {
            this.f6249g = d.b.a.q.p.b0.a.c();
        }
        if (this.n == null) {
            this.n = d.b.a.q.p.b0.a.b();
        }
        if (this.f6251i == null) {
            this.f6251i = new l.a(context).a();
        }
        if (this.f6252j == null) {
            this.f6252j = new f();
        }
        if (this.f6245c == null) {
            int b2 = this.f6251i.b();
            if (b2 > 0) {
                this.f6245c = new k(b2);
            } else {
                this.f6245c = new d.b.a.q.p.z.f();
            }
        }
        if (this.f6246d == null) {
            this.f6246d = new d.b.a.q.p.z.j(this.f6251i.a());
        }
        if (this.f6247e == null) {
            this.f6247e = new i(this.f6251i.c());
        }
        if (this.f6250h == null) {
            this.f6250h = new h(context);
        }
        if (this.f6244b == null) {
            this.f6244b = new j(this.f6247e, this.f6250h, this.f6249g, this.f6248f, d.b.a.q.p.b0.a.e(), d.b.a.q.p.b0.a.b(), this.o);
        }
        return new c(context, this.f6244b, this.f6247e, this.f6245c, this.f6246d, new d.b.a.r.l(this.m), this.f6252j, this.f6253k, this.l.M(), this.f6243a);
    }
}
