package okhttp3;

import android.support.p019v4.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.internal.AbstractRunnableC20010b;
import okhttp3.internal.connection.C20032a;
import okhttp3.internal.connection.C20039f;
import okhttp3.internal.p527b.C20011a;
import okhttp3.internal.p529d.C20042a;
import okhttp3.internal.p529d.C20043b;
import okhttp3.internal.p529d.C20050g;
import okhttp3.internal.p529d.C20053j;
import okhttp3.internal.p532g.C20075f;
import okio.C20167a;
import okio.C20205x;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.aa */
/* loaded from: classes3.dex */
public final class C19968aa implements AbstractC19999e {

    /* renamed from: a */
    final C20164z f61329a;

    /* renamed from: b */
    final C20053j f61330b;

    /* renamed from: c */
    final C20167a f61331c = new C20167a() { // from class: okhttp3.aa.1
        @Override // okio.C20167a
        /* renamed from: a */
        protected void mo7395a() {
            C19968aa.this.mo8428c();
        }
    };

    /* renamed from: d */
    final C19971ab f61332d;

    /* renamed from: e */
    final boolean f61333e;
    @Nullable

    /* renamed from: f */
    private AbstractC20147r f61334f;

    /* renamed from: g */
    private boolean f61335g;

    private C19968aa(C20164z zVar, C19971ab abVar, boolean z) {
        this.f61329a = zVar;
        this.f61332d = abVar;
        this.f61333e = z;
        this.f61330b = new C20053j(zVar, z);
        this.f61331c.mo7306a(zVar.m7598a(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C19968aa m8583a(C20164z zVar, C19971ab abVar, boolean z) {
        C19968aa aaVar = new C19968aa(zVar, abVar, z);
        aaVar.f61334f = zVar.m7600A().mo7768a(aaVar);
        return aaVar;
    }

    @Override // okhttp3.AbstractC19999e
    /* renamed from: a */
    public C19971ab mo8431a() {
        return this.f61332d;
    }

    @Override // okhttp3.AbstractC19999e
    /* renamed from: b */
    public C19977ad mo8429b() throws IOException {
        synchronized (this) {
            if (!this.f61335g) {
                this.f61335g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m8577m();
        this.f61331c.m7501c();
        this.f61334f.m7789a(this);
        try {
            try {
                this.f61329a.m7574v().m7803a(this);
                C19977ad l = m8578l();
                if (l != null) {
                    return l;
                }
                throw new IOException("Canceled");
            } catch (IOException e) {
                IOException a = m8585a(e);
                this.f61334f.m7787a(this, a);
                throw a;
            }
        } finally {
            this.f61329a.m7574v().m7799b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public IOException m8585a(@Nullable IOException iOException) {
        if (!this.f61331c.m7509C_()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* renamed from: m */
    private void m8577m() {
        this.f61330b.m8198a(C20075f.m8134c().mo8148a("response.body().close()"));
    }

    @Override // okhttp3.AbstractC19999e
    /* renamed from: a */
    public void mo8430a(AbstractC20001f fVar) {
        synchronized (this) {
            if (!this.f61335g) {
                this.f61335g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m8577m();
        this.f61334f.m7789a(this);
        this.f61329a.m7574v().m7804a(new C19970a(fVar));
    }

    @Override // okhttp3.AbstractC19999e
    /* renamed from: c */
    public void mo8428c() {
        this.f61330b.m8201a();
    }

    @Override // okhttp3.AbstractC19999e
    /* renamed from: f */
    public C20205x mo8425f() {
        return this.f61331c;
    }

    @Override // okhttp3.AbstractC19999e
    /* renamed from: d */
    public synchronized boolean mo8427d() {
        return this.f61335g;
    }

    @Override // okhttp3.AbstractC19999e
    /* renamed from: e */
    public boolean mo8426e() {
        return this.f61330b.m8193b();
    }

    /* renamed from: h */
    public C19968aa mo8424g() {
        return m8583a(this.f61329a, this.f61332d, this.f61333e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public C20039f m8581i() {
        return this.f61330b.m8192c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.aa$a */
    /* loaded from: classes3.dex */
    public final class C19970a extends AbstractRunnableC20010b {

        /* renamed from: a */
        static final /* synthetic */ boolean f61337a = !C19968aa.class.desiredAssertionStatus();

        /* renamed from: d */
        private final AbstractC20001f f61339d;

        C19970a(AbstractC20001f fVar) {
            super("OkHttp %s", C19968aa.this.m8579k());
            this.f61339d = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public String m8576a() {
            return C19968aa.this.f61332d.m8572a().m7692i();
        }

        /* renamed from: b */
        C19971ab m8574b() {
            return C19968aa.this.f61332d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public C19968aa m8573c() {
            return C19968aa.this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public void m8575a(ExecutorService executorService) {
            if (f61337a || !Thread.holdsLock(C19968aa.this.f61329a.m7574v())) {
                try {
                    try {
                        executorService.execute(this);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e);
                        C19968aa.this.f61334f.m7787a(C19968aa.this, interruptedIOException);
                        this.f61339d.onFailure(C19968aa.this, interruptedIOException);
                        C19968aa.this.f61329a.m7574v().m7800b(this);
                    }
                } catch (Throwable th) {
                    C19968aa.this.f61329a.m7574v().m7800b(this);
                    throw th;
                }
            } else {
                throw new AssertionError();
            }
        }

        @Override // okhttp3.internal.AbstractRunnableC20010b
        /* renamed from: d */
        protected void mo8043d() {
            IOException e;
            C19977ad l;
            C19968aa.this.f61331c.m7501c();
            boolean z = true;
            try {
                try {
                    l = C19968aa.this.m8578l();
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                }
                try {
                    if (C19968aa.this.f61330b.m8193b()) {
                        this.f61339d.onFailure(C19968aa.this, new IOException("Canceled"));
                    } else {
                        this.f61339d.onResponse(C19968aa.this, l);
                    }
                } catch (IOException e3) {
                    e = e3;
                    IOException a = C19968aa.this.m8585a(e);
                    if (z) {
                        C20075f c = C20075f.m8134c();
                        c.mo8150a(4, "Callback failure for " + C19968aa.this.m8580j(), a);
                    } else {
                        C19968aa.this.f61334f.m7787a(C19968aa.this, a);
                        this.f61339d.onFailure(C19968aa.this, a);
                    }
                }
            } finally {
                C19968aa.this.f61329a.m7574v().m7800b(this);
            }
        }
    }

    /* renamed from: j */
    String m8580j() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo8426e() ? "canceled " : "");
        sb.append(this.f61333e ? "web socket" : NotificationCompat.CATEGORY_CALL);
        sb.append(" to ");
        sb.append(m8579k());
        return sb.toString();
    }

    /* renamed from: k */
    String m8579k() {
        return this.f61332d.m8572a().m7680u();
    }

    /* renamed from: l */
    C19977ad m8578l() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f61329a.m7571y());
        arrayList.add(this.f61330b);
        arrayList.add(new C20042a(this.f61329a.m7588h()));
        arrayList.add(new C20011a(this.f61329a.m7586j()));
        arrayList.add(new C20032a(this.f61329a));
        if (!this.f61333e) {
            arrayList.addAll(this.f61329a.m7570z());
        }
        arrayList.add(new C20043b(this.f61333e));
        return new C20050g(arrayList, null, null, null, 0, this.f61332d, this, this.f61334f, this.f61329a.m7594b(), this.f61329a.m7593c(), this.f61329a.m7592d()).mo7634a(this.f61332d);
    }
}
