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
import okhttp3.internal.p347a.CacheInterceptor;
import okhttp3.internal.p349c.BridgeInterceptor;
import okhttp3.internal.p349c.CallServerInterceptor;
import okhttp3.internal.p349c.RealInterceptorChain;
import okhttp3.internal.p349c.RetryAndFollowUpInterceptor;
import okhttp3.internal.p352f.Platform;
import okio.AsyncTimeout;
import okio.C7608y;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.aa */
/* loaded from: classes2.dex */
public final class RealCall implements AbstractC7499e {

    /* renamed from: a */
    final OkHttpClient f36380a;

    /* renamed from: b */
    final RetryAndFollowUpInterceptor f36381b;

    /* renamed from: c */
    final AsyncTimeout f36382c = new AsyncTimeout() { // from class: okhttp3.aa.1
        @Override // okio.AsyncTimeout
        /* renamed from: a */
        protected void mo701a() {
            RealCall.this.mo1743c();
        }
    };

    /* renamed from: d */
    final C7478ab f36383d;

    /* renamed from: e */
    final boolean f36384e;
    @Nullable

    /* renamed from: f */
    private EventListener f36385f;

    /* renamed from: g */
    private boolean f36386g;

    private RealCall(OkHttpClient zVar, C7478ab abVar, boolean z) {
        this.f36380a = zVar;
        this.f36383d = abVar;
        this.f36384e = z;
        this.f36381b = new RetryAndFollowUpInterceptor(zVar, z);
        this.f36382c.mo607a(zVar.m910a(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static RealCall m1903a(OkHttpClient zVar, C7478ab abVar, boolean z) {
        RealCall aaVar = new RealCall(zVar, abVar, z);
        aaVar.f36385f = zVar.m912A().mo1083a(aaVar);
        return aaVar;
    }

    @Override // okhttp3.AbstractC7499e
    /* renamed from: a */
    public C7478ab mo1746a() {
        return this.f36383d;
    }

    @Override // okhttp3.AbstractC7499e
    /* renamed from: b */
    public C7483ad mo1744b() throws IOException {
        synchronized (this) {
            if (!this.f36386g) {
                this.f36386g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m1897m();
        this.f36382c.m815c();
        this.f36385f.m1104a(this);
        try {
            try {
                this.f36380a.m886v().m1118a(this);
                C7483ad l = m1898l();
                if (l != null) {
                    return l;
                }
                throw new IOException("Canceled");
            } catch (IOException e) {
                IOException a = m1905a(e);
                this.f36385f.m1102a(this, a);
                throw a;
            }
        } finally {
            this.f36380a.m886v().m1114b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public IOException m1905a(@Nullable IOException iOException) {
        if (!this.f36382c.au_()) {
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
        this.f36381b.m1562a(Platform.m1446c().mo1460a("response.body().close()"));
    }

    @Override // okhttp3.AbstractC7499e
    /* renamed from: a */
    public void mo1745a(AbstractC7501f fVar) {
        synchronized (this) {
            if (!this.f36386g) {
                this.f36386g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m1897m();
        this.f36385f.m1104a(this);
        this.f36380a.m886v().m1119a(new C7477a(fVar));
    }

    @Override // okhttp3.AbstractC7499e
    /* renamed from: c */
    public void mo1743c() {
        this.f36381b.m1565a();
    }

    @Override // okhttp3.AbstractC7499e
    /* renamed from: f */
    public C7608y mo1740f() {
        return this.f36382c;
    }

    @Override // okhttp3.AbstractC7499e
    /* renamed from: d */
    public synchronized boolean mo1742d() {
        return this.f36386g;
    }

    @Override // okhttp3.AbstractC7499e
    /* renamed from: e */
    public boolean mo1741e() {
        return this.f36381b.m1557b();
    }

    /* renamed from: h */
    public RealCall mo1739g() {
        return m1903a(this.f36380a, this.f36383d, this.f36384e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public StreamAllocation m1901i() {
        return this.f36381b.m1556c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealCall.java */
    /* renamed from: okhttp3.aa$a */
    /* loaded from: classes2.dex */
    public final class C7477a extends NamedRunnable {

        /* renamed from: a */
        static final /* synthetic */ boolean f36388a = !RealCall.class.desiredAssertionStatus();

        /* renamed from: d */
        private final AbstractC7501f f36390d;

        C7477a(AbstractC7501f fVar) {
            super("OkHttp %s", RealCall.this.m1899k());
            this.f36390d = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public String m1896a() {
            return RealCall.this.f36383d.m1892a().m1007i();
        }

        /* renamed from: b */
        C7478ab m1894b() {
            return RealCall.this.f36383d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public RealCall m1893c() {
            return RealCall.this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m1895a(ExecutorService executorService) {
            if (f36388a || !Thread.holdsLock(RealCall.this.f36380a.m886v())) {
                try {
                    try {
                        executorService.execute(this);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e);
                        RealCall.this.f36385f.m1102a(RealCall.this, interruptedIOException);
                        this.f36390d.mo1215a(RealCall.this, interruptedIOException);
                        RealCall.this.f36380a.m886v().m1115b(this);
                    }
                } catch (Throwable th) {
                    RealCall.this.f36380a.m886v().m1115b(this);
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
            C7483ad l;
            RealCall.this.f36382c.m815c();
            boolean z = true;
            try {
                try {
                    l = RealCall.this.m1898l();
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                }
                try {
                    if (RealCall.this.f36381b.m1557b()) {
                        this.f36390d.mo1215a(RealCall.this, new IOException("Canceled"));
                    } else {
                        this.f36390d.mo1214a(RealCall.this, l);
                    }
                } catch (IOException e3) {
                    e = e3;
                    IOException a = RealCall.this.m1905a(e);
                    if (z) {
                        Platform c = Platform.m1446c();
                        c.mo1462a(4, "Callback failure for " + RealCall.this.m1900j(), a);
                    } else {
                        RealCall.this.f36385f.m1102a(RealCall.this, a);
                        this.f36390d.mo1215a(RealCall.this, a);
                    }
                }
            } finally {
                RealCall.this.f36380a.m886v().m1115b(this);
            }
        }
    }

    /* renamed from: j */
    String m1900j() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo1741e() ? "canceled " : "");
        sb.append(this.f36384e ? "web socket" : NotificationCompat.f4161ae);
        sb.append(" to ");
        sb.append(m1899k());
        return sb.toString();
    }

    /* renamed from: k */
    String m1899k() {
        return this.f36383d.m1892a().m995u();
    }

    /* renamed from: l */
    C7483ad m1898l() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f36380a.m883y());
        arrayList.add(this.f36381b);
        arrayList.add(new BridgeInterceptor(this.f36380a.m900h()));
        arrayList.add(new CacheInterceptor(this.f36380a.m898j()));
        arrayList.add(new ConnectInterceptor(this.f36380a));
        if (!this.f36384e) {
            arrayList.addAll(this.f36380a.m882z());
        }
        arrayList.add(new CallServerInterceptor(this.f36384e));
        return new RealInterceptorChain(arrayList, null, null, null, 0, this.f36383d, this, this.f36385f, this.f36380a.m906b(), this.f36380a.m905c(), this.f36380a.m904d()).mo949a(this.f36383d);
    }
}
