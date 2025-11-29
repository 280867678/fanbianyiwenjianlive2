package com.xiaomi.push.service;

import android.os.SystemClock;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.xiaomi.push.service.h */
/* loaded from: classes2.dex */
public class C6723h {

    /* renamed from: a */
    private static long f26033a;

    /* renamed from: b */
    private static long f26034b;

    /* renamed from: c */
    private static long f26035c;

    /* renamed from: a */
    private final C6724a f26036a;

    /* renamed from: a */
    private final C6726c f26037a;

    /* renamed from: com.xiaomi.push.service.h$a */
    /* loaded from: classes2.dex */
    private static final class C6724a {

        /* renamed from: a */
        private final C6726c f26038a;

        C6724a(C6726c cVar) {
            this.f26038a = cVar;
        }

        protected void finalize() {
            try {
                synchronized (this.f26038a) {
                    this.f26038a.f26045c = true;
                    this.f26038a.notify();
                }
            } finally {
                super.finalize();
            }
        }
    }

    /* renamed from: com.xiaomi.push.service.h$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractRunnableC6725b implements Runnable {

        /* renamed from: a */
        protected int f26039a;

        public AbstractRunnableC6725b(int i) {
            this.f26039a = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.h$c */
    /* loaded from: classes2.dex */
    public static final class C6726c extends Thread {

        /* renamed from: b */
        private boolean f26044b;

        /* renamed from: c */
        private boolean f26045c;

        /* renamed from: a */
        private volatile long f26040a = 0;

        /* renamed from: a */
        private volatile boolean f26042a = false;

        /* renamed from: b */
        private long f26043b = 50;

        /* renamed from: a */
        private C6727a f26041a = new C6727a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.xiaomi.push.service.h$c$a */
        /* loaded from: classes2.dex */
        public static final class C6727a {

            /* renamed from: a */
            private int f26046a;

            /* renamed from: a */
            private C6728d[] f26047a;

            /* renamed from: b */
            private int f26048b;

            /* renamed from: c */
            private int f26049c;

            private C6727a() {
                this.f26046a = 256;
                this.f26047a = new C6728d[this.f26046a];
                this.f26048b = 0;
                this.f26049c = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: a */
            public int m505a(C6728d dVar) {
                int i = 0;
                while (true) {
                    C6728d[] dVarArr = this.f26047a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            /* renamed from: c */
            private void m501c() {
                int i = this.f26048b - 1;
                int i2 = (i - 1) / 2;
                while (this.f26047a[i].f26051a < this.f26047a[i2].f26051a) {
                    C6728d[] dVarArr = this.f26047a;
                    C6728d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    i2 = (i2 - 1) / 2;
                    i = i2;
                }
            }

            /* renamed from: c */
            private void m500c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.f26048b;
                    if (i2 < i3 && i3 > 0) {
                        int i4 = i2 + 1;
                        if (i4 < i3 && this.f26047a[i4].f26051a < this.f26047a[i2].f26051a) {
                            i2 = i4;
                        }
                        if (this.f26047a[i].f26051a >= this.f26047a[i2].f26051a) {
                            C6728d[] dVarArr = this.f26047a;
                            C6728d dVar = dVarArr[i];
                            dVarArr[i] = dVarArr[i2];
                            dVarArr[i2] = dVar;
                            i2 = (i2 * 2) + 1;
                            i = i2;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }

            /* renamed from: a */
            public C6728d m512a() {
                return this.f26047a[0];
            }

            /* renamed from: a */
            public void m511a() {
                this.f26047a = new C6728d[this.f26046a];
                this.f26048b = 0;
            }

            /* renamed from: a */
            public void m509a(int i) {
                for (int i2 = 0; i2 < this.f26048b; i2++) {
                    if (this.f26047a[i2].f26050a == i) {
                        this.f26047a[i2].m499a();
                    }
                }
                m503b();
            }

            /* renamed from: a */
            public void m507a(int i, AbstractRunnableC6725b bVar) {
                for (int i2 = 0; i2 < this.f26048b; i2++) {
                    if (this.f26047a[i2].f26052a == bVar) {
                        this.f26047a[i2].m499a();
                    }
                }
                m503b();
            }

            /* renamed from: a */
            public void m504a(C6728d dVar) {
                C6728d[] dVarArr = this.f26047a;
                int length = dVarArr.length;
                int i = this.f26048b;
                if (length == i) {
                    C6728d[] dVarArr2 = new C6728d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f26047a = dVarArr2;
                }
                C6728d[] dVarArr3 = this.f26047a;
                int i2 = this.f26048b;
                this.f26048b = i2 + 1;
                dVarArr3[i2] = dVar;
                m501c();
            }

            /* renamed from: a */
            public boolean m510a() {
                return this.f26048b == 0;
            }

            /* renamed from: a */
            public boolean m508a(int i) {
                for (int i2 = 0; i2 < this.f26048b; i2++) {
                    if (this.f26047a[i2].f26050a == i) {
                        return true;
                    }
                }
                return false;
            }

            /* renamed from: b */
            public void m503b() {
                int i = 0;
                while (i < this.f26048b) {
                    if (this.f26047a[i].f26054a) {
                        this.f26049c++;
                        m502b(i);
                        i--;
                    }
                    i++;
                }
            }

            /* renamed from: b */
            public void m502b(int i) {
                int i2;
                if (i >= 0 && i < (i2 = this.f26048b)) {
                    C6728d[] dVarArr = this.f26047a;
                    int i3 = i2 - 1;
                    this.f26048b = i3;
                    dVarArr[i] = dVarArr[i3];
                    dVarArr[this.f26048b] = null;
                    m500c(i);
                }
            }
        }

        C6726c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m513a(C6728d dVar) {
            this.f26041a.m504a(dVar);
            notify();
        }

        /* renamed from: a */
        public synchronized void m519a() {
            this.f26044b = true;
            this.f26041a.m511a();
            notify();
        }

        /* renamed from: a */
        public boolean m518a() {
            return this.f26042a && SystemClock.uptimeMillis() - this.f26040a > 600000;
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
            r10.f26040a = android.os.SystemClock.uptimeMillis();
            r10.f26042a = true;
            r2.f26052a.run();
            r10.f26042a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00a6, code lost:
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a8, code lost:
            r10.f26044b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00ab, code lost:
            throw r1;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 184
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C6723h.C6726c.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.h$d */
    /* loaded from: classes2.dex */
    public static class C6728d {

        /* renamed from: a */
        int f26050a;

        /* renamed from: a */
        long f26051a;

        /* renamed from: a */
        AbstractRunnableC6725b f26052a;

        /* renamed from: a */
        final Object f26053a = new Object();

        /* renamed from: a */
        boolean f26054a;

        /* renamed from: b */
        private long f26055b;

        C6728d() {
        }

        /* renamed from: a */
        void m498a(long j) {
            synchronized (this.f26053a) {
                this.f26055b = j;
            }
        }

        /* renamed from: a */
        public boolean m499a() {
            boolean z;
            synchronized (this.f26053a) {
                z = !this.f26054a && this.f26051a > 0;
                this.f26054a = true;
            }
            return z;
        }
    }

    static {
        long j = 0;
        if (SystemClock.elapsedRealtime() > 0) {
            j = SystemClock.elapsedRealtime();
        }
        f26033a = j;
        f26034b = f26033a;
    }

    public C6723h() {
        this(false);
    }

    public C6723h(String str) {
        this(str, false);
    }

    public C6723h(String str, boolean z) {
        if (str != null) {
            this.f26037a = new C6726c(str, z);
            this.f26036a = new C6724a(this.f26037a);
            return;
        }
        throw new NullPointerException("name == null");
    }

    public C6723h(boolean z) {
        this("Timer-" + m522b(), z);
    }

    /* renamed from: a */
    static synchronized long m530a() {
        long j;
        synchronized (C6723h.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime > f26034b) {
                f26033a += elapsedRealtime - f26034b;
            }
            f26034b = elapsedRealtime;
            j = f26033a;
        }
        return j;
    }

    /* renamed from: b */
    private static synchronized long m522b() {
        long j;
        synchronized (C6723h.class) {
            j = f26035c;
            f26035c = 1 + j;
        }
        return j;
    }

    /* renamed from: b */
    private void m520b(AbstractRunnableC6725b bVar, long j) {
        synchronized (this.f26037a) {
            if (!this.f26037a.f26044b) {
                long a = j + m530a();
                if (a >= 0) {
                    C6728d dVar = new C6728d();
                    dVar.f26050a = bVar.f26039a;
                    dVar.f26052a = bVar;
                    dVar.f26051a = a;
                    this.f26037a.m513a(dVar);
                } else {
                    throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + a);
                }
            } else {
                throw new IllegalStateException("Timer was canceled");
            }
        }
    }

    /* renamed from: a */
    public void m529a() {
        AbstractC6188c.m3173a("quit. finalizer:" + this.f26036a);
        this.f26037a.m519a();
    }

    /* renamed from: a */
    public void m527a(int i) {
        synchronized (this.f26037a) {
            this.f26037a.f26041a.m509a(i);
        }
    }

    /* renamed from: a */
    public void m525a(int i, AbstractRunnableC6725b bVar) {
        synchronized (this.f26037a) {
            this.f26037a.f26041a.m507a(i, bVar);
        }
    }

    /* renamed from: a */
    public void m524a(AbstractRunnableC6725b bVar) {
        if (AbstractC6188c.m3181a() >= 1 || Thread.currentThread() == this.f26037a) {
            bVar.run();
        } else {
            AbstractC6188c.m3163d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    /* renamed from: a */
    public void m523a(AbstractRunnableC6725b bVar, long j) {
        if (j >= 0) {
            m520b(bVar, j);
            return;
        }
        throw new IllegalArgumentException("delay < 0: " + j);
    }

    /* renamed from: a */
    public boolean m528a() {
        return this.f26037a.m518a();
    }

    /* renamed from: a */
    public boolean m526a(int i) {
        boolean a;
        synchronized (this.f26037a) {
            a = this.f26037a.f26041a.m508a(i);
        }
        return a;
    }

    /* renamed from: b */
    public void m521b() {
        synchronized (this.f26037a) {
            this.f26037a.f26041a.m511a();
        }
    }
}
