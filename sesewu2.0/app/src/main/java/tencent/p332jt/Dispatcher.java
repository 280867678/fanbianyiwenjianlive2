package tencent.p332jt;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import javax.annotation.Nullable;
import tencent.p332jt.RealCall;

/* renamed from: tencent.jt.q */
/* loaded from: classes.dex */
public final class Dispatcher {
    @Nullable

    /* renamed from: a */
    public ExecutorService f12272a;

    /* renamed from: b */
    public final Deque<RealCall.C2778a> f12273b = new ArrayDeque();

    /* renamed from: c */
    public final Deque<RealCall.C2778a> f12274c = new ArrayDeque();

    /* renamed from: d */
    public final Deque<RealCall> f12275d = new ArrayDeque();

    /* renamed from: a */
    public final <T> void m7614a(Deque<T> deque, T t) {
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        m7612c();
    }

    /* renamed from: b */
    public void m7613b(RealCall.C2778a aVar) {
        aVar.f12096c.decrementAndGet();
        m7614a(this.f12274c, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m7612c() {
        /*
            r15 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            monitor-enter(r15)
            java.util.Deque<tencent.jt.c0$a> r1 = r15.f12273b     // Catch: java.lang.Throwable -> Lc6
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> Lc6
        Lc:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lc6
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lc6
            tencent.jt.c0$a r2 = (tencent.p332jt.RealCall.C2778a) r2     // Catch: java.lang.Throwable -> Lc6
            java.util.Deque<tencent.jt.c0$a> r3 = r15.f12274c     // Catch: java.lang.Throwable -> Lc6
            int r3 = r3.size()     // Catch: java.lang.Throwable -> Lc6
            r4 = 64
            if (r3 < r4) goto L23
            goto L3e
        L23:
            java.util.concurrent.atomic.AtomicInteger r3 = r2.f12096c     // Catch: java.lang.Throwable -> Lc6
            int r3 = r3.get()     // Catch: java.lang.Throwable -> Lc6
            r4 = 5
            if (r3 < r4) goto L2d
            goto Lc
        L2d:
            r1.remove()     // Catch: java.lang.Throwable -> Lc6
            java.util.concurrent.atomic.AtomicInteger r3 = r2.f12096c     // Catch: java.lang.Throwable -> Lc6
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> Lc6
            r0.add(r2)     // Catch: java.lang.Throwable -> Lc6
            java.util.Deque<tencent.jt.c0$a> r3 = r15.f12274c     // Catch: java.lang.Throwable -> Lc6
            r3.add(r2)     // Catch: java.lang.Throwable -> Lc6
            goto Lc
        L3e:
            monitor-enter(r15)     // Catch: java.lang.Throwable -> Lc6
            java.util.Deque<tencent.jt.c0$a> r1 = r15.f12274c     // Catch: java.lang.Throwable -> Lc3
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lc3
            java.util.Deque<tencent.jt.c0> r2 = r15.f12275d     // Catch: java.lang.Throwable -> Lc3
            int r2 = r2.size()     // Catch: java.lang.Throwable -> Lc3
            int r1 = r1 + r2
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lc6
            r2 = 0
            if (r1 <= 0) goto L52
            r1 = 1
            goto L53
        L52:
            r1 = r2
        L53:
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lc6
            int r3 = r0.size()
            r4 = r2
        L59:
            if (r4 >= r3) goto Lc2
            java.lang.Object r5 = r0.get(r4)
            tencent.jt.c0$a r5 = (tencent.p332jt.RealCall.C2778a) r5
            monitor-enter(r15)
            java.util.concurrent.ExecutorService r6 = r15.f12272a     // Catch: java.lang.Throwable -> Lbf
            if (r6 != 0) goto L84
            java.util.concurrent.ThreadPoolExecutor r6 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> Lbf
            r8 = 0
            r9 = 2147483647(0x7fffffff, float:NaN)
            r10 = 60
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> Lbf
            java.util.concurrent.SynchronousQueue r13 = new java.util.concurrent.SynchronousQueue     // Catch: java.lang.Throwable -> Lbf
            r13.<init>()     // Catch: java.lang.Throwable -> Lbf
            java.lang.String r7 = "OkHttp Dispatcher"
            byte[] r14 = tencent.p363kt.C3002e.f12975a     // Catch: java.lang.Throwable -> Lbf
            tencent.kt.b r14 = new tencent.kt.b     // Catch: java.lang.Throwable -> Lbf
            r14.<init>(r7, r2)     // Catch: java.lang.Throwable -> Lbf
            r7 = r6
            r7.<init>(r8, r9, r10, r12, r13, r14)     // Catch: java.lang.Throwable -> Lbf
            r15.f12272a = r6     // Catch: java.lang.Throwable -> Lbf
        L84:
            java.util.concurrent.ExecutorService r6 = r15.f12272a     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r15)
            java.util.Objects.requireNonNull(r5)
            r6.execute(r5)     // Catch: java.lang.Throwable -> L8e java.util.concurrent.RejectedExecutionException -> L90
            goto Lb2
        L8e:
            r0 = move-exception
            goto Lb5
        L90:
            r6 = move-exception
            java.io.InterruptedIOException r7 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L8e
            java.lang.String r8 = "executor rejected"
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L8e
            r7.initCause(r6)     // Catch: java.lang.Throwable -> L8e
            tencent.jt.c0 r6 = tencent.p332jt.RealCall.this     // Catch: java.lang.Throwable -> L8e
            tencent.mt.k r6 = r6.f12091b     // Catch: java.lang.Throwable -> L8e
            r6.m6942g(r7)     // Catch: java.lang.Throwable -> L8e
            tencent.jt.j r6 = r5.f12095b     // Catch: java.lang.Throwable -> L8e
            tencent.jt.c0 r8 = tencent.p332jt.RealCall.this     // Catch: java.lang.Throwable -> L8e
            r6.mo35d(r8, r7)     // Catch: java.lang.Throwable -> L8e
            tencent.jt.c0 r6 = tencent.p332jt.RealCall.this
            tencent.jt.a0 r6 = r6.f12090a
            tencent.jt.q r6 = r6.f12027a
            r6.m7613b(r5)
        Lb2:
            int r4 = r4 + 1
            goto L59
        Lb5:
            tencent.jt.c0 r1 = tencent.p332jt.RealCall.this
            tencent.jt.a0 r1 = r1.f12090a
            tencent.jt.q r1 = r1.f12027a
            r1.m7613b(r5)
            throw r0
        Lbf:
            r0 = move-exception
            monitor-exit(r15)
            throw r0
        Lc2:
            return r1
        Lc3:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lc6
            throw r0     // Catch: java.lang.Throwable -> Lc6
        Lc6:
            r0 = move-exception
            monitor-exit(r15)     // Catch: java.lang.Throwable -> Lc6
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p332jt.Dispatcher.m7612c():boolean");
    }
}
