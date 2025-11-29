package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.e;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.k;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.request.k.o;
import com.bumptech.glide.request.k.p;
import com.bumptech.glide.request.l.g;
import com.bumptech.glide.util.l;
import com.bumptech.glide.util.n.c;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: SingleRequest.java */
/* loaded from: classes.dex */
public final class i<R> implements d, o, h {
    private static final String E = "Glide";
    @GuardedBy("requestLock")
    private int A;
    @GuardedBy("requestLock")
    private boolean B;
    @Nullable
    private RuntimeException C;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f4183a;

    /* renamed from: b  reason: collision with root package name */
    private final c f4184b;

    /* renamed from: c  reason: collision with root package name */
    private final Object f4185c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final f<R> f4186d;
    private final RequestCoordinator e;
    private final Context f;
    private final e g;
    @Nullable
    private final Object h;
    private final Class<R> i;
    private final com.bumptech.glide.request.a<?> j;
    private final int k;
    private final int l;
    private final Priority m;
    private final p<R> n;
    @Nullable
    private final List<f<R>> o;
    private final g<? super R> p;
    private final Executor q;
    @GuardedBy("requestLock")
    private u<R> r;
    @GuardedBy("requestLock")
    private k.d s;
    @GuardedBy("requestLock")
    private long t;
    private volatile k u;
    @GuardedBy("requestLock")
    private a v;
    @Nullable
    @GuardedBy("requestLock")
    private Drawable w;
    @Nullable
    @GuardedBy("requestLock")
    private Drawable x;
    @Nullable
    @GuardedBy("requestLock")
    private Drawable y;
    @GuardedBy("requestLock")
    private int z;
    private static final String D = "Request";
    private static final boolean F = Log.isLoggable(D, 2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingleRequest.java */
    /* loaded from: classes.dex */
    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private i(Context context, e eVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i, int i2, Priority priority, p<R> pVar, @Nullable f<R> fVar, @Nullable List<f<R>> list, RequestCoordinator requestCoordinator, k kVar, g<? super R> gVar, Executor executor) {
        this.f4183a = F ? String.valueOf(super.hashCode()) : null;
        this.f4184b = c.b();
        this.f4185c = obj;
        this.f = context;
        this.g = eVar;
        this.h = obj2;
        this.i = cls;
        this.j = aVar;
        this.k = i;
        this.l = i2;
        this.m = priority;
        this.n = pVar;
        this.f4186d = fVar;
        this.o = list;
        this.e = requestCoordinator;
        this.u = kVar;
        this.p = gVar;
        this.q = executor;
        this.v = a.PENDING;
        if (this.C == null && eVar.g()) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    public static <R> i<R> a(Context context, e eVar, Object obj, Object obj2, Class<R> cls, com.bumptech.glide.request.a<?> aVar, int i, int i2, Priority priority, p<R> pVar, f<R> fVar, @Nullable List<f<R>> list, RequestCoordinator requestCoordinator, k kVar, g<? super R> gVar, Executor executor) {
        return new i<>(context, eVar, obj, obj2, cls, aVar, i, i2, priority, pVar, fVar, list, requestCoordinator, kVar, gVar, executor);
    }

    @GuardedBy("requestLock")
    private void f() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @GuardedBy("requestLock")
    private boolean g() {
        RequestCoordinator requestCoordinator = this.e;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    @GuardedBy("requestLock")
    private boolean h() {
        RequestCoordinator requestCoordinator = this.e;
        return requestCoordinator == null || requestCoordinator.c(this);
    }

    @GuardedBy("requestLock")
    private boolean i() {
        RequestCoordinator requestCoordinator = this.e;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    @GuardedBy("requestLock")
    private void j() {
        f();
        this.f4184b.a();
        this.n.a((o) this);
        k.d dVar = this.s;
        if (dVar != null) {
            dVar.a();
            this.s = null;
        }
    }

    @GuardedBy("requestLock")
    private Drawable k() {
        if (this.w == null) {
            this.w = this.j.m();
            if (this.w == null && this.j.l() > 0) {
                this.w = a(this.j.l());
            }
        }
        return this.w;
    }

    @GuardedBy("requestLock")
    private Drawable l() {
        if (this.y == null) {
            this.y = this.j.n();
            if (this.y == null && this.j.o() > 0) {
                this.y = a(this.j.o());
            }
        }
        return this.y;
    }

    @GuardedBy("requestLock")
    private Drawable m() {
        if (this.x == null) {
            this.x = this.j.y();
            if (this.x == null && this.j.z() > 0) {
                this.x = a(this.j.z());
            }
        }
        return this.x;
    }

    @GuardedBy("requestLock")
    private boolean n() {
        RequestCoordinator requestCoordinator = this.e;
        return requestCoordinator == null || !requestCoordinator.getRoot().b();
    }

    @GuardedBy("requestLock")
    private void o() {
        RequestCoordinator requestCoordinator = this.e;
        if (requestCoordinator != null) {
            requestCoordinator.b(this);
        }
    }

    @GuardedBy("requestLock")
    private void p() {
        RequestCoordinator requestCoordinator = this.e;
        if (requestCoordinator != null) {
            requestCoordinator.e(this);
        }
    }

    @GuardedBy("requestLock")
    private void q() {
        if (h()) {
            Drawable drawable = null;
            if (this.h == null) {
                drawable = l();
            }
            if (drawable == null) {
                drawable = k();
            }
            if (drawable == null) {
                drawable = m();
            }
            this.n.a(drawable);
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean b() {
        boolean z;
        synchronized (this.f4185c) {
            z = this.v == a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public boolean c() {
        boolean z;
        synchronized (this.f4185c) {
            z = this.v == a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        u<R> uVar;
        synchronized (this.f4185c) {
            f();
            this.f4184b.a();
            if (this.v != a.CLEARED) {
                j();
                if (this.r != null) {
                    uVar = this.r;
                    this.r = null;
                } else {
                    uVar = null;
                }
                if (g()) {
                    this.n.c(m());
                }
                this.v = a.CLEARED;
                if (uVar != null) {
                    this.u.b((u<?>) uVar);
                }
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean d() {
        boolean z;
        synchronized (this.f4185c) {
            z = this.v == a.COMPLETE;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.h
    public Object e() {
        this.f4184b.a();
        return this.f4185c;
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        boolean z;
        synchronized (this.f4185c) {
            if (!(this.v == a.RUNNING || this.v == a.WAITING_FOR_SIZE)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public void pause() {
        synchronized (this.f4185c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public void a() {
        synchronized (this.f4185c) {
            f();
            this.f4184b.a();
            this.t = com.bumptech.glide.util.g.a();
            if (this.h == null) {
                if (l.b(this.k, this.l)) {
                    this.z = this.k;
                    this.A = this.l;
                }
                a(new GlideException("Received null model"), l() == null ? 5 : 3);
            } else if (this.v == a.RUNNING) {
                throw new IllegalArgumentException("Cannot restart a running request");
            } else if (this.v == a.COMPLETE) {
                a((u<?>) this.r, DataSource.MEMORY_CACHE);
            } else {
                this.v = a.WAITING_FOR_SIZE;
                if (l.b(this.k, this.l)) {
                    a(this.k, this.l);
                } else {
                    this.n.b(this);
                }
                if ((this.v == a.RUNNING || this.v == a.WAITING_FOR_SIZE) && h()) {
                    this.n.b(m());
                }
                if (F) {
                    a("finished run method in " + com.bumptech.glide.util.g.a(this.t));
                }
            }
        }
    }

    @GuardedBy("requestLock")
    private Drawable a(@DrawableRes int i) {
        return com.bumptech.glide.load.l.e.a.a(this.g, i, this.j.E() != null ? this.j.E() : this.f.getTheme());
    }

    @Override // com.bumptech.glide.request.k.o
    public void a(int i, int i2) {
        Object obj;
        this.f4184b.a();
        Object obj2 = this.f4185c;
        synchronized (obj2) {
            try {
                try {
                    if (F) {
                        a("Got onSizeReady in " + com.bumptech.glide.util.g.a(this.t));
                    }
                    if (this.v == a.WAITING_FOR_SIZE) {
                        this.v = a.RUNNING;
                        float D2 = this.j.D();
                        this.z = a(i, D2);
                        this.A = a(i2, D2);
                        if (F) {
                            a("finished setup for calling load in " + com.bumptech.glide.util.g.a(this.t));
                        }
                        obj = obj2;
                        try {
                            this.s = this.u.a(this.g, this.h, this.j.C(), this.z, this.A, this.j.B(), this.i, this.m, this.j.k(), this.j.F(), this.j.Q(), this.j.N(), this.j.q(), this.j.L(), this.j.H(), this.j.G(), this.j.p(), this, this.q);
                            if (this.v != a.RUNNING) {
                                this.s = null;
                            }
                            if (F) {
                                a("finished onSizeReady in " + com.bumptech.glide.util.g.a(this.t));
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

    private static int a(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
        r5.u.b(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00aa, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
        r5.u.b(r6);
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
    @Override // com.bumptech.glide.request.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.bumptech.glide.load.engine.u<?> r6, com.bumptech.glide.load.DataSource r7) {
        /*
            r5 = this;
            com.bumptech.glide.util.n.c r0 = r5.f4184b
            r0.a()
            r0 = 0
            java.lang.Object r1 = r5.f4185c     // Catch: all -> 0x00bc
            monitor-enter(r1)     // Catch: all -> 0x00bc
            r5.s = r0     // Catch: all -> 0x00b2
            if (r6 != 0) goto L_0x002f
            com.bumptech.glide.load.engine.GlideException r6 = new com.bumptech.glide.load.engine.GlideException     // Catch: all -> 0x00b2
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: all -> 0x00b2
            r7.<init>()     // Catch: all -> 0x00b2
            java.lang.String r2 = "Expected to receive a Resource<R> with an object of "
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.Class<R> r2 = r5.i     // Catch: all -> 0x00b2
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.String r2 = " inside, but instead got null."
            r7.append(r2)     // Catch: all -> 0x00b2
            java.lang.String r7 = r7.toString()     // Catch: all -> 0x00b2
            r6.<init>(r7)     // Catch: all -> 0x00b2
            r5.a(r6)     // Catch: all -> 0x00b2
            monitor-exit(r1)     // Catch: all -> 0x00b2
            return
        L_0x002f:
            java.lang.Object r2 = r6.get()     // Catch: all -> 0x00b2
            if (r2 == 0) goto L_0x005c
            java.lang.Class<R> r3 = r5.i     // Catch: all -> 0x00b2
            java.lang.Class r4 = r2.getClass()     // Catch: all -> 0x00b2
            boolean r3 = r3.isAssignableFrom(r4)     // Catch: all -> 0x00b2
            if (r3 != 0) goto L_0x0042
            goto L_0x005c
        L_0x0042:
            boolean r3 = r5.i()     // Catch: all -> 0x00b2
            if (r3 != 0) goto L_0x0057
            r5.r = r0     // Catch: all -> 0x00ba
            com.bumptech.glide.request.i$a r7 = com.bumptech.glide.request.i.a.COMPLETE     // Catch: all -> 0x00ba
            r5.v = r7     // Catch: all -> 0x00ba
            monitor-exit(r1)     // Catch: all -> 0x00ba
            if (r6 == 0) goto L_0x0056
            com.bumptech.glide.load.engine.k r7 = r5.u
            r7.b(r6)
        L_0x0056:
            return
        L_0x0057:
            r5.a(r6, r2, r7)     // Catch: all -> 0x00b2
            monitor-exit(r1)     // Catch: all -> 0x00b2
            return
        L_0x005c:
            r5.r = r0     // Catch: all -> 0x00ba
            com.bumptech.glide.load.engine.GlideException r7 = new com.bumptech.glide.load.engine.GlideException     // Catch: all -> 0x00ba
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x00ba
            r0.<init>()     // Catch: all -> 0x00ba
            java.lang.String r3 = "Expected to receive an object of "
            r0.append(r3)     // Catch: all -> 0x00ba
            java.lang.Class<R> r3 = r5.i     // Catch: all -> 0x00ba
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
            r5.a(r7)     // Catch: all -> 0x00ba
            monitor-exit(r1)     // Catch: all -> 0x00ba
            if (r6 == 0) goto L_0x00b1
            com.bumptech.glide.load.engine.k r7 = r5.u
            r7.b(r6)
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
            com.bumptech.glide.load.engine.k r6 = r5.u
            r6.b(r0)
        L_0x00c4:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.i.a(com.bumptech.glide.load.engine.u, com.bumptech.glide.load.DataSource):void");
    }

    /* JADX WARN: Finally extract failed */
    @GuardedBy("requestLock")
    private void a(u<R> uVar, R r, DataSource dataSource) {
        boolean z;
        boolean n = n();
        this.v = a.COMPLETE;
        this.r = uVar;
        if (this.g.e() <= 3) {
            Log.d(E, "Finished loading " + r.getClass().getSimpleName() + " from " + dataSource + " for " + this.h + " with size [" + this.z + "x" + this.A + "] in " + com.bumptech.glide.util.g.a(this.t) + " ms");
        }
        boolean z2 = true;
        this.B = true;
        try {
            if (this.o != null) {
                z = false;
                for (f<R> fVar : this.o) {
                    z |= fVar.a(r, this.h, this.n, dataSource, n);
                }
            } else {
                z = false;
            }
            if (this.f4186d == null || !this.f4186d.a(r, this.h, this.n, dataSource, n)) {
                z2 = false;
            }
            if (!z2 && !z) {
                this.n.a(r, this.p.a(dataSource, n));
            }
            this.B = false;
            p();
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.h
    public void a(GlideException glideException) {
        a(glideException, 5);
    }

    private void a(GlideException glideException, int i) {
        boolean z;
        this.f4184b.a();
        synchronized (this.f4185c) {
            glideException.setOrigin(this.C);
            int e = this.g.e();
            if (e <= i) {
                Log.w(E, "Load failed for " + this.h + " with size [" + this.z + "x" + this.A + "]", glideException);
                if (e <= 4) {
                    glideException.logRootCauses(E);
                }
            }
            this.s = null;
            this.v = a.FAILED;
            boolean z2 = true;
            this.B = true;
            if (this.o != null) {
                z = false;
                for (f<R> fVar : this.o) {
                    z |= fVar.a(glideException, this.h, this.n, n());
                }
            } else {
                z = false;
            }
            if (this.f4186d == null || !this.f4186d.a(glideException, this.h, this.n, n())) {
                z2 = false;
            }
            if (!z && !z2) {
                q();
            }
            this.B = false;
            o();
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean a(d dVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        com.bumptech.glide.request.a<?> aVar;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        com.bumptech.glide.request.a<?> aVar2;
        Priority priority2;
        int size2;
        if (!(dVar instanceof i)) {
            return false;
        }
        synchronized (this.f4185c) {
            i = this.k;
            i2 = this.l;
            obj = this.h;
            cls = this.i;
            aVar = this.j;
            priority = this.m;
            size = this.o != null ? this.o.size() : 0;
        }
        i iVar = (i) dVar;
        synchronized (iVar.f4185c) {
            i3 = iVar.k;
            i4 = iVar.l;
            obj2 = iVar.h;
            cls2 = iVar.i;
            aVar2 = iVar.j;
            priority2 = iVar.m;
            size2 = iVar.o != null ? iVar.o.size() : 0;
        }
        return i == i3 && i2 == i4 && l.a(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2;
    }

    private void a(String str) {
        Log.v(D, str + " this: " + this.f4183a);
    }
}
