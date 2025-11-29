package g;

import g.k0.c;
import g.k0.h.g;
import g.k0.i.j;
import g.k0.m.f;
import h.z;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealCall.java */
/* loaded from: classes.dex */
public final class b0 implements e {

    /* renamed from: a  reason: collision with root package name */
    final z f11730a;

    /* renamed from: b  reason: collision with root package name */
    final j f11731b;

    /* renamed from: c  reason: collision with root package name */
    final h.a f11732c = new a();
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private r f11733d;

    /* renamed from: e  reason: collision with root package name */
    final c0 f11734e;

    /* renamed from: f  reason: collision with root package name */
    final boolean f11735f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f11736g;

    /* compiled from: RealCall.java */
    /* loaded from: classes.dex */
    class a extends h.a {
        a() {
        }

        @Override // h.a
        protected void i() {
            b0.this.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealCall.java */
    /* loaded from: classes.dex */
    public final class b extends g.k0.b {

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ boolean f11738d = false;

        /* renamed from: b  reason: collision with root package name */
        private final f f11739b;

        b(f fVar) {
            super("OkHttp %s", b0.this.b());
            this.f11739b = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e2) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e2);
                    b0.this.f11733d.a(b0.this, interruptedIOException);
                    this.f11739b.a(b0.this, interruptedIOException);
                    b0.this.f11730a.i().b(this);
                }
            } catch (Throwable th) {
                b0.this.f11730a.i().b(this);
                throw th;
            }
        }

        @Override // g.k0.b
        protected void b() {
            boolean z;
            IOException e2;
            Throwable th;
            b0.this.f11732c.g();
            try {
                try {
                    z = true;
                    try {
                        this.f11739b.a(b0.this, b0.this.a());
                    } catch (IOException e3) {
                        e2 = e3;
                        IOException a2 = b0.this.a(e2);
                        if (z) {
                            f d2 = f.d();
                            d2.a(4, "Callback failure for " + b0.this.d(), a2);
                        } else {
                            b0.this.f11733d.a(b0.this, a2);
                            this.f11739b.a(b0.this, a2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        b0.this.cancel();
                        if (!z) {
                            this.f11739b.a(b0.this, new IOException("canceled due to " + th));
                        }
                        throw th;
                    }
                } finally {
                    b0.this.f11730a.i().b(this);
                }
            } catch (IOException e4) {
                e2 = e4;
                z = false;
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b0 c() {
            return b0.this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String d() {
            return b0.this.f11734e.h().h();
        }

        c0 e() {
            return b0.this.f11734e;
        }
    }

    private b0(z zVar, c0 c0Var, boolean z) {
        this.f11730a = zVar;
        this.f11734e = c0Var;
        this.f11735f = z;
        this.f11731b = new j(zVar, z);
        this.f11732c.b(zVar.c(), TimeUnit.MILLISECONDS);
    }

    private void e() {
        this.f11731b.a(f.d().a("response.body().close()"));
    }

    @Override // g.e
    public z U() {
        return this.f11732c;
    }

    @Override // g.e
    public e0 V() throws IOException {
        synchronized (this) {
            if (!this.f11736g) {
                this.f11736g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        e();
        this.f11732c.g();
        this.f11733d.b(this);
        try {
            try {
                this.f11730a.i().a(this);
                e0 a2 = a();
                if (a2 != null) {
                    return a2;
                }
                throw new IOException("Canceled");
            } catch (IOException e2) {
                IOException a3 = a(e2);
                this.f11733d.a(this, a3);
                throw a3;
            }
        } finally {
            this.f11730a.i().b(this);
        }
    }

    @Override // g.e
    public c0 W() {
        return this.f11734e;
    }

    @Override // g.e
    public synchronized boolean X() {
        return this.f11736g;
    }

    @Override // g.e
    public boolean Y() {
        return this.f11731b.b();
    }

    String b() {
        return this.f11734e.h().r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g c() {
        return this.f11731b.c();
    }

    @Override // g.e
    public void cancel() {
        this.f11731b.a();
    }

    String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(Y() ? "canceled " : "");
        sb.append(this.f11735f ? "web socket" : "call");
        sb.append(" to ");
        sb.append(b());
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b0 a(z zVar, c0 c0Var, boolean z) {
        b0 b0Var = new b0(zVar, c0Var, z);
        b0Var.f11733d = zVar.k().a(b0Var);
        return b0Var;
    }

    @Override // g.e
    public b0 clone() {
        return a(this.f11730a, this.f11734e, this.f11735f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public IOException a(@Nullable IOException iOException) {
        if (!this.f11732c.h()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @Override // g.e
    public void a(f fVar) {
        synchronized (this) {
            if (!this.f11736g) {
                this.f11736g = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        e();
        this.f11733d.b(this);
        this.f11730a.i().a(new b(fVar));
    }

    e0 a() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f11730a.o());
        arrayList.add(this.f11731b);
        arrayList.add(new g.k0.i.a(this.f11730a.h()));
        arrayList.add(new g.k0.f.a(this.f11730a.p()));
        arrayList.add(new g.k0.h.a(this.f11730a));
        if (!this.f11735f) {
            arrayList.addAll(this.f11730a.q());
        }
        arrayList.add(new g.k0.i.b(this.f11735f));
        e0 a2 = new g.k0.i.g(arrayList, null, null, null, 0, this.f11734e, this, this.f11733d, this.f11730a.e(), this.f11730a.x(), this.f11730a.B()).a(this.f11734e);
        if (!this.f11731b.b()) {
            return a2;
        }
        c.a(a2);
        throw new IOException("Canceled");
    }
}
