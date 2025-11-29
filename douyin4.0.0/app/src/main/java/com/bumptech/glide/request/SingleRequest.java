package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.p151b.DrawableDecoderCompat;
import com.bumptech.glide.request.p155a.SizeReadyCallback;
import com.bumptech.glide.request.p155a.Target;
import com.bumptech.glide.request.p156b.TransitionFactory;
import com.bumptech.glide.util.C2281l;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.p157a.StateVerifier;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.request.i */
/* loaded from: classes.dex */
public final class SingleRequest<R> implements SizeReadyCallback, Request, ResourceCallback {

    /* renamed from: b */
    private static final String f14278b = "Glide";
    @Nullable
    @GuardedBy("requestLock")

    /* renamed from: A */
    private Drawable f14280A;
    @Nullable
    @GuardedBy("requestLock")

    /* renamed from: B */
    private Drawable f14281B;
    @GuardedBy("requestLock")

    /* renamed from: C */
    private int f14282C;
    @GuardedBy("requestLock")

    /* renamed from: D */
    private int f14283D;
    @GuardedBy("requestLock")

    /* renamed from: E */
    private boolean f14284E;
    @Nullable

    /* renamed from: F */
    private RuntimeException f14285F;
    @Nullable

    /* renamed from: d */
    private final String f14286d;

    /* renamed from: e */
    private final StateVerifier f14287e;

    /* renamed from: f */
    private final Object f14288f;
    @Nullable

    /* renamed from: g */
    private final RequestListener<R> f14289g;

    /* renamed from: h */
    private final RequestCoordinator f14290h;

    /* renamed from: i */
    private final Context f14291i;

    /* renamed from: j */
    private final GlideContext f14292j;
    @Nullable

    /* renamed from: k */
    private final Object f14293k;

    /* renamed from: l */
    private final Class<R> f14294l;

    /* renamed from: m */
    private final BaseRequestOptions<?> f14295m;

    /* renamed from: n */
    private final int f14296n;

    /* renamed from: o */
    private final int f14297o;

    /* renamed from: p */
    private final Priority f14298p;

    /* renamed from: q */
    private final Target<R> f14299q;
    @Nullable

    /* renamed from: r */
    private final List<RequestListener<R>> f14300r;

    /* renamed from: s */
    private final TransitionFactory<? super R> f14301s;

    /* renamed from: t */
    private final Executor f14302t;
    @GuardedBy("requestLock")

    /* renamed from: u */
    private Resource<R> f14303u;
    @GuardedBy("requestLock")

    /* renamed from: v */
    private Engine.C2191d f14304v;
    @GuardedBy("requestLock")

    /* renamed from: w */
    private long f14305w;

    /* renamed from: x */
    private volatile Engine f14306x;
    @GuardedBy("requestLock")

    /* renamed from: y */
    private EnumC2264a f14307y;
    @Nullable
    @GuardedBy("requestLock")

    /* renamed from: z */
    private Drawable f14308z;

    /* renamed from: a */
    private static final String f14277a = "Request";

    /* renamed from: c */
    private static final boolean f14279c = Log.isLoggable(f14277a, 2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingleRequest.java */
    /* renamed from: com.bumptech.glide.request.i$a */
    /* loaded from: classes.dex */
    public enum EnumC2264a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    /* renamed from: a */
    public static <R> SingleRequest<R> m27423a(Context context, GlideContext eVar, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> aVar, int i, int i2, Priority priority, Target<R> pVar, RequestListener<R> fVar, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine kVar, TransitionFactory<? super R> gVar, Executor executor) {
        return new SingleRequest<>(context, eVar, obj, obj2, cls, aVar, i, i2, priority, pVar, fVar, list, requestCoordinator, kVar, gVar, executor);
    }

    private SingleRequest(Context context, GlideContext eVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, BaseRequestOptions<?> aVar, int i, int i2, Priority priority, Target<R> pVar, @Nullable RequestListener<R> fVar, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine kVar, TransitionFactory<? super R> gVar, Executor executor) {
        this.f14286d = f14279c ? String.valueOf(super.hashCode()) : null;
        this.f14287e = StateVerifier.m27359a();
        this.f14288f = obj;
        this.f14291i = context;
        this.f14292j = eVar;
        this.f14293k = obj2;
        this.f14294l = cls;
        this.f14295m = aVar;
        this.f14296n = i;
        this.f14297o = i2;
        this.f14298p = priority;
        this.f14299q = pVar;
        this.f14289g = fVar;
        this.f14300r = list;
        this.f14290h = requestCoordinator;
        this.f14306x = kVar;
        this.f14301s = gVar;
        this.f14302t = executor;
        this.f14307y = EnumC2264a.PENDING;
        if (this.f14285F == null && eVar.m28564g()) {
            this.f14285F = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public void mo27404a() {
        synchronized (this.f14288f) {
            m27415j();
            this.f14287e.mo27357b();
            this.f14305w = LogTime.m27341a();
            if (this.f14293k == null) {
                if (C2281l.m27313a(this.f14296n, this.f14297o)) {
                    this.f14282C = this.f14296n;
                    this.f14283D = this.f14297o;
                }
                m27421a(new GlideException("Received null model"), m27412m() == null ? 5 : 3);
            } else if (this.f14307y == EnumC2264a.RUNNING) {
                throw new IllegalArgumentException("Cannot restart a running request");
            } else if (this.f14307y == EnumC2264a.COMPLETE) {
                mo27420a((Resource<?>) this.f14303u, DataSource.MEMORY_CACHE);
            } else {
                this.f14307y = EnumC2264a.WAITING_FOR_SIZE;
                if (C2281l.m27313a(this.f14296n, this.f14297o)) {
                    mo27294a(this.f14296n, this.f14297o);
                } else {
                    this.f14299q.mo27461a((SizeReadyCallback) this);
                }
                if ((this.f14307y == EnumC2264a.RUNNING || this.f14307y == EnumC2264a.WAITING_FOR_SIZE) && m27408q()) {
                    this.f14299q.mo27462a(m27413l());
                }
                if (f14279c) {
                    m27418a("finished run method in " + LogTime.m27340a(this.f14305w));
                }
            }
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: i */
    private void m27416i() {
        m27415j();
        this.f14287e.mo27357b();
        this.f14299q.mo27457b(this);
        Engine.C2191d dVar = this.f14304v;
        if (dVar != null) {
            dVar.m27990a();
            this.f14304v = null;
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    private void m27415j() {
        if (this.f14284E) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public void mo27401b() {
        Resource<R> uVar;
        synchronized (this.f14288f) {
            m27415j();
            this.f14287e.mo27357b();
            if (this.f14307y != EnumC2264a.CLEARED) {
                m27416i();
                if (this.f14303u != null) {
                    uVar = this.f14303u;
                    this.f14303u = null;
                } else {
                    uVar = null;
                }
                if (m27409p()) {
                    this.f14299q.mo27455c(m27413l());
                }
                this.f14307y = EnumC2264a.CLEARED;
                if (uVar != null) {
                    this.f14306x.m28003a((Resource<?>) uVar);
                }
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: c */
    public void mo27399c() {
        synchronized (this.f14288f) {
            if (mo27397d()) {
                mo27401b();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo27397d() {
        boolean z;
        synchronized (this.f14288f) {
            if (!(this.f14307y == EnumC2264a.RUNNING || this.f14307y == EnumC2264a.WAITING_FOR_SIZE)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public boolean mo27395e() {
        boolean z;
        synchronized (this.f14288f) {
            z = this.f14307y == EnumC2264a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: f */
    public boolean mo27393f() {
        boolean z;
        synchronized (this.f14288f) {
            z = this.f14307y == EnumC2264a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: g */
    public boolean mo27391g() {
        boolean z;
        synchronized (this.f14288f) {
            z = this.f14307y == EnumC2264a.COMPLETE;
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private Drawable m27414k() {
        if (this.f14308z == null) {
            this.f14308z = this.f14295m.m27582D();
            if (this.f14308z == null && this.f14295m.m27581E() > 0) {
                this.f14308z = m27425a(this.f14295m.m27581E());
            }
        }
        return this.f14308z;
    }

    @GuardedBy("requestLock")
    /* renamed from: l */
    private Drawable m27413l() {
        if (this.f14280A == null) {
            this.f14280A = this.f14295m.m27579G();
            if (this.f14280A == null && this.f14295m.m27580F() > 0) {
                this.f14280A = m27425a(this.f14295m.m27580F());
            }
        }
        return this.f14280A;
    }

    @GuardedBy("requestLock")
    /* renamed from: m */
    private Drawable m27412m() {
        if (this.f14281B == null) {
            this.f14281B = this.f14295m.m27577I();
            if (this.f14281B == null && this.f14295m.m27578H() > 0) {
                this.f14281B = m27425a(this.f14295m.m27578H());
            }
        }
        return this.f14281B;
    }

    @GuardedBy("requestLock")
    /* renamed from: a */
    private Drawable m27425a(@DrawableRes int i) {
        return DrawableDecoderCompat.m27911a(this.f14292j, i, this.f14295m.m27576J() != null ? this.f14295m.m27576J() : this.f14291i.getTheme());
    }

    @GuardedBy("requestLock")
    /* renamed from: n */
    private void m27411n() {
        if (m27408q()) {
            Drawable drawable = null;
            if (this.f14293k == null) {
                drawable = m27412m();
            }
            if (drawable == null) {
                drawable = m27414k();
            }
            if (drawable == null) {
                drawable = m27413l();
            }
            this.f14299q.mo7037b(drawable);
        }
    }

    @Override // com.bumptech.glide.request.p155a.SizeReadyCallback
    /* renamed from: a */
    public void mo27294a(int i, int i2) {
        Object obj;
        this.f14287e.mo27357b();
        Object obj2 = this.f14288f;
        synchronized (obj2) {
            try {
                try {
                    if (f14279c) {
                        m27418a("Got onSizeReady in " + LogTime.m27340a(this.f14305w));
                    }
                    if (this.f14307y == EnumC2264a.WAITING_FOR_SIZE) {
                        this.f14307y = EnumC2264a.RUNNING;
                        float R = this.f14295m.m27568R();
                        this.f14282C = m27424a(i, R);
                        this.f14283D = m27424a(i2, R);
                        if (f14279c) {
                            m27418a("finished setup for calling load in " + LogTime.m27340a(this.f14305w));
                        }
                        obj = obj2;
                        try {
                            this.f14304v = this.f14306x.m28007a(this.f14292j, this.f14293k, this.f14295m.m27574L(), this.f14282C, this.f14283D, this.f14295m.m27584B(), this.f14294l, this.f14298p, this.f14295m.m27583C(), this.f14295m.m27546y(), this.f14295m.m27545z(), this.f14295m.m27567S(), this.f14295m.m27585A(), this.f14295m.m27575K(), this.f14295m.m27566T(), this.f14295m.m27565U(), this.f14295m.m27564V(), this, this.f14302t);
                            if (this.f14307y != EnumC2264a.RUNNING) {
                                this.f14304v = null;
                            }
                            if (f14279c) {
                                m27418a("finished onSizeReady in " + LogTime.m27340a(this.f14305w));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    /* renamed from: a */
    private static int m27424a(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    @GuardedBy("requestLock")
    /* renamed from: o */
    private boolean m27410o() {
        RequestCoordinator requestCoordinator = this.f14290h;
        return requestCoordinator == null || requestCoordinator.mo27400b(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: p */
    private boolean m27409p() {
        RequestCoordinator requestCoordinator = this.f14290h;
        return requestCoordinator == null || requestCoordinator.mo27396d(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: q */
    private boolean m27408q() {
        RequestCoordinator requestCoordinator = this.f14290h;
        return requestCoordinator == null || requestCoordinator.mo27398c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: r */
    private boolean m27407r() {
        RequestCoordinator requestCoordinator = this.f14290h;
        return requestCoordinator == null || !requestCoordinator.mo27390h().mo27391g();
    }

    @GuardedBy("requestLock")
    /* renamed from: s */
    private void m27406s() {
        RequestCoordinator requestCoordinator = this.f14290h;
        if (requestCoordinator != null) {
            requestCoordinator.mo27394e(this);
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: t */
    private void m27405t() {
        RequestCoordinator requestCoordinator = this.f14290h;
        if (requestCoordinator != null) {
            requestCoordinator.mo27392f(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        r5.f14306x.m28003a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
        r5.f14306x.m28003a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b1, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.ResourceCallback
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo27420a(com.bumptech.glide.load.engine.Resource<?> r6, com.bumptech.glide.load.DataSource r7) {
        /*
            r5 = this;
            com.bumptech.glide.util.a.c r0 = r5.f14287e
            r0.mo27357b()
            r0 = 0
            java.lang.Object r1 = r5.f14288f     // Catch: all -> 0x00bc
            monitor-enter(r1)     // Catch: all -> 0x00bc
            r5.f14304v = r0     // Catch: all -> 0x00b2
            if (r6 != 0) goto L_0x002f
            com.bumptech.glide.load.engine.GlideException r6 = new com.bumptech.glide.load.engine.GlideException     // Catch: all -> 0x00b2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x00b2
            r7.<init>()     // Catch: all -> 0x00b2
            java.lang.String r2 = "Expected to receive a Resource<R> with an object of "
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.Class<R> r2 = r5.f14294l     // Catch: all -> 0x00b2
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.String r2 = " inside, but instead got null."
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.String r7 = r7.toString()     // Catch: all -> 0x00b2
            r6.<init>(r7)     // Catch: all -> 0x00b2
            r5.mo27422a(r6)     // Catch: all -> 0x00b2
            monitor-exit(r1)     // Catch: all -> 0x00b2
            return
        L_0x002f:
            java.lang.Object r2 = r6.mo27750d()     // Catch: all -> 0x00b2
            if (r2 == 0) goto L_0x005c
            java.lang.Class<R> r3 = r5.f14294l     // Catch: all -> 0x00b2
            java.lang.Class r4 = r2.getClass()     // Catch: all -> 0x00b2
            boolean r3 = r3.isAssignableFrom(r4)     // Catch: all -> 0x00b2
            if (r3 != 0) goto L_0x0042
            goto L_0x005c
        L_0x0042:
            boolean r3 = r5.m27410o()     // Catch: all -> 0x00b2
            if (r3 != 0) goto L_0x0057
            r5.f14303u = r0     // Catch: all -> 0x00ba
            com.bumptech.glide.request.i$a r7 = com.bumptech.glide.request.SingleRequest.EnumC2264a.COMPLETE     // Catch: all -> 0x00ba
            r5.f14307y = r7     // Catch: all -> 0x00ba
            monitor-exit(r1)     // Catch: all -> 0x00ba
            if (r6 == 0) goto L_0x0056
            com.bumptech.glide.load.engine.k r7 = r5.f14306x
            r7.m28003a(r6)
        L_0x0056:
            return
        L_0x0057:
            r5.m27419a(r6, r2, r7)     // Catch: all -> 0x00b2
            monitor-exit(r1)     // Catch: all -> 0x00b2
            return
        L_0x005c:
            r5.f14303u = r0     // Catch: all -> 0x00ba
            com.bumptech.glide.load.engine.GlideException r7 = new com.bumptech.glide.load.engine.GlideException     // Catch: all -> 0x00ba
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00ba
            r0.<init>()     // Catch: all -> 0x00ba
            java.lang.String r3 = "Expected to receive an object of "
            r0.append(r3)     // Catch: all -> 0x00ba
            java.lang.Class<R> r3 = r5.f14294l     // Catch: all -> 0x00ba
            r0.append(r3)     // Catch: all -> 0x00ba
            java.lang.String r3 = " but instead got "
            r0.append(r3)     // Catch: all -> 0x00ba
            if (r2 == 0) goto L_0x007b
            java.lang.Class r3 = r2.getClass()     // Catch: all -> 0x00ba
            goto L_0x007d
        L_0x007b:
            java.lang.String r3 = ""
        L_0x007d:
            r0.append(r3)     // Catch: all -> 0x00ba
            java.lang.String r3 = "{"
            r0.append(r3)     // Catch: all -> 0x00ba
            r0.append(r2)     // Catch: all -> 0x00ba
            java.lang.String r3 = "} inside Resource{"
            r0.append(r3)     // Catch: all -> 0x00ba
            r0.append(r6)     // Catch: all -> 0x00ba
            java.lang.String r3 = "}."
            r0.append(r3)     // Catch: all -> 0x00ba
            if (r2 == 0) goto L_0x009a
            java.lang.String r2 = ""
            goto L_0x009c
        L_0x009a:
            java.lang.String r2 = " To indicate failure return a null Resource object, rather than a Resource object containing null data."
        L_0x009c:
            r0.append(r2)     // Catch: all -> 0x00ba
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x00ba
            r7.<init>(r0)     // Catch: all -> 0x00ba
            r5.mo27422a(r7)     // Catch: all -> 0x00ba
            monitor-exit(r1)     // Catch: all -> 0x00ba
            if (r6 == 0) goto L_0x00b1
            com.bumptech.glide.load.engine.k r7 = r5.f14306x
            r7.m28003a(r6)
        L_0x00b1:
            return
        L_0x00b2:
            r6 = move-exception
            r7 = r6
            r6 = r0
        L_0x00b5:
            monitor-exit(r1)     // Catch: all -> 0x00ba
            throw r7     // Catch: all -> 0x00b7
        L_0x00b7:
            r7 = move-exception
            r0 = r6
            goto L_0x00bd
        L_0x00ba:
            r7 = move-exception
            goto L_0x00b5
        L_0x00bc:
            r7 = move-exception
        L_0x00bd:
            if (r0 == 0) goto L_0x00c4
            com.bumptech.glide.load.engine.k r6 = r5.f14306x
            r6.m28003a(r0)
        L_0x00c4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.mo27420a(com.bumptech.glide.load.engine.u, com.bumptech.glide.load.DataSource):void");
    }

    /* JADX WARN: Finally extract failed */
    @GuardedBy("requestLock")
    /* renamed from: a */
    private void m27419a(Resource<R> uVar, R r, DataSource dataSource) {
        boolean z;
        boolean r2 = m27407r();
        this.f14307y = EnumC2264a.COMPLETE;
        this.f14303u = uVar;
        if (this.f14292j.m28566e() <= 3) {
            Log.d(f14278b, "Finished loading " + r.getClass().getSimpleName() + " from " + dataSource + " for " + this.f14293k + " with size [" + this.f14282C + "x" + this.f14283D + "] in " + LogTime.m27340a(this.f14305w) + " ms");
        }
        boolean z2 = true;
        this.f14284E = true;
        try {
            if (this.f14300r != null) {
                z = false;
                for (RequestListener<R> fVar : this.f14300r) {
                    z |= fVar.mo6381a(r, this.f14293k, this.f14299q, dataSource, r2);
                }
            } else {
                z = false;
            }
            if (this.f14289g == null || !this.f14289g.mo6381a(r, this.f14293k, this.f14299q, dataSource, r2)) {
                z2 = false;
            }
            if (!z2 && !z) {
                this.f14299q.mo7038a(r, this.f14301s.mo27467a(dataSource, r2));
            }
            this.f14284E = false;
            m27406s();
        } catch (Throwable th) {
            this.f14284E = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    /* renamed from: a */
    public void mo27422a(GlideException glideException) {
        m27421a(glideException, 5);
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    /* renamed from: h */
    public Object mo27417h() {
        this.f14287e.mo27357b();
        return this.f14288f;
    }

    /* renamed from: a */
    private void m27421a(GlideException glideException, int i) {
        boolean z;
        this.f14287e.mo27357b();
        synchronized (this.f14288f) {
            glideException.setOrigin(this.f14285F);
            int e = this.f14292j.m28566e();
            if (e <= i) {
                Log.w(f14278b, "Load failed for " + this.f14293k + " with size [" + this.f14282C + "x" + this.f14283D + "]", glideException);
                if (e <= 4) {
                    glideException.logRootCauses(f14278b);
                }
            }
            this.f14304v = null;
            this.f14307y = EnumC2264a.FAILED;
            boolean z2 = true;
            this.f14284E = true;
            if (this.f14300r != null) {
                z = false;
                for (RequestListener<R> fVar : this.f14300r) {
                    z |= fVar.mo6382a(glideException, this.f14293k, this.f14299q, m27407r());
                }
            } else {
                z = false;
            }
            if (this.f14289g == null || !this.f14289g.mo6382a(glideException, this.f14293k, this.f14299q, m27407r())) {
                z2 = false;
            }
            if (!z && !z2) {
                m27411n();
            }
            this.f14284E = false;
            m27405t();
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo27403a(Request dVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        BaseRequestOptions<?> aVar;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        BaseRequestOptions<?> aVar2;
        Priority priority2;
        int size2;
        if (!(dVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f14288f) {
            i = this.f14296n;
            i2 = this.f14297o;
            obj = this.f14293k;
            cls = this.f14294l;
            aVar = this.f14295m;
            priority = this.f14298p;
            size = this.f14300r != null ? this.f14300r.size() : 0;
        }
        SingleRequest iVar = (SingleRequest) dVar;
        synchronized (iVar.f14288f) {
            i3 = iVar.f14296n;
            i4 = iVar.f14297o;
            obj2 = iVar.f14293k;
            cls2 = iVar.f14294l;
            aVar2 = iVar.f14295m;
            priority2 = iVar.f14298p;
            size2 = iVar.f14300r != null ? iVar.f14300r.size() : 0;
        }
        return i == i3 && i2 == i4 && C2281l.m27298b(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2;
    }

    /* renamed from: a */
    private void m27418a(String str) {
        Log.v(f14277a, str + " this: " + this.f14286d);
    }
}
