package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.AbstractC7499e;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.C7516c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.p349c.HttpCodec;

/* renamed from: okhttp3.internal.connection.f */
/* loaded from: classes2.dex */
public final class StreamAllocation {

    /* renamed from: d */
    static final /* synthetic */ boolean f36837d = !StreamAllocation.class.desiredAssertionStatus();

    /* renamed from: a */
    public final Address f36838a;

    /* renamed from: b */
    public final AbstractC7499e f36839b;

    /* renamed from: c */
    public final EventListener f36840c;

    /* renamed from: e */
    private RouteSelector.C7522a f36841e;

    /* renamed from: f */
    private Route f36842f;

    /* renamed from: g */
    private final ConnectionPool f36843g;

    /* renamed from: h */
    private final Object f36844h;

    /* renamed from: i */
    private final RouteSelector f36845i;

    /* renamed from: j */
    private int f36846j;

    /* renamed from: k */
    private RealConnection f36847k;

    /* renamed from: l */
    private boolean f36848l;

    /* renamed from: m */
    private boolean f36849m;

    /* renamed from: n */
    private boolean f36850n;

    /* renamed from: o */
    private HttpCodec f36851o;

    public StreamAllocation(ConnectionPool kVar, Address aVar, AbstractC7499e eVar, EventListener rVar, Object obj) {
        this.f36843g = kVar;
        this.f36838a = aVar;
        this.f36839b = eVar;
        this.f36840c = rVar;
        this.f36845i = new RouteSelector(aVar, m1503i(), eVar, rVar);
        this.f36844h = obj;
    }

    /* renamed from: a */
    public HttpCodec m1514a(OkHttpClient zVar, Interceptor.AbstractC7583a aVar, boolean z) {
        try {
            HttpCodec a = m1518a(aVar.mo944d(), aVar.mo943e(), aVar.mo942f(), zVar.m903e(), zVar.m887u(), z).m1539a(zVar, aVar, this);
            synchronized (this.f36843g) {
                this.f36851o = a;
            }
            return a;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    /* renamed from: a */
    private RealConnection m1518a(int i, int i2, int i3, int i4, boolean z, boolean z2) throws IOException {
        while (true) {
            RealConnection a = m1519a(i, i2, i3, i4, z);
            synchronized (this.f36843g) {
                if (a.f36811b == 0) {
                    return a;
                }
                if (a.m1538a(z2)) {
                    return a;
                }
                m1507e();
            }
        }
    }

    /* renamed from: a */
    private RealConnection m1519a(int i, int i2, int i3, int i4, boolean z) throws IOException {
        Socket h;
        Socket socket;
        RealConnection cVar;
        RealConnection cVar2;
        Route afVar;
        RealConnection cVar3;
        boolean z2;
        boolean z3;
        RouteSelector.C7522a aVar;
        synchronized (this.f36843g) {
            if (this.f36849m) {
                throw new IllegalStateException("released");
            } else if (this.f36851o != null) {
                throw new IllegalStateException("codec != null");
            } else if (!this.f36850n) {
                RealConnection cVar4 = this.f36847k;
                h = m1504h();
                socket = null;
                if (this.f36847k != null) {
                    cVar2 = this.f36847k;
                    cVar = null;
                } else {
                    cVar = cVar4;
                    cVar2 = null;
                }
                if (!this.f36848l) {
                    cVar = null;
                }
                if (cVar2 == null) {
                    Internal.f36645a.mo874a(this.f36843g, this.f36838a, this, null);
                    if (this.f36847k != null) {
                        cVar3 = this.f36847k;
                        afVar = null;
                        z2 = true;
                    } else {
                        afVar = this.f36842f;
                        cVar3 = cVar2;
                        z2 = false;
                    }
                } else {
                    cVar3 = cVar2;
                    afVar = null;
                    z2 = false;
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        C7516c.m1627a(h);
        if (cVar != null) {
            this.f36840c.m1089b(this.f36839b, cVar);
        }
        if (z2) {
            this.f36840c.m1094a(this.f36839b, cVar3);
        }
        if (cVar3 != null) {
            return cVar3;
        }
        if (afVar != null || ((aVar = this.f36841e) != null && aVar.m1523a())) {
            z3 = false;
        } else {
            this.f36841e = this.f36845i.m1526b();
            z3 = true;
        }
        synchronized (this.f36843g) {
            if (!this.f36850n) {
                if (z3) {
                    List<Route> c = this.f36841e.m1521c();
                    int size = c.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            break;
                        }
                        Route afVar2 = c.get(i5);
                        Internal.f36645a.mo874a(this.f36843g, this.f36838a, this, afVar2);
                        if (this.f36847k != null) {
                            cVar3 = this.f36847k;
                            this.f36842f = afVar2;
                            z2 = true;
                            break;
                        }
                        i5++;
                    }
                }
                if (!z2) {
                    if (afVar == null) {
                        afVar = this.f36841e.m1522b();
                    }
                    this.f36842f = afVar;
                    this.f36846j = 0;
                    cVar3 = new RealConnection(this.f36843g, afVar);
                    m1515a(cVar3, false);
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            this.f36840c.m1094a(this.f36839b, cVar3);
            return cVar3;
        }
        cVar3.m1549a(i, i2, i3, i4, z, this.f36839b, this.f36840c);
        m1503i().m1533b(cVar3.mo1185a());
        synchronized (this.f36843g) {
            this.f36848l = true;
            Internal.f36645a.mo867b(this.f36843g, cVar3);
            if (cVar3.m1536f()) {
                socket = Internal.f36645a.mo875a(this.f36843g, this.f36838a, this);
                cVar3 = this.f36847k;
            }
        }
        C7516c.m1627a(socket);
        this.f36840c.m1094a(this.f36839b, cVar3);
        return cVar3;
    }

    /* renamed from: h */
    private Socket m1504h() {
        if (f36837d || Thread.holdsLock(this.f36843g)) {
            RealConnection cVar = this.f36847k;
            if (cVar == null || !cVar.f36810a) {
                return null;
            }
            return m1512a(false, false, true);
        }
        throw new AssertionError();
    }

    /* renamed from: a */
    public void m1513a(boolean z, HttpCodec cVar, long j, IOException iOException) {
        RealConnection cVar2;
        Socket a;
        boolean z2;
        this.f36840c.m1090b(this.f36839b, j);
        synchronized (this.f36843g) {
            if (cVar != null) {
                if (cVar == this.f36851o) {
                    if (!z) {
                        this.f36847k.f36811b++;
                    }
                    cVar2 = this.f36847k;
                    a = m1512a(z, false, true);
                    if (this.f36847k != null) {
                        cVar2 = null;
                    }
                    z2 = this.f36849m;
                }
            }
            throw new IllegalStateException("expected " + this.f36851o + " but was " + cVar);
        }
        C7516c.m1627a(a);
        if (cVar2 != null) {
            this.f36840c.m1089b(this.f36839b, cVar2);
        }
        if (iOException != null) {
            this.f36840c.m1102a(this.f36839b, Internal.f36645a.mo877a(this.f36839b, iOException));
        } else if (z2) {
            Internal.f36645a.mo877a(this.f36839b, (IOException) null);
            this.f36840c.m1084g(this.f36839b);
        }
    }

    /* renamed from: a */
    public HttpCodec m1520a() {
        HttpCodec cVar;
        synchronized (this.f36843g) {
            cVar = this.f36851o;
        }
        return cVar;
    }

    /* renamed from: i */
    private RouteDatabase m1503i() {
        return Internal.f36645a.mo876a(this.f36843g);
    }

    /* renamed from: b */
    public Route m1511b() {
        return this.f36842f;
    }

    /* renamed from: c */
    public synchronized RealConnection m1509c() {
        return this.f36847k;
    }

    /* renamed from: d */
    public void m1508d() {
        RealConnection cVar;
        Socket a;
        synchronized (this.f36843g) {
            cVar = this.f36847k;
            a = m1512a(false, true, false);
            if (this.f36847k != null) {
                cVar = null;
            }
        }
        C7516c.m1627a(a);
        if (cVar != null) {
            Internal.f36645a.mo877a(this.f36839b, (IOException) null);
            this.f36840c.m1089b(this.f36839b, cVar);
            this.f36840c.m1084g(this.f36839b);
        }
    }

    /* renamed from: e */
    public void m1507e() {
        RealConnection cVar;
        Socket a;
        synchronized (this.f36843g) {
            cVar = this.f36847k;
            a = m1512a(true, false, false);
            if (this.f36847k != null) {
                cVar = null;
            }
        }
        C7516c.m1627a(a);
        if (cVar != null) {
            this.f36840c.m1089b(this.f36839b, cVar);
        }
    }

    /* renamed from: a */
    private Socket m1512a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (f36837d || Thread.holdsLock(this.f36843g)) {
            if (z3) {
                this.f36851o = null;
            }
            if (z2) {
                this.f36849m = true;
            }
            RealConnection cVar = this.f36847k;
            if (cVar != null) {
                if (z) {
                    cVar.f36810a = true;
                }
                if (this.f36851o == null && (this.f36849m || this.f36847k.f36810a)) {
                    m1510b(this.f36847k);
                    if (this.f36847k.f36813d.isEmpty()) {
                        this.f36847k.f36814e = System.nanoTime();
                        if (Internal.f36645a.mo873a(this.f36843g, this.f36847k)) {
                            socket = this.f36847k.mo1184b();
                            this.f36847k = null;
                            return socket;
                        }
                    }
                    socket = null;
                    this.f36847k = null;
                    return socket;
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* renamed from: f */
    public void m1506f() {
        HttpCodec cVar;
        RealConnection cVar2;
        synchronized (this.f36843g) {
            this.f36850n = true;
            cVar = this.f36851o;
            cVar2 = this.f36847k;
        }
        if (cVar != null) {
            cVar.mo1382c();
        } else if (cVar2 != null) {
            cVar2.m1537e();
        }
    }

    /* renamed from: a */
    public void m1517a(IOException iOException) {
        boolean z;
        RealConnection cVar;
        Socket a;
        synchronized (this.f36843g) {
            if (iOException instanceof StreamResetException) {
                ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                if (errorCode == ErrorCode.REFUSED_STREAM) {
                    this.f36846j++;
                    if (this.f36846j > 1) {
                        this.f36842f = null;
                        z = true;
                    }
                    z = false;
                } else {
                    if (errorCode != ErrorCode.CANCEL) {
                        this.f36842f = null;
                        z = true;
                    }
                    z = false;
                }
            } else if (this.f36847k == null || (this.f36847k.m1536f() && !(iOException instanceof ConnectionShutdownException))) {
                z = false;
            } else {
                if (this.f36847k.f36811b == 0) {
                    if (!(this.f36842f == null || iOException == null)) {
                        this.f36845i.m1528a(this.f36842f, iOException);
                    }
                    this.f36842f = null;
                }
                z = true;
            }
            cVar = this.f36847k;
            a = m1512a(z, false, true);
            if (this.f36847k != null || !this.f36848l) {
                cVar = null;
            }
        }
        C7516c.m1627a(a);
        if (cVar != null) {
            this.f36840c.m1089b(this.f36839b, cVar);
        }
    }

    /* renamed from: a */
    public void m1515a(RealConnection cVar, boolean z) {
        if (!f36837d && !Thread.holdsLock(this.f36843g)) {
            throw new AssertionError();
        } else if (this.f36847k == null) {
            this.f36847k = cVar;
            this.f36848l = z;
            cVar.f36813d.add(new C7523a(this, this.f36844h));
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    private void m1510b(RealConnection cVar) {
        int size = cVar.f36813d.size();
        for (int i = 0; i < size; i++) {
            if (cVar.f36813d.get(i).get() == this) {
                cVar.f36813d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public Socket m1516a(RealConnection cVar) {
        if (!f36837d && !Thread.holdsLock(this.f36843g)) {
            throw new AssertionError();
        } else if (this.f36851o == null && this.f36847k.f36813d.size() == 1) {
            Socket a = m1512a(true, false, false);
            this.f36847k = cVar;
            cVar.f36813d.add(this.f36847k.f36813d.get(0));
            return a;
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: g */
    public boolean m1505g() {
        RouteSelector.C7522a aVar;
        return this.f36842f != null || ((aVar = this.f36841e) != null && aVar.m1523a()) || this.f36845i.m1531a();
    }

    public String toString() {
        RealConnection c = m1509c();
        return c != null ? c.toString() : this.f36838a.toString();
    }

    /* compiled from: StreamAllocation.java */
    /* renamed from: okhttp3.internal.connection.f$a */
    /* loaded from: classes2.dex */
    public static final class C7523a extends WeakReference<StreamAllocation> {

        /* renamed from: a */
        public final Object f36852a;

        C7523a(StreamAllocation fVar, Object obj) {
            super(fVar);
            this.f36852a = obj;
        }
    }
}
