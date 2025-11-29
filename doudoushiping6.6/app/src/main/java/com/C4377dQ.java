package com;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.SocketTimeoutException;

/* compiled from: ۖۢۢۢۖۢۖۢۢۢۖۢۢۖۖۢۢۖۢۢۖۖۖۢۢۢۖۢۢۖ */
/* renamed from: com.dQ */
/* loaded from: classes6.dex */
public final class C4377dQ {

    /* renamed from: a */
    public final C7660iZ f12825a;

    /* renamed from: b */
    public C8062lf f12826b;

    /* renamed from: c */
    public final C8586oT f12827c;

    /* renamed from: d */
    public final Object f12828d;

    /* renamed from: e */
    public final C4491de f12829e;

    /* renamed from: f */
    public int f12830f;

    /* renamed from: g */
    public C2414ah f12831g;

    /* renamed from: h */
    public boolean f12832h;

    /* renamed from: i */
    public AbstractC5197gb f12833i;

    public C4377dQ(C8586oT oTVar, C7660iZ iZVar, Object obj) {
        this.f12827c = oTVar;
        this.f12825a = iZVar;
        if (((C4657ez) AbstractC4656ey.f13552a) != null) {
            this.f12829e = new C4491de(iZVar, oTVar.f27679e);
            this.f12828d = obj;
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public AbstractC5197gb m55984a() {
        AbstractC5197gb gbVar;
        synchronized (this.f12827c) {
            gbVar = this.f12833i;
        }
        return gbVar;
    }

    /* renamed from: a */
    public final Socket m55977a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (z3) {
            this.f12833i = null;
        }
        boolean z4 = true;
        if (z2) {
            this.f12832h = true;
        }
        C2414ah ahVar = this.f12831g;
        if (ahVar == null) {
            return null;
        }
        if (z) {
            ahVar.f4548k = true;
        }
        if (this.f12833i != null) {
            return null;
        }
        if (!(this.f12832h || this.f12831g.f4548k)) {
            return null;
        }
        C2414ah ahVar2 = this.f12831g;
        int size = ahVar2.f4551n.size();
        for (int i = 0; i < size; i++) {
            if (ahVar2.f4551n.get(i).get() == this) {
                ahVar2.f4551n.remove(i);
                if (this.f12831g.f4551n.isEmpty()) {
                    this.f12831g.f4552o = System.nanoTime();
                    AbstractC4656ey eyVar = AbstractC4656ey.f13552a;
                    C8586oT oTVar = this.f12827c;
                    C2414ah ahVar3 = this.f12831g;
                    if (((C4657ez) eyVar) == null) {
                        throw null;
                    } else if (oTVar != null) {
                        if (ahVar3.f4548k || oTVar.f27675a == 0) {
                            oTVar.f27678d.remove(ahVar3);
                        } else {
                            oTVar.notifyAll();
                            z4 = false;
                        }
                        if (z4) {
                            socket = this.f12831g.f4542e;
                            this.f12831g = null;
                            return socket;
                        }
                    } else {
                        throw null;
                    }
                }
                socket = null;
                this.f12831g = null;
                return socket;
            }
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public void m55981a(C2414ah ahVar) {
        if (this.f12831g == null) {
            this.f12831g = ahVar;
            ahVar.f4551n.add(new C4376dP(this, this.f12828d));
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public void m55978a(boolean z, AbstractC5197gb gbVar) {
        Socket a;
        synchronized (this.f12827c) {
            if (gbVar != null) {
                if (gbVar == this.f12833i) {
                    if (!z) {
                        this.f12831g.f4549l++;
                    }
                    a = m55977a(z, false, true);
                }
            }
            throw new IllegalStateException("expected " + this.f12833i + " but was " + gbVar);
        }
        C8600oh.m42071a(a);
    }

    /* renamed from: b */
    public synchronized C2414ah m55976b() {
        return this.f12831g;
    }

    /* renamed from: c */
    public void m55975c() {
        Socket a;
        synchronized (this.f12827c) {
            a = m55977a(true, false, false);
        }
        C8600oh.m42071a(a);
    }

    /* renamed from: d */
    public void m55974d() {
        Socket a;
        synchronized (this.f12827c) {
            a = m55977a(false, true, false);
        }
        C8600oh.m42071a(a);
    }

    public String toString() {
        C2414ah b = m55976b();
        return b != null ? b.toString() : this.f12825a.toString();
    }

    /* renamed from: a */
    public final C2414ah m55983a(int i, int i2, int i3, boolean z) {
        synchronized (this.f12827c) {
            if (this.f12832h) {
                throw new IllegalStateException("released");
            } else if (this.f12833i == null) {
                C2414ah ahVar = this.f12831g;
                if (ahVar != null && !ahVar.f4548k) {
                    return ahVar;
                }
                Socket socket = null;
                AbstractC4656ey.f13552a.mo55178a(this.f12827c, this.f12825a, this, null);
                if (this.f12831g != null) {
                    return this.f12831g;
                }
                C8062lf lfVar = this.f12826b;
                if (lfVar == null) {
                    lfVar = this.f12829e.m55557c();
                }
                synchronized (this.f12827c) {
                    AbstractC4656ey.f13552a.mo55178a(this.f12827c, this.f12825a, this, lfVar);
                    if (this.f12831g != null) {
                        return this.f12831g;
                    }
                    this.f12826b = lfVar;
                    this.f12830f = 0;
                    C2414ah ahVar2 = new C2414ah(this.f12827c, lfVar);
                    m55981a(ahVar2);
                    ahVar2.m67771a(i, i2, i3, z);
                    AbstractC4656ey eyVar = AbstractC4656ey.f13552a;
                    C8586oT oTVar = this.f12827c;
                    if (((C4657ez) eyVar) != null) {
                        oTVar.f27679e.m60328a(ahVar2.f4540c);
                        synchronized (this.f12827c) {
                            AbstractC4656ey eyVar2 = AbstractC4656ey.f13552a;
                            C8586oT oTVar2 = this.f12827c;
                            if (((C4657ez) eyVar2) != null) {
                                if (!oTVar2.f27680f) {
                                    oTVar2.f27680f = true;
                                    C8586oT.f27674g.execute(oTVar2.f27677c);
                                }
                                oTVar2.f27678d.add(ahVar2);
                                if (ahVar2.m67774a()) {
                                    socket = AbstractC4656ey.f13552a.mo55179a(this.f12827c, this.f12825a, this);
                                    ahVar2 = this.f12831g;
                                }
                            } else {
                                throw null;
                            }
                        }
                        C8600oh.m42071a(socket);
                        return ahVar2;
                    }
                    throw null;
                }
            } else {
                throw new IllegalStateException("codec != null");
            }
        }
    }

    /* renamed from: a */
    public final C2414ah m55982a(int i, int i2, int i3, boolean z, boolean z2) {
        while (true) {
            C2414ah a = m55983a(i, i2, i3, z);
            synchronized (this.f12827c) {
                if (a.f4549l == 0) {
                    return a;
                }
                boolean z3 = false;
                if (!a.f4542e.isClosed() && !a.f4542e.isInputShutdown() && !a.f4542e.isOutputShutdown()) {
                    C11388qU qUVar = a.f4545h;
                    if (qUVar != null) {
                        z3 = !qUVar.m33690j();
                    } else {
                        if (z2) {
                            try {
                                int soTimeout = a.f4542e.getSoTimeout();
                                a.f4542e.setSoTimeout(1);
                                if (a.f4546i.mo26130g()) {
                                    a.f4542e.setSoTimeout(soTimeout);
                                } else {
                                    a.f4542e.setSoTimeout(soTimeout);
                                }
                            } catch (SocketTimeoutException unused) {
                            } catch (IOException unused2) {
                            }
                        }
                        z3 = true;
                    }
                }
                if (z3) {
                    return a;
                }
                m55975c();
            }
        }
    }

    /* renamed from: a */
    public AbstractC5197gb m55980a(C4547eA eAVar, boolean z) {
        try {
            AbstractC5197gb a = m55982a(eAVar.f13245x, eAVar.f13246y, eAVar.f13247z, eAVar.f13244w, z).m67769a(eAVar, this);
            synchronized (this.f12827c) {
                this.f12833i = a;
            }
            return a;
        } catch (IOException e) {
            throw new C3967ch(e);
        }
    }

    /* renamed from: a */
    public void m55979a(IOException iOException) {
        boolean z;
        Socket a;
        C7660iZ iZVar;
        ProxySelector proxySelector;
        synchronized (this.f12827c) {
            if (iOException instanceof C5180gK) {
                C5180gK gKVar = (C5180gK) iOException;
                if (gKVar.errorCode == EnumC8090mG.REFUSED_STREAM) {
                    this.f12830f++;
                }
                if (gKVar.errorCode == EnumC8090mG.REFUSED_STREAM) {
                    if (this.f12830f > 1) {
                    }
                    z = false;
                    a = m55977a(z, false, true);
                }
                this.f12826b = null;
                z = true;
                a = m55977a(z, false, true);
            } else {
                if (this.f12831g != null && (!this.f12831g.m67774a() || (iOException instanceof C8051lU))) {
                    if (this.f12831g.f4549l == 0) {
                        if (!(this.f12826b == null || iOException == null)) {
                            C4491de deVar = this.f12829e;
                            C8062lf lfVar = this.f12826b;
                            if (deVar != null) {
                                if (!(lfVar.f26229b.type() == Proxy.Type.DIRECT || (proxySelector = (iZVar = deVar.f13111a).f25487g) == null)) {
                                    proxySelector.connectFailed(iZVar.f25481a.m55560f(), lfVar.f26229b.address(), iOException);
                                }
                                deVar.f13112b.m60327b(lfVar);
                            } else {
                                throw null;
                            }
                        }
                        this.f12826b = null;
                    }
                    z = true;
                    a = m55977a(z, false, true);
                }
                z = false;
                a = m55977a(z, false, true);
            }
        }
        C8600oh.m42071a(a);
    }
}
