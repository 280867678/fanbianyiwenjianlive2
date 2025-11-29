package com.danikula.videocache;

import android.util.Log;
import com.danikula.videocache.p150c.C4426b;
import com.danikula.videocache.p155g.C4454d;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.p */
/* loaded from: classes2.dex */
public class C4476p {

    /* renamed from: a */
    private static final AbstractC21529c f13073a = C21530d.m1120a("ProxyCache");

    /* renamed from: b */
    private static final int f13074b = 3;

    /* renamed from: c */
    private final AbstractC4480s f13075c;

    /* renamed from: d */
    private final AbstractC4439d f13076d;

    /* renamed from: h */
    private volatile Thread f13080h;

    /* renamed from: i */
    private volatile boolean f13081i;

    /* renamed from: e */
    private final Object f13077e = new Object();

    /* renamed from: f */
    private final Object f13078f = new Object();

    /* renamed from: j */
    private volatile int f13082j = -1;

    /* renamed from: g */
    private final AtomicInteger f13079g = new AtomicInteger();

    /* renamed from: a */
    protected void mo55611a(int i) {
    }

    public C4476p(AbstractC4480s sVar, AbstractC4439d dVar) {
        this.f13075c = (AbstractC4480s) C4475o.m55617a(sVar);
        this.f13076d = (AbstractC4439d) C4475o.m55617a(dVar);
    }

    /* renamed from: a */
    public int m55608a(byte[] bArr, long j, int i) throws ProxyCacheException {
        C4479q.m55592a(bArr, j, i);
        while (!this.f13076d.mo55781d() && this.f13076d.mo55786a() < i + j && !this.f13081i) {
            m55603e();
            m55601g();
            m55612a();
        }
        int a = this.f13076d.mo55784a(bArr, j, i);
        if (this.f13076d.mo55781d() && this.f13082j != 100) {
            this.f13082j = 100;
            mo55611a(100);
        }
        return a;
    }

    /* renamed from: a */
    private void m55612a() throws ProxyCacheException {
        int i = this.f13079g.get();
        if (i >= 3) {
            this.f13079g.set(0);
            throw new ProxyCacheException("Error reading source " + i + " times");
        }
    }

    /* renamed from: b */
    public void m55607b() {
        synchronized (this.f13078f) {
            try {
                this.f13081i = true;
                if (this.f13080h != null) {
                    this.f13080h.interrupt();
                }
                this.f13076d.mo55783b();
            } catch (ProxyCacheException e) {
                m55609a(e);
            }
        }
    }

    /* renamed from: c */
    public File m55605c() {
        AbstractC4439d dVar = this.f13076d;
        if (dVar instanceof C4426b) {
            return ((C4426b) dVar).f12940a;
        }
        return null;
    }

    /* renamed from: d */
    public boolean m55604d() {
        return this.f13076d.mo55781d();
    }

    /* renamed from: e */
    public synchronized void m55603e() throws ProxyCacheException {
        boolean z = (this.f13080h == null || this.f13080h.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.f13081i && !this.f13076d.mo55781d() && !z) {
            RunnableC4478a aVar = new RunnableC4478a();
            this.f13080h = new Thread(aVar, "Source reader for " + this.f13075c);
            this.f13080h.start();
        }
    }

    /* renamed from: g */
    private void m55601g() throws ProxyCacheException {
        synchronized (this.f13077e) {
            try {
                try {
                    this.f13077e.wait(1000L);
                } catch (InterruptedException e) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private void m55606b(long j, long j2) {
        m55610a(j, j2);
        synchronized (this.f13077e) {
            this.f13077e.notifyAll();
        }
    }

    /* renamed from: a */
    protected void m55610a(long j, long j2) {
        boolean z = true;
        int i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z2 = i != this.f13082j;
        if (j2 < 0) {
            z = false;
        }
        if (z && z2) {
            mo55611a(i);
        }
        this.f13082j = i;
    }

    /* renamed from: f */
    public void m55602f() {
        long j;
        Throwable th;
        long currentTimeMillis;
        long j2 = 0;
        try {
            currentTimeMillis = System.currentTimeMillis();
            j2 = this.f13076d.mo55786a();
            this.f13075c.mo55587a(j2);
            j = this.f13075c.mo55588a();
        } catch (Throwable th2) {
            th = th2;
            j = -1;
        }
        try {
            byte[] bArr = new byte[8192];
            int i = 0;
            while (true) {
                int a = this.f13075c.mo55586a(bArr);
                if (a != -1) {
                    synchronized (this.f13078f) {
                        if (!m55598j()) {
                            this.f13076d.mo55785a(bArr, a);
                        } else {
                            return;
                        }
                    }
                    i += a;
                    j2 += a;
                    m55606b(j2, j);
                } else {
                    long currentTimeMillis2 = i / (System.currentTimeMillis() - currentTimeMillis);
                    Log.i(C16398a.f51285S, "readSource speed:" + currentTimeMillis2);
                    C4462i.f13012b = currentTimeMillis2;
                    m55599i();
                    m55600h();
                    if (j == -1) {
                        this.f13079g.incrementAndGet();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                this.f13079g.incrementAndGet();
                m55609a(th);
            } finally {
                m55597k();
                m55606b(j2, j);
            }
        }
    }

    /* renamed from: h */
    private void m55600h() {
        this.f13082j = 100;
        mo55611a(this.f13082j);
    }

    /* renamed from: i */
    private void m55599i() throws ProxyCacheException {
        synchronized (this.f13078f) {
            if (!m55598j() && this.f13076d.mo55786a() == this.f13075c.mo55588a()) {
                this.f13076d.mo55782c();
            }
            C4454d dVar = (C4454d) this.f13075c;
            if (dVar != null && dVar.m55717e()) {
                this.f13076d.mo55782c();
            }
        }
    }

    /* renamed from: j */
    private boolean m55598j() {
        return Thread.currentThread().isInterrupted() || this.f13081i;
    }

    /* renamed from: k */
    private void m55597k() {
        try {
            this.f13075c.mo55585b();
        } catch (ProxyCacheException e) {
            m55609a(new ProxyCacheException("Error closing source " + this.f13075c, e));
        }
    }

    /* renamed from: a */
    protected final void m55609a(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            f13073a.debug("ProxyCache is interrupted");
        } else {
            f13073a.error("ProxyCache error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.danikula.videocache.p$a */
    /* loaded from: classes2.dex */
    public class RunnableC4478a implements Runnable {
        private RunnableC4478a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4476p.this.m55602f();
        }
    }
}
