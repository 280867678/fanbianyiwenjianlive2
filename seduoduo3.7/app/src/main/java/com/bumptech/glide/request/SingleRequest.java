package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback {

    /* renamed from: a */
    public static final boolean f12221a = Log.isLoggable("Request", 2);

    /* renamed from: A */
    public int f12222A;

    /* renamed from: B */
    public int f12223B;

    /* renamed from: C */
    public boolean f12224C;
    @Nullable

    /* renamed from: D */
    public RuntimeException f12225D;
    @Nullable

    /* renamed from: b */
    public final String f12226b;

    /* renamed from: c */
    public final StateVerifier f12227c;

    /* renamed from: d */
    public final Object f12228d;
    @Nullable

    /* renamed from: e */
    public final RequestListener<R> f12229e;

    /* renamed from: f */
    public final RequestCoordinator f12230f;

    /* renamed from: g */
    public final Context f12231g;

    /* renamed from: h */
    public final GlideContext f12232h;
    @Nullable

    /* renamed from: i */
    public final Object f12233i;

    /* renamed from: j */
    public final Class<R> f12234j;

    /* renamed from: k */
    public final BaseRequestOptions<?> f12235k;

    /* renamed from: l */
    public final int f12236l;

    /* renamed from: m */
    public final int f12237m;

    /* renamed from: n */
    public final Priority f12238n;

    /* renamed from: o */
    public final Target<R> f12239o;
    @Nullable

    /* renamed from: p */
    public final List<RequestListener<R>> f12240p;

    /* renamed from: q */
    public final TransitionFactory<? super R> f12241q;

    /* renamed from: r */
    public final Executor f12242r;

    /* renamed from: s */
    public Resource<R> f12243s;

    /* renamed from: t */
    public Engine.LoadStatus f12244t;

    /* renamed from: u */
    public long f12245u;

    /* renamed from: v */
    public volatile Engine f12246v;

    /* renamed from: w */
    public Status f12247w;
    @Nullable

    /* renamed from: x */
    public Drawable f12248x;
    @Nullable

    /* renamed from: y */
    public Drawable f12249y;
    @Nullable

    /* renamed from: z */
    public Drawable f12250z;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, GlideContext glideContext, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i, int i2, Priority priority, Target<R> target, @Nullable RequestListener<R> requestListener, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        this.f12226b = f12221a ? String.valueOf(super.hashCode()) : null;
        this.f12227c = StateVerifier.m32031a();
        this.f12228d = obj;
        this.f12231g = context;
        this.f12232h = glideContext;
        this.f12233i = obj2;
        this.f12234j = cls;
        this.f12235k = baseRequestOptions;
        this.f12236l = i;
        this.f12237m = i2;
        this.f12238n = priority;
        this.f12239o = target;
        this.f12229e = requestListener;
        this.f12240p = list;
        this.f12230f = requestCoordinator;
        this.f12246v = engine;
        this.f12241q = transitionFactory;
        this.f12242r = executor;
        this.f12247w = Status.PENDING;
        if (this.f12225D == null && glideContext.m33188e().m33185a(GlideBuilder.LogRequestOrigins.class)) {
            this.f12225D = new RuntimeException("Glide request origin trace");
        }
    }

    /* renamed from: a */
    public static <R> SingleRequest<R> m32219a(Context context, GlideContext glideContext, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i, int i2, Priority priority, Target<R> target, RequestListener<R> requestListener, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        return new SingleRequest<>(context, glideContext, obj, obj2, cls, baseRequestOptions, i, i2, priority, target, requestListener, list, requestCoordinator, engine, transitionFactory, executor);
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public boolean mo32198b() {
        boolean z;
        synchronized (this.f12228d) {
            z = this.f12247w == Status.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: c */
    public boolean mo32196c() {
        boolean z;
        synchronized (this.f12228d) {
            z = this.f12247w == Status.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        Resource<R> resource;
        synchronized (this.f12228d) {
            m32213f();
            this.f12227c.mo32029b();
            if (this.f12247w != Status.CLEARED) {
                m32209j();
                if (this.f12243s != null) {
                    resource = this.f12243s;
                    this.f12243s = null;
                } else {
                    resource = null;
                }
                if (m32212g()) {
                    this.f12239o.mo32146b(m32206m());
                }
                this.f12247w = Status.CLEARED;
                if (resource != null) {
                    this.f12246v.m32890b((Resource<?>) resource);
                }
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo32194d() {
        boolean z;
        synchronized (this.f12228d) {
            z = this.f12247w == Status.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public void mo32192e() {
        synchronized (this.f12228d) {
            m32213f();
            this.f12227c.mo32029b();
            this.f12245u = LogTime.m32096a();
            if (this.f12233i == null) {
                if (Util.m32059b(this.f12236l, this.f12237m)) {
                    this.f12222A = this.f12236l;
                    this.f12223B = this.f12237m;
                }
                m32217a(new GlideException("Received null model"), m32207l() == null ? 5 : 3);
            } else if (this.f12247w == Status.RUNNING) {
                throw new IllegalArgumentException("Cannot restart a running request");
            } else if (this.f12247w == Status.COMPLETE) {
                mo32216a(this.f12243s, DataSource.MEMORY_CACHE, false);
            } else {
                this.f12247w = Status.WAITING_FOR_SIZE;
                if (Util.m32059b(this.f12236l, this.f12237m)) {
                    mo32052a(this.f12236l, this.f12237m);
                } else {
                    this.f12239o.mo32145b(this);
                }
                if ((this.f12247w == Status.RUNNING || this.f12247w == Status.WAITING_FOR_SIZE) && m32211h()) {
                    this.f12239o.mo32150a(m32206m());
                }
                if (f12221a) {
                    m32214a("finished run method in " + LogTime.m32095a(this.f12245u));
                }
            }
        }
    }

    /* renamed from: f */
    public final void m32213f() {
        if (this.f12224C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    /* renamed from: g */
    public final boolean m32212g() {
        RequestCoordinator requestCoordinator = this.f12230f;
        return requestCoordinator == null || requestCoordinator.mo32189f(this);
    }

    /* renamed from: h */
    public final boolean m32211h() {
        RequestCoordinator requestCoordinator = this.f12230f;
        return requestCoordinator == null || requestCoordinator.mo32197b(this);
    }

    /* renamed from: i */
    public final boolean m32210i() {
        RequestCoordinator requestCoordinator = this.f12230f;
        return requestCoordinator == null || requestCoordinator.mo32195c(this);
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z;
        synchronized (this.f12228d) {
            if (!(this.f12247w == Status.RUNNING || this.f12247w == Status.WAITING_FOR_SIZE)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: j */
    public final void m32209j() {
        m32213f();
        this.f12227c.mo32029b();
        this.f12239o.mo32148a((SizeReadyCallback) this);
        Engine.LoadStatus loadStatus = this.f12244t;
        if (loadStatus != null) {
            loadStatus.m32885a();
            this.f12244t = null;
        }
    }

    /* renamed from: k */
    public final Drawable m32208k() {
        if (this.f12248x == null) {
            this.f12248x = this.f12235k.m32254g();
            if (this.f12248x == null && this.f12235k.m32255f() > 0) {
                this.f12248x = m32221a(this.f12235k.m32255f());
            }
        }
        return this.f12248x;
    }

    /* renamed from: l */
    public final Drawable m32207l() {
        if (this.f12250z == null) {
            this.f12250z = this.f12235k.m32253h();
            if (this.f12250z == null && this.f12235k.m32252i() > 0) {
                this.f12250z = m32221a(this.f12235k.m32252i());
            }
        }
        return this.f12250z;
    }

    /* renamed from: m */
    public final Drawable m32206m() {
        if (this.f12249y == null) {
            this.f12249y = this.f12235k.m32247n();
            if (this.f12249y == null && this.f12235k.m32246o() > 0) {
                this.f12249y = m32221a(this.f12235k.m32246o());
            }
        }
        return this.f12249y;
    }

    /* renamed from: n */
    public final boolean m32205n() {
        RequestCoordinator requestCoordinator = this.f12230f;
        return requestCoordinator == null || !requestCoordinator.getRoot().mo32196c();
    }

    /* renamed from: o */
    public final void m32204o() {
        RequestCoordinator requestCoordinator = this.f12230f;
        if (requestCoordinator != null) {
            requestCoordinator.mo32193d(this);
        }
    }

    /* renamed from: p */
    public final void m32203p() {
        RequestCoordinator requestCoordinator = this.f12230f;
        if (requestCoordinator != null) {
            requestCoordinator.mo32191e(this);
        }
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        synchronized (this.f12228d) {
            if (isRunning()) {
                clear();
            }
        }
    }

    /* renamed from: q */
    public final void m32202q() {
        if (m32211h()) {
            Drawable drawable = null;
            if (this.f12233i == null) {
                drawable = m32207l();
            }
            if (drawable == null) {
                drawable = m32208k();
            }
            if (drawable == null) {
                drawable = m32206m();
            }
            this.f12239o.mo32049c(drawable);
        }
    }

    /* renamed from: a */
    public final Drawable m32221a(@DrawableRes int i) {
        return DrawableDecoderCompat.m32450a(this.f12232h, i, this.f12235k.m32241t() != null ? this.f12235k.m32241t() : this.f12231g.getTheme());
    }

    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    /* renamed from: a */
    public void mo32052a(int i, int i2) {
        Object obj;
        this.f12227c.mo32029b();
        Object obj2 = this.f12228d;
        synchronized (obj2) {
            try {
                try {
                    if (f12221a) {
                        m32214a("Got onSizeReady in " + LogTime.m32095a(this.f12245u));
                    }
                    if (this.f12247w == Status.WAITING_FOR_SIZE) {
                        this.f12247w = Status.RUNNING;
                        float s = this.f12235k.m32242s();
                        this.f12222A = m32220a(i, s);
                        this.f12223B = m32220a(i2, s);
                        if (f12221a) {
                            m32214a("finished setup for calling load in " + LogTime.m32095a(this.f12245u));
                        }
                        obj = obj2;
                        try {
                            this.f12244t = this.f12246v.m32896a(this.f12232h, this.f12233i, this.f12235k.m32243r(), this.f12222A, this.f12223B, this.f12235k.m32244q(), this.f12234j, this.f12238n, this.f12235k.m32256e(), this.f12235k.m32240u(), this.f12235k.m32270G(), this.f12235k.m32272E(), this.f12235k.m32250k(), this.f12235k.m32274A(), this.f12235k.m32238w(), this.f12235k.m32239v(), this.f12235k.m32251j(), this, this.f12242r);
                            if (this.f12247w != Status.RUNNING) {
                                this.f12244t = null;
                            }
                            if (f12221a) {
                                m32214a("finished onSizeReady in " + LogTime.m32095a(this.f12245u));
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
    public static int m32220a(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        if (r6 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        r5.f12246v.m32890b(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
        if (r6 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
        r5.f12246v.m32890b(r6);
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
    public void mo32216a(com.bumptech.glide.load.engine.Resource<?> r6, com.bumptech.glide.load.DataSource r7, boolean r8) {
        /*
            r5 = this;
            com.bumptech.glide.util.pool.StateVerifier r0 = r5.f12227c
            r0.mo32029b()
            r0 = 0
            java.lang.Object r1 = r5.f12228d     // Catch: java.lang.Throwable -> Lbc
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lbc
            r5.f12244t = r0     // Catch: java.lang.Throwable -> Lb2
            if (r6 != 0) goto L2f
            com.bumptech.glide.load.engine.GlideException r6 = new com.bumptech.glide.load.engine.GlideException     // Catch: java.lang.Throwable -> Lb2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb2
            r7.<init>()     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r8 = "Expected to receive a Resource<R> with an object of "
            r7.append(r8)     // Catch: java.lang.Throwable -> Lb2
            java.lang.Class<R> r8 = r5.f12234j     // Catch: java.lang.Throwable -> Lb2
            r7.append(r8)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r8 = " inside, but instead got null."
            r7.append(r8)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb2
            r6.<init>(r7)     // Catch: java.lang.Throwable -> Lb2
            r5.mo32218a(r6)     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb2
            return
        L2f:
            java.lang.Object r2 = r6.get()     // Catch: java.lang.Throwable -> Lb2
            if (r2 == 0) goto L5c
            java.lang.Class<R> r3 = r5.f12234j     // Catch: java.lang.Throwable -> Lb2
            java.lang.Class r4 = r2.getClass()     // Catch: java.lang.Throwable -> Lb2
            boolean r3 = r3.isAssignableFrom(r4)     // Catch: java.lang.Throwable -> Lb2
            if (r3 != 0) goto L42
            goto L5c
        L42:
            boolean r3 = r5.m32210i()     // Catch: java.lang.Throwable -> Lb2
            if (r3 != 0) goto L57
            r5.f12243s = r0     // Catch: java.lang.Throwable -> Lba
            com.bumptech.glide.request.SingleRequest$Status r7 = com.bumptech.glide.request.SingleRequest.Status.COMPLETE     // Catch: java.lang.Throwable -> Lba
            r5.f12247w = r7     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lba
            if (r6 == 0) goto L56
            com.bumptech.glide.load.engine.Engine r7 = r5.f12246v
            r7.m32890b(r6)
        L56:
            return
        L57:
            r5.m32215a(r6, r2, r7, r8)     // Catch: java.lang.Throwable -> Lb2
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb2
            return
        L5c:
            r5.f12243s = r0     // Catch: java.lang.Throwable -> Lba
            com.bumptech.glide.load.engine.GlideException r7 = new com.bumptech.glide.load.engine.GlideException     // Catch: java.lang.Throwable -> Lba
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lba
            r8.<init>()     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = "Expected to receive an object of "
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.Class<R> r0 = r5.f12234j     // Catch: java.lang.Throwable -> Lba
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = " but instead got "
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            if (r2 == 0) goto L7b
            java.lang.Class r0 = r2.getClass()     // Catch: java.lang.Throwable -> Lba
            goto L7d
        L7b:
            java.lang.String r0 = ""
        L7d:
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = "{"
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            r8.append(r2)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = "} inside Resource{"
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            r8.append(r6)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = "}."
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            if (r2 == 0) goto L9a
            java.lang.String r0 = ""
            goto L9c
        L9a:
            java.lang.String r0 = " To indicate failure return a null Resource object, rather than a Resource object containing null data."
        L9c:
            r8.append(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> Lba
            r7.<init>(r8)     // Catch: java.lang.Throwable -> Lba
            r5.mo32218a(r7)     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lba
            if (r6 == 0) goto Lb1
            com.bumptech.glide.load.engine.Engine r7 = r5.f12246v
            r7.m32890b(r6)
        Lb1:
            return
        Lb2:
            r6 = move-exception
            r7 = r6
            r6 = r0
        Lb5:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lba
            throw r7     // Catch: java.lang.Throwable -> Lb7
        Lb7:
            r7 = move-exception
            r0 = r6
            goto Lbd
        Lba:
            r7 = move-exception
            goto Lb5
        Lbc:
            r7 = move-exception
        Lbd:
            if (r0 == 0) goto Lc4
            com.bumptech.glide.load.engine.Engine r6 = r5.f12246v
            r6.m32890b(r0)
        Lc4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.mo32216a(com.bumptech.glide.load.engine.Resource, com.bumptech.glide.load.DataSource, boolean):void");
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public final void m32215a(Resource<R> resource, R r, DataSource dataSource, boolean z) {
        boolean z2;
        boolean n = m32205n();
        this.f12247w = Status.COMPLETE;
        this.f12243s = resource;
        if (this.f12232h.m33187f() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + dataSource + " for " + this.f12233i + " with size [" + this.f12222A + "x" + this.f12223B + "] in " + LogTime.m32095a(this.f12245u) + " ms");
        }
        boolean z3 = true;
        this.f12224C = true;
        try {
            if (this.f12240p != null) {
                z2 = false;
                for (RequestListener<R> requestListener : this.f12240p) {
                    z2 |= requestListener.mo32226a(r, this.f12233i, this.f12239o, dataSource, n);
                }
            } else {
                z2 = false;
            }
            if (this.f12229e == null || !this.f12229e.mo32226a(r, this.f12233i, this.f12239o, dataSource, n)) {
                z3 = false;
            }
            if (!z3 && !z2) {
                this.f12239o.mo32050a(r, this.f12241q.mo32119a(dataSource, n));
            }
            this.f12224C = false;
            m32203p();
        } catch (Throwable th) {
            this.f12224C = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    /* renamed from: a */
    public void mo32218a(GlideException glideException) {
        m32217a(glideException, 5);
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    /* renamed from: a */
    public Object mo32222a() {
        this.f12227c.mo32029b();
        return this.f12228d;
    }

    /* renamed from: a */
    public final void m32217a(GlideException glideException, int i) {
        boolean z;
        this.f12227c.mo32029b();
        synchronized (this.f12228d) {
            glideException.m32849a(this.f12225D);
            int f = this.f12232h.m33187f();
            if (f <= i) {
                Log.w("Glide", "Load failed for " + this.f12233i + " with size [" + this.f12222A + "x" + this.f12223B + "]", glideException);
                if (f <= 4) {
                    glideException.m32848a("Glide");
                }
            }
            this.f12244t = null;
            this.f12247w = Status.FAILED;
            boolean z2 = true;
            this.f12224C = true;
            if (this.f12240p != null) {
                z = false;
                for (RequestListener<R> requestListener : this.f12240p) {
                    z |= requestListener.mo32227a(glideException, this.f12233i, this.f12239o, m32205n());
                }
            } else {
                z = false;
            }
            if (this.f12229e == null || !this.f12229e.mo32227a(glideException, this.f12233i, this.f12239o, m32205n())) {
                z2 = false;
            }
            if (!z && !z2) {
                m32202q();
            }
            this.f12224C = false;
            m32204o();
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo32200a(Request request) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        BaseRequestOptions<?> baseRequestOptions;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        BaseRequestOptions<?> baseRequestOptions2;
        Priority priority2;
        int size2;
        if (!(request instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f12228d) {
            i = this.f12236l;
            i2 = this.f12237m;
            obj = this.f12233i;
            cls = this.f12234j;
            baseRequestOptions = this.f12235k;
            priority = this.f12238n;
            size = this.f12240p != null ? this.f12240p.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) request;
        synchronized (singleRequest.f12228d) {
            i3 = singleRequest.f12236l;
            i4 = singleRequest.f12237m;
            obj2 = singleRequest.f12233i;
            cls2 = singleRequest.f12234j;
            baseRequestOptions2 = singleRequest.f12235k;
            priority2 = singleRequest.f12238n;
            size2 = singleRequest.f12240p != null ? singleRequest.f12240p.size() : 0;
        }
        return i == i3 && i2 == i4 && Util.m32067a(obj, obj2) && cls.equals(cls2) && baseRequestOptions.equals(baseRequestOptions2) && priority == priority2 && size == size2;
    }

    /* renamed from: a */
    public final void m32214a(String str) {
        Log.v("Request", str + " this: " + this.f12226b);
    }
}
