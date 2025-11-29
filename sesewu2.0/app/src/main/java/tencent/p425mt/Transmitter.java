package tencent.p425mt;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.C2779d;
import tencent.p332jt.ConnectionPool;
import tencent.p332jt.EventListener;
import tencent.p332jt.OkHttpClient;
import tencent.p332jt.Request;
import tencent.p363kt.C3002e;
import tencent.p363kt.Internal;
import tencent.p704vt.C5967c;

/* renamed from: tencent.mt.k */
/* loaded from: classes.dex */
public final class Transmitter {

    /* renamed from: a */
    public final OkHttpClient f14059a;

    /* renamed from: b */
    public final RealConnectionPool f14060b;

    /* renamed from: c */
    public final AbstractC2791i f14061c;

    /* renamed from: d */
    public final EventListener f14062d;

    /* renamed from: e */
    public final C5967c f14063e;
    @Nullable

    /* renamed from: f */
    public Object f14064f;

    /* renamed from: g */
    public Request f14065g;

    /* renamed from: h */
    public ExchangeFinder f14066h;

    /* renamed from: i */
    public RealConnection f14067i;
    @Nullable

    /* renamed from: j */
    public Exchange f14068j;

    /* renamed from: k */
    public boolean f14069k;

    /* renamed from: l */
    public boolean f14070l;

    /* renamed from: m */
    public boolean f14071m;

    /* renamed from: n */
    public boolean f14072n;

    /* renamed from: o */
    public boolean f14073o;

    /* compiled from: Transmitter.java */
    /* renamed from: tencent.mt.k$a */
    /* loaded from: classes.dex */
    public class C3322a extends C5967c {
        public C3322a() {
        }

        @Override // tencent.p704vt.C5967c
        /* renamed from: m */
        public void mo2092m() {
            Transmitter.this.m6947b();
        }
    }

    /* compiled from: Transmitter.java */
    /* renamed from: tencent.mt.k$b */
    /* loaded from: classes.dex */
    public static final class C3323b extends WeakReference<Transmitter> {

        /* renamed from: a */
        public final Object f14074a;

        public C3323b(Transmitter kVar, Object obj) {
            super(kVar);
            this.f14074a = obj;
        }
    }

    public Transmitter(OkHttpClient a0Var, AbstractC2791i iVar) {
        C3322a aVar = new C3322a();
        this.f14063e = aVar;
        this.f14059a = a0Var;
        Internal cVar = Internal.f12973a;
        ConnectionPool mVar = a0Var.f12045s;
        Objects.requireNonNull((OkHttpClient.C2774a) cVar);
        this.f14060b = mVar.f12230a;
        this.f14061c = iVar;
        this.f14062d = ((C2779d) a0Var.f12033g).f12097a;
        aVar.mo2033g(a0Var.f12050x, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m6948a(RealConnection fVar) {
        if (this.f14067i == null) {
            this.f14067i = fVar;
            fVar.f14039p.add(new C3323b(this, this.f14064f));
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public void m6947b() {
        Exchange dVar;
        RealConnection fVar;
        synchronized (this.f14060b) {
            this.f14071m = true;
            dVar = this.f14068j;
            ExchangeFinder eVar = this.f14066h;
            if (eVar == null || (fVar = eVar.f14022h) == null) {
                fVar = this.f14067i;
            }
        }
        if (dVar != null) {
            dVar.f14005e.cancel();
        } else if (fVar != null) {
            C3002e.m7302f(fVar.f14027d);
        }
    }

    /* renamed from: c */
    public void m6946c() {
        synchronized (this.f14060b) {
            if (!this.f14073o) {
                this.f14068j = null;
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Nullable
    /* renamed from: d */
    public IOException m6945d(Exchange dVar, boolean z, boolean z2, @Nullable IOException iOException) {
        boolean z3;
        synchronized (this.f14060b) {
            Exchange dVar2 = this.f14068j;
            if (dVar != dVar2) {
                return iOException;
            }
            boolean z4 = true;
            if (z) {
                z3 = !this.f14069k;
                this.f14069k = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (!this.f14070l) {
                    z3 = true;
                }
                this.f14070l = true;
            }
            if (!this.f14069k || !this.f14070l || !z3) {
                z4 = false;
            } else {
                dVar2.m6978b().f14036m++;
                this.f14068j = null;
            }
            return z4 ? m6943f(iOException, false) : iOException;
        }
    }

    /* renamed from: e */
    public boolean m6944e() {
        boolean z;
        synchronized (this.f14060b) {
            z = this.f14071m;
        }
        return z;
    }

    @Nullable
    /* renamed from: f */
    public final IOException m6943f(@Nullable IOException iOException, boolean z) {
        RealConnection fVar;
        Socket h;
        boolean z2;
        boolean z3;
        synchronized (this.f14060b) {
            if (z) {
                if (this.f14068j != null) {
                    throw new IllegalStateException("cannot release connection while it is in use");
                }
            }
            fVar = this.f14067i;
            h = (fVar == null || this.f14068j != null || (!z && !this.f14073o)) ? null : m6941h();
            if (this.f14067i != null) {
                fVar = null;
            }
            z2 = true;
            z3 = this.f14073o && this.f14068j == null;
        }
        C3002e.m7302f(h);
        if (fVar != null) {
            Objects.requireNonNull(this.f14062d);
        }
        if (z3) {
            if (iOException == null) {
                z2 = false;
            }
            if (!this.f14072n && this.f14063e.m2138k()) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
                if (iOException != null) {
                    interruptedIOException.initCause(iOException);
                }
                iOException = interruptedIOException;
            }
            if (z2) {
                Objects.requireNonNull(this.f14062d);
            } else {
                Objects.requireNonNull(this.f14062d);
            }
        }
        return iOException;
    }

    @Nullable
    /* renamed from: g */
    public IOException m6942g(@Nullable IOException iOException) {
        synchronized (this.f14060b) {
            this.f14073o = true;
        }
        return m6943f(iOException, false);
    }

    @Nullable
    /* renamed from: h */
    public Socket m6941h() {
        int size = this.f14067i.f14039p.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (this.f14067i.f14039p.get(i).get() == this) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            RealConnection fVar = this.f14067i;
            fVar.f14039p.remove(i);
            this.f14067i = null;
            if (fVar.f14039p.isEmpty()) {
                fVar.f14040q = System.nanoTime();
                RealConnectionPool gVar = this.f14060b;
                Objects.requireNonNull(gVar);
                if (fVar.f14034k || gVar.f14042a == 0) {
                    gVar.f14045d.remove(fVar);
                    z = true;
                } else {
                    gVar.notifyAll();
                }
                if (z) {
                    return fVar.f14028e;
                }
            }
            return null;
        }
        throw new IllegalStateException();
    }
}
