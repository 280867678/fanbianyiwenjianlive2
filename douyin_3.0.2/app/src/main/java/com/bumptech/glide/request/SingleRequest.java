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
import com.bumptech.glide.load.resource.p144b.DrawableDecoderCompat;
import com.bumptech.glide.request.p148a.SizeReadyCallback;
import com.bumptech.glide.request.p148a.Target;
import com.bumptech.glide.request.p149b.TransitionFactory;
import com.bumptech.glide.util.C1996l;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.p150a.StateVerifier;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.bumptech.glide.request.i */
/* loaded from: classes.dex */
public final class SingleRequest<R> implements SizeReadyCallback, Request, ResourceCallback {

    /* renamed from: b */
    private static final String f12534b = "Glide";
    @Nullable
    @GuardedBy("requestLock")

    /* renamed from: A */
    private Drawable f12536A;
    @Nullable
    @GuardedBy("requestLock")

    /* renamed from: B */
    private Drawable f12537B;
    @GuardedBy("requestLock")

    /* renamed from: C */
    private int f12538C;
    @GuardedBy("requestLock")

    /* renamed from: D */
    private int f12539D;
    @GuardedBy("requestLock")

    /* renamed from: E */
    private boolean f12540E;
    @Nullable

    /* renamed from: F */
    private RuntimeException f12541F;
    @Nullable

    /* renamed from: d */
    private final String f12542d;

    /* renamed from: e */
    private final StateVerifier f12543e;

    /* renamed from: f */
    private final Object f12544f;
    @Nullable

    /* renamed from: g */
    private final RequestListener<R> f12545g;

    /* renamed from: h */
    private final RequestCoordinator f12546h;

    /* renamed from: i */
    private final Context f12547i;

    /* renamed from: j */
    private final GlideContext f12548j;
    @Nullable

    /* renamed from: k */
    private final Object f12549k;

    /* renamed from: l */
    private final Class<R> f12550l;

    /* renamed from: m */
    private final BaseRequestOptions<?> f12551m;

    /* renamed from: n */
    private final int f12552n;

    /* renamed from: o */
    private final int f12553o;

    /* renamed from: p */
    private final Priority f12554p;

    /* renamed from: q */
    private final Target<R> f12555q;
    @Nullable

    /* renamed from: r */
    private final List<RequestListener<R>> f12556r;

    /* renamed from: s */
    private final TransitionFactory<? super R> f12557s;

    /* renamed from: t */
    private final Executor f12558t;
    @GuardedBy("requestLock")

    /* renamed from: u */
    private Resource<R> f12559u;
    @GuardedBy("requestLock")

    /* renamed from: v */
    private Engine.C1906d f12560v;
    @GuardedBy("requestLock")

    /* renamed from: w */
    private long f12561w;

    /* renamed from: x */
    private volatile Engine f12562x;
    @GuardedBy("requestLock")

    /* renamed from: y */
    private EnumC1979a f12563y;
    @Nullable
    @GuardedBy("requestLock")

    /* renamed from: z */
    private Drawable f12564z;

    /* renamed from: a */
    private static final String f12533a = "Request";

    /* renamed from: c */
    private static final boolean f12535c = Log.isLoggable(f12533a, 2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingleRequest.java */
    /* renamed from: com.bumptech.glide.request.i$a */
    /* loaded from: classes.dex */
    public enum EnumC1979a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    /* renamed from: a */
    public static <R> SingleRequest<R> m24290a(Context context, GlideContext eVar, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> aVar, int i, int i2, Priority priority, Target<R> pVar, RequestListener<R> fVar, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine kVar, TransitionFactory<? super R> gVar, Executor executor) {
        return new SingleRequest<>(context, eVar, obj, obj2, cls, aVar, i, i2, priority, pVar, fVar, list, requestCoordinator, kVar, gVar, executor);
    }

    private SingleRequest(Context context, GlideContext eVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, BaseRequestOptions<?> aVar, int i, int i2, Priority priority, Target<R> pVar, @Nullable RequestListener<R> fVar, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine kVar, TransitionFactory<? super R> gVar, Executor executor) {
        this.f12542d = f12535c ? String.valueOf(super.hashCode()) : null;
        this.f12543e = StateVerifier.m24226a();
        this.f12544f = obj;
        this.f12547i = context;
        this.f12548j = eVar;
        this.f12549k = obj2;
        this.f12550l = cls;
        this.f12551m = aVar;
        this.f12552n = i;
        this.f12553o = i2;
        this.f12554p = priority;
        this.f12555q = pVar;
        this.f12545g = fVar;
        this.f12556r = list;
        this.f12546h = requestCoordinator;
        this.f12562x = kVar;
        this.f12557s = gVar;
        this.f12558t = executor;
        this.f12563y = EnumC1979a.PENDING;
        if (this.f12541F == null && eVar.m25431g()) {
            this.f12541F = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public void mo24271a() {
        synchronized (this.f12544f) {
            m24282j();
            this.f12543e.mo24224b();
            this.f12561w = LogTime.m24208a();
            if (this.f12549k == null) {
                if (C1996l.m24180a(this.f12552n, this.f12553o)) {
                    this.f12538C = this.f12552n;
                    this.f12539D = this.f12553o;
                }
                m24288a(new GlideException("Received null model"), m24279m() == null ? 5 : 3);
            } else if (this.f12563y == EnumC1979a.RUNNING) {
                throw new IllegalArgumentException("Cannot restart a running request");
            } else if (this.f12563y == EnumC1979a.COMPLETE) {
                mo24287a((Resource<?>) this.f12559u, DataSource.MEMORY_CACHE);
            } else {
                this.f12563y = EnumC1979a.WAITING_FOR_SIZE;
                if (C1996l.m24180a(this.f12552n, this.f12553o)) {
                    mo24161a(this.f12552n, this.f12553o);
                } else {
                    this.f12555q.mo24328a((SizeReadyCallback) this);
                }
                if ((this.f12563y == EnumC1979a.RUNNING || this.f12563y == EnumC1979a.WAITING_FOR_SIZE) && m24275q()) {
                    this.f12555q.mo24329a(m24280l());
                }
                if (f12535c) {
                    m24285a("finished run method in " + LogTime.m24207a(this.f12561w));
                }
            }
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: i */
    private void m24283i() {
        m24282j();
        this.f12543e.mo24224b();
        this.f12555q.mo24324b(this);
        Engine.C1906d dVar = this.f12560v;
        if (dVar != null) {
            dVar.m24857a();
            this.f12560v = null;
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: j */
    private void m24282j() {
        if (this.f12540E) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public void mo24268b() {
        Resource<R> uVar;
        synchronized (this.f12544f) {
            m24282j();
            this.f12543e.mo24224b();
            if (this.f12563y != EnumC1979a.CLEARED) {
                m24283i();
                if (this.f12559u != null) {
                    uVar = this.f12559u;
                    this.f12559u = null;
                } else {
                    uVar = null;
                }
                if (m24276p()) {
                    this.f12555q.mo24322c(m24280l());
                }
                this.f12563y = EnumC1979a.CLEARED;
                if (uVar != null) {
                    this.f12562x.m24870a((Resource<?>) uVar);
                }
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: c */
    public void mo24266c() {
        synchronized (this.f12544f) {
            if (mo24264d()) {
                mo24268b();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo24264d() {
        boolean z;
        synchronized (this.f12544f) {
            if (!(this.f12563y == EnumC1979a.RUNNING || this.f12563y == EnumC1979a.WAITING_FOR_SIZE)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public boolean mo24262e() {
        boolean z;
        synchronized (this.f12544f) {
            z = this.f12563y == EnumC1979a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: f */
    public boolean mo24260f() {
        boolean z;
        synchronized (this.f12544f) {
            z = this.f12563y == EnumC1979a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: g */
    public boolean mo24258g() {
        boolean z;
        synchronized (this.f12544f) {
            z = this.f12563y == EnumC1979a.COMPLETE;
        }
        return z;
    }

    @GuardedBy("requestLock")
    /* renamed from: k */
    private Drawable m24281k() {
        if (this.f12564z == null) {
            this.f12564z = this.f12551m.m24449D();
            if (this.f12564z == null && this.f12551m.m24448E() > 0) {
                this.f12564z = m24292a(this.f12551m.m24448E());
            }
        }
        return this.f12564z;
    }

    @GuardedBy("requestLock")
    /* renamed from: l */
    private Drawable m24280l() {
        if (this.f12536A == null) {
            this.f12536A = this.f12551m.m24446G();
            if (this.f12536A == null && this.f12551m.m24447F() > 0) {
                this.f12536A = m24292a(this.f12551m.m24447F());
            }
        }
        return this.f12536A;
    }

    @GuardedBy("requestLock")
    /* renamed from: m */
    private Drawable m24279m() {
        if (this.f12537B == null) {
            this.f12537B = this.f12551m.m24444I();
            if (this.f12537B == null && this.f12551m.m24445H() > 0) {
                this.f12537B = m24292a(this.f12551m.m24445H());
            }
        }
        return this.f12537B;
    }

    @GuardedBy("requestLock")
    /* renamed from: a */
    private Drawable m24292a(@DrawableRes int i) {
        return DrawableDecoderCompat.m24778a(this.f12548j, i, this.f12551m.m24443J() != null ? this.f12551m.m24443J() : this.f12547i.getTheme());
    }

    @GuardedBy("requestLock")
    /* renamed from: n */
    private void m24278n() {
        if (m24275q()) {
            Drawable drawable = null;
            if (this.f12549k == null) {
                drawable = m24279m();
            }
            if (drawable == null) {
                drawable = m24281k();
            }
            if (drawable == null) {
                drawable = m24280l();
            }
            this.f12555q.mo24158b(drawable);
        }
    }

    @Override // com.bumptech.glide.request.p148a.SizeReadyCallback
    /* renamed from: a */
    public void mo24161a(int i, int i2) {
        Object obj;
        this.f12543e.mo24224b();
        Object obj2 = this.f12544f;
        synchronized (obj2) {
            try {
                try {
                    if (f12535c) {
                        m24285a("Got onSizeReady in " + LogTime.m24207a(this.f12561w));
                    }
                    if (this.f12563y == EnumC1979a.WAITING_FOR_SIZE) {
                        this.f12563y = EnumC1979a.RUNNING;
                        float R = this.f12551m.m24435R();
                        this.f12538C = m24291a(i, R);
                        this.f12539D = m24291a(i2, R);
                        if (f12535c) {
                            m24285a("finished setup for calling load in " + LogTime.m24207a(this.f12561w));
                        }
                        obj = obj2;
                        try {
                            this.f12560v = this.f12562x.m24874a(this.f12548j, this.f12549k, this.f12551m.m24441L(), this.f12538C, this.f12539D, this.f12551m.m24451B(), this.f12550l, this.f12554p, this.f12551m.m24450C(), this.f12551m.m24413y(), this.f12551m.m24412z(), this.f12551m.m24434S(), this.f12551m.m24452A(), this.f12551m.m24442K(), this.f12551m.m24433T(), this.f12551m.m24432U(), this.f12551m.m24431V(), this, this.f12558t);
                            if (this.f12563y != EnumC1979a.RUNNING) {
                                this.f12560v = null;
                            }
                            if (f12535c) {
                                m24285a("finished onSizeReady in " + LogTime.m24207a(this.f12561w));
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
    private static int m24291a(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    @GuardedBy("requestLock")
    /* renamed from: o */
    private boolean m24277o() {
        RequestCoordinator requestCoordinator = this.f12546h;
        return requestCoordinator == null || requestCoordinator.mo24267b(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: p */
    private boolean m24276p() {
        RequestCoordinator requestCoordinator = this.f12546h;
        return requestCoordinator == null || requestCoordinator.mo24263d(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: q */
    private boolean m24275q() {
        RequestCoordinator requestCoordinator = this.f12546h;
        return requestCoordinator == null || requestCoordinator.mo24265c(this);
    }

    @GuardedBy("requestLock")
    /* renamed from: r */
    private boolean m24274r() {
        RequestCoordinator requestCoordinator = this.f12546h;
        return requestCoordinator == null || !requestCoordinator.mo24257h().mo24258g();
    }

    @GuardedBy("requestLock")
    /* renamed from: s */
    private void m24273s() {
        RequestCoordinator requestCoordinator = this.f12546h;
        if (requestCoordinator != null) {
            requestCoordinator.mo24261e(this);
        }
    }

    @GuardedBy("requestLock")
    /* renamed from: t */
    private void m24272t() {
        RequestCoordinator requestCoordinator = this.f12546h;
        if (requestCoordinator != null) {
            requestCoordinator.mo24259f(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        r5.f12562x.m24870a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
        r5.f12562x.m24870a(r6);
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
    public void mo24287a(com.bumptech.glide.load.engine.Resource<?> r6, com.bumptech.glide.load.DataSource r7) {
        /*
            r5 = this;
            com.bumptech.glide.util.a.c r0 = r5.f12543e
            r0.mo24224b()
            r0 = 0
            java.lang.Object r1 = r5.f12544f     // Catch: all -> 0x00bc
            monitor-enter(r1)     // Catch: all -> 0x00bc
            r5.f12560v = r0     // Catch: all -> 0x00b2
            if (r6 != 0) goto L_0x002f
            com.bumptech.glide.load.engine.GlideException r6 = new com.bumptech.glide.load.engine.GlideException     // Catch: all -> 0x00b2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x00b2
            r7.<init>()     // Catch: all -> 0x00b2
            java.lang.String r2 = "Expected to receive a Resource<R> with an object of "
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.Class<R> r2 = r5.f12550l     // Catch: all -> 0x00b2
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.String r2 = " inside, but instead got null."
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.String r7 = r7.toString()     // Catch: all -> 0x00b2
            r6.<init>(r7)     // Catch: all -> 0x00b2
            r5.mo24289a(r6)     // Catch: all -> 0x00b2
            monitor-exit(r1)     // Catch: all -> 0x00b2
            return
        L_0x002f:
            java.lang.Object r2 = r6.mo24617d()     // Catch: all -> 0x00b2
            if (r2 == 0) goto L_0x005c
            java.lang.Class<R> r3 = r5.f12550l     // Catch: all -> 0x00b2
            java.lang.Class r4 = r2.getClass()     // Catch: all -> 0x00b2
            boolean r3 = r3.isAssignableFrom(r4)     // Catch: all -> 0x00b2
            if (r3 != 0) goto L_0x0042
            goto L_0x005c
        L_0x0042:
            boolean r3 = r5.m24277o()     // Catch: all -> 0x00b2
            if (r3 != 0) goto L_0x0057
            r5.f12559u = r0     // Catch: all -> 0x00ba
            com.bumptech.glide.request.i$a r7 = com.bumptech.glide.request.SingleRequest.EnumC1979a.COMPLETE     // Catch: all -> 0x00ba
            r5.f12563y = r7     // Catch: all -> 0x00ba
            monitor-exit(r1)     // Catch: all -> 0x00ba
            if (r6 == 0) goto L_0x0056
            com.bumptech.glide.load.engine.k r7 = r5.f12562x
            r7.m24870a(r6)
        L_0x0056:
            return
        L_0x0057:
            r5.m24286a(r6, r2, r7)     // Catch: all -> 0x00b2
            monitor-exit(r1)     // Catch: all -> 0x00b2
            return
        L_0x005c:
            r5.f12559u = r0     // Catch: all -> 0x00ba
            com.bumptech.glide.load.engine.GlideException r7 = new com.bumptech.glide.load.engine.GlideException     // Catch: all -> 0x00ba
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00ba
            r0.<init>()     // Catch: all -> 0x00ba
            java.lang.String r3 = "Expected to receive an object of "
            r0.append(r3)     // Catch: all -> 0x00ba
            java.lang.Class<R> r3 = r5.f12550l     // Catch: all -> 0x00ba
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
            r5.mo24289a(r7)     // Catch: all -> 0x00ba
            monitor-exit(r1)     // Catch: all -> 0x00ba
            if (r6 == 0) goto L_0x00b1
            com.bumptech.glide.load.engine.k r7 = r5.f12562x
            r7.m24870a(r6)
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
            com.bumptech.glide.load.engine.k r6 = r5.f12562x
            r6.m24870a(r0)
        L_0x00c4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.mo24287a(com.bumptech.glide.load.engine.u, com.bumptech.glide.load.DataSource):void");
    }

    /* JADX WARN: Finally extract failed */
    @GuardedBy("requestLock")
    /* renamed from: a */
    private void m24286a(Resource<R> uVar, R r, DataSource dataSource) {
        boolean z;
        boolean r2 = m24274r();
        this.f12563y = EnumC1979a.COMPLETE;
        this.f12559u = uVar;
        if (this.f12548j.m25433e() <= 3) {
            Log.d(f12534b, "Finished loading " + r.getClass().getSimpleName() + " from " + dataSource + " for " + this.f12549k + " with size [" + this.f12538C + "x" + this.f12539D + "] in " + LogTime.m24207a(this.f12561w) + " ms");
        }
        boolean z2 = true;
        this.f12540E = true;
        try {
            if (this.f12556r != null) {
                z = false;
                for (RequestListener<R> fVar : this.f12556r) {
                    z |= fVar.mo6348a(r, this.f12549k, this.f12555q, dataSource, r2);
                }
            } else {
                z = false;
            }
            if (this.f12545g == null || !this.f12545g.mo6348a(r, this.f12549k, this.f12555q, dataSource, r2)) {
                z2 = false;
            }
            if (!z2 && !z) {
                this.f12555q.mo7619a(r, this.f12557s.mo24334a(dataSource, r2));
            }
            this.f12540E = false;
            m24273s();
        } catch (Throwable th) {
            this.f12540E = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    /* renamed from: a */
    public void mo24289a(GlideException glideException) {
        m24288a(glideException, 5);
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    /* renamed from: h */
    public Object mo24284h() {
        this.f12543e.mo24224b();
        return this.f12544f;
    }

    /* renamed from: a */
    private void m24288a(GlideException glideException, int i) {
        boolean z;
        this.f12543e.mo24224b();
        synchronized (this.f12544f) {
            glideException.setOrigin(this.f12541F);
            int e = this.f12548j.m25433e();
            if (e <= i) {
                Log.w(f12534b, "Load failed for " + this.f12549k + " with size [" + this.f12538C + "x" + this.f12539D + "]", glideException);
                if (e <= 4) {
                    glideException.logRootCauses(f12534b);
                }
            }
            this.f12560v = null;
            this.f12563y = EnumC1979a.FAILED;
            boolean z2 = true;
            this.f12540E = true;
            if (this.f12556r != null) {
                z = false;
                for (RequestListener<R> fVar : this.f12556r) {
                    z |= fVar.mo6349a(glideException, this.f12549k, this.f12555q, m24274r());
                }
            } else {
                z = false;
            }
            if (this.f12545g == null || !this.f12545g.mo6349a(glideException, this.f12549k, this.f12555q, m24274r())) {
                z2 = false;
            }
            if (!z && !z2) {
                m24278n();
            }
            this.f12540E = false;
            m24272t();
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo24270a(Request dVar) {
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
        synchronized (this.f12544f) {
            i = this.f12552n;
            i2 = this.f12553o;
            obj = this.f12549k;
            cls = this.f12550l;
            aVar = this.f12551m;
            priority = this.f12554p;
            size = this.f12556r != null ? this.f12556r.size() : 0;
        }
        SingleRequest iVar = (SingleRequest) dVar;
        synchronized (iVar.f12544f) {
            i3 = iVar.f12552n;
            i4 = iVar.f12553o;
            obj2 = iVar.f12549k;
            cls2 = iVar.f12550l;
            aVar2 = iVar.f12551m;
            priority2 = iVar.f12554p;
            size2 = iVar.f12556r != null ? iVar.f12556r.size() : 0;
        }
        return i == i3 && i2 == i4 && C1996l.m24165b(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2;
    }

    /* renamed from: a */
    private void m24285a(String str) {
        Log.v(f12533a, str + " this: " + this.f12542d);
    }
}
