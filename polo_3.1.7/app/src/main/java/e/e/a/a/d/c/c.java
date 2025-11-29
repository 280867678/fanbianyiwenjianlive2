package e.e.a.a.d.c;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import e.e.a.a.c.b;
import e.e.a.a.d.c.a;
import e.e.a.a.d.c.a.d;
import e.e.a.a.d.c.c;
import e.e.a.a.d.c.g;

/* loaded from: classes.dex */
public abstract class c<O extends a.d, R extends c> {

    /* renamed from: a  reason: collision with root package name */
    public Context f8639a;

    /* renamed from: b  reason: collision with root package name */
    public a<O> f8640b;

    /* renamed from: c  reason: collision with root package name */
    public O f8641c;

    /* renamed from: d  reason: collision with root package name */
    public j f8642d;

    /* renamed from: e  reason: collision with root package name */
    public e.e.a.a.e.a f8643e;

    public c(Context context, a<O> aVar, O o, e.e.a.a.e.a aVar2) {
        b.a(context, "Null context is not permitted.");
        b.a(aVar, "Api must not be null.");
        this.f8639a = context.getApplicationContext();
        e.e.a.a.c.a.a(this.f8639a);
        this.f8640b = aVar;
        this.f8641c = o;
        this.f8643e = aVar2;
        this.f8642d = j.a(this.f8639a);
        this.f8642d.a(this, this.f8643e);
    }

    public a<O> a() {
        return this.f8640b;
    }

    public boolean b() {
        return j.a(this);
    }

    public R a(f fVar) {
        a(fVar, new Handler(Looper.getMainLooper()));
        return this;
    }

    public R a(f fVar, Handler handler) {
        this.f8642d.a(this, fVar, handler);
        return this;
    }

    public <TResult> e.e.a.a.f.a<TResult> a(Looper looper, g.b<TResult> bVar, g.a<TResult> aVar) {
        e.e.a.a.c.a.a("color doRegisterListener");
        e.e.a.a.f.b bVar2 = new e.e.a.a.f.b();
        j.a(this, new g(looper, bVar2, bVar, aVar));
        return bVar2;
    }
}
