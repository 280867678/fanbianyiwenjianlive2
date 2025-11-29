package okhttp3;

import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.i0.g.g;
import okhttp3.i0.g.j;
import okhttp3.i0.j.f;
import okio.y;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealCall.java */
/* loaded from: classes2.dex */
public final class a0 implements e {
    final z o0;
    final j p0;
    final okio.a q0 = new a();
    @Nullable
    private r r0;
    final b0 s0;
    final boolean t0;
    private boolean u0;

    /* compiled from: RealCall.java */
    /* loaded from: classes2.dex */
    class a extends okio.a {
        a() {
        }

        @Override // okio.a
        protected void i() {
            a0.this.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealCall.java */
    /* loaded from: classes2.dex */
    public final class b extends okhttp3.i0.b {
        static final /* synthetic */ boolean r0 = false;
        private final f p0;

        b(f fVar) {
            super("OkHttp %s", a0.this.d());
            this.p0 = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    a0.this.r0.a(a0.this, interruptedIOException);
                    this.p0.a(a0.this, interruptedIOException);
                    a0.this.o0.k().b(this);
                }
            } catch (Throwable th) {
                a0.this.o0.k().b(this);
                throw th;
            }
        }

        @Override // okhttp3.i0.b
        protected void b() {
            IOException e;
            d0 c2;
            a0.this.q0.g();
            boolean z = true;
            try {
                try {
                    c2 = a0.this.c();
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                }
                try {
                    if (a0.this.p0.b()) {
                        this.p0.a(a0.this, new IOException("Canceled"));
                    } else {
                        this.p0.a(a0.this, c2);
                    }
                } catch (IOException e3) {
                    e = e3;
                    IOException a2 = a0.this.a(e);
                    if (z) {
                        f d2 = f.d();
                        d2.a(4, "Callback failure for " + a0.this.f(), a2);
                    } else {
                        a0.this.r0.a(a0.this, a2);
                        this.p0.a(a0.this, a2);
                    }
                }
            } finally {
                a0.this.o0.k().b(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a0 c() {
            return a0.this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String d() {
            return a0.this.s0.h().h();
        }

        b0 e() {
            return a0.this.s0;
        }
    }

    private a0(z zVar, b0 b0Var, boolean z) {
        this.o0 = zVar;
        this.s0 = b0Var;
        this.t0 = z;
        this.p0 = new j(zVar, z);
        this.q0.b(zVar.e(), TimeUnit.MILLISECONDS);
    }

    private void g() {
        this.p0.a(f.d().a("response.body().close()"));
    }

    @Override // okhttp3.e
    public d0 b() throws IOException {
        synchronized (this) {
            if (!this.u0) {
                this.u0 = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        g();
        this.q0.g();
        this.r0.b(this);
        try {
            try {
                this.o0.k().a(this);
                d0 c2 = c();
                if (c2 != null) {
                    return c2;
                }
                throw new IOException("Canceled");
            } catch (IOException e) {
                IOException a2 = a(e);
                this.r0.a(this, a2);
                throw a2;
            }
        } finally {
            this.o0.k().b(this);
        }
    }

    d0 c() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.o0.q());
        arrayList.add(this.p0);
        arrayList.add(new okhttp3.i0.g.a(this.o0.j()));
        arrayList.add(new okhttp3.i0.e.a(this.o0.r()));
        arrayList.add(new okhttp3.internal.connection.a(this.o0));
        if (!this.t0) {
            arrayList.addAll(this.o0.s());
        }
        arrayList.add(new okhttp3.i0.g.b(this.t0));
        return new g(arrayList, null, null, null, 0, this.s0, this, this.r0, this.o0.g(), this.o0.E(), this.o0.I()).a(this.s0);
    }

    @Override // okhttp3.e
    public void cancel() {
        this.p0.a();
    }

    String d() {
        return this.s0.h().r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public okhttp3.internal.connection.f e() {
        return this.p0.c();
    }

    String f() {
        StringBuilder sb = new StringBuilder();
        sb.append(w() ? "canceled " : "");
        sb.append(this.t0 ? "web socket" : NotificationCompat.e0);
        sb.append(" to ");
        sb.append(d());
        return sb.toString();
    }

    @Override // okhttp3.e
    public synchronized boolean v() {
        return this.u0;
    }

    @Override // okhttp3.e
    public boolean w() {
        return this.p0.b();
    }

    @Override // okhttp3.e
    public b0 x() {
        return this.s0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a0 a(z zVar, b0 b0Var, boolean z) {
        a0 a0Var = new a0(zVar, b0Var, z);
        a0Var.r0 = zVar.m().a(a0Var);
        return a0Var;
    }

    @Override // okhttp3.e
    public a0 clone() {
        return a(this.o0, this.s0, this.t0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public IOException a(@Nullable IOException iOException) {
        if (!this.q0.h()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @Override // okhttp3.e
    public void a(f fVar) {
        synchronized (this) {
            if (!this.u0) {
                this.u0 = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        g();
        this.r0.b(this);
        this.o0.k().a(new b(fVar));
    }

    @Override // okhttp3.e
    public y a() {
        return this.q0;
    }
}
