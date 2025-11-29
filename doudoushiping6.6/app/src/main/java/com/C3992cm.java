package com;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: ۖۖۢۖۢۖۖۢۢۢۢۢۖۖۖۢۢۢۢۢۢۢۢۢۢۢۖۖۖۢ */
/* renamed from: com.cm */
/* loaded from: classes6.dex */
public class C3992cm extends C3991cl {

    /* renamed from: h */
    public static final long f11675h = TimeUnit.SECONDS.toMillis(60);

    /* renamed from: i */
    public static final long f11676i = TimeUnit.MILLISECONDS.toNanos(f11675h);

    /* renamed from: j */
    public static C3992cm f11677j;

    /* renamed from: e */
    public boolean f11678e;

    /* renamed from: f */
    public C3992cm f11679f;

    /* renamed from: g */
    public long f11680g;

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0016, B:10:0x0022, B:11:0x002b, B:16:0x0036, B:17:0x003c, B:18:0x0041, B:20:0x0045, B:23:0x004f, B:24:0x0052, B:26:0x005c, B:29:0x0061, B:30:0x0066), top: B:33:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void m57176a(com.C3992cm r6, long r7, boolean r9) {
        /*
            java.lang.Class<com.cm> r0 = com.C3992cm.class
            monitor-enter(r0)
            com.cm r1 = com.C3992cm.f11677j     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L16
            com.cm r1 = new com.cm     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            com.C3992cm.f11677j = r1     // Catch: java.lang.Throwable -> L67
            com.ry r1 = new com.ry     // Catch: java.lang.Throwable -> L67
            r1.<init>()     // Catch: java.lang.Throwable -> L67
            r1.start()     // Catch: java.lang.Throwable -> L67
        L16:
            long r1 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L67
            r3 = 0
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L2f
            if (r9 == 0) goto L2f
            long r3 = r6.mo55541c()     // Catch: java.lang.Throwable -> L67
            long r3 = r3 - r1
            long r7 = java.lang.Math.min(r7, r3)     // Catch: java.lang.Throwable -> L67
        L2b:
            long r7 = r7 + r1
            r6.f11680g = r7     // Catch: java.lang.Throwable -> L67
            goto L3c
        L2f:
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 == 0) goto L34
            goto L2b
        L34:
            if (r9 == 0) goto L61
            long r7 = r6.mo55541c()     // Catch: java.lang.Throwable -> L67
            r6.f11680g = r7     // Catch: java.lang.Throwable -> L67
        L3c:
            long r7 = r6.f11680g     // Catch: java.lang.Throwable -> L67
            long r7 = r7 - r1
            com.cm r9 = com.C3992cm.f11677j     // Catch: java.lang.Throwable -> L67
        L41:
            com.cm r3 = r9.f11679f     // Catch: java.lang.Throwable -> L67
            if (r3 == 0) goto L52
            com.cm r3 = r9.f11679f     // Catch: java.lang.Throwable -> L67
            long r3 = r3.f11680g     // Catch: java.lang.Throwable -> L67
            long r3 = r3 - r1
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 >= 0) goto L4f
            goto L52
        L4f:
            com.cm r9 = r9.f11679f     // Catch: java.lang.Throwable -> L67
            goto L41
        L52:
            com.cm r7 = r9.f11679f     // Catch: java.lang.Throwable -> L67
            r6.f11679f = r7     // Catch: java.lang.Throwable -> L67
            r9.f11679f = r6     // Catch: java.lang.Throwable -> L67
            com.cm r6 = com.C3992cm.f11677j     // Catch: java.lang.Throwable -> L67
            if (r9 != r6) goto L5f
            r0.notify()     // Catch: java.lang.Throwable -> L67
        L5f:
            monitor-exit(r0)
            return
        L61:
            java.lang.AssertionError r6 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L67
            r6.<init>()     // Catch: java.lang.Throwable -> L67
            throw r6     // Catch: java.lang.Throwable -> L67
        L67:
            r6 = move-exception
            monitor-exit(r0)
            goto L6b
        L6a:
            throw r6
        L6b:
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C3992cm.m57176a(com.cm, long, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000b, code lost:
        r1.f11679f = r3.f11679f;
        r3.f11679f = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
        r3 = false;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean m57177a(com.C3992cm r3) {
        /*
            java.lang.Class<com.cm> r0 = com.C3992cm.class
            monitor-enter(r0)
            com.cm r1 = com.C3992cm.f11677j     // Catch: java.lang.Throwable -> L1a
        L5:
            if (r1 == 0) goto L18
            com.cm r2 = r1.f11679f     // Catch: java.lang.Throwable -> L1a
            if (r2 != r3) goto L15
            com.cm r2 = r3.f11679f     // Catch: java.lang.Throwable -> L1a
            r1.f11679f = r2     // Catch: java.lang.Throwable -> L1a
            r1 = 0
            r3.f11679f = r1     // Catch: java.lang.Throwable -> L1a
            r3 = 0
        L13:
            monitor-exit(r0)
            return r3
        L15:
            com.cm r1 = r1.f11679f     // Catch: java.lang.Throwable -> L1a
            goto L5
        L18:
            r3 = 1
            goto L13
        L1a:
            r3 = move-exception
            monitor-exit(r0)
            goto L1e
        L1d:
            throw r3
        L1e:
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C3992cm.m57177a(com.cm):boolean");
    }

    /* renamed from: i */
    public static C3992cm m57172i() {
        C3992cm cmVar = f11677j.f11679f;
        long nanoTime = System.nanoTime();
        if (cmVar == null) {
            C3992cm.class.wait(f11675h);
            if (f11677j.f11679f != null || System.nanoTime() - nanoTime < f11676i) {
                return null;
            }
            return f11677j;
        }
        long j = cmVar.f11680g - nanoTime;
        if (j > 0) {
            long j2 = j / 1000000;
            C3992cm.class.wait(j2, (int) (j - (1000000 * j2)));
            return null;
        }
        f11677j.f11679f = cmVar.f11679f;
        cmVar.f11679f = null;
        return cmVar;
    }

    /* renamed from: a */
    public IOException mo52380a(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: a */
    public final void m57175a(boolean z) {
        if (m57173g() && z) {
            throw mo52380a((IOException) null);
        }
    }

    /* renamed from: f */
    public final void m57174f() {
        if (!this.f11678e) {
            long j = this.f11672c;
            boolean z = this.f11670a;
            if (j != 0 || z) {
                this.f11678e = true;
                m57176a(this, j, z);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    /* renamed from: g */
    public final boolean m57173g() {
        if (!this.f11678e) {
            return false;
        }
        this.f11678e = false;
        return m57177a(this);
    }

    /* renamed from: h */
    public void mo52379h() {
    }
}
