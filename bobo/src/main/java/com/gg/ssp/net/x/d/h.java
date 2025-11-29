package com.gg.ssp.net.x.d;

import android.text.TextUtils;
import com.gg.ssp.net.x.a.a.a;
import com.gg.ssp.net.x.a.a.d;
import com.gg.ssp.net.x.a.b;
import com.gg.ssp.net.x.a.c;
import com.gg.ssp.net.x.a.f;
import com.gg.ssp.net.x.a.g;
import com.gg.ssp.net.x.a.i;
import com.gg.ssp.net.x.d.f.e;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: HttpTask */
public class h<ResultType> extends a<ResultType> implements l {
    static final /* synthetic */ boolean a = (!h.class.desiredAssertionStatus());
    private static final AtomicInteger o = new AtomicInteger(0);
    private static final HashMap<String, WeakReference<h<?>>> p = new HashMap<>(1);
    private static final d r = new d(5, true);
    private static final d s = new d(5, true);
    private m b;
    private e c;
    private Type d;
    private volatile boolean e = false;
    private final com.gg.ssp.net.x.a.e<ResultType> f;
    private Object g = null;
    private volatile Boolean h = null;
    private final Object i = new Object();
    private b<ResultType> j;
    private f k;
    private g l;
    private com.gg.ssp.net.x.d.b.g m;
    private com.gg.ssp.net.x.d.b.h n;
    private final Executor q;
    private long t;
    private long u = 300;

    public h(m mVar, c cVar, com.gg.ssp.net.x.a.e<ResultType> eVar) {
        super(cVar);
        if (!a && mVar == null) {
            throw new AssertionError();
        } else if (a || eVar != null) {
            this.b = mVar;
            this.f = eVar;
            if (eVar instanceof b) {
                this.j = (b) eVar;
            }
            if (eVar instanceof f) {
                this.k = (f) eVar;
            }
            if (eVar instanceof g) {
                this.l = (g) eVar;
            }
            if (eVar instanceof com.gg.ssp.net.x.d.b.g) {
                this.m = (com.gg.ssp.net.x.d.b.g) eVar;
            }
            com.gg.ssp.net.x.d.b.h D = mVar.D();
            if (D == null) {
                if (eVar instanceof com.gg.ssp.net.x.d.b.h) {
                    D = (com.gg.ssp.net.x.d.b.h) eVar;
                } else {
                    D = com.gg.ssp.net.x.d.f.g.a();
                }
            }
            if (D != null) {
                this.n = new r(D);
            }
            if (mVar.u() != null) {
                this.q = mVar.u();
            } else if (this.j != null) {
                this.q = s;
            } else {
                this.q = r;
            }
        } else {
            throw new AssertionError();
        }
    }

    private void b() {
        Class<?> cls = this.f.getClass();
        com.gg.ssp.net.x.a.e<ResultType> eVar = this.f;
        if (eVar instanceof i) {
            this.d = ((i) eVar).d();
        } else if (eVar instanceof f) {
            this.d = com.gg.ssp.net.x.a.b.h.a(cls, f.class, 0);
        } else {
            this.d = com.gg.ssp.net.x.a.b.h.a(cls, com.gg.ssp.net.x.a.e.class, 0);
        }
    }

    /* access modifiers changed from: private */
    public e c() {
        this.b.g();
        e a2 = com.gg.ssp.net.x.d.f.g.a(this.b, this.d);
        a2.a(this);
        this.u = (long) this.b.A();
        update(1, a2);
        return a2;
    }

    private void d() {
        if (File.class == this.d) {
            synchronized (p) {
                String x = this.b.x();
                if (!TextUtils.isEmpty(x)) {
                    WeakReference<h<?>> weakReference = p.get(x);
                    if (weakReference != null) {
                        h<?> hVar = weakReference.get();
                        if (hVar != null) {
                            hVar.cancel();
                            hVar.f();
                        }
                        p.remove(x);
                    }
                    p.put(x, new WeakReference<>(this));
                }
                if (p.size() > 10) {
                    Iterator<Map.Entry<String, WeakReference<h<?>>>> it2 = p.entrySet().iterator();
                    while (it2.hasNext()) {
                        WeakReference<h<?>> value = it2.next().getValue();
                        if (value == null || value.get() == null) {
                            it2.remove();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r1v42, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v47, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:40|41|147|145|38|37) */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0193, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0194, code lost:
        e();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x019b, code lost:
        if (isCancelled() != false) goto L_0x019d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x01a4, code lost:
        throw new com.gg.ssp.net.x.a.d("cancelled during request");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01a5, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x01ae, code lost:
        r5 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x01c1, code lost:
        r5 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x01c5, code lost:
        if (isCancelled() != false) goto L_0x01c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x01c7, code lost:
        r1 = r5 instanceof com.gg.ssp.net.x.a.d;
        r5 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x01c9, code lost:
        if (r1 == false) goto L_0x01cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x01cb, code lost:
        r5 = new com.gg.ssp.net.x.a.d("canceled by user");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x01d3, code lost:
        r7 = r7 + 1;
        r1 = r0.a(r9.c, r5, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00b7, code lost:
        throw new com.gg.ssp.net.x.a.d("cancelled before request");
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x00a6 */
    /* JADX WARNING: Removed duplicated region for block: B:133:? A[ExcHandler: e (unused com.gg.ssp.net.x.c.e), PHI: r6 
      PHI: (r6v3 ResultType) = (r6v1 ResultType), (r6v1 ResultType), (r6v6 ResultType), (r6v6 ResultType) binds: [B:69:0x00ff, B:73:0x010a, B:99:0x0173, B:100:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:69:0x00ff] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a6 A[LOOP:0: B:37:0x00a6->B:145:0x00a6, LOOP_START, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00ff A[SYNTHETIC, Splitter:B:69:0x00ff] */
    @Override // com.gg.ssp.net.x.a.a.a
    public ResultType doBackground() {
        Object obj;
        com.gg.ssp.net.x.a.e<ResultType> eVar;
        com.gg.ssp.net.x.a.d dVar;
        ResultType resulttype;
        boolean z;
        ResultType resulttype2;
        if (!isCancelled()) {
            b();
            this.c = c();
            d();
            com.gg.ssp.net.x.d.b.d B = this.b.B();
            if (B == null) {
                B = new com.gg.ssp.net.x.d.b.d();
            }
            B.a(this.b.y());
            if (!isCancelled()) {
                if (this.j != null && g.b(this.b.b())) {
                    try {
                        e();
                        com.gg.ssp.net.x.a.b.f.a("load cache: " + this.c.b());
                        this.g = this.c.g();
                    } catch (Throwable th) {
                        com.gg.ssp.net.x.a.b.f.c("load disk cache error", th);
                    }
                    if (!isCancelled()) {
                        obj = this.g;
                        if (obj != null) {
                            f fVar = this.k;
                            if (fVar != null) {
                                try {
                                    obj = fVar.c(obj);
                                    e();
                                } catch (Throwable th2) {
                                    e();
                                    throw th2;
                                }
                            }
                            if (!isCancelled()) {
                                if (obj != null) {
                                    update(2, obj);
                                    synchronized (this.i) {
                                        while (this.h == null) {
                                            this.i.wait();
                                        }
                                    }
                                    if (this.h.booleanValue()) {
                                        return null;
                                    }
                                }
                                if (this.h == null) {
                                    this.h = false;
                                }
                                if (obj == null) {
                                    this.c.h();
                                }
                                eVar = this.f;
                                if (!(eVar instanceof com.gg.ssp.net.x.a.h) && ((com.gg.ssp.net.x.a.h) eVar).a()) {
                                    return null;
                                }
                                dVar = null;
                                resulttype = null;
                                z = true;
                                int i2 = 0;
                                while (z) {
                                    try {
                                        if (!isCancelled()) {
                                            this.c.close();
                                            e();
                                            com.gg.ssp.net.x.a.b.f.a("load: " + this.c.b());
                                            k kVar = new k(this, null);
                                            kVar.a();
                                            if (kVar.b == null) {
                                                this.g = kVar.a;
                                                if (this.k == null) {
                                                    resulttype2 = this.g;
                                                } else if (!isCancelled()) {
                                                    try {
                                                        Object c2 = this.k.c(this.g);
                                                        try {
                                                        } catch (com.gg.ssp.net.x.c.e unused) {
                                                            resulttype = c2;
                                                        } catch (Throwable th3) {
                                                            Throwable th4 = th3;
                                                            resulttype = c2;
                                                            int j2 = this.c.j();
                                                            if (j2 != 204) {
                                                            }
                                                            return null;
                                                        }
                                                    } finally {
                                                        e();
                                                    }
                                                } else {
                                                    throw new com.gg.ssp.net.x.a.d("cancelled before request");
                                                }
                                                resulttype = resulttype2;
                                                if (this.j != null && g.b(this.b.b())) {
                                                    this.c.a_();
                                                }
                                                if (!isCancelled()) {
                                                    z = false;
                                                } else {
                                                    throw new com.gg.ssp.net.x.a.d("cancelled after request");
                                                }
                                            } else {
                                                throw kVar.b;
                                            }
                                        } else {
                                            throw new com.gg.ssp.net.x.a.d("cancelled before request");
                                        }
                                    } catch (com.gg.ssp.net.x.c.e unused2) {
                                    } catch (Throwable th5) {
                                        com.gg.ssp.net.x.a.b.f.b("Error while storing the http cache.", th5);
                                    }
                                }
                                if (dVar != null || resulttype != null || this.h.booleanValue()) {
                                    return resulttype;
                                }
                                this.e = true;
                                throw dVar;
                            }
                            throw new com.gg.ssp.net.x.a.d("cancelled before request");
                        }
                    } else {
                        e();
                        throw new com.gg.ssp.net.x.a.d("cancelled before request");
                    }
                }
                obj = null;
                if (this.h == null) {
                }
                if (obj == null) {
                }
                eVar = this.f;
                if (!(eVar instanceof com.gg.ssp.net.x.a.h)) {
                }
                dVar = null;
                resulttype = null;
                z = true;
                int i22 = 0;
                while (z) {
                }
                if (dVar != null) {
                }
                return resulttype;
            }
            throw new com.gg.ssp.net.x.a.d("cancelled before request");
        }
        throw new com.gg.ssp.net.x.a.d("cancelled before request");
        com.gg.ssp.net.x.a.b.f.c("Http Redirect:" + this.b.h());
        z = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: com.gg.ssp.net.x.a.b<ResultType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004d A[Catch:{ Throwable -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onUpdate(int i2, Object... objArr) {
        Object obj;
        boolean z;
        long j2;
        long j3;
        long j4;
        long j5;
        Exception e2;
        if (i2 == 1) {
            com.gg.ssp.net.x.d.b.h hVar = this.n;
            if (hVar != null) {
                hVar.a((e) objArr[0]);
            }
        } else if (i2 == 2) {
            synchronized (this.i) {
                try {
                    Object obj2 = objArr[0];
                    if (this.n != null) {
                        this.n.a(this.c, obj2);
                    }
                    this.h = Boolean.valueOf(this.j.b(obj2));
                    obj = this.i;
                } catch (Throwable th) {
                    this.i.notifyAll();
                    throw th;
                }
                obj.notifyAll();
            }
        } else if (i2 == 3 && this.l != null && objArr.length == 3) {
            try {
                j5 = ((Number) objArr[0]).longValue();
                try {
                    j4 = ((Number) objArr[1]).longValue();
                    try {
                        z = ((Boolean) objArr[2]).booleanValue();
                        j3 = j5;
                        j2 = j4;
                    } catch (Exception e3) {
                        e2 = e3;
                        try {
                            e2.printStackTrace();
                            j3 = j5;
                            j2 = j4;
                            z = false;
                            if (j3 != 0) {
                            }
                        } catch (Throwable th2) {
                            this.f.a(th2);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e2 = e4;
                    j4 = 0;
                    e2.printStackTrace();
                    j3 = j5;
                    j2 = j4;
                    z = false;
                    if (j3 != 0) {
                    }
                }
            } catch (Exception e5) {
                e2 = e5;
                j5 = 0;
                j4 = 0;
                e2.printStackTrace();
                j3 = j5;
                j2 = j4;
                z = false;
                if (j3 != 0) {
                    return;
                }
            }
            if (j3 != 0 && j2 != 0) {
                this.l.a(j3, j2, z);
            }
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onWaiting() {
        com.gg.ssp.net.x.d.b.h hVar = this.n;
        if (hVar != null) {
            hVar.a(this.b);
        }
        g gVar = this.l;
        if (gVar != null) {
            gVar.a();
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onStarted() {
        com.gg.ssp.net.x.d.b.h hVar = this.n;
        if (hVar != null) {
            hVar.b(this.b);
        }
        g gVar = this.l;
        if (gVar != null) {
            gVar.b();
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onSuccess(ResultType resulttype) {
        if (!this.e) {
            com.gg.ssp.net.x.d.b.h hVar = this.n;
            if (hVar != null) {
                hVar.b(this.c, resulttype);
            }
            this.f.a((Object) resulttype);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onError(Throwable th, boolean z) {
        com.gg.ssp.net.x.d.b.h hVar = this.n;
        if (hVar != null) {
            hVar.a(this.c, th, z);
        }
        this.f.a(th);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onCancelled(com.gg.ssp.net.x.a.d dVar) {
        com.gg.ssp.net.x.d.b.h hVar = this.n;
        if (hVar != null) {
            hVar.b(this.c);
        }
        this.f.a(dVar);
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void onFinished() {
        com.gg.ssp.net.x.d.b.h hVar = this.n;
        if (hVar != null) {
            hVar.c(this.c);
        }
        com.gg.ssp.net.x.a.c().b(new i(this));
        this.f.c();
    }

    private void e() {
        Object obj = this.g;
        if (obj instanceof Closeable) {
            com.gg.ssp.net.x.a.b.d.a((Closeable) obj);
        }
        this.g = null;
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public void cancelWorks() {
        com.gg.ssp.net.x.a.c().b(new j(this));
    }

    /* access modifiers changed from: protected */
    @Override // com.gg.ssp.net.x.a.a.a
    public boolean isCancelFast() {
        return this.b.z();
    }

    /* access modifiers changed from: private */
    public void f() {
        if (File.class == this.d) {
            synchronized (o) {
                o.notifyAll();
            }
        }
        e();
        com.gg.ssp.net.x.a.b.d.a(this.c);
    }

    @Override // com.gg.ssp.net.x.a.a.a
    public Executor getExecutor() {
        return this.q;
    }

    @Override // com.gg.ssp.net.x.a.a.a
    public com.gg.ssp.net.x.a.a.c getPriority() {
        return this.b.o();
    }

    @Override // com.gg.ssp.net.x.d.l
    public boolean a(long j2, long j3, boolean z) {
        if (isCancelled() || isFinished()) {
            return false;
        }
        if (!(this.l == null || this.c == null || j3 <= 0)) {
            if (j2 < 0) {
                j2 = -1;
            } else if (j2 < j3) {
                j2 = j3;
            }
            if (z) {
                this.t = System.currentTimeMillis();
                update(3, Long.valueOf(j2), Long.valueOf(j3), Boolean.valueOf(this.c.d()));
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.t >= this.u) {
                    this.t = currentTimeMillis;
                    update(3, Long.valueOf(j2), Long.valueOf(j3), Boolean.valueOf(this.c.d()));
                }
            }
        }
        if (isCancelled() || isFinished()) {
            return false;
        }
        return true;
    }

    public String toString() {
        return this.b.toString();
    }
}
