package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.xiaomi.push.al */
/* loaded from: classes2.dex */
public class C6307al {

    /* renamed from: a */
    private int f24000a;

    /* renamed from: a */
    private Handler f24001a;

    /* renamed from: a */
    private C6308a f24002a;

    /* renamed from: a */
    private volatile AbstractC6309b f24003a;

    /* renamed from: a */
    private volatile boolean f24004a;

    /* renamed from: b */
    private final boolean f24005b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.xiaomi.push.al$a */
    /* loaded from: classes2.dex */
    public class C6308a extends Thread {

        /* renamed from: a */
        private final LinkedBlockingQueue<AbstractC6309b> f24007a = new LinkedBlockingQueue<>();

        public C6308a() {
            super("PackageProcessor");
        }

        /* renamed from: a */
        private void m2663a(int i, AbstractC6309b bVar) {
            try {
                C6307al.this.f24001a.sendMessage(C6307al.this.f24001a.obtainMessage(i, bVar));
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
        }

        /* renamed from: a */
        public void m2662a(AbstractC6309b bVar) {
            try {
                this.f24007a.add(bVar);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = C6307al.this.f24000a > 0 ? C6307al.this.f24000a : Long.MAX_VALUE;
            while (!C6307al.this.f24004a) {
                try {
                    AbstractC6309b poll = this.f24007a.poll(j, TimeUnit.SECONDS);
                    C6307al.this.f24003a = poll;
                    if (poll != null) {
                        m2663a(0, poll);
                        poll.mo26296b();
                        m2663a(1, poll);
                    } else if (C6307al.this.f24000a > 0) {
                        C6307al.this.m2671a();
                    }
                } catch (InterruptedException e) {
                    AbstractC6188c.m3170a(e);
                }
            }
        }
    }

    /* renamed from: com.xiaomi.push.al$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC6309b {
        /* renamed from: a */
        public void mo2284a() {
        }

        /* renamed from: b */
        public abstract void mo26296b();

        /* renamed from: c */
        public void mo579c() {
        }
    }

    public C6307al() {
        this(false);
    }

    public C6307al(boolean z) {
        this(z, 0);
    }

    public C6307al(boolean z, int i) {
        this.f24001a = null;
        this.f24004a = false;
        this.f24000a = 0;
        this.f24001a = new HandlerC6310am(this, Looper.getMainLooper());
        this.f24005b = z;
        this.f24000a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m2671a() {
        this.f24002a = null;
        this.f24004a = true;
    }

    /* renamed from: a */
    public synchronized void m2670a(AbstractC6309b bVar) {
        if (this.f24002a == null) {
            this.f24002a = new C6308a();
            this.f24002a.setDaemon(this.f24005b);
            this.f24004a = false;
            this.f24002a.start();
        }
        this.f24002a.m2662a(bVar);
    }

    /* renamed from: a */
    public void m2669a(AbstractC6309b bVar, long j) {
        this.f24001a.postDelayed(new RunnableC6311an(this, bVar), j);
    }
}
