package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.AbstractC6431e;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.C6448c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.p322c.HttpCodec;

/* renamed from: okhttp3.internal.connection.f */
/* loaded from: classes2.dex */
public final class StreamAllocation {

    /* renamed from: d */
    static final /* synthetic */ boolean f33319d = !StreamAllocation.class.desiredAssertionStatus();

    /* renamed from: a */
    public final Address f33320a;

    /* renamed from: b */
    public final AbstractC6431e f33321b;

    /* renamed from: c */
    public final EventListener f33322c;

    /* renamed from: e */
    private RouteSelector.C6454a f33323e;

    /* renamed from: f */
    private Route f33324f;

    /* renamed from: g */
    private final ConnectionPool f33325g;

    /* renamed from: h */
    private final Object f33326h;

    /* renamed from: i */
    private final RouteSelector f33327i;

    /* renamed from: j */
    private int f33328j;

    /* renamed from: k */
    private RealConnection f33329k;

    /* renamed from: l */
    private boolean f33330l;

    /* renamed from: m */
    private boolean f33331m;

    /* renamed from: n */
    private boolean f33332n;

    /* renamed from: o */
    private HttpCodec f33333o;

    public StreamAllocation(ConnectionPool kVar, Address aVar, AbstractC6431e eVar, EventListener rVar, Object obj) {
        this.f33325g = kVar;
        this.f33320a = aVar;
        this.f33321b = eVar;
        this.f33322c = rVar;
        this.f33327i = new RouteSelector(aVar, m1503i(), eVar, rVar);
        this.f33326h = obj;
    }

    /* renamed from: a */
    public HttpCodec m1514a(OkHttpClient zVar, Interceptor.AbstractC6515a aVar, boolean z) {
        try {
            HttpCodec a = m1518a(aVar.mo944d(), aVar.mo943e(), aVar.mo942f(), zVar.m903e(), zVar.m887u(), z).m1539a(zVar, aVar, this);
            synchronized (this.f33325g) {
                this.f33333o = a;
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
            synchronized (this.f33325g) {
                if (a.f33293b == 0) {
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
        RouteSelector.C6454a aVar;
        synchronized (this.f33325g) {
            if (this.f33331m) {
                throw new IllegalStateException("released");
            } else if (this.f33333o != null) {
                throw new IllegalStateException("codec != null");
            } else if (!this.f33332n) {
                RealConnection cVar4 = this.f33329k;
                h = m1504h();
                socket = null;
                if (this.f33329k != null) {
                    cVar2 = this.f33329k;
                    cVar = null;
                } else {
                    cVar = cVar4;
                    cVar2 = null;
                }
                if (!this.f33330l) {
                    cVar = null;
                }
                if (cVar2 == null) {
                    Internal.f33127a.mo874a(this.f33325g, this.f33320a, this, null);
                    if (this.f33329k != null) {
                        cVar3 = this.f33329k;
                        afVar = null;
                        z2 = true;
                    } else {
                        afVar = this.f33324f;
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
        C6448c.m1627a(h);
        if (cVar != null) {
            this.f33322c.m1089b(this.f33321b, cVar);
        }
        if (z2) {
            this.f33322c.m1094a(this.f33321b, cVar3);
        }
        if (cVar3 != null) {
            return cVar3;
        }
        if (afVar != null || ((aVar = this.f33323e) != null && aVar.m1523a())) {
            z3 = false;
        } else {
            this.f33323e = this.f33327i.m1526b();
            z3 = true;
        }
        synchronized (this.f33325g) {
            if (!this.f33332n) {
                if (z3) {
                    List<Route> c = this.f33323e.m1521c();
                    int size = c.size();
                    int i5 = 0;
                    while (true) {
                        if (i5 >= size) {
                            break;
                        }
                        Route afVar2 = c.get(i5);
                        Internal.f33127a.mo874a(this.f33325g, this.f33320a, this, afVar2);
                        if (this.f33329k != null) {
                            cVar3 = this.f33329k;
                            this.f33324f = afVar2;
                            z2 = true;
                            break;
                        }
                        i5++;
                    }
                }
                if (!z2) {
                    if (afVar == null) {
                        afVar = this.f33323e.m1522b();
                    }
                    this.f33324f = afVar;
                    this.f33328j = 0;
                    cVar3 = new RealConnection(this.f33325g, afVar);
                    m1515a(cVar3, false);
                }
            } else {
                throw new IOException("Canceled");
            }
        }
        if (z2) {
            this.f33322c.m1094a(this.f33321b, cVar3);
            return cVar3;
        }
        cVar3.m1549a(i, i2, i3, i4, z, this.f33321b, this.f33322c);
        m1503i().m1533b(cVar3.mo1185a());
        synchronized (this.f33325g) {
            this.f33330l = true;
            Internal.f33127a.mo867b(this.f33325g, cVar3);
            if (cVar3.m1536f()) {
                socket = Internal.f33127a.mo875a(this.f33325g, this.f33320a, this);
                cVar3 = this.f33329k;
            }
        }
        C6448c.m1627a(socket);
        this.f33322c.m1094a(this.f33321b, cVar3);
        return cVar3;
    }

    /* renamed from: h */
    private Socket m1504h() {
        if (f33319d || Thread.holdsLock(this.f33325g)) {
            RealConnection cVar = this.f33329k;
            if (cVar == null || !cVar.f33292a) {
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
        this.f33322c.m1090b(this.f33321b, j);
        synchronized (this.f33325g) {
            if (cVar != null) {
                if (cVar == this.f33333o) {
                    if (!z) {
                        this.f33329k.f33293b++;
                    }
                    cVar2 = this.f33329k;
                    a = m1512a(z, false, true);
                    if (this.f33329k != null) {
                        cVar2 = null;
                    }
                    z2 = this.f33331m;
                }
            }
            throw new IllegalStateException("expected " + this.f33333o + " but was " + cVar);
        }
        C6448c.m1627a(a);
        if (cVar2 != null) {
            this.f33322c.m1089b(this.f33321b, cVar2);
        }
        if (iOException != null) {
            this.f33322c.m1102a(this.f33321b, Internal.f33127a.mo877a(this.f33321b, iOException));
        } else if (z2) {
            Internal.f33127a.mo877a(this.f33321b, (IOException) null);
            this.f33322c.m1084g(this.f33321b);
        }
    }

    /* renamed from: a */
    public HttpCodec m1520a() {
        HttpCodec cVar;
        synchronized (this.f33325g) {
            cVar = this.f33333o;
        }
        return cVar;
    }

    /* renamed from: i */
    private RouteDatabase m1503i() {
        return Internal.f33127a.mo876a(this.f33325g);
    }

    /* renamed from: b */
    public Route m1511b() {
        return this.f33324f;
    }

    /* renamed from: c */
    public synchronized RealConnection m1509c() {
        return this.f33329k;
    }

    /* renamed from: d */
    public void m1508d() {
        RealConnection cVar;
        Socket a;
        synchronized (this.f33325g) {
            cVar = this.f33329k;
            a = m1512a(false, true, false);
            if (this.f33329k != null) {
                cVar = null;
            }
        }
        C6448c.m1627a(a);
        if (cVar != null) {
            Internal.f33127a.mo877a(this.f33321b, (IOException) null);
            this.f33322c.m1089b(this.f33321b, cVar);
            this.f33322c.m1084g(this.f33321b);
        }
    }

    /* renamed from: e */
    public void m1507e() {
        RealConnection cVar;
        Socket a;
        synchronized (this.f33325g) {
            cVar = this.f33329k;
            a = m1512a(true, false, false);
            if (this.f33329k != null) {
                cVar = null;
            }
        }
        C6448c.m1627a(a);
        if (cVar != null) {
            this.f33322c.m1089b(this.f33321b, cVar);
        }
    }

    /* renamed from: a */
    private Socket m1512a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (f33319d || Thread.holdsLock(this.f33325g)) {
            if (z3) {
                this.f33333o = null;
            }
            if (z2) {
                this.f33331m = true;
            }
            RealConnection cVar = this.f33329k;
            if (cVar != null) {
                if (z) {
                    cVar.f33292a = true;
                }
                if (this.f33333o == null && (this.f33331m || this.f33329k.f33292a)) {
                    m1510b(this.f33329k);
                    if (this.f33329k.f33295d.isEmpty()) {
                        this.f33329k.f33296e = System.nanoTime();
                        if (Internal.f33127a.mo873a(this.f33325g, this.f33329k)) {
                            socket = this.f33329k.mo1184b();
                            this.f33329k = null;
                            return socket;
                        }
                    }
                    socket = null;
                    this.f33329k = null;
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
        synchronized (this.f33325g) {
            this.f33332n = true;
            cVar = this.f33333o;
            cVar2 = this.f33329k;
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
        synchronized (this.f33325g) {
            if (iOException instanceof StreamResetException) {
                ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                if (errorCode == ErrorCode.REFUSED_STREAM) {
                    this.f33328j++;
                    if (this.f33328j > 1) {
                        this.f33324f = null;
                        z = true;
                    }
                    z = false;
                } else {
                    if (errorCode != ErrorCode.CANCEL) {
                        this.f33324f = null;
                        z = true;
                    }
                    z = false;
                }
            } else if (this.f33329k == null || (this.f33329k.m1536f() && !(iOException instanceof ConnectionShutdownException))) {
                z = false;
            } else {
                if (this.f33329k.f33293b == 0) {
                    if (!(this.f33324f == null || iOException == null)) {
                        this.f33327i.m1528a(this.f33324f, iOException);
                    }
                    this.f33324f = null;
                }
                z = true;
            }
            cVar = this.f33329k;
            a = m1512a(z, false, true);
            if (this.f33329k != null || !this.f33330l) {
                cVar = null;
            }
        }
        C6448c.m1627a(a);
        if (cVar != null) {
            this.f33322c.m1089b(this.f33321b, cVar);
        }
    }

    /* renamed from: a */
    public void m1515a(RealConnection cVar, boolean z) {
        if (!f33319d && !Thread.holdsLock(this.f33325g)) {
            throw new AssertionError();
        } else if (this.f33329k == null) {
            this.f33329k = cVar;
            this.f33330l = z;
            cVar.f33295d.add(new C6455a(this, this.f33326h));
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    private void m1510b(RealConnection cVar) {
        int size = cVar.f33295d.size();
        for (int i = 0; i < size; i++) {
            if (cVar.f33295d.get(i).get() == this) {
                cVar.f33295d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public Socket m1516a(RealConnection cVar) {
        if (!f33319d && !Thread.holdsLock(this.f33325g)) {
            throw new AssertionError();
        } else if (this.f33333o == null && this.f33329k.f33295d.size() == 1) {
            Socket a = m1512a(true, false, false);
            this.f33329k = cVar;
            cVar.f33295d.add(this.f33329k.f33295d.get(0));
            return a;
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: g */
    public boolean m1505g() {
        RouteSelector.C6454a aVar;
        return this.f33324f != null || ((aVar = this.f33323e) != null && aVar.m1523a()) || this.f33327i.m1531a();
    }

    public String toString() {
        RealConnection c = m1509c();
        return c != null ? c.toString() : this.f33320a.toString();
    }

    /* compiled from: StreamAllocation.java */
    /* renamed from: okhttp3.internal.connection.f$a */
    /* loaded from: classes2.dex */
    public static final class C6455a extends WeakReference<StreamAllocation> {

        /* renamed from: a */
        public final Object f33334a;

        C6455a(StreamAllocation fVar, Object obj) {
            super(fVar);
            this.f33334a = obj;
        }
    }
}
