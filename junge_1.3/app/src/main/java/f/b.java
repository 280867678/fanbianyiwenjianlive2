package f;

import d.j.b.c;
import d.j.b.d;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b extends z {
    public static final long h;
    public static final long i;
    public static b j;
    public static final a k = new a(null);

    /* renamed from: e  reason: collision with root package name */
    public boolean f3428e;

    /* renamed from: f  reason: collision with root package name */
    public b f3429f;

    /* renamed from: g  reason: collision with root package name */
    public long f3430g;

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public final b a() {
            b bVar = b.j;
            d.b(bVar);
            b bVar2 = bVar.f3429f;
            long nanoTime = System.nanoTime();
            if (bVar2 == null) {
                b.class.wait(b.h);
                b bVar3 = b.j;
                d.b(bVar3);
                if (bVar3.f3429f != null || System.nanoTime() - nanoTime < b.i) {
                    return null;
                }
                return b.j;
            }
            long j = bVar2.f3430g - nanoTime;
            if (j > 0) {
                long j2 = j / 1000000;
                b.class.wait(j2, (int) (j - (1000000 * j2)));
                return null;
            }
            b bVar4 = b.j;
            d.b(bVar4);
            bVar4.f3429f = bVar2.f3429f;
            bVar2.f3429f = null;
            return bVar2;
        }
    }

    /* renamed from: f.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0071b extends Thread {
        public C0071b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            b a2;
            while (true) {
                try {
                    synchronized (b.class) {
                        a2 = b.k.a();
                        if (a2 == b.j) {
                            b.j = null;
                            return;
                        }
                    }
                    if (a2 != null) {
                        a2.k();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        h = millis;
        i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[Catch: all -> 0x007a, TryCatch #0 {, blocks: (B:10:0x0018, B:12:0x001c, B:13:0x002b, B:16:0x0035, B:19:0x0043, B:21:0x0047, B:22:0x004b, B:23:0x0050, B:25:0x0057, B:28:0x0062, B:29:0x0065, B:31:0x006f, B:34:0x0074, B:35:0x0079), top: B:40:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f A[Catch: all -> 0x007a, TRY_LEAVE, TryCatch #0 {, blocks: (B:10:0x0018, B:12:0x001c, B:13:0x002b, B:16:0x0035, B:19:0x0043, B:21:0x0047, B:22:0x004b, B:23:0x0050, B:25:0x0057, B:28:0x0062, B:29:0x0065, B:31:0x006f, B:34:0x0074, B:35:0x0079), top: B:40:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0065 A[EDGE_INSN: B:41:0x0065->B:29:0x0065 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h() {
        /*
            r9 = this;
            boolean r0 = r9.f3428e
            r1 = 1
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x007d
            long r2 = r9.f3483c
            boolean r0 = r9.f3481a
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0013
            if (r0 != 0) goto L_0x0013
            return
        L_0x0013:
            r9.f3428e = r1
            java.lang.Class<f.b> r1 = f.b.class
            monitor-enter(r1)
            f.b r6 = f.b.j     // Catch: all -> 0x007a
            if (r6 != 0) goto L_0x002b
            f.b r6 = new f.b     // Catch: all -> 0x007a
            r6.<init>()     // Catch: all -> 0x007a
            f.b.j = r6     // Catch: all -> 0x007a
            f.b$b r6 = new f.b$b     // Catch: all -> 0x007a
            r6.<init>()     // Catch: all -> 0x007a
            r6.start()     // Catch: all -> 0x007a
        L_0x002b:
            long r6 = java.lang.System.nanoTime()     // Catch: all -> 0x007a
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 == 0) goto L_0x003f
            if (r0 == 0) goto L_0x003f
            long r4 = r9.c()     // Catch: all -> 0x007a
            long r4 = r4 - r6
            long r2 = java.lang.Math.min(r2, r4)     // Catch: all -> 0x007a
            goto L_0x0043
        L_0x003f:
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 == 0) goto L_0x0045
        L_0x0043:
            long r2 = r2 + r6
            goto L_0x004b
        L_0x0045:
            if (r0 == 0) goto L_0x0074
            long r2 = r9.c()     // Catch: all -> 0x007a
        L_0x004b:
            r9.f3430g = r2     // Catch: all -> 0x007a
            long r2 = r2 - r6
            f.b r0 = f.b.j     // Catch: all -> 0x007a
        L_0x0050:
            d.j.b.d.b(r0)     // Catch: all -> 0x007a
            f.b r4 = r0.f3429f     // Catch: all -> 0x007a
            if (r4 == 0) goto L_0x0065
            d.j.b.d.b(r4)     // Catch: all -> 0x007a
            long r4 = r4.f3430g     // Catch: all -> 0x007a
            long r4 = r4 - r6
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x0062
            goto L_0x0065
        L_0x0062:
            f.b r0 = r0.f3429f     // Catch: all -> 0x007a
            goto L_0x0050
        L_0x0065:
            f.b r2 = r0.f3429f     // Catch: all -> 0x007a
            r9.f3429f = r2     // Catch: all -> 0x007a
            r0.f3429f = r9     // Catch: all -> 0x007a
            f.b r2 = f.b.j     // Catch: all -> 0x007a
            if (r0 != r2) goto L_0x0072
            r1.notify()     // Catch: all -> 0x007a
        L_0x0072:
            monitor-exit(r1)
            return
        L_0x0074:
            java.lang.AssertionError r0 = new java.lang.AssertionError     // Catch: all -> 0x007a
            r0.<init>()     // Catch: all -> 0x007a
            throw r0     // Catch: all -> 0x007a
        L_0x007a:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L_0x007d:
            java.lang.String r0 = "Unbalanced enter/exit"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            goto L_0x008a
        L_0x0089:
            throw r1
        L_0x008a:
            goto L_0x0089
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.h():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        r2.f3429f = r4.f3429f;
        r4.f3429f = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i() {
        /*
            r4 = this;
            boolean r0 = r4.f3428e
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            r4.f3428e = r1
            java.lang.Class<f.b> r0 = f.b.class
            monitor-enter(r0)
            f.b r2 = f.b.j     // Catch: all -> 0x0020
        L_0x000d:
            if (r2 == 0) goto L_0x001d
            f.b r3 = r2.f3429f     // Catch: all -> 0x0020
            if (r3 != r4) goto L_0x001b
            f.b r3 = r4.f3429f     // Catch: all -> 0x0020
            r2.f3429f = r3     // Catch: all -> 0x0020
            r2 = 0
            r4.f3429f = r2     // Catch: all -> 0x0020
            goto L_0x001e
        L_0x001b:
            r2 = r3
            goto L_0x000d
        L_0x001d:
            r1 = 1
        L_0x001e:
            monitor-exit(r0)
            return r1
        L_0x0020:
            r1 = move-exception
            monitor-exit(r0)
            goto L_0x0024
        L_0x0023:
            throw r1
        L_0x0024:
            goto L_0x0023
        */
        throw new UnsupportedOperationException("Method not decompiled: f.b.i():boolean");
    }

    public IOException j(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void k() {
    }
}
