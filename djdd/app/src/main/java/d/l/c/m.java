package d.l.c;

import android.os.Handler;
import android.os.Looper;
import d.l.a.a.a.c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private a f10585a;

    /* renamed from: b  reason: collision with root package name */
    private Handler f10586b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f10587c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f10588d;

    /* renamed from: e  reason: collision with root package name */
    private int f10589e;

    /* renamed from: f  reason: collision with root package name */
    private volatile b f10590f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends Thread {

        /* renamed from: a  reason: collision with root package name */
        private final LinkedBlockingQueue<b> f10591a = new LinkedBlockingQueue<>();

        public a() {
            super("PackageProcessor");
        }

        private void a(int i2, b bVar) {
            m.this.f10586b.sendMessage(m.this.f10586b.obtainMessage(i2, bVar));
        }

        public void a(b bVar) {
            try {
                this.f10591a.add(bVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j2 = m.this.f10589e > 0 ? m.this.f10589e : Long.MAX_VALUE;
            while (!m.this.f10587c) {
                try {
                    b poll = this.f10591a.poll(j2, TimeUnit.SECONDS);
                    m.this.f10590f = poll;
                    if (poll != null) {
                        a(0, poll);
                        poll.mo5714b();
                        a(1, poll);
                    } else if (m.this.f10589e > 0) {
                        m.this.a();
                    }
                } catch (InterruptedException e2) {
                    c.a(e2);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b {
        public void a() {
        }

        /* renamed from: b */
        public abstract void mo5714b();

        /* renamed from: c */
        public void mo5715c() {
        }
    }

    public m() {
        this(false);
    }

    public m(boolean z) {
        this(z, 0);
    }

    public m(boolean z, int i2) {
        this.f10586b = null;
        this.f10587c = false;
        this.f10589e = 0;
        this.f10586b = new n(this, Looper.getMainLooper());
        this.f10588d = z;
        this.f10589e = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f10585a = null;
        this.f10587c = true;
    }

    public synchronized void a(b bVar) {
        if (this.f10585a == null) {
            this.f10585a = new a();
            this.f10585a.setDaemon(this.f10588d);
            this.f10587c = false;
            this.f10585a.start();
        }
        this.f10585a.a(bVar);
    }

    public void a(b bVar, long j2) {
        this.f10586b.postDelayed(new o(this, bVar), j2);
    }
}
