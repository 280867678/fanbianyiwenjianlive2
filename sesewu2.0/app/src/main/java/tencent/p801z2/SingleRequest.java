package tencent.p801z2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import tencent.p023a3.SizeReadyCallback;
import tencent.p023a3.Target;
import tencent.p054b3.NoTransition;
import tencent.p054b3.TransitionFactory;
import tencent.p085c2.GlideBuilder;
import tencent.p085c2.GlideContext;
import tencent.p085c2.Priority;
import tencent.p118d3.C1479j;
import tencent.p118d3.LogTime;
import tencent.p150e3.StateVerifier;
import tencent.p212g2.DataSource;
import tencent.p305j2.Engine;
import tencent.p305j2.GlideException;
import tencent.p305j2.Resource;
import tencent.p429n2.Model;
import tencent.p583s1.outline;
import tencent.p584s2.DrawableDecoderCompat;

/* renamed from: tencent.z2.h */
/* loaded from: classes.dex */
public final class SingleRequest<R> implements AbstractC7120c, SizeReadyCallback, ResourceCallback {

    /* renamed from: D */
    public static final boolean f26881D = Log.isLoggable("Request", 2);

    /* renamed from: A */
    public int f26882A;

    /* renamed from: B */
    public boolean f26883B;

    /* renamed from: C */
    public RuntimeException f26884C;

    /* renamed from: a */
    public final String f26885a;

    /* renamed from: b */
    public final StateVerifier f26886b;

    /* renamed from: c */
    public final Object f26887c;

    /* renamed from: d */
    public final RequestListener<R> f26888d;

    /* renamed from: e */
    public final RequestCoordinator f26889e;

    /* renamed from: f */
    public final Context f26890f;

    /* renamed from: g */
    public final GlideContext f26891g;

    /* renamed from: h */
    public final Object f26892h;

    /* renamed from: i */
    public final Class<R> f26893i;

    /* renamed from: j */
    public final BaseRequestOptions<?> f26894j;

    /* renamed from: k */
    public final int f26895k;

    /* renamed from: l */
    public final int f26896l;

    /* renamed from: m */
    public final Priority f26897m;

    /* renamed from: n */
    public final Target<R> f26898n;

    /* renamed from: o */
    public final List<RequestListener<R>> f26899o;

    /* renamed from: p */
    public final TransitionFactory<? super R> f26900p;

    /* renamed from: q */
    public final Executor f26901q;

    /* renamed from: r */
    public Resource<R> f26902r;

    /* renamed from: s */
    public Engine.C2556d f26903s;

    /* renamed from: t */
    public long f26904t;

    /* renamed from: u */
    public volatile Engine f26905u;

    /* renamed from: v */
    public EnumC7122a f26906v;

    /* renamed from: w */
    public Drawable f26907w;

    /* renamed from: x */
    public Drawable f26908x;

    /* renamed from: y */
    public Drawable f26909y;

    /* renamed from: z */
    public int f26910z;

    /* compiled from: SingleRequest.java */
    /* renamed from: tencent.z2.h$a */
    /* loaded from: classes.dex */
    public enum EnumC7122a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, GlideContext eVar, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> aVar, int i, int i2, Priority gVar, Target<R> hVar, RequestListener<R> eVar2, List<RequestListener<R>> list, RequestCoordinator dVar, Engine lVar, TransitionFactory<? super R> cVar, Executor executor) {
        this.f26885a = f26881D ? String.valueOf(hashCode()) : null;
        this.f26886b = new StateVerifier.C1696b();
        this.f26887c = obj;
        this.f26890f = context;
        this.f26891g = eVar;
        this.f26892h = obj2;
        this.f26893i = cls;
        this.f26894j = aVar;
        this.f26895k = i;
        this.f26896l = i2;
        this.f26897m = gVar;
        this.f26898n = hVar;
        this.f26888d = eVar2;
        this.f26899o = list;
        this.f26889e = dVar;
        this.f26905u = lVar;
        this.f26900p = cVar;
        this.f26901q = executor;
        this.f26906v = EnumC7122a.PENDING;
        if (this.f26884C == null && eVar.f6449h.f6452a.containsKey(GlideBuilder.C1228c.class)) {
            this.f26884C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: a */
    public boolean mo394a() {
        boolean z;
        synchronized (this.f26887c) {
            z = this.f26906v == EnumC7122a.COMPLETE;
        }
        return z;
    }

    @Override // tencent.p023a3.SizeReadyCallback
    /* renamed from: b */
    public void mo406b(int i, int i2) {
        Object obj;
        Throwable th;
        int i3 = i;
        this.f26886b.mo8950a();
        Object obj2 = this.f26887c;
        synchronized (obj2) {
            try {
                boolean z = f26881D;
                if (z) {
                    m399m("Got onSizeReady in " + LogTime.m9262a(this.f26904t));
                }
                if (this.f26906v == EnumC7122a.WAITING_FOR_SIZE) {
                    EnumC7122a aVar = EnumC7122a.RUNNING;
                    this.f26906v = aVar;
                    float f = this.f26894j.f26844b;
                    if (i3 != Integer.MIN_VALUE) {
                        i3 = Math.round(i3 * f);
                    }
                    this.f26910z = i3;
                    this.f26882A = i2 == Integer.MIN_VALUE ? i2 : Math.round(f * i2);
                    if (z) {
                        m399m("finished setup for calling load in " + LogTime.m9262a(this.f26904t));
                    }
                    Engine lVar = this.f26905u;
                    GlideContext eVar = this.f26891g;
                    Object obj3 = this.f26892h;
                    BaseRequestOptions<?> aVar2 = this.f26894j;
                    try {
                        obj = obj2;
                        try {
                            try {
                                this.f26903s = lVar.m7921b(eVar, obj3, aVar2.f26854l, this.f26910z, this.f26882A, aVar2.f26861s, this.f26893i, this.f26897m, aVar2.f26845c, aVar2.f26860r, aVar2.f26855m, aVar2.f26867y, aVar2.f26859q, aVar2.f26851i, aVar2.f26865w, aVar2.f26868z, aVar2.f26866x, this, this.f26901q);
                                if (this.f26906v != aVar) {
                                    this.f26903s = null;
                                }
                                if (z) {
                                    m399m("finished onSizeReady in " + LogTime.m9262a(this.f26904t));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                while (true) {
                                    try {
                                        break;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        obj = obj2;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                obj = obj2;
            }
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: c */
    public boolean mo392c(AbstractC7120c cVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        BaseRequestOptions<?> aVar;
        Priority gVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        BaseRequestOptions<?> aVar2;
        Priority gVar2;
        int size2;
        boolean z;
        if (!(cVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f26887c) {
            i = this.f26895k;
            i2 = this.f26896l;
            obj = this.f26892h;
            cls = this.f26893i;
            aVar = this.f26894j;
            gVar = this.f26897m;
            List<RequestListener<R>> list = this.f26899o;
            size = list != null ? list.size() : 0;
        }
        SingleRequest hVar = (SingleRequest) cVar;
        synchronized (hVar.f26887c) {
            i3 = hVar.f26895k;
            i4 = hVar.f26896l;
            obj2 = hVar.f26892h;
            cls2 = hVar.f26893i;
            aVar2 = hVar.f26894j;
            gVar2 = hVar.f26897m;
            List<RequestListener<R>> list2 = hVar.f26899o;
            size2 = list2 != null ? list2.size() : 0;
        }
        if (i == i3 && i2 == i4) {
            char[] cArr = C1479j.f7212a;
            if (obj == null) {
                z = obj2 == null;
            } else if (obj instanceof Model) {
                z = ((Model) obj).m6890a(obj2);
            } else {
                z = obj.equals(obj2);
            }
            if (z && cls.equals(cls2) && aVar.equals(aVar2) && gVar == gVar2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[Catch: all -> 0x0043, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0011, B:8:0x0013, B:10:0x001b, B:12:0x001f, B:14:0x0023, B:20:0x002f, B:21:0x0038, B:22:0x003a), top: B:29:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // tencent.p801z2.AbstractC7120c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clear() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f26887c
            monitor-enter(r0)
            r5.m405e()     // Catch: java.lang.Throwable -> L43
            tencent.e3.d r1 = r5.f26886b     // Catch: java.lang.Throwable -> L43
            r1.mo8950a()     // Catch: java.lang.Throwable -> L43
            tencent.z2.h$a r1 = r5.f26906v     // Catch: java.lang.Throwable -> L43
            tencent.z2.h$a r2 = tencent.p801z2.SingleRequest.EnumC7122a.CLEARED     // Catch: java.lang.Throwable -> L43
            if (r1 != r2) goto L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            return
        L13:
            r5.m404f()     // Catch: java.lang.Throwable -> L43
            tencent.j2.w<R> r1 = r5.f26902r     // Catch: java.lang.Throwable -> L43
            r3 = 0
            if (r1 == 0) goto L1e
            r5.f26902r = r3     // Catch: java.lang.Throwable -> L43
            goto L1f
        L1e:
            r1 = r3
        L1f:
            tencent.z2.d r3 = r5.f26889e     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L2c
            boolean r3 = r3.mo384k(r5)     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L2a
            goto L2c
        L2a:
            r3 = 0
            goto L2d
        L2c:
            r3 = 1
        L2d:
            if (r3 == 0) goto L38
            tencent.a3.h<R> r3 = r5.f26898n     // Catch: java.lang.Throwable -> L43
            android.graphics.drawable.Drawable r4 = r5.m402i()     // Catch: java.lang.Throwable -> L43
            r3.mo3136g(r4)     // Catch: java.lang.Throwable -> L43
        L38:
            r5.f26906v = r2     // Catch: java.lang.Throwable -> L43
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            if (r1 == 0) goto L42
            tencent.j2.l r0 = r5.f26905u
            r0.m7917f(r1)
        L42:
            return
        L43:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L43
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p801z2.SingleRequest.clear():void");
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: d */
    public boolean mo391d() {
        boolean z;
        synchronized (this.f26887c) {
            z = this.f26906v == EnumC7122a.CLEARED;
        }
        return z;
    }

    /* renamed from: e */
    public final void m405e() {
        if (this.f26883B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    /* renamed from: f */
    public final void m404f() {
        m405e();
        this.f26886b.mo8950a();
        this.f26898n.mo9922a(this);
        Engine.C2556d dVar = this.f26903s;
        if (dVar != null) {
            synchronized (Engine.this) {
                dVar.f11280a.m7908h(dVar.f11281b);
            }
            this.f26903s = null;
        }
    }

    /* renamed from: g */
    public final Drawable m403g() {
        int i;
        if (this.f26909y == null) {
            BaseRequestOptions<?> aVar = this.f26894j;
            Drawable drawable = aVar.f26857o;
            this.f26909y = drawable;
            if (drawable == null && (i = aVar.f26858p) > 0) {
                this.f26909y = m400l(i);
            }
        }
        return this.f26909y;
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: h */
    public void mo387h() {
        synchronized (this.f26887c) {
            m405e();
            this.f26886b.mo8950a();
            int i = LogTime.f7202b;
            this.f26904t = SystemClock.elapsedRealtimeNanos();
            if (this.f26892h == null) {
                if (C1479j.m9247j(this.f26895k, this.f26896l)) {
                    this.f26910z = this.f26895k;
                    this.f26882A = this.f26896l;
                }
                m398n(new GlideException("Received null model"), m403g() == null ? 5 : 3);
                return;
            }
            EnumC7122a aVar = this.f26906v;
            EnumC7122a aVar2 = EnumC7122a.RUNNING;
            if (aVar != aVar2) {
                boolean z = false;
                if (aVar == EnumC7122a.COMPLETE) {
                    m397o(this.f26902r, DataSource.MEMORY_CACHE, false);
                    return;
                }
                EnumC7122a aVar3 = EnumC7122a.WAITING_FOR_SIZE;
                this.f26906v = aVar3;
                if (C1479j.m9247j(this.f26895k, this.f26896l)) {
                    mo406b(this.f26895k, this.f26896l);
                } else {
                    this.f26898n.mo9919h(this);
                }
                EnumC7122a aVar4 = this.f26906v;
                if (aVar4 == aVar2 || aVar4 == aVar3) {
                    RequestCoordinator dVar = this.f26889e;
                    if (dVar == null || dVar.mo390e(this)) {
                        z = true;
                    }
                    if (z) {
                        this.f26898n.mo9921e(m402i());
                    }
                }
                if (f26881D) {
                    m399m("finished run method in " + LogTime.m9262a(this.f26904t));
                }
                return;
            }
            throw new IllegalArgumentException("Cannot restart a running request");
        }
    }

    /* renamed from: i */
    public final Drawable m402i() {
        int i;
        if (this.f26908x == null) {
            BaseRequestOptions<?> aVar = this.f26894j;
            Drawable drawable = aVar.f26849g;
            this.f26908x = drawable;
            if (drawable == null && (i = aVar.f26850h) > 0) {
                this.f26908x = m400l(i);
            }
        }
        return this.f26908x;
    }

    @Override // tencent.p801z2.AbstractC7120c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f26887c) {
            EnumC7122a aVar = this.f26906v;
            if (!(aVar == EnumC7122a.RUNNING || aVar == EnumC7122a.WAITING_FOR_SIZE)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: j */
    public boolean mo385j() {
        boolean z;
        synchronized (this.f26887c) {
            z = this.f26906v == EnumC7122a.COMPLETE;
        }
        return z;
    }

    /* renamed from: k */
    public final boolean m401k() {
        RequestCoordinator dVar = this.f26889e;
        return dVar == null || !dVar.mo388g().mo394a();
    }

    /* renamed from: l */
    public final Drawable m400l(int i) {
        Resources.Theme theme = this.f26894j.f26863u;
        if (theme == null) {
            theme = this.f26890f.getTheme();
        }
        GlideContext eVar = this.f26891g;
        return DrawableDecoderCompat.m3589a(eVar, eVar, i, theme);
    }

    /* renamed from: m */
    public final void m399m(String str) {
        StringBuilder V = outline.m3644V(str, " this: ");
        V.append(this.f26885a);
        Log.v("Request", V.toString());
    }

    /* renamed from: n */
    public final void m398n(GlideException rVar, int i) {
        boolean z;
        this.f26886b.mo8950a();
        synchronized (this.f26887c) {
            rVar.m7895i(this.f26884C);
            int i2 = this.f26891g.f6450i;
            if (i2 <= i) {
                Log.w("Glide", "Load failed for " + this.f26892h + " with size [" + this.f26910z + "x" + this.f26882A + "]", rVar);
                if (i2 <= 4) {
                    rVar.m7899e("Glide");
                }
            }
            this.f26903s = null;
            this.f26906v = EnumC7122a.FAILED;
            boolean z2 = true;
            this.f26883B = true;
            List<RequestListener<R>> list = this.f26899o;
            if (list != null) {
                z = false;
                for (RequestListener<R> eVar : list) {
                    z |= eVar.m407b(rVar, this.f26892h, this.f26898n, m401k());
                }
            } else {
                z = false;
            }
            RequestListener<R> eVar2 = this.f26888d;
            if (eVar2 == null || !eVar2.m407b(rVar, this.f26892h, this.f26898n, m401k())) {
                z2 = false;
            }
            if (!z && !z2) {
                m395q();
            }
            this.f26883B = false;
            RequestCoordinator dVar = this.f26889e;
            if (dVar != null) {
                dVar.mo393b(this);
            }
        }
    }

    /* renamed from: o */
    public void m397o(Resource<?> wVar, DataSource aVar, boolean z) {
        Throwable th;
        this.f26886b.mo8950a();
        Resource<?> wVar2 = null;
        try {
            synchronized (this.f26887c) {
                try {
                    this.f26903s = null;
                    if (wVar == null) {
                        m398n(new GlideException("Expected to receive a Resource<R> with an object of " + this.f26893i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = wVar.get();
                    try {
                        if (obj != null && this.f26893i.isAssignableFrom(obj.getClass())) {
                            RequestCoordinator dVar = this.f26889e;
                            if (!(dVar == null || dVar.mo389f(this))) {
                                this.f26902r = null;
                                this.f26906v = EnumC7122a.COMPLETE;
                                this.f26905u.m7917f(wVar);
                                return;
                            }
                            m396p(wVar, obj, aVar);
                            return;
                        }
                        this.f26902r = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f26893i);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(wVar);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        m398n(new GlideException(sb.toString()), 5);
                        this.f26905u.m7917f(wVar);
                    } catch (Throwable th2) {
                        th = th2;
                        wVar2 = wVar;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (wVar2 != null) {
                this.f26905u.m7917f(wVar2);
            }
            throw th4;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: p */
    public final void m396p(Resource wVar, Object obj, DataSource aVar) {
        boolean z;
        boolean k = m401k();
        this.f26906v = EnumC7122a.COMPLETE;
        this.f26902r = wVar;
        if (this.f26891g.f6450i <= 3) {
            StringBuilder T = outline.m3646T("Finished loading ");
            T.append(obj.getClass().getSimpleName());
            T.append(" from ");
            T.append(aVar);
            T.append(" for ");
            T.append(this.f26892h);
            T.append(" with size [");
            T.append(this.f26910z);
            T.append("x");
            T.append(this.f26882A);
            T.append("] in ");
            T.append(LogTime.m9262a(this.f26904t));
            T.append(" ms");
            Log.d("Glide", T.toString());
        }
        boolean z2 = true;
        this.f26883B = true;
        try {
            List<RequestListener<R>> list = this.f26899o;
            if (list != null) {
                z = false;
                for (RequestListener<R> eVar : list) {
                    z |= eVar.m408a(obj, this.f26892h, this.f26898n, aVar, k);
                }
            } else {
                z = false;
            }
            RequestListener<R> eVar2 = this.f26888d;
            if (eVar2 == null || !eVar2.m408a(obj, this.f26892h, this.f26898n, aVar, k)) {
                z2 = false;
            }
            if (!z2 && !z) {
                Objects.requireNonNull(this.f26900p);
                this.f26898n.mo3137b(obj, NoTransition.f5718a);
            }
            this.f26883B = false;
            RequestCoordinator dVar = this.f26889e;
            if (dVar != null) {
                dVar.mo386i(this);
            }
        } catch (Throwable th) {
            this.f26883B = false;
            throw th;
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    public void pause() {
        synchronized (this.f26887c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    /* renamed from: q */
    public final void m395q() {
        int i;
        RequestCoordinator dVar = this.f26889e;
        if (dVar == null || dVar.mo390e(this)) {
            Drawable drawable = null;
            if (this.f26892h == null) {
                drawable = m403g();
            }
            if (drawable == null) {
                if (this.f26907w == null) {
                    BaseRequestOptions<?> aVar = this.f26894j;
                    Drawable drawable2 = aVar.f26847e;
                    this.f26907w = drawable2;
                    if (drawable2 == null && (i = aVar.f26848f) > 0) {
                        this.f26907w = m400l(i);
                    }
                }
                drawable = this.f26907w;
            }
            if (drawable == null) {
                drawable = m402i();
            }
            this.f26898n.mo9923c(drawable);
        }
    }
}
