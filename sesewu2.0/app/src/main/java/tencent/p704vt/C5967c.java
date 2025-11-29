package tencent.p704vt;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: AsyncTimeout.java */
/* renamed from: tencent.vt.c */
/* loaded from: classes.dex */
public class C5967c extends Timeout {

    /* renamed from: h */
    public static final long f22782h;

    /* renamed from: i */
    public static final long f22783i;
    @Nullable

    /* renamed from: j */
    public static C5967c f22784j;

    /* renamed from: e */
    public boolean f22785e;
    @Nullable

    /* renamed from: f */
    public C5967c f22786f;

    /* renamed from: g */
    public long f22787g;

    /* compiled from: AsyncTimeout.java */
    /* renamed from: tencent.vt.c$a */
    /* loaded from: classes.dex */
    public static final class C5968a extends Thread {
        public C5968a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
            r1.mo2092m();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<tencent.vt.c> r0 = tencent.p704vt.C5967c.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                tencent.vt.c r1 = tencent.p704vt.C5967c.m2141h()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                tencent.vt.c r2 = tencent.p704vt.C5967c.f22784j     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                tencent.p704vt.C5967c.f22784j = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.mo2092m()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.C5967c.C5968a.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f22782h = millis;
        f22783i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    @Nullable
    /* renamed from: h */
    public static C5967c m2141h() {
        C5967c cVar = f22784j.f22786f;
        if (cVar == null) {
            long nanoTime = System.nanoTime();
            C5967c.class.wait(f22782h);
            if (f22784j.f22786f != null || System.nanoTime() - nanoTime < f22783i) {
                return null;
            }
            return f22784j;
        }
        long nanoTime2 = cVar.f22787g - System.nanoTime();
        if (nanoTime2 > 0) {
            long j = nanoTime2 / 1000000;
            C5967c.class.wait(j, (int) (nanoTime2 - (1000000 * j)));
            return null;
        }
        f22784j.f22786f = cVar.f22786f;
        cVar.f22786f = null;
        return cVar;
    }

    /* renamed from: i */
    public final void m2140i() {
        C5967c cVar;
        if (!this.f22785e) {
            long j = this.f22837c;
            boolean z = this.f22835a;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i != 0 || z) {
                this.f22785e = true;
                synchronized (C5967c.class) {
                    if (f22784j == null) {
                        f22784j = new C5967c();
                        new C5968a().start();
                    }
                    long nanoTime = System.nanoTime();
                    if (i != 0 && z) {
                        this.f22787g = Math.min(j, mo2037c() - nanoTime) + nanoTime;
                    } else if (i != 0) {
                        this.f22787g = j + nanoTime;
                    } else if (z) {
                        this.f22787g = mo2037c();
                    } else {
                        throw new AssertionError();
                    }
                    long j2 = this.f22787g - nanoTime;
                    C5967c cVar2 = f22784j;
                    while (true) {
                        cVar = cVar2.f22786f;
                        if (cVar == null || j2 < cVar.f22787g - nanoTime) {
                            break;
                        }
                        cVar2 = cVar;
                    }
                    this.f22786f = cVar;
                    cVar2.f22786f = this;
                    if (cVar2 == f22784j) {
                        C5967c.class.notify();
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* renamed from: j */
    public final void m2139j(boolean z) {
        if (m2138k() && z) {
            throw mo2093l(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        r2.f22786f = r4.f22786f;
        r4.f22786f = null;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2138k() {
        /*
            r4 = this;
            boolean r0 = r4.f22785e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r4.f22785e = r1
            java.lang.Class<tencent.vt.c> r0 = tencent.p704vt.C5967c.class
            monitor-enter(r0)
            tencent.vt.c r2 = tencent.p704vt.C5967c.f22784j     // Catch: java.lang.Throwable -> L21
        Ld:
            if (r2 == 0) goto L1e
            tencent.vt.c r3 = r2.f22786f     // Catch: java.lang.Throwable -> L21
            if (r3 != r4) goto L1c
            tencent.vt.c r3 = r4.f22786f     // Catch: java.lang.Throwable -> L21
            r2.f22786f = r3     // Catch: java.lang.Throwable -> L21
            r2 = 0
            r4.f22786f = r2     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)
            goto L20
        L1c:
            r2 = r3
            goto Ld
        L1e:
            r1 = 1
            monitor-exit(r0)
        L20:
            return r1
        L21:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.C5967c.m2138k():boolean");
    }

    /* renamed from: l */
    public IOException mo2093l(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: m */
    public void mo2092m() {
    }
}
