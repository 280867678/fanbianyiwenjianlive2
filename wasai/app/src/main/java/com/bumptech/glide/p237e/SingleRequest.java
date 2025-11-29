package com.bumptech.glide.p237e;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p025v4.p033f.C0357k;
import android.util.Log;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p245b.Engine;
import com.bumptech.glide.load.p245b.GlideException;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p252d.p255c.DrawableDecoderCompat;
import com.bumptech.glide.p237e.p238a.SizeReadyCallback;
import com.bumptech.glide.p237e.p238a.Target;
import com.bumptech.glide.p237e.p239b.TransitionFactory;
import com.bumptech.glide.p241g.C2726k;
import com.bumptech.glide.p241g.LogTime;
import com.bumptech.glide.p241g.p242a.FactoryPools;
import com.bumptech.glide.p241g.p242a.StateVerifier;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.e.j */
/* loaded from: classes.dex */
public final class SingleRequest<R> implements SizeReadyCallback, AbstractC2707d, ResourceCallback, FactoryPools.AbstractC2718c {

    /* renamed from: a */
    private static final C0357k.AbstractC0358a<SingleRequest<?>> f13578a = FactoryPools.m11253a(150, new FactoryPools.AbstractC2716a<SingleRequest<?>>() { // from class: com.bumptech.glide.e.j.1
        /* renamed from: a */
        public SingleRequest<?> mo10805b() {
            return new SingleRequest<>();
        }
    });

    /* renamed from: c */
    private static final boolean f13579c = Log.isLoggable("Request", 2);

    /* renamed from: A */
    private Drawable f13580A;

    /* renamed from: B */
    private int f13581B;

    /* renamed from: C */
    private int f13582C;

    /* renamed from: D */
    private RuntimeException f13583D;

    /* renamed from: b */
    private boolean f13584b;

    /* renamed from: d */
    private final String f13585d;

    /* renamed from: e */
    private final StateVerifier f13586e;

    /* renamed from: f */
    private RequestListener<R> f13587f;

    /* renamed from: g */
    private RequestCoordinator f13588g;

    /* renamed from: h */
    private Context f13589h;

    /* renamed from: i */
    private GlideContext f13590i;

    /* renamed from: j */
    private Object f13591j;

    /* renamed from: k */
    private Class<R> f13592k;

    /* renamed from: l */
    private BaseRequestOptions<?> f13593l;

    /* renamed from: m */
    private int f13594m;

    /* renamed from: n */
    private int f13595n;

    /* renamed from: o */
    private Priority f13596o;

    /* renamed from: p */
    private Target<R> f13597p;

    /* renamed from: q */
    private List<RequestListener<R>> f13598q;

    /* renamed from: r */
    private Engine f13599r;

    /* renamed from: s */
    private TransitionFactory<? super R> f13600s;

    /* renamed from: t */
    private Executor f13601t;

    /* renamed from: u */
    private Resource<R> f13602u;

    /* renamed from: v */
    private Engine.C2800d f13603v;

    /* renamed from: w */
    private long f13604w;

    /* renamed from: x */
    private EnumC2710a f13605x;

    /* renamed from: y */
    private Drawable f13606y;

    /* renamed from: z */
    private Drawable f13607z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingleRequest.java */
    /* renamed from: com.bumptech.glide.e.j$a */
    /* loaded from: classes.dex */
    public enum EnumC2710a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    /* renamed from: a */
    public static <R> SingleRequest<R> m11307a(Context context, GlideContext eVar, Object obj, Class<R> cls, BaseRequestOptions<?> aVar, int i, int i2, Priority gVar, Target<R> hVar, RequestListener<R> gVar2, List<RequestListener<R>> list, RequestCoordinator eVar2, Engine kVar, TransitionFactory<? super R> eVar3, Executor executor) {
        SingleRequest<R> jVar = (SingleRequest<R>) f13578a.mo11247a();
        if (jVar == null) {
            jVar = new SingleRequest<>();
        }
        jVar.m11299b(context, eVar, obj, cls, aVar, i, i2, gVar, hVar, gVar2, list, eVar2, kVar, eVar3, executor);
        return jVar;
    }

    SingleRequest() {
        this.f13585d = f13579c ? String.valueOf(super.hashCode()) : null;
        this.f13586e = StateVerifier.m11240a();
    }

    /* renamed from: b */
    private synchronized void m11299b(Context context, GlideContext eVar, Object obj, Class<R> cls, BaseRequestOptions<?> aVar, int i, int i2, Priority gVar, Target<R> hVar, RequestListener<R> gVar2, List<RequestListener<R>> list, RequestCoordinator eVar2, Engine kVar, TransitionFactory<? super R> eVar3, Executor executor) {
        this.f13589h = context;
        this.f13590i = eVar;
        this.f13591j = obj;
        this.f13592k = cls;
        this.f13593l = aVar;
        this.f13594m = i;
        this.f13595n = i2;
        this.f13596o = gVar;
        this.f13597p = hVar;
        this.f13587f = gVar2;
        this.f13598q = list;
        this.f13588g = eVar2;
        this.f13599r = kVar;
        this.f13600s = eVar3;
        this.f13601t = executor;
        this.f13605x = EnumC2710a.PENDING;
        if (this.f13583D == null && eVar.m11422g()) {
            this.f13583D = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.p241g.p242a.FactoryPools.AbstractC2718c
    /* renamed from: e_ */
    public StateVerifier mo10807e_() {
        return this.f13586e;
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: h */
    public synchronized void mo11271h() {
        m11297j();
        this.f13589h = null;
        this.f13590i = null;
        this.f13591j = null;
        this.f13592k = null;
        this.f13593l = null;
        this.f13594m = -1;
        this.f13595n = -1;
        this.f13597p = null;
        this.f13598q = null;
        this.f13587f = null;
        this.f13588g = null;
        this.f13600s = null;
        this.f13603v = null;
        this.f13606y = null;
        this.f13607z = null;
        this.f13580A = null;
        this.f13581B = -1;
        this.f13582C = -1;
        this.f13583D = null;
        f13578a.mo11246a(this);
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: a */
    public synchronized void mo11285a() {
        m11297j();
        this.f13586e.mo11238b();
        this.f13604w = LogTime.m11226a();
        if (this.f13591j == null) {
            if (C2726k.m11205a(this.f13594m, this.f13595n)) {
                this.f13581B = this.f13594m;
                this.f13582C = this.f13595n;
            }
            m11304a(new GlideException("Received null model"), m11294m() == null ? 5 : 3);
        } else if (this.f13605x == EnumC2710a.RUNNING) {
            throw new IllegalArgumentException("Cannot restart a running request");
        } else if (this.f13605x == EnumC2710a.COMPLETE) {
            mo11302a((Resource<?>) this.f13602u, DataSource.MEMORY_CACHE);
        } else {
            this.f13605x = EnumC2710a.WAITING_FOR_SIZE;
            if (C2726k.m11205a(this.f13594m, this.f13595n)) {
                mo11308a(this.f13594m, this.f13595n);
            } else {
                this.f13597p.mo11321a((SizeReadyCallback) this);
            }
            if ((this.f13605x == EnumC2710a.RUNNING || this.f13605x == EnumC2710a.WAITING_FOR_SIZE) && m11290q()) {
                this.f13597p.mo11318b(m11295l());
            }
            if (f13579c) {
                m11300a("finished run method in " + LogTime.m11225a(this.f13604w));
            }
        }
    }

    /* renamed from: i */
    private void m11298i() {
        m11297j();
        this.f13586e.mo11238b();
        this.f13597p.mo11317b(this);
        Engine.C2800d dVar = this.f13603v;
        if (dVar != null) {
            dVar.m10866a();
            this.f13603v = null;
        }
    }

    /* renamed from: j */
    private void m11297j() {
        if (this.f13584b) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: b */
    public synchronized void mo11282b() {
        m11297j();
        this.f13586e.mo11238b();
        if (this.f13605x != EnumC2710a.CLEARED) {
            m11298i();
            if (this.f13602u != null) {
                m11303a((Resource<?>) this.f13602u);
            }
            if (m11291p()) {
                this.f13597p.mo11322a(m11295l());
            }
            this.f13605x = EnumC2710a.CLEARED;
        }
    }

    /* renamed from: a */
    private void m11303a(Resource<?> vVar) {
        this.f13599r.m10877a(vVar);
        this.f13602u = null;
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: c */
    public synchronized boolean mo11280c() {
        boolean z;
        if (this.f13605x != EnumC2710a.RUNNING) {
            if (this.f13605x != EnumC2710a.WAITING_FOR_SIZE) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: d */
    public synchronized boolean mo11278d() {
        return this.f13605x == EnumC2710a.COMPLETE;
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: e */
    public synchronized boolean mo11276e() {
        return mo11278d();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: f */
    public synchronized boolean mo11274f() {
        return this.f13605x == EnumC2710a.CLEARED;
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: g */
    public synchronized boolean mo11272g() {
        return this.f13605x == EnumC2710a.FAILED;
    }

    /* renamed from: k */
    private Drawable m11296k() {
        if (this.f13606y == null) {
            this.f13606y = this.f13593l.m11365u();
            if (this.f13606y == null && this.f13593l.m11364v() > 0) {
                this.f13606y = m11310a(this.f13593l.m11364v());
            }
        }
        return this.f13606y;
    }

    /* renamed from: l */
    private Drawable m11295l() {
        if (this.f13607z == null) {
            this.f13607z = this.f13593l.m11362x();
            if (this.f13607z == null && this.f13593l.m11363w() > 0) {
                this.f13607z = m11310a(this.f13593l.m11363w());
            }
        }
        return this.f13607z;
    }

    /* renamed from: m */
    private Drawable m11294m() {
        if (this.f13580A == null) {
            this.f13580A = this.f13593l.m11360z();
            if (this.f13580A == null && this.f13593l.m11361y() > 0) {
                this.f13580A = m11310a(this.f13593l.m11361y());
            }
        }
        return this.f13580A;
    }

    /* renamed from: a */
    private Drawable m11310a(int i) {
        return DrawableDecoderCompat.m10581a(this.f13590i, i, this.f13593l.m11421A() != null ? this.f13593l.m11421A() : this.f13589h.getTheme());
    }

    /* renamed from: n */
    private synchronized void m11293n() {
        if (m11290q()) {
            Drawable drawable = null;
            if (this.f13591j == null) {
                drawable = m11294m();
            }
            if (drawable == null) {
                drawable = m11296k();
            }
            if (drawable == null) {
                drawable = m11295l();
            }
            this.f13597p.mo3929c(drawable);
        }
    }

    @Override // com.bumptech.glide.p237e.p238a.SizeReadyCallback
    /* renamed from: a */
    public synchronized void mo11308a(int i, int i2) {
        Throwable th;
        try {
            this.f13586e.mo11238b();
            if (f13579c) {
                m11300a("Got onSizeReady in " + LogTime.m11225a(this.f13604w));
            }
            if (this.f13605x == EnumC2710a.WAITING_FOR_SIZE) {
                this.f13605x = EnumC2710a.RUNNING;
                float I = this.f13593l.m11413I();
                this.f13581B = m11309a(i, I);
                this.f13582C = m11309a(i2, I);
                if (f13579c) {
                    m11300a("finished setup for calling load in " + LogTime.m11225a(this.f13604w));
                }
                try {
                    try {
                        this.f13603v = this.f13599r.m10878a(this.f13590i, this.f13591j, this.f13593l.m11419C(), this.f13581B, this.f13582C, this.f13593l.m11367s(), this.f13592k, this.f13596o, this.f13593l.m11366t(), this.f13593l.m11370p(), this.f13593l.m11369q(), this.f13593l.m11412J(), this.f13593l.m11368r(), this.f13593l.m11420B(), this.f13593l.m11411K(), this.f13593l.m11410L(), this.f13593l.m11409M(), this, this.f13601t);
                        if (this.f13605x != EnumC2710a.RUNNING) {
                            this.f13603v = null;
                        }
                        if (f13579c) {
                            m11300a("finished onSizeReady in " + LogTime.m11225a(this.f13604w));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: a */
    private static int m11309a(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    /* renamed from: o */
    private boolean m11292o() {
        RequestCoordinator eVar = this.f13588g;
        return eVar == null || eVar.mo11281b(this);
    }

    /* renamed from: p */
    private boolean m11291p() {
        RequestCoordinator eVar = this.f13588g;
        return eVar == null || eVar.mo11277d(this);
    }

    /* renamed from: q */
    private boolean m11290q() {
        RequestCoordinator eVar = this.f13588g;
        return eVar == null || eVar.mo11279c(this);
    }

    /* renamed from: r */
    private boolean m11289r() {
        RequestCoordinator eVar = this.f13588g;
        return eVar == null || !eVar.mo11270i();
    }

    /* renamed from: s */
    private void m11288s() {
        RequestCoordinator eVar = this.f13588g;
        if (eVar != null) {
            eVar.mo11275e(this);
        }
    }

    /* renamed from: t */
    private void m11287t() {
        RequestCoordinator eVar = this.f13588g;
        if (eVar != null) {
            eVar.mo11273f(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.p237e.ResourceCallback
    /* renamed from: a */
    public synchronized void mo11302a(Resource<?> vVar, DataSource aVar) {
        this.f13586e.mo11238b();
        this.f13603v = null;
        if (vVar == null) {
            mo11305a(new GlideException("Expected to receive a Resource<R> with an object of " + this.f13592k + " inside, but instead got null."));
            return;
        }
        Object d = vVar.mo10575d();
        if (d != null && this.f13592k.isAssignableFrom(d.getClass())) {
            if (!m11292o()) {
                m11303a(vVar);
                this.f13605x = EnumC2710a.COMPLETE;
                return;
            }
            m11301a(vVar, d, aVar);
            return;
        }
        m11303a(vVar);
        StringBuilder sb = new StringBuilder();
        sb.append("Expected to receive an object of ");
        sb.append(this.f13592k);
        sb.append(" but instead got ");
        sb.append(d != null ? d.getClass() : "");
        sb.append("{");
        sb.append(d);
        sb.append("} inside Resource{");
        sb.append(vVar);
        sb.append("}.");
        sb.append(d != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
        mo11305a(new GlideException(sb.toString()));
    }

    /* renamed from: a */
    private synchronized void m11301a(Resource<R> vVar, R r, DataSource aVar) {
        boolean z;
        boolean r2 = m11289r();
        this.f13605x = EnumC2710a.COMPLETE;
        this.f13602u = vVar;
        if (this.f13590i.m11424e() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + aVar + " for " + this.f13591j + " with size [" + this.f13581B + "x" + this.f13582C + "] in " + LogTime.m11225a(this.f13604w) + " ms");
        }
        boolean z2 = true;
        this.f13584b = true;
        if (this.f13598q != null) {
            z = false;
            for (RequestListener<R> gVar : this.f13598q) {
                z |= gVar.onResourceReady(r, this.f13591j, this.f13597p, aVar, r2);
            }
        } else {
            z = false;
        }
        if (this.f13587f == null || !this.f13587f.onResourceReady(r, this.f13591j, this.f13597p, aVar, r2)) {
            z2 = false;
        }
        if (!z2 && !z) {
            this.f13597p.mo3930a(r, this.f13600s.mo11324a(aVar, r2));
        }
        this.f13584b = false;
        m11288s();
    }

    @Override // com.bumptech.glide.p237e.ResourceCallback
    /* renamed from: a */
    public synchronized void mo11305a(GlideException qVar) {
        m11304a(qVar, 5);
    }

    /* renamed from: a */
    private synchronized void m11304a(GlideException qVar, int i) {
        boolean z;
        this.f13586e.mo11238b();
        qVar.m10825a(this.f13583D);
        int e = this.f13590i.m11424e();
        if (e <= i) {
            Log.w("Glide", "Load failed for " + this.f13591j + " with size [" + this.f13581B + "x" + this.f13582C + "]", qVar);
            if (e <= 4) {
                qVar.m10824a("Glide");
            }
        }
        this.f13603v = null;
        this.f13605x = EnumC2710a.FAILED;
        boolean z2 = true;
        this.f13584b = true;
        if (this.f13598q != null) {
            z = false;
            for (RequestListener<R> gVar : this.f13598q) {
                z |= gVar.onLoadFailed(qVar, this.f13591j, this.f13597p, m11289r());
            }
        } else {
            z = false;
        }
        if (this.f13587f == null || !this.f13587f.onLoadFailed(qVar, this.f13591j, this.f13597p, m11289r())) {
            z2 = false;
        }
        if (!z && !z2) {
            m11293n();
        }
        this.f13584b = false;
        m11287t();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: a */
    public synchronized boolean mo11284a(AbstractC2707d dVar) {
        boolean z = false;
        if (!(dVar instanceof SingleRequest)) {
            return false;
        }
        SingleRequest<?> jVar = (SingleRequest) dVar;
        synchronized (jVar) {
            if (this.f13594m == jVar.f13594m && this.f13595n == jVar.f13595n && C2726k.m11192b(this.f13591j, jVar.f13591j) && this.f13592k.equals(jVar.f13592k) && this.f13593l.equals(jVar.f13593l) && this.f13596o == jVar.f13596o && m11306a(jVar)) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    private synchronized boolean m11306a(SingleRequest<?> jVar) {
        boolean z;
        synchronized (jVar) {
            z = false;
            if ((this.f13598q == null ? 0 : this.f13598q.size()) == (jVar.f13598q == null ? 0 : jVar.f13598q.size())) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: a */
    private void m11300a(String str) {
        Log.v("Request", str + " this: " + this.f13585d);
    }
}
