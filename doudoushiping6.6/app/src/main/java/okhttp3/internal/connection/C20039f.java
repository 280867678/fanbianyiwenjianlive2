package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20147r;
import okhttp3.AbstractC20158w;
import okhttp3.C19967a;
import okhttp3.C19982af;
import okhttp3.C20133k;
import okhttp3.C20164z;
import okhttp3.internal.AbstractC20008a;
import okhttp3.internal.C20026c;
import okhttp3.internal.connection.C20037e;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.p529d.AbstractC20045c;

/* renamed from: okhttp3.internal.connection.f */
/* loaded from: classes3.dex */
public final class C20039f {

    /* renamed from: d */
    static final /* synthetic */ boolean f61749d = !C20039f.class.desiredAssertionStatus();

    /* renamed from: a */
    public final C19967a f61750a;

    /* renamed from: b */
    public final AbstractC19999e f61751b;

    /* renamed from: c */
    public final AbstractC20147r f61752c;

    /* renamed from: e */
    private C20037e.C20038a f61753e;

    /* renamed from: f */
    private C19982af f61754f;

    /* renamed from: g */
    private final C20133k f61755g;

    /* renamed from: h */
    private final Object f61756h;

    /* renamed from: i */
    private final C20037e f61757i;

    /* renamed from: j */
    private int f61758j;

    /* renamed from: k */
    private C20034c f61759k;

    /* renamed from: l */
    private boolean f61760l;

    /* renamed from: m */
    private boolean f61761m;

    /* renamed from: n */
    private boolean f61762n;

    /* renamed from: o */
    private AbstractC20045c f61763o;

    public C20039f(C20133k kVar, C19967a aVar, AbstractC19999e eVar, AbstractC20147r rVar, Object obj) {
        this.f61755g = kVar;
        this.f61750a = aVar;
        this.f61751b = eVar;
        this.f61752c = rVar;
        this.f61757i = new C20037e(aVar, m8241i(), eVar, rVar);
        this.f61756h = obj;
    }

    /* renamed from: a */
    public AbstractC20045c m8252a(C20164z zVar, AbstractC20158w.AbstractC20159a aVar, boolean z) {
        try {
            AbstractC20045c a = m8256a(aVar.mo7629d(), aVar.mo7628e(), aVar.mo7627f(), zVar.m7591e(), zVar.m7575u(), z).m8277a(zVar, aVar, this);
            synchronized (this.f61755g) {
                this.f61763o = a;
            }
            return a;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    /* renamed from: a */
    private C20034c m8256a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            C20034c a = m8257a(i, i2, i3, i4, z);
            synchronized (this.f61755g) {
                if (a.f61723b == 0) {
                    return a;
                }
                if (a.m8276a(z2)) {
                    return a;
                }
                m8245e();
            }
        }
    }

    /* renamed from: a */
    private C20034c m8257a(int i, int i2, int i3, int i4, boolean z) throws IOException {
        Socket h;
        Socket socket;
        C20034c cVar;
        C20034c cVar2;
        C19982af afVar;
        C20034c cVar3;
        boolean z2;
        boolean z3;
        C20037e.C20038a aVar;
        synchronized (this.f61755g) {
            if (this.f61761m) {
                throw new IllegalStateException("released");
            } else if (this.f61763o != null) {
                throw new IllegalStateException("codec != null");
            } else if (!this.f61762n) {
                C20034c cVar4 = this.f61759k;
                h = m8242h();
                socket = null;
                if (this.f61759k != null) {
                    cVar2 = this.f61759k;
                    cVar = null;
                } else {
                    cVar = cVar4;
                    cVar2 = null;
                }
                if (!this.f61760l) {
                    cVar = null;
                }
                if (cVar2 == null) {
                    AbstractC20008a.f61594a.mo7562a(this.f61755g, this.f61750a, this, null);
                    if (this.f61759k != null) {
                        cVar3 = this.f61759k;
                        afVar = null;
                        z2 = true;
                    } else {
                        afVar = this.f61754f;
                        cVar3 = cVar2;
                    }
                } else {
                    cVar3 = cVar2;
                    afVar = null;
                }
                z2 = false;
            } else {
                throw new IOException("Canceled");
            }
        }
        C20026c.m8322a(h);
        if (cVar != null) {
            this.f61752c.m7774b(this.f61751b, cVar);
        }
        if (z2) {
            this.f61752c.m7779a(this.f61751b, cVar3);
        }
        if (cVar3 != null) {
            return cVar3;
        }
        if (afVar != null || ((aVar = this.f61753e) != null && aVar.m8261a())) {
            z3 = false;
        } else {
            this.f61753e = this.f61757i.m8264b();
            z3 = true;
        }
        synchronized (this.f61755g) {
            if (!this.f61762n) {
                if (z3) {
                    List<C19982af> c = this.f61753e.m8259c();
                    int size = c.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            break;
                        }
                        C19982af afVar2 = c.get(i5);
                        AbstractC20008a.f61594a.mo7562a(this.f61755g, this.f61750a, this, afVar2);
                        if (this.f61759k != null) {
                            cVar3 = this.f61759k;
                            this.f61754f = afVar2;
                            z2 = true;
                            break;
                        }
                        i5++;
                    }
                }
                if (!z2) {
                    if (afVar == null) {
                        afVar = this.f61753e.m8260b();
                    }
                    this.f61754f = afVar;
                    this.f61758j = 0;
                    cVar3 = new C20034c(this.f61755g, afVar);
                    m8253a(cVar3, false);
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            this.f61752c.m7779a(this.f61751b, cVar3);
            return cVar3;
        }
        cVar3.m8287a(i, i2, i3, i4, z, this.f61751b, this.f61752c);
        m8241i().m8271b(cVar3.mo7875a());
        synchronized (this.f61755g) {
            this.f61760l = true;
            AbstractC20008a.f61594a.mo7555b(this.f61755g, cVar3);
            if (cVar3.m8274f()) {
                socket = AbstractC20008a.f61594a.mo7563a(this.f61755g, this.f61750a, this);
                cVar3 = this.f61759k;
            }
        }
        C20026c.m8322a(socket);
        this.f61752c.m7779a(this.f61751b, cVar3);
        return cVar3;
    }

    /* renamed from: h */
    private Socket m8242h() {
        if (f61749d || Thread.holdsLock(this.f61755g)) {
            C20034c cVar = this.f61759k;
            if (cVar == null || !cVar.f61722a) {
                return null;
            }
            return m8250a(false, false, true);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public void m8251a(boolean z, AbstractC20045c cVar, long j, IOException iOException) {
        C20034c cVar2;
        Socket a;
        boolean z2;
        this.f61752c.m7775b(this.f61751b, j);
        synchronized (this.f61755g) {
            if (cVar != null) {
                if (cVar == this.f61763o) {
                    if (!z) {
                        this.f61759k.f61723b++;
                    }
                    cVar2 = this.f61759k;
                    a = m8250a(z, false, true);
                    if (this.f61759k != null) {
                        cVar2 = null;
                    }
                    z2 = this.f61761m;
                }
            }
            throw new IllegalStateException("expected " + this.f61763o + " but was " + cVar);
        }
        C20026c.m8322a(a);
        if (cVar2 != null) {
            this.f61752c.m7774b(this.f61751b, cVar2);
        }
        if (iOException != null) {
            this.f61752c.m7787a(this.f61751b, AbstractC20008a.f61594a.mo7565a(this.f61751b, iOException));
        } else if (z2) {
            AbstractC20008a.f61594a.mo7565a(this.f61751b, (IOException) null);
            this.f61752c.m7769g(this.f61751b);
        }
    }

    /* renamed from: a */
    public AbstractC20045c m8258a() {
        AbstractC20045c cVar;
        synchronized (this.f61755g) {
            cVar = this.f61763o;
        }
        return cVar;
    }

    /* renamed from: i */
    private C20036d m8241i() {
        return AbstractC20008a.f61594a.mo7564a(this.f61755g);
    }

    /* renamed from: b */
    public C19982af m8249b() {
        return this.f61754f;
    }

    /* renamed from: c */
    public synchronized C20034c m8247c() {
        return this.f61759k;
    }

    /* renamed from: d */
    public void m8246d() {
        C20034c cVar;
        Socket a;
        synchronized (this.f61755g) {
            cVar = this.f61759k;
            a = m8250a(false, true, false);
            if (this.f61759k != null) {
                cVar = null;
            }
        }
        C20026c.m8322a(a);
        if (cVar != null) {
            AbstractC20008a.f61594a.mo7565a(this.f61751b, (IOException) null);
            this.f61752c.m7774b(this.f61751b, cVar);
            this.f61752c.m7769g(this.f61751b);
        }
    }

    /* renamed from: e */
    public void m8245e() {
        C20034c cVar;
        Socket a;
        synchronized (this.f61755g) {
            cVar = this.f61759k;
            a = m8250a(true, false, false);
            if (this.f61759k != null) {
                cVar = null;
            }
        }
        C20026c.m8322a(a);
        if (cVar != null) {
            this.f61752c.m7774b(this.f61751b, cVar);
        }
    }

    /* renamed from: a */
    private Socket m8250a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (f61749d || Thread.holdsLock(this.f61755g)) {
            if (z3) {
                this.f61763o = null;
            }
            if (z2) {
                this.f61761m = true;
            }
            C20034c cVar = this.f61759k;
            if (cVar != null) {
                if (z) {
                    cVar.f61722a = true;
                }
                if (this.f61763o == null && (this.f61761m || this.f61759k.f61722a)) {
                    m8248b(this.f61759k);
                    if (this.f61759k.f61725d.isEmpty()) {
                        this.f61759k.f61726e = System.nanoTime();
                        if (AbstractC20008a.f61594a.mo7561a(this.f61755g, this.f61759k)) {
                            socket = this.f61759k.mo7874b();
                            this.f61759k = null;
                            return socket;
                        }
                    }
                    socket = null;
                    this.f61759k = null;
                    return socket;
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* renamed from: f */
    public void m8244f() {
        AbstractC20045c cVar;
        C20034c cVar2;
        synchronized (this.f61755g) {
            this.f61762n = true;
            cVar = this.f61763o;
            cVar2 = this.f61759k;
        }
        if (cVar != null) {
            cVar.mo8089c();
        } else if (cVar2 != null) {
            cVar2.m8275e();
        }
    }

    /* renamed from: a */
    public void m8255a(IOException iOException) {
        boolean z;
        C20034c cVar;
        Socket a;
        synchronized (this.f61755g) {
            if (iOException instanceof StreamResetException) {
                ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                if (errorCode == ErrorCode.REFUSED_STREAM) {
                    this.f61758j++;
                    if (this.f61758j > 1) {
                        this.f61754f = null;
                        z = true;
                    }
                    z = false;
                } else {
                    if (errorCode != ErrorCode.CANCEL) {
                        this.f61754f = null;
                        z = true;
                    }
                    z = false;
                }
            } else {
                if (this.f61759k != null && (!this.f61759k.m8274f() || (iOException instanceof ConnectionShutdownException))) {
                    if (this.f61759k.f61723b == 0) {
                        if (!(this.f61754f == null || iOException == null)) {
                            this.f61757i.m8266a(this.f61754f, iOException);
                        }
                        this.f61754f = null;
                    }
                    z = true;
                }
                z = false;
            }
            cVar = this.f61759k;
            a = m8250a(z, false, true);
            if (this.f61759k != null || !this.f61760l) {
                cVar = null;
            }
        }
        C20026c.m8322a(a);
        if (cVar != null) {
            this.f61752c.m7774b(this.f61751b, cVar);
        }
    }

    /* renamed from: a */
    public void m8253a(C20034c cVar, boolean z) {
        if (!f61749d && !Thread.holdsLock(this.f61755g)) {
            throw new AssertionError();
        } else if (this.f61759k == null) {
            this.f61759k = cVar;
            this.f61760l = z;
            cVar.f61725d.add(new C20040a(this, this.f61756h));
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    private void m8248b(C20034c cVar) {
        int size = cVar.f61725d.size();
        for (int i = 0; i < size; i++) {
            if (cVar.f61725d.get(i).get() == this) {
                cVar.f61725d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public Socket m8254a(C20034c cVar) {
        if (!f61749d && !Thread.holdsLock(this.f61755g)) {
            throw new AssertionError();
        } else if (this.f61763o == null && this.f61759k.f61725d.size() == 1) {
            Socket a = m8250a(true, false, false);
            this.f61759k = cVar;
            cVar.f61725d.add(this.f61759k.f61725d.get(0));
            return a;
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: g */
    public boolean m8243g() {
        C20037e.C20038a aVar;
        return this.f61754f != null || ((aVar = this.f61753e) != null && aVar.m8261a()) || this.f61757i.m8269a();
    }

    public String toString() {
        C20034c c = m8247c();
        return c != null ? c.toString() : this.f61750a.toString();
    }

    /* renamed from: okhttp3.internal.connection.f$a */
    /* loaded from: classes3.dex */
    public static final class C20040a extends WeakReference<C20039f> {

        /* renamed from: a */
        public final Object f61764a;

        C20040a(C20039f fVar, Object obj) {
            super(fVar);
            this.f61764a = obj;
        }
    }
}
