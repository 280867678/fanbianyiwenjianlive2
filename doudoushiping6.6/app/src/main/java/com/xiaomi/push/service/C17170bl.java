package com.xiaomi.push.service;

import android.os.SystemClock;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: com.xiaomi.push.service.bl */
/* loaded from: classes5.dex */
public class C17170bl {

    /* renamed from: a */
    private static long f54679a;

    /* renamed from: b */
    private static long f54680b;

    /* renamed from: c */
    private static long f54681c;

    /* renamed from: d */
    private final C17173c f54682d;

    /* renamed from: e */
    private final C17171a f54683e;

    /* renamed from: com.xiaomi.push.service.bl$a */
    /* loaded from: classes5.dex */
    private static final class C17171a {

        /* renamed from: a */
        private final C17173c f54684a;

        C17171a(C17173c cVar) {
            this.f54684a = cVar;
        }

        protected void finalize() {
            try {
                synchronized (this.f54684a) {
                    this.f54684a.f54690e = true;
                    this.f54684a.notify();
                }
            } finally {
                super.finalize();
            }
        }
    }

    /* renamed from: com.xiaomi.push.service.bl$b */
    /* loaded from: classes5.dex */
    public static abstract class AbstractRunnableC17172b implements Runnable {

        /* renamed from: f */
        protected int f54685f;

        public AbstractRunnableC17172b(int i) {
            this.f54685f = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.service.bl$c */
    /* loaded from: classes5.dex */
    public static final class C17173c extends Thread {

        /* renamed from: d */
        private boolean f54689d;

        /* renamed from: e */
        private boolean f54690e;

        /* renamed from: a */
        private volatile long f54686a = 0;

        /* renamed from: b */
        private volatile boolean f54687b = false;

        /* renamed from: c */
        private long f54688c = 50;

        /* renamed from: f */
        private C17174a f54691f = new C17174a();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.xiaomi.push.service.bl$c$a */
        /* loaded from: classes5.dex */
        public static final class C17174a {

            /* renamed from: a */
            private int f54692a;

            /* renamed from: b */
            private C17175d[] f54693b;

            /* renamed from: c */
            private int f54694c;

            /* renamed from: d */
            private int f54695d;

            private C17174a() {
                this.f54692a = 256;
                this.f54693b = new C17175d[this.f54692a];
                this.f54694c = 0;
                this.f54695d = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: b */
            public int m19321b(C17175d dVar) {
                int i = 0;
                while (true) {
                    C17175d[] dVarArr = this.f54693b;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            /* renamed from: d */
            private void m19317d(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.f54694c;
                    if (i2 < i3 && i3 > 0) {
                        int i4 = i2 + 1;
                        if (i4 < i3 && this.f54693b[i4].f54698c < this.f54693b[i2].f54698c) {
                            i2 = i4;
                        }
                        if (this.f54693b[i].f54698c >= this.f54693b[i2].f54698c) {
                            C17175d[] dVarArr = this.f54693b;
                            C17175d dVar = dVarArr[i];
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

            /* renamed from: e */
            private void m19316e() {
                int i = this.f54694c - 1;
                int i2 = (i - 1) / 2;
                while (this.f54693b[i].f54698c < this.f54693b[i2].f54698c) {
                    C17175d[] dVarArr = this.f54693b;
                    C17175d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    i2 = (i2 - 1) / 2;
                    i = i2;
                }
            }

            /* renamed from: a */
            public C17175d m19328a() {
                return this.f54693b[0];
            }

            /* renamed from: a */
            public void m19326a(int i, AbstractRunnableC17172b bVar) {
                for (int i2 = 0; i2 < this.f54694c; i2++) {
                    if (this.f54693b[i2].f54699d == bVar) {
                        this.f54693b[i2].m19315a();
                    }
                }
                m19318d();
            }

            /* renamed from: a */
            public void m19324a(C17175d dVar) {
                C17175d[] dVarArr = this.f54693b;
                int length = dVarArr.length;
                int i = this.f54694c;
                if (length == i) {
                    C17175d[] dVarArr2 = new C17175d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f54693b = dVarArr2;
                }
                C17175d[] dVarArr3 = this.f54693b;
                int i2 = this.f54694c;
                this.f54694c = i2 + 1;
                dVarArr3[i2] = dVar;
                m19316e();
            }

            /* renamed from: a */
            public boolean m19327a(int i) {
                for (int i2 = 0; i2 < this.f54694c; i2++) {
                    if (this.f54693b[i2].f54700e == i) {
                        return true;
                    }
                }
                return false;
            }

            /* renamed from: b */
            public void m19322b(int i) {
                for (int i2 = 0; i2 < this.f54694c; i2++) {
                    if (this.f54693b[i2].f54700e == i) {
                        this.f54693b[i2].m19315a();
                    }
                }
                m19318d();
            }

            /* renamed from: b */
            public boolean m19323b() {
                return this.f54694c == 0;
            }

            /* renamed from: c */
            public void m19320c() {
                this.f54693b = new C17175d[this.f54692a];
                this.f54694c = 0;
            }

            /* renamed from: c */
            public void m19319c(int i) {
                int i2;
                if (i >= 0 && i < (i2 = this.f54694c)) {
                    C17175d[] dVarArr = this.f54693b;
                    int i3 = i2 - 1;
                    this.f54694c = i3;
                    dVarArr[i] = dVarArr[i3];
                    dVarArr[this.f54694c] = null;
                    m19317d(i);
                }
            }

            /* renamed from: d */
            public void m19318d() {
                int i = 0;
                while (i < this.f54694c) {
                    if (this.f54693b[i].f54697b) {
                        this.f54695d++;
                        m19319c(i);
                        i--;
                    }
                    i++;
                }
            }
        }

        C17173c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m19331a(C17175d dVar) {
            this.f54691f.m19324a(dVar);
            notify();
        }

        /* renamed from: a */
        public synchronized void m19335a() {
            this.f54689d = true;
            this.f54691f.m19320c();
            notify();
        }

        /* renamed from: b */
        public boolean m19330b() {
            return this.f54687b && SystemClock.uptimeMillis() - this.f54686a > 600000;
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
            r10.f54686a = android.os.SystemClock.uptimeMillis();
            r10.f54687b = true;
            r2.f54699d.run();
            r10.f54687b = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00a6, code lost:
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a8, code lost:
            r10.f54689d = true;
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
                Method dump skipped, instructions count: 186
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.C17170bl.C17173c.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.service.bl$d */
    /* loaded from: classes5.dex */
    public static class C17175d {

        /* renamed from: a */
        final Object f54696a = new Object();

        /* renamed from: b */
        boolean f54697b;

        /* renamed from: c */
        long f54698c;

        /* renamed from: d */
        AbstractRunnableC17172b f54699d;

        /* renamed from: e */
        int f54700e;

        /* renamed from: f */
        private long f54701f;

        C17175d() {
        }

        /* renamed from: a */
        void m19314a(long j) {
            synchronized (this.f54696a) {
                this.f54701f = j;
            }
        }

        /* renamed from: a */
        public boolean m19315a() {
            boolean z;
            synchronized (this.f54696a) {
                z = !this.f54697b && this.f54698c > 0;
                this.f54697b = true;
            }
            return z;
        }
    }

    static {
        long j = 0;
        if (SystemClock.elapsedRealtime() > 0) {
            j = SystemClock.elapsedRealtime();
        }
        f54679a = j;
        f54680b = f54679a;
    }

    public C17170bl() {
        this(false);
    }

    public C17170bl(String str) {
        this(str, false);
    }

    public C17170bl(String str, boolean z) {
        if (str != null) {
            this.f54682d = new C17173c(str, z);
            this.f54683e = new C17171a(this.f54682d);
            return;
        }
        throw new NullPointerException("name == null");
    }

    public C17170bl(boolean z) {
        this("Timer-" + m19336e(), z);
    }

    /* renamed from: a */
    static synchronized long m19346a() {
        long j;
        synchronized (C17170bl.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime > f54680b) {
                f54679a += elapsedRealtime - f54680b;
            }
            f54680b = elapsedRealtime;
            j = f54679a;
        }
        return j;
    }

    /* renamed from: b */
    private void m19339b(AbstractRunnableC17172b bVar, long j) {
        synchronized (this.f54682d) {
            if (!this.f54682d.f54689d) {
                long a = j + m19346a();
                if (a >= 0) {
                    C17175d dVar = new C17175d();
                    dVar.f54700e = bVar.f54685f;
                    dVar.f54699d = bVar;
                    dVar.f54698c = a;
                    this.f54682d.m19331a(dVar);
                } else {
                    throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + a);
                }
            } else {
                throw new IllegalStateException("Timer was canceled");
            }
        }
    }

    /* renamed from: e */
    private static synchronized long m19336e() {
        long j;
        synchronized (C17170bl.class) {
            j = f54681c;
            f54681c = 1 + j;
        }
        return j;
    }

    /* renamed from: a */
    public void m19344a(int i, AbstractRunnableC17172b bVar) {
        synchronized (this.f54682d) {
            this.f54682d.f54691f.m19326a(i, bVar);
        }
    }

    /* renamed from: a */
    public void m19343a(AbstractRunnableC17172b bVar) {
        if (AbstractC16662c.m22031a() >= 1 || Thread.currentThread() == this.f54682d) {
            bVar.run();
        } else {
            AbstractC16662c.m22013d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    /* renamed from: a */
    public void m19342a(AbstractRunnableC17172b bVar, long j) {
        if (j >= 0) {
            m19339b(bVar, j);
            return;
        }
        throw new IllegalArgumentException("delay < 0: " + j);
    }

    /* renamed from: a */
    public boolean m19345a(int i) {
        boolean a;
        synchronized (this.f54682d) {
            a = this.f54682d.f54691f.m19327a(i);
        }
        return a;
    }

    /* renamed from: b */
    public void m19341b() {
        AbstractC16662c.m22023a("quit. finalizer:" + this.f54683e);
        this.f54682d.m19335a();
    }

    /* renamed from: b */
    public void m19340b(int i) {
        synchronized (this.f54682d) {
            this.f54682d.f54691f.m19322b(i);
        }
    }

    /* renamed from: c */
    public void m19338c() {
        synchronized (this.f54682d) {
            this.f54682d.f54691f.m19320c();
        }
    }

    /* renamed from: d */
    public boolean m19337d() {
        return this.f54682d.m19330b();
    }
}
