package com;

import arm.rl;
import arm.vl;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ۢۢۖۖۖۢۖۢۖۖۢۢۖۢۢۢۢۢۢۢۖۖۢۖۢۖۖۢۖۢ */
/* renamed from: com.co */
/* loaded from: classes6.dex */
public final class C3994co {

    /* renamed from: b */
    public long f11683b;

    /* renamed from: c */
    public final int f11684c;

    /* renamed from: d */
    public final C11388qU f11685d;

    /* renamed from: e */
    public List<rl> f11686e;

    /* renamed from: f */
    public boolean f11687f;

    /* renamed from: g */
    public final C3990ck f11688g;

    /* renamed from: h */
    public final C3989cj f11689h;

    /* renamed from: a */
    public long f11682a = 0;

    /* renamed from: i */
    public final C3993cn f11690i = new C3993cn(this);

    /* renamed from: j */
    public final C3993cn f11691j = new C3993cn(this);

    /* renamed from: k */
    public EnumC8090mG f11692k = null;

    public C3994co(int i, vl vlVar, boolean z, boolean z2, List<rl> list) {
        if (vlVar == null) {
            throw new NullPointerException("connection == null");
        } else if (list != null) {
            this.f11684c = i;
            this.f11685d = vlVar;
            this.f11683b = vlVar.f38984n.m52361a();
            this.f11688g = new C3990ck(this, vlVar.f38983m.m52361a());
            C3989cj cjVar = new C3989cj(this);
            this.f11689h = cjVar;
            this.f11688g.f11667e = z2;
            cjVar.f11661c = z;
        } else {
            throw new NullPointerException("requestHeaders == null");
        }
    }

    /* renamed from: a */
    public void m57170a() {
        boolean z;
        boolean e;
        synchronized (this) {
            z = !this.f11688g.f11667e && this.f11688g.f11666d && (this.f11689h.f11661c || this.f11689h.f11660b);
            e = m57162e();
        }
        if (z) {
            m57169a(EnumC8090mG.CANCEL);
        } else if (!e) {
            this.f11685d.m33691d(this.f11684c);
        }
    }

    /* renamed from: a */
    public void m57169a(EnumC8090mG mGVar) {
        if (m57166b(mGVar)) {
            C11388qU qUVar = this.f11685d;
            qUVar.f38987q.m55553a(this.f11684c, mGVar);
        }
    }

    /* renamed from: a */
    public void m57168a(List<rl> list) {
        boolean z;
        synchronized (this) {
            z = true;
            this.f11687f = true;
            if (this.f11686e == null) {
                this.f11686e = list;
                z = m57162e();
                notifyAll();
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.f11686e);
                arrayList.add(null);
                arrayList.addAll(list);
                this.f11686e = arrayList;
            }
        }
        if (!z) {
            this.f11685d.m33691d(this.f11684c);
        }
    }

    /* renamed from: b */
    public void m57167b() {
        C3989cj cjVar = this.f11689h;
        if (cjVar.f11660b) {
            throw new IOException("stream closed");
        } else if (cjVar.f11661c) {
            throw new IOException("stream finished");
        } else if (this.f11692k != null) {
            throw new C5180gK(this.f11692k);
        }
    }

    /* renamed from: b */
    public final boolean m57166b(EnumC8090mG mGVar) {
        synchronized (this) {
            if (this.f11692k != null) {
                return false;
            }
            if (this.f11688g.f11667e && this.f11689h.f11661c) {
                return false;
            }
            this.f11692k = mGVar;
            notifyAll();
            this.f11685d.m33691d(this.f11684c);
            return true;
        }
    }

    /* renamed from: c */
    public AbstractC3988ci m57165c() {
        synchronized (this) {
            if (!this.f11687f && !m57163d()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f11689h;
    }

    /* renamed from: c */
    public synchronized void m57164c(EnumC8090mG mGVar) {
        if (this.f11692k == null) {
            this.f11692k = mGVar;
            notifyAll();
        }
    }

    /* renamed from: d */
    public boolean m57163d() {
        return this.f11685d.f38971a == ((this.f11684c & 1) == 1);
    }

    /* renamed from: e */
    public synchronized boolean m57162e() {
        if (this.f11692k != null) {
            return false;
        }
        if ((this.f11688g.f11667e || this.f11688g.f11666d) && (this.f11689h.f11661c || this.f11689h.f11660b)) {
            if (this.f11687f) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public void m57161f() {
        boolean e;
        synchronized (this) {
            this.f11688g.f11667e = true;
            e = m57162e();
            notifyAll();
        }
        if (!e) {
            this.f11685d.m33691d(this.f11684c);
        }
    }

    /* renamed from: g */
    public synchronized List<rl> m57160g() {
        List<rl> list;
        if (m57163d()) {
            this.f11690i.m57174f();
            while (this.f11686e == null && this.f11692k == null) {
                m57159h();
            }
            this.f11690i.m57171j();
            list = this.f11686e;
            if (list != null) {
                this.f11686e = null;
            } else {
                throw new C5180gK(this.f11692k);
            }
        } else {
            throw new IllegalStateException("servers cannot read response headers");
        }
        return list;
    }

    /* renamed from: h */
    public void m57159h() {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }
}
