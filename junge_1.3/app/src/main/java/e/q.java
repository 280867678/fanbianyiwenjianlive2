package e;

import e.j0.g.e;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public ExecutorService f3391a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayDeque<e.a> f3392b = new ArrayDeque<>();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayDeque<e.a> f3393c = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque<e> f3394d = new ArrayDeque<>();

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final <T> void a(java.util.Deque<T> r11, T r12) {
        /*
            r10 = this;
            monitor-enter(r10)
            boolean r11 = r11.remove(r12)     // Catch: all -> 0x00ac
            if (r11 == 0) goto L_0x00a4
            monitor-exit(r10)
            byte[] r11 = e.j0.c.f3038a
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            monitor-enter(r10)
            java.util.ArrayDeque<e.j0.g.e$a> r12 = r10.f3392b     // Catch: all -> 0x00a1
            java.util.Iterator r12 = r12.iterator()     // Catch: all -> 0x00a1
            java.lang.String r0 = "readyAsyncCalls.iterator()"
            d.j.b.d.c(r12, r0)     // Catch: all -> 0x00a1
            boolean r0 = r12.hasNext()     // Catch: all -> 0x00a1
            r1 = 0
            if (r0 == 0) goto L_0x0037
            java.lang.Object r12 = r12.next()     // Catch: all -> 0x00a1
            e.j0.g.e$a r12 = (e.j0.g.e.a) r12     // Catch: all -> 0x00a1
            java.util.ArrayDeque<e.j0.g.e$a> r0 = r10.f3393c     // Catch: all -> 0x00a1
            int r0 = r0.size()     // Catch: all -> 0x00a1
            r2 = 64
            if (r0 < r2) goto L_0x0033
            goto L_0x0037
        L_0x0033:
            r12.getClass()     // Catch: all -> 0x00a1
            throw r1     // Catch: all -> 0x00a1
        L_0x0037:
            monitor-enter(r10)     // Catch: all -> 0x00a1
            java.util.ArrayDeque<e.j0.g.e$a> r12 = r10.f3393c     // Catch: all -> 0x009e
            int r12 = r12.size()     // Catch: all -> 0x009e
            java.util.ArrayDeque<e.j0.g.e> r0 = r10.f3394d     // Catch: all -> 0x009e
            int r0 = r0.size()     // Catch: all -> 0x009e
            int r12 = r12 + r0
            monitor-exit(r10)     // Catch: all -> 0x00a1
            r0 = 0
            monitor-exit(r10)
            int r12 = r11.size()
            if (r12 <= 0) goto L_0x009d
            java.lang.Object r11 = r11.get(r0)
            e.j0.g.e$a r11 = (e.j0.g.e.a) r11
            monitor-enter(r10)
            java.util.concurrent.ExecutorService r12 = r10.f3391a     // Catch: all -> 0x009a
            if (r12 != 0) goto L_0x008b
            java.util.concurrent.ThreadPoolExecutor r12 = new java.util.concurrent.ThreadPoolExecutor     // Catch: all -> 0x009a
            r3 = 0
            r4 = 2147483647(0x7fffffff, float:NaN)
            r5 = 60
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.SECONDS     // Catch: all -> 0x009a
            java.util.concurrent.SynchronousQueue r8 = new java.util.concurrent.SynchronousQueue     // Catch: all -> 0x009a
            r8.<init>()     // Catch: all -> 0x009a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x009a
            r2.<init>()     // Catch: all -> 0x009a
            java.lang.String r9 = e.j0.c.f3044g     // Catch: all -> 0x009a
            r2.append(r9)     // Catch: all -> 0x009a
            java.lang.String r9 = " Dispatcher"
            r2.append(r9)     // Catch: all -> 0x009a
            java.lang.String r2 = r2.toString()     // Catch: all -> 0x009a
            java.lang.String r9 = "name"
            d.j.b.d.d(r2, r9)     // Catch: all -> 0x009a
            e.j0.b r9 = new e.j0.b     // Catch: all -> 0x009a
            r9.<init>(r2, r0)     // Catch: all -> 0x009a
            r2 = r12
            r2.<init>(r3, r4, r5, r7, r8, r9)     // Catch: all -> 0x009a
            r10.f3391a = r12     // Catch: all -> 0x009a
        L_0x008b:
            java.util.concurrent.ExecutorService r12 = r10.f3391a     // Catch: all -> 0x009a
            d.j.b.d.b(r12)     // Catch: all -> 0x009a
            monitor-exit(r10)
            r11.getClass()
            java.lang.String r11 = "executorService"
            d.j.b.d.d(r12, r11)
            throw r1
        L_0x009a:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        L_0x009d:
            return
        L_0x009e:
            r11 = move-exception
            monitor-exit(r10)     // Catch: all -> 0x00a1
            throw r11     // Catch: all -> 0x00a1
        L_0x00a1:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        L_0x00a4:
            java.lang.AssertionError r11 = new java.lang.AssertionError     // Catch: all -> 0x00ac
            java.lang.String r12 = "Call wasn't in-flight!"
            r11.<init>(r12)     // Catch: all -> 0x00ac
            throw r11     // Catch: all -> 0x00ac
        L_0x00ac:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: e.q.a(java.util.Deque, java.lang.Object):void");
    }
}
