package p054c.p055a.p057b;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import p054c.Address;
import p054c.ConnectionPool;
import p054c.OkHttpClient;
import p054c.Route;
import p054c.p055a.Internal;
import p054c.p055a.Util;
import p054c.p055a.p058c.HttpCodec;
import p054c.p055a.p060e.ConnectionShutdownException;
import p054c.p055a.p060e.ErrorCode;
import p054c.p055a.p060e.StreamResetException;

/* renamed from: c.a.b.g */
/* loaded from: classes.dex */
public final class StreamAllocation {

    /* renamed from: b */
    static final /* synthetic */ boolean f4504b = !StreamAllocation.class.desiredAssertionStatus();

    /* renamed from: a */
    public final Address f4505a;

    /* renamed from: c */
    private Route f4506c;

    /* renamed from: d */
    private final ConnectionPool f4507d;

    /* renamed from: e */
    private final Object f4508e;

    /* renamed from: f */
    private final RouteSelector f4509f;

    /* renamed from: g */
    private int f4510g;

    /* renamed from: h */
    private RealConnection f4511h;

    /* renamed from: i */
    private boolean f4512i;

    /* renamed from: j */
    private boolean f4513j;

    /* renamed from: k */
    private HttpCodec f4514k;

    public StreamAllocation(ConnectionPool jVar, Address aVar, Object obj) {
        this.f4507d = jVar;
        this.f4505a = aVar;
        this.f4509f = new RouteSelector(aVar, m21484g());
        this.f4508e = obj;
    }

    /* renamed from: a */
    public HttpCodec m21495a(OkHttpClient xVar, boolean z) {
        try {
            HttpCodec a = m21497a(xVar.m20955a(), xVar.m20952b(), xVar.m20951c(), xVar.m20936r(), z).m21525a(xVar, this);
            synchronized (this.f4507d) {
                this.f4514k = a;
            }
            return a;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    /* renamed from: a */
    private RealConnection m21497a(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        while (true) {
            RealConnection a = m21498a(i, i2, i3, z);
            synchronized (this.f4507d) {
                if (a.f4479b == 0) {
                    return a;
                }
                if (a.m21524a(z2)) {
                    return a;
                }
                m21487d();
            }
        }
    }

    /* renamed from: a */
    private RealConnection m21498a(int i, int i2, int i3, boolean z) throws IOException {
        synchronized (this.f4507d) {
            if (this.f4512i) {
                throw new IllegalStateException("released");
            } else if (this.f4514k != null) {
                throw new IllegalStateException("codec != null");
            } else if (!this.f4513j) {
                RealConnection cVar = this.f4511h;
                if (cVar != null && !cVar.f4478a) {
                    return cVar;
                }
                Socket socket = null;
                Internal.f4425a.mo20922a(this.f4507d, this.f4505a, this, null);
                if (this.f4511h != null) {
                    return this.f4511h;
                }
                Route aeVar = this.f4506c;
                if (aeVar == null) {
                    aeVar = this.f4509f.m21506b();
                }
                synchronized (this.f4507d) {
                    if (!this.f4513j) {
                        Internal.f4425a.mo20922a(this.f4507d, this.f4505a, this, aeVar);
                        if (this.f4511h != null) {
                            this.f4506c = aeVar;
                            return this.f4511h;
                        }
                        this.f4506c = aeVar;
                        this.f4510g = 0;
                        RealConnection cVar2 = new RealConnection(this.f4507d, aeVar);
                        m21496a(cVar2);
                        cVar2.m21530a(i, i2, i3, z);
                        m21484g().m21516b(cVar2.mo21103a());
                        synchronized (this.f4507d) {
                            Internal.f4425a.mo20918b(this.f4507d, cVar2);
                            if (cVar2.m21519f()) {
                                socket = Internal.f4425a.mo20923a(this.f4507d, this.f4505a, this);
                                cVar2 = this.f4511h;
                            }
                        }
                        Util.m21470a(socket);
                        return cVar2;
                    }
                    throw new IOException("Canceled");
                }
            } else {
                throw new IOException("Canceled");
            }
        }
    }

    /* renamed from: a */
    public void m21493a(boolean z, HttpCodec cVar) {
        Socket a;
        synchronized (this.f4507d) {
            if (cVar != null) {
                if (cVar == this.f4514k) {
                    if (!z) {
                        this.f4511h.f4479b++;
                    }
                    a = m21492a(z, false, true);
                }
            }
            throw new IllegalStateException("expected " + this.f4514k + " but was " + cVar);
        }
        Util.m21470a(a);
    }

    /* renamed from: a */
    public HttpCodec m21499a() {
        HttpCodec cVar;
        synchronized (this.f4507d) {
            cVar = this.f4514k;
        }
        return cVar;
    }

    /* renamed from: g */
    private RouteDatabase m21484g() {
        return Internal.f4425a.mo20925a(this.f4507d);
    }

    /* renamed from: b */
    public synchronized RealConnection m21491b() {
        return this.f4511h;
    }

    /* renamed from: c */
    public void m21489c() {
        Socket a;
        synchronized (this.f4507d) {
            a = m21492a(false, true, false);
        }
        Util.m21470a(a);
    }

    /* renamed from: d */
    public void m21487d() {
        Socket a;
        synchronized (this.f4507d) {
            a = m21492a(true, false, false);
        }
        Util.m21470a(a);
    }

    /* renamed from: a */
    private Socket m21492a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (f4504b || Thread.holdsLock(this.f4507d)) {
            if (z3) {
                this.f4514k = null;
            }
            if (z2) {
                this.f4512i = true;
            }
            RealConnection cVar = this.f4511h;
            if (cVar != null) {
                if (z) {
                    cVar.f4478a = true;
                }
                if (this.f4514k == null && (this.f4512i || this.f4511h.f4478a)) {
                    m21488c(this.f4511h);
                    if (this.f4511h.f4481d.isEmpty()) {
                        this.f4511h.f4482e = System.nanoTime();
                        if (Internal.f4425a.mo20924a(this.f4507d, this.f4511h)) {
                            socket = this.f4511h.m21521d();
                            this.f4511h = null;
                            return socket;
                        }
                    }
                    socket = null;
                    this.f4511h = null;
                    return socket;
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    /* renamed from: e */
    public void m21486e() {
        HttpCodec cVar;
        RealConnection cVar2;
        synchronized (this.f4507d) {
            this.f4513j = true;
            cVar = this.f4514k;
            cVar2 = this.f4511h;
        }
        if (cVar != null) {
            cVar.mo21372c();
        } else if (cVar2 != null) {
            cVar2.m21522c();
        }
    }

    /* renamed from: a */
    public void m21494a(IOException iOException) {
        boolean z;
        Socket a;
        synchronized (this.f4507d) {
            if (iOException instanceof StreamResetException) {
                StreamResetException oVar = (StreamResetException) iOException;
                if (oVar.f4757a == ErrorCode.REFUSED_STREAM) {
                    this.f4510g++;
                }
                if (oVar.f4757a == ErrorCode.REFUSED_STREAM && this.f4510g <= 1) {
                    z = false;
                }
                this.f4506c = null;
                z = true;
            } else if (this.f4511h == null || (this.f4511h.m21519f() && !(iOException instanceof ConnectionShutdownException))) {
                z = false;
            } else {
                if (this.f4511h.f4479b == 0) {
                    if (!(this.f4506c == null || iOException == null)) {
                        this.f4509f.m21510a(this.f4506c, iOException);
                    }
                    this.f4506c = null;
                }
                z = true;
            }
            a = m21492a(z, false, true);
        }
        Util.m21470a(a);
    }

    /* renamed from: a */
    public void m21496a(RealConnection cVar) {
        if (!f4504b && !Thread.holdsLock(this.f4507d)) {
            throw new AssertionError();
        } else if (this.f4511h == null) {
            this.f4511h = cVar;
            cVar.f4481d.add(new C0831a(this, this.f4508e));
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: c */
    private void m21488c(RealConnection cVar) {
        int size = cVar.f4481d.size();
        for (int i = 0; i < size; i++) {
            if (cVar.f4481d.get(i).get() == this) {
                cVar.f4481d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: b */
    public Socket m21490b(RealConnection cVar) {
        if (!f4504b && !Thread.holdsLock(this.f4507d)) {
            throw new AssertionError();
        } else if (this.f4514k == null && this.f4511h.f4481d.size() == 1) {
            Socket a = m21492a(true, false, false);
            this.f4511h = cVar;
            cVar.f4481d.add(this.f4511h.f4481d.get(0));
            return a;
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: f */
    public boolean m21485f() {
        return this.f4506c != null || this.f4509f.m21511a();
    }

    public String toString() {
        RealConnection b = m21491b();
        return b != null ? b.toString() : this.f4505a.toString();
    }

    /* compiled from: StreamAllocation.java */
    /* renamed from: c.a.b.g$a */
    /* loaded from: classes.dex */
    public static final class C0831a extends WeakReference<StreamAllocation> {

        /* renamed from: a */
        public final Object f4515a;

        C0831a(StreamAllocation gVar, Object obj) {
            super(gVar);
            this.f4515a = obj;
        }
    }
}
