package okhttp3;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.connection.ConnectInterceptor;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p320a.CacheInterceptor;
import okhttp3.internal.p322c.BridgeInterceptor;
import okhttp3.internal.p322c.CallServerInterceptor;
import okhttp3.internal.p322c.RealInterceptorChain;
import okhttp3.internal.p322c.RetryAndFollowUpInterceptor;
import okhttp3.internal.p325f.Platform;
import okio.AsyncTimeout;
import okio.C6540y;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.aa */
/* loaded from: classes2.dex */
public final class RealCall implements AbstractC6431e {

    /* renamed from: a */
    final OkHttpClient f32862a;

    /* renamed from: b */
    final RetryAndFollowUpInterceptor f32863b;

    /* renamed from: c */
    final AsyncTimeout f32864c = new AsyncTimeout() { // from class: okhttp3.aa.1
        @Override // okio.AsyncTimeout
        /* renamed from: a */
        protected void mo701a() {
            RealCall.this.mo1743c();
        }
    };

    /* renamed from: d */
    final C6410ab f32865d;

    /* renamed from: e */
    final boolean f32866e;
    @Nullable

    /* renamed from: f */
    private EventListener f32867f;

    /* renamed from: g */
    private boolean f32868g;

    private RealCall(OkHttpClient zVar, C6410ab abVar, boolean z) {
        this.f32862a = zVar;
        this.f32865d = abVar;
        this.f32866e = z;
        this.f32863b = new RetryAndFollowUpInterceptor(zVar, z);
        this.f32864c.mo607a(zVar.m910a(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static RealCall m1903a(OkHttpClient zVar, C6410ab abVar, boolean z) {
        RealCall aaVar = new RealCall(zVar, abVar, z);
        aaVar.f32867f = zVar.m912A().mo1083a(aaVar);
        return aaVar;
    }

    @Override // okhttp3.AbstractC6431e
    /* renamed from: a */
    public C6410ab mo1746a() {
        return this.f32865d;
    }

    @Override // okhttp3.AbstractC6431e
    /* renamed from: b */
    public C6415ad mo1744b() throws IOException {
        synchronized (this) {
            if (!this.f32868g) {
                this.f32868g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m1897m();
        this.f32864c.m815c();
        this.f32867f.m1104a(this);
        try {
            try {
                this.f32862a.m886v().m1118a(this);
                C6415ad l = m1898l();
                if (l != null) {
                    return l;
                }
                throw new IOException("Canceled");
            } catch (IOException e) {
                IOException a = m1905a(e);
                this.f32867f.m1102a(this, a);
                throw a;
            }
        } finally {
            this.f32862a.m886v().m1114b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public IOException m1905a(@Nullable IOException iOException) {
        if (!this.f32864c.as_()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: m */
    private void m1897m() {
        this.f32863b.m1562a(Platform.m1446c().mo1460a("response.body().close()"));
    }

    @Override // okhttp3.AbstractC6431e
    /* renamed from: a */
    public void mo1745a(AbstractC6433f fVar) {
        synchronized (this) {
            if (!this.f32868g) {
                this.f32868g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m1897m();
        this.f32867f.m1104a(this);
        this.f32862a.m886v().m1119a(new C6409a(fVar));
    }

    @Override // okhttp3.AbstractC6431e
    /* renamed from: c */
    public void mo1743c() {
        this.f32863b.m1565a();
    }

    @Override // okhttp3.AbstractC6431e
    /* renamed from: f */
    public C6540y mo1740f() {
        return this.f32864c;
    }

    @Override // okhttp3.AbstractC6431e
    /* renamed from: d */
    public synchronized boolean mo1742d() {
        return this.f32868g;
    }

    @Override // okhttp3.AbstractC6431e
    /* renamed from: e */
    public boolean mo1741e() {
        return this.f32863b.m1557b();
    }

    /* renamed from: h */
    public RealCall mo1739g() {
        return m1903a(this.f32862a, this.f32865d, this.f32866e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public StreamAllocation m1901i() {
        return this.f32863b.m1556c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealCall.java */
    /* renamed from: okhttp3.aa$a */
    /* loaded from: classes2.dex */
    public final class C6409a extends NamedRunnable {

        /* renamed from: a */
        static final /* synthetic */ boolean f32870a = !RealCall.class.desiredAssertionStatus();

        /* renamed from: d */
        private final AbstractC6433f f32872d;

        C6409a(AbstractC6433f fVar) {
            super("OkHttp %s", RealCall.this.m1899k());
            this.f32872d = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public String m1896a() {
            return RealCall.this.f32865d.m1892a().m1007i();
        }

        /* renamed from: b */
        C6410ab m1894b() {
            return RealCall.this.f32865d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public RealCall m1893c() {
            return RealCall.this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m1895a(ExecutorService executorService) {
            if (f32870a || !Thread.holdsLock(RealCall.this.f32862a.m886v())) {
                try {
                    try {
                        executorService.execute(this);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e);
                        RealCall.this.f32867f.m1102a(RealCall.this, interruptedIOException);
                        this.f32872d.mo1215a(RealCall.this, interruptedIOException);
                        RealCall.this.f32862a.m886v().m1115b(this);
                    }
                } catch (Throwable th) {
                    RealCall.this.f32862a.m886v().m1115b(this);
                    throw th;
                }
            } else {
                throw new AssertionError();
            }
        }

        @Override // okhttp3.internal.NamedRunnable
        /* renamed from: d */
        protected void mo1336d() {
            IOException e;
            C6415ad l;
            RealCall.this.f32864c.m815c();
            boolean z = true;
            try {
                try {
                    l = RealCall.this.m1898l();
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                }
                try {
                    if (RealCall.this.f32863b.m1557b()) {
                        this.f32872d.mo1215a(RealCall.this, new IOException("Canceled"));
                    } else {
                        this.f32872d.mo1214a(RealCall.this, l);
                    }
                } catch (IOException e3) {
                    e = e3;
                    IOException a = RealCall.this.m1905a(e);
                    if (z) {
                        Platform c = Platform.m1446c();
                        c.mo1462a(4, "Callback failure for " + RealCall.this.m1900j(), a);
                    } else {
                        RealCall.this.f32867f.m1102a(RealCall.this, a);
                        this.f32872d.mo1215a(RealCall.this, a);
                    }
                }
            } finally {
                RealCall.this.f32862a.m886v().m1115b(this);
            }
        }
    }

    /* renamed from: j */
    String m1900j() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo1741e() ? "canceled " : "");
        sb.append(this.f32866e ? "web socket" : NotificationCompat.f2830ac);
        sb.append(" to ");
        sb.append(m1899k());
        return sb.toString();
    }

    /* renamed from: k */
    String m1899k() {
        return this.f32865d.m1892a().m995u();
    }

    /* renamed from: l */
    C6415ad m1898l() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f32862a.m883y());
        arrayList.add(this.f32863b);
        arrayList.add(new BridgeInterceptor(this.f32862a.m900h()));
        arrayList.add(new CacheInterceptor(this.f32862a.m898j()));
        arrayList.add(new ConnectInterceptor(this.f32862a));
        if (!this.f32866e) {
            arrayList.addAll(this.f32862a.m882z());
        }
        arrayList.add(new CallServerInterceptor(this.f32866e));
        return new RealInterceptorChain(arrayList, null, null, null, 0, this.f32865d, this, this.f32867f, this.f32862a.m906b(), this.f32862a.m905c(), this.f32862a.m904d()).mo949a(this.f32865d);
    }
}
