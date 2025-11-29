package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.push.q */
/* loaded from: classes3.dex */
public class C17095q {

    /* renamed from: a */
    private C17096a f54452a;

    /* renamed from: b */
    private Handler f54453b;

    /* renamed from: c */
    private volatile boolean f54454c;

    /* renamed from: d */
    private final boolean f54455d;

    /* renamed from: e */
    private int f54456e;

    /* renamed from: f */
    private volatile AbstractC17097b f54457f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.q$a */
    /* loaded from: classes3.dex */
    public class C17096a extends Thread {

        /* renamed from: b */
        private final LinkedBlockingQueue<AbstractC17097b> f54459b = new LinkedBlockingQueue<>();

        public C17096a() {
            super("PackageProcessor");
        }

        /* renamed from: a */
        private void m19588a(int i, AbstractC17097b bVar) {
            try {
                C17095q.this.f54453b.sendMessage(C17095q.this.f54453b.obtainMessage(i, bVar));
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
            }
        }

        /* renamed from: a */
        public void m19587a(AbstractC17097b bVar) {
            try {
                this.f54459b.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = C17095q.this.f54456e > 0 ? C17095q.this.f54456e : Long.MAX_VALUE;
            while (!C17095q.this.f54454c) {
                try {
                    AbstractC17097b poll = this.f54459b.poll(j, TimeUnit.SECONDS);
                    C17095q.this.f54457f = poll;
                    if (poll != null) {
                        m19588a(0, poll);
                        poll.mo19434b();
                        m19588a(1, poll);
                    } else if (C17095q.this.f54456e > 0) {
                        C17095q.this.m19596a();
                    }
                } catch (InterruptedException e) {
                    AbstractC16662c.m22020a(e);
                }
            }
        }
    }

    /* renamed from: com.xiaomi.push.q$b */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC17097b {
        /* renamed from: a */
        public void m19586a() {
        }

        /* renamed from: b */
        public abstract void mo19434b();

        /* renamed from: c */
        public void mo19433c() {
        }
    }

    public C17095q() {
        this(false);
    }

    public C17095q(boolean z) {
        this(z, 0);
    }

    public C17095q(boolean z, int i) {
        this.f54453b = null;
        this.f54454c = false;
        this.f54456e = 0;
        this.f54453b = new HandlerC17098r(this, Looper.getMainLooper());
        this.f54455d = z;
        this.f54456e = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m19596a() {
        this.f54452a = null;
        this.f54454c = true;
    }

    /* renamed from: a */
    public synchronized void m19595a(AbstractC17097b bVar) {
        if (this.f54452a == null) {
            this.f54452a = new C17096a();
            this.f54452a.setDaemon(this.f54455d);
            this.f54454c = false;
            this.f54452a.start();
        }
        this.f54452a.m19587a(bVar);
    }

    /* renamed from: a */
    public void m19594a(AbstractC17097b bVar, long j) {
        this.f54453b.postDelayed(new RunnableC17099s(this, bVar), j);
    }
}
