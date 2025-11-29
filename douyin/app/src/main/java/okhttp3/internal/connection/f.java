package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.f0;
import okhttp3.i0.g.c;
import okhttp3.internal.connection.e;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.k;
import okhttp3.r;
import okhttp3.w;
import okhttp3.z;

/* compiled from: StreamAllocation.java */
/* loaded from: classes2.dex */
public final class f {
    static final /* synthetic */ boolean o = false;

    /* renamed from: a  reason: collision with root package name */
    public final okhttp3.a f10457a;

    /* renamed from: b  reason: collision with root package name */
    private e.a f10458b;

    /* renamed from: c  reason: collision with root package name */
    private f0 f10459c;

    /* renamed from: d  reason: collision with root package name */
    private final k f10460d;
    public final okhttp3.e e;
    public final r f;
    private final Object g;
    private final e h;
    private int i;
    private c j;
    private boolean k;
    private boolean l;
    private boolean m;
    private c n;

    /* compiled from: StreamAllocation.java */
    /* loaded from: classes2.dex */
    public static final class a extends WeakReference<f> {

        /* renamed from: a  reason: collision with root package name */
        public final Object f10461a;

        a(f fVar, Object obj) {
            super(fVar);
            this.f10461a = obj;
        }
    }

    public f(k kVar, okhttp3.a aVar, okhttp3.e eVar, r rVar, Object obj) {
        this.f10460d = kVar;
        this.f10457a = aVar;
        this.e = eVar;
        this.f = rVar;
        this.h = new e(aVar, i(), eVar, rVar);
        this.g = obj;
    }

    private Socket h() {
        c cVar = this.j;
        if (cVar == null || !cVar.k) {
            return null;
        }
        return a(false, false, true);
    }

    private d i() {
        return okhttp3.i0.a.f10347a.a(this.f10460d);
    }

    public c a(z zVar, w.a aVar, boolean z) {
        try {
            c a2 = a(aVar.d(), aVar.a(), aVar.b(), zVar.z(), zVar.F(), z).a(zVar, aVar, this);
            synchronized (this.f10460d) {
                this.n = a2;
            }
            return a2;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    public c b() {
        c cVar;
        synchronized (this.f10460d) {
            cVar = this.n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.j;
    }

    public boolean d() {
        e.a aVar;
        return this.f10459c != null || ((aVar = this.f10458b) != null && aVar.b()) || this.h.a();
    }

    public void e() {
        c cVar;
        Socket a2;
        synchronized (this.f10460d) {
            cVar = this.j;
            a2 = a(true, false, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        okhttp3.i0.c.a(a2);
        if (cVar != null) {
            this.f.b(this.e, cVar);
        }
    }

    public void f() {
        c cVar;
        Socket a2;
        synchronized (this.f10460d) {
            cVar = this.j;
            a2 = a(false, true, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        okhttp3.i0.c.a(a2);
        if (cVar != null) {
            okhttp3.i0.a.f10347a.a(this.e, (IOException) null);
            this.f.b(this.e, cVar);
            this.f.a(this.e);
        }
    }

    public f0 g() {
        return this.f10459c;
    }

    public String toString() {
        c c2 = c();
        return c2 != null ? c2.toString() : this.f10457a.toString();
    }

    private void b(c cVar) {
        int size = cVar.n.size();
        for (int i = 0; i < size; i++) {
            if (cVar.n.get(i).get() == this) {
                cVar.n.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    private c a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            c a2 = a(i, i2, i3, i4, z);
            synchronized (this.f10460d) {
                if (a2.l == 0) {
                    return a2;
                }
                if (a2.a(z2)) {
                    return a2;
                }
                e();
            }
        }
    }

    private c a(int i, int i2, int i3, int i4, boolean z) throws IOException {
        Socket h;
        Socket socket;
        c cVar;
        c cVar2;
        f0 f0Var;
        c cVar3;
        boolean z2;
        boolean z3;
        e.a aVar;
        synchronized (this.f10460d) {
            if (this.l) {
                throw new IllegalStateException("released");
            } else if (this.n != null) {
                throw new IllegalStateException("codec != null");
            } else if (!this.m) {
                c cVar4 = this.j;
                h = h();
                socket = null;
                if (this.j != null) {
                    cVar2 = this.j;
                    cVar = null;
                } else {
                    cVar = cVar4;
                    cVar2 = null;
                }
                if (!this.k) {
                    cVar = null;
                }
                if (cVar2 == null) {
                    okhttp3.i0.a.f10347a.a(this.f10460d, this.f10457a, this, null);
                    if (this.j != null) {
                        cVar3 = this.j;
                        f0Var = null;
                        z2 = true;
                    } else {
                        f0Var = this.f10459c;
                        cVar3 = cVar2;
                    }
                } else {
                    cVar3 = cVar2;
                    f0Var = null;
                }
                z2 = false;
            } else {
                throw new IOException("Canceled");
            }
        }
        okhttp3.i0.c.a(h);
        if (cVar != null) {
            this.f.b(this.e, cVar);
        }
        if (z2) {
            this.f.a(this.e, cVar3);
        }
        if (cVar3 != null) {
            return cVar3;
        }
        if (f0Var != null || ((aVar = this.f10458b) != null && aVar.b())) {
            z3 = false;
        } else {
            this.f10458b = this.h.b();
            z3 = true;
        }
        synchronized (this.f10460d) {
            if (!this.m) {
                if (z3) {
                    List<f0> a2 = this.f10458b.a();
                    int size = a2.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            break;
                        }
                        f0 f0Var2 = a2.get(i5);
                        okhttp3.i0.a.f10347a.a(this.f10460d, this.f10457a, this, f0Var2);
                        if (this.j != null) {
                            cVar3 = this.j;
                            this.f10459c = f0Var2;
                            z2 = true;
                            break;
                        }
                        i5++;
                    }
                }
                if (!z2) {
                    if (f0Var == null) {
                        f0Var = this.f10458b.c();
                    }
                    this.f10459c = f0Var;
                    this.i = 0;
                    cVar3 = new c(this.f10460d, f0Var);
                    a(cVar3, false);
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            this.f.a(this.e, cVar3);
            return cVar3;
        }
        cVar3.a(i, i2, i3, i4, z, this.e, this.f);
        i().a(cVar3.b());
        synchronized (this.f10460d) {
            this.k = true;
            okhttp3.i0.a.f10347a.b(this.f10460d, cVar3);
            if (cVar3.f()) {
                socket = okhttp3.i0.a.f10347a.a(this.f10460d, this.f10457a, this);
                cVar3 = this.j;
            }
        }
        okhttp3.i0.c.a(socket);
        this.f.a(this.e, cVar3);
        return cVar3;
    }

    public void a(boolean z, c cVar, long j, IOException iOException) {
        c cVar2;
        Socket a2;
        boolean z2;
        this.f.b(this.e, j);
        synchronized (this.f10460d) {
            if (cVar != null) {
                if (cVar == this.n) {
                    if (!z) {
                        this.j.l++;
                    }
                    cVar2 = this.j;
                    a2 = a(z, false, true);
                    if (this.j != null) {
                        cVar2 = null;
                    }
                    z2 = this.l;
                }
            }
            throw new IllegalStateException("expected " + this.n + " but was " + cVar);
        }
        okhttp3.i0.c.a(a2);
        if (cVar2 != null) {
            this.f.b(this.e, cVar2);
        }
        if (iOException != null) {
            this.f.a(this.e, okhttp3.i0.a.f10347a.a(this.e, iOException));
        } else if (z2) {
            okhttp3.i0.a.f10347a.a(this.e, (IOException) null);
            this.f.a(this.e);
        }
    }

    private Socket a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (z3) {
            this.n = null;
        }
        if (z2) {
            this.l = true;
        }
        c cVar = this.j;
        if (cVar != null) {
            if (z) {
                cVar.k = true;
            }
            if (this.n == null && (this.l || this.j.k)) {
                b(this.j);
                if (this.j.n.isEmpty()) {
                    this.j.o = System.nanoTime();
                    if (okhttp3.i0.a.f10347a.a(this.f10460d, this.j)) {
                        socket = this.j.d();
                        this.j = null;
                        return socket;
                    }
                }
                socket = null;
                this.j = null;
                return socket;
            }
        }
        return null;
    }

    public void a() {
        c cVar;
        c cVar2;
        synchronized (this.f10460d) {
            this.m = true;
            cVar = this.n;
            cVar2 = this.j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.e();
        }
    }

    public void a(IOException iOException) {
        boolean z;
        c cVar;
        Socket a2;
        synchronized (this.f10460d) {
            if (iOException instanceof StreamResetException) {
                ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                if (errorCode == ErrorCode.REFUSED_STREAM) {
                    this.i++;
                    if (this.i > 1) {
                        this.f10459c = null;
                        z = true;
                    }
                    z = false;
                } else {
                    if (errorCode != ErrorCode.CANCEL) {
                        this.f10459c = null;
                        z = true;
                    }
                    z = false;
                }
            } else {
                if (this.j != null && (!this.j.f() || (iOException instanceof ConnectionShutdownException))) {
                    if (this.j.l == 0) {
                        if (!(this.f10459c == null || iOException == null)) {
                            this.h.a(this.f10459c, iOException);
                        }
                        this.f10459c = null;
                    }
                    z = true;
                }
                z = false;
            }
            cVar = this.j;
            a2 = a(z, false, true);
            if (this.j != null || !this.k) {
                cVar = null;
            }
        }
        okhttp3.i0.c.a(a2);
        if (cVar != null) {
            this.f.b(this.e, cVar);
        }
    }

    public void a(c cVar, boolean z) {
        if (this.j == null) {
            this.j = cVar;
            this.k = z;
            cVar.n.add(new a(this, this.g));
            return;
        }
        throw new IllegalStateException();
    }

    public Socket a(c cVar) {
        if (this.n == null && this.j.n.size() == 1) {
            Socket a2 = a(true, false, false);
            this.j = cVar;
            cVar.n.add(this.j.n.get(0));
            return a2;
        }
        throw new IllegalStateException();
    }
}
