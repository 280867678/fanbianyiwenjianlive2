package tencent.p306j3;

import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p583s1.outline;

/* renamed from: tencent.j3.m */
/* loaded from: classes.dex */
public class ProxyCache {

    /* renamed from: a */
    public final Source f11410a;

    /* renamed from: b */
    public final Cache f11411b;

    /* renamed from: f */
    public volatile Thread f11415f;

    /* renamed from: g */
    public volatile boolean f11416g;

    /* renamed from: c */
    public final Object f11412c = new Object();

    /* renamed from: d */
    public final Object f11413d = new Object();

    /* renamed from: h */
    public volatile int f11417h = -1;

    /* renamed from: e */
    public final AtomicInteger f11414e = new AtomicInteger();

    /* compiled from: ProxyCache.java */
    /* renamed from: tencent.j3.m$b */
    /* loaded from: classes.dex */
    public class RunnableC2573b implements Runnable {
        public RunnableC2573b(C2572a aVar) {
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
            r3 = r3 + r6;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r10 = this;
                tencent.j3.m r0 = tencent.p306j3.ProxyCache.this
                java.util.Objects.requireNonNull(r0)
                r1 = -1
                r3 = 0
                tencent.j3.a r5 = r0.f11411b     // Catch: java.lang.Throwable -> L6d
                long r3 = r5.mo7512b()     // Catch: java.lang.Throwable -> L6d
                tencent.j3.p r5 = r0.f11410a     // Catch: java.lang.Throwable -> L6d
                r5.mo7859b(r3)     // Catch: java.lang.Throwable -> L6d
                tencent.j3.p r5 = r0.f11410a     // Catch: java.lang.Throwable -> L6d
                long r1 = r5.length()     // Catch: java.lang.Throwable -> L6d
                r5 = 8192(0x2000, float:1.14794E-41)
                byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> L6d
            L1e:
                tencent.j3.p r6 = r0.f11410a     // Catch: java.lang.Throwable -> L6d
                int r6 = r6.mo7860a(r5)     // Catch: java.lang.Throwable -> L6d
                r7 = -1
                if (r6 == r7) goto L41
                java.lang.Object r7 = r0.f11413d     // Catch: java.lang.Throwable -> L6d
                monitor-enter(r7)     // Catch: java.lang.Throwable -> L6d
                boolean r8 = r0.m7867b()     // Catch: java.lang.Throwable -> L3e
                if (r8 == 0) goto L32
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L3e
                goto L76
            L32:
                tencent.j3.a r8 = r0.f11411b     // Catch: java.lang.Throwable -> L3e
                r8.mo7511c(r5, r6)     // Catch: java.lang.Throwable -> L3e
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L3e
                long r6 = (long) r6
                long r3 = r3 + r6
                r0.m7866c(r3, r1)     // Catch: java.lang.Throwable -> L6d
                goto L1e
            L3e:
                r5 = move-exception
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L3e
                throw r5     // Catch: java.lang.Throwable -> L6d
            L41:
                java.lang.Object r5 = r0.f11413d     // Catch: java.lang.Throwable -> L6d
                monitor-enter(r5)     // Catch: java.lang.Throwable -> L6d
                boolean r6 = r0.m7867b()     // Catch: java.lang.Throwable -> L6a
                if (r6 != 0) goto L5f
                tencent.j3.a r6 = r0.f11411b     // Catch: java.lang.Throwable -> L6a
                long r6 = r6.mo7512b()     // Catch: java.lang.Throwable -> L6a
                tencent.j3.p r8 = r0.f11410a     // Catch: java.lang.Throwable -> L6a
                long r8 = r8.length()     // Catch: java.lang.Throwable -> L6a
                int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r6 != 0) goto L5f
                tencent.j3.a r6 = r0.f11411b     // Catch: java.lang.Throwable -> L6a
                r6.mo7513a()     // Catch: java.lang.Throwable -> L6a
            L5f:
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L6a
                r5 = 100
                r0.f11417h = r5     // Catch: java.lang.Throwable -> L6d
                int r5 = r0.f11417h     // Catch: java.lang.Throwable -> L6d
                r0.mo7865d(r5)     // Catch: java.lang.Throwable -> L6d
                goto L76
            L6a:
                r6 = move-exception
                monitor-exit(r5)     // Catch: java.lang.Throwable -> L6a
                throw r6     // Catch: java.lang.Throwable -> L6d
            L6d:
                r5 = move-exception
                java.util.concurrent.atomic.AtomicInteger r6 = r0.f11414e     // Catch: java.lang.Throwable -> L7d
                r6.incrementAndGet()     // Catch: java.lang.Throwable -> L7d
                r0.m7864e(r5)     // Catch: java.lang.Throwable -> L7d
            L76:
                r0.m7868a()
                r0.m7866c(r3, r1)
                return
            L7d:
                r5 = move-exception
                r0.m7868a()
                r0.m7866c(r3, r1)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p306j3.ProxyCache.RunnableC2573b.run():void");
        }
    }

    public ProxyCache(Source pVar, Cache aVar) {
        Objects.requireNonNull(pVar);
        this.f11410a = pVar;
        Objects.requireNonNull(aVar);
        this.f11411b = aVar;
    }

    /* renamed from: a */
    public final void m7868a() {
        try {
            this.f11410a.close();
        } catch (ProxyCacheException e) {
            StringBuilder T = outline.m3646T("Error closing source ");
            T.append(this.f11410a);
            m7864e(new ProxyCacheException(T.toString(), e));
        }
    }

    /* renamed from: b */
    public final boolean m7867b() {
        return Thread.currentThread().isInterrupted() || this.f11416g;
    }

    /* renamed from: c */
    public final void m7866c(long j, long j2) {
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        boolean z = true;
        int i2 = i == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i2 != this.f11417h;
        if (i < 0) {
            z = false;
        }
        if (z && z2) {
            mo7865d(i2);
        }
        this.f11417h = i2;
        synchronized (this.f11412c) {
            this.f11412c.notifyAll();
        }
    }

    /* renamed from: d */
    public void mo7865d(int i) {
        throw null;
    }

    /* renamed from: e */
    public final void m7864e(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            HttpProxyCacheDebuger.m7884b("ProxyCache is interrupted");
            return;
        }
        String message = th.getMessage();
        if (!TextUtils.isEmpty(message)) {
            Log.e("ProxyCache error", message);
        }
    }

    /* renamed from: f */
    public void m7863f() {
        synchronized (this.f11413d) {
            try {
                this.f11416g = true;
                if (this.f11415f != null) {
                    this.f11415f.interrupt();
                }
                this.f11411b.close();
            } catch (ProxyCacheException e) {
                m7864e(e);
            }
        }
    }
}
