package org.eclipse.jetty.continuation;

import java.util.ArrayList;
import java.util.Iterator;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletResponseWrapper;
import org.eclipse.jetty.continuation.C20517b;

/* renamed from: org.eclipse.jetty.continuation.e */
/* loaded from: classes.dex */
class C20521e implements C20517b.AbstractC20518a {

    /* renamed from: b */
    private static final ContinuationThrowable f63190b = new ContinuationThrowable();

    /* renamed from: c */
    private static final int f63191c = 1;

    /* renamed from: d */
    private static final int f63192d = 2;

    /* renamed from: e */
    private static final int f63193e = 3;

    /* renamed from: f */
    private static final int f63194f = 4;

    /* renamed from: g */
    private static final int f63195g = 5;

    /* renamed from: h */
    private static final int f63196h = 6;

    /* renamed from: i */
    private static final int f63197i = 7;

    /* renamed from: j */
    private final ServletRequest f63198j;

    /* renamed from: k */
    private ServletResponse f63199k;

    /* renamed from: l */
    private int f63200l = 1;

    /* renamed from: m */
    private boolean f63201m = true;

    /* renamed from: n */
    private boolean f63202n = false;

    /* renamed from: o */
    private boolean f63203o = false;

    /* renamed from: p */
    private boolean f63204p = false;

    /* renamed from: q */
    private long f63205q = 30000;

    /* renamed from: r */
    private ArrayList<AbstractC20519c> f63206r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20521e(ServletRequest servletRequest) {
        this.f63198j = servletRequest;
    }

    /* renamed from: b */
    public void m5824b() {
        ArrayList<AbstractC20519c> arrayList = this.f63206r;
        if (arrayList != null) {
            Iterator<AbstractC20519c> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().mo4272a(this);
            }
        }
    }

    /* renamed from: c */
    public void m5823c() {
        ArrayList<AbstractC20519c> arrayList = this.f63206r;
        if (arrayList != null) {
            Iterator<AbstractC20519c> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().mo4271b(this);
            }
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: m */
    public boolean mo4981m() {
        return this.f63204p;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: l */
    public boolean mo4982l() {
        boolean z;
        synchronized (this) {
            z = this.f63201m;
        }
        return z;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: j */
    public boolean mo4984j() {
        boolean z;
        synchronized (this) {
            z = this.f63202n;
        }
        return z;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: i */
    public boolean mo4985i() {
        synchronized (this) {
            int i = this.f63200l;
            if (i != 1) {
                return i == 2 || i == 3 || i == 4 || i == 5;
            }
            return false;
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: k */
    public boolean mo4983k() {
        boolean z;
        synchronized (this) {
            z = this.f63203o;
        }
        return z;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5008a(long j) {
        this.f63205q = j;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4998a(ServletResponse servletResponse) {
        this.f63199k = servletResponse;
        this.f63204p = servletResponse instanceof ServletResponseWrapper;
        mo4987g();
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: g */
    public void mo4987g() {
        synchronized (this) {
            switch (this.f63200l) {
                case 1:
                    this.f63203o = false;
                    this.f63202n = false;
                    this.f63200l = 2;
                    return;
                case 2:
                case 3:
                    return;
                case 4:
                case 5:
                case 6:
                    throw new IllegalStateException(m5820p());
                default:
                    throw new IllegalStateException("" + this.f63200l);
            }
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: h */
    public void mo4986h() {
        synchronized (this) {
            switch (this.f63200l) {
                case 1:
                    this.f63202n = true;
                    return;
                case 2:
                    this.f63202n = true;
                    this.f63200l = 3;
                    return;
                case 3:
                case 4:
                    return;
                case 5:
                    m5818r();
                    this.f63202n = true;
                    this.f63200l = 6;
                    return;
                case 6:
                    this.f63202n = true;
                    return;
                default:
                    throw new IllegalStateException(m5820p());
            }
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: e */
    public void mo4989e() {
        synchronized (this) {
            switch (this.f63200l) {
                case 1:
                    throw new IllegalStateException(m5820p());
                case 2:
                    this.f63200l = 4;
                    break;
                case 3:
                    break;
                case 4:
                    return;
                case 5:
                    this.f63200l = 4;
                    m5818r();
                    break;
                case 6:
                    return;
                default:
                    throw new IllegalStateException(m5820p());
            }
        }
    }

    @Override // org.eclipse.jetty.continuation.C20517b.AbstractC20518a
    /* renamed from: b */
    public boolean mo5816b(ServletResponse servletResponse) {
        this.f63199k = servletResponse;
        return true;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: n */
    public ServletResponse mo4980n() {
        return this.f63199k;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: d */
    void m5822d() {
        synchronized (this) {
            this.f63204p = false;
            switch (this.f63200l) {
                case 1:
                    throw new IllegalStateException(m5820p());
                case 2:
                case 3:
                    throw new IllegalStateException(m5820p());
                case 4:
                    return;
                case 5:
                    m5818r();
                    break;
                case 6:
                    break;
                default:
                    throw new IllegalStateException("" + this.f63200l);
            }
            this.f63200l = 1;
        }
    }

    @Override // org.eclipse.jetty.continuation.C20517b.AbstractC20518a
    /* renamed from: a */
    public boolean mo5817a() {
        synchronized (this) {
            int i = this.f63200l;
            if (i == 1) {
                this.f63200l = 7;
                m5824b();
                return true;
            } else if (i == 2) {
                this.f63201m = false;
                this.f63200l = 5;
                m5819q();
                if (!(this.f63200l == 5 || this.f63200l == 4)) {
                    this.f63201m = false;
                    this.f63200l = 1;
                    return false;
                }
                m5824b();
                return true;
            } else if (i == 3) {
                this.f63201m = false;
                this.f63200l = 1;
                return false;
            } else if (i == 4) {
                this.f63201m = false;
                this.f63200l = 7;
                m5824b();
                return true;
            } else {
                throw new IllegalStateException(m5820p());
            }
        }
    }

    /* renamed from: f */
    protected void m5821f() {
        synchronized (this) {
            this.f63203o = true;
        }
        m5823c();
        synchronized (this) {
            switch (this.f63200l) {
                case 1:
                    return;
                case 2:
                    this.f63203o = true;
                    this.f63200l = 3;
                    m5818r();
                    return;
                case 3:
                    return;
                case 4:
                    return;
                case 5:
                    this.f63203o = true;
                    this.f63200l = 6;
                    return;
                case 6:
                    this.f63203o = true;
                    return;
                default:
                    throw new IllegalStateException(m5820p());
            }
        }
    }

    /* renamed from: q */
    private void m5819q() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f63205q;
        long j2 = currentTimeMillis + j;
        while (this.f63205q > 0 && j > 0) {
            try {
                wait(j);
                j = j2 - System.currentTimeMillis();
            } catch (InterruptedException unused) {
            }
        }
        if (this.f63205q > 0 && j <= 0) {
            m5821f();
        }
    }

    /* renamed from: r */
    private void m5818r() {
        this.f63205q = 0L;
        notifyAll();
    }

    public String toString() {
        return m5820p();
    }

    /* renamed from: p */
    String m5820p() {
        String str;
        String sb;
        synchronized (this) {
            StringBuilder sb2 = new StringBuilder();
            if (this.f63200l == 1) {
                str = "HANDLING";
            } else if (this.f63200l == 2) {
                str = "SUSPENDING";
            } else if (this.f63200l == 5) {
                str = "SUSPENDED";
            } else if (this.f63200l == 3) {
                str = "RESUMING";
            } else if (this.f63200l == 6) {
                str = "UNSUSPENDING";
            } else if (this.f63200l == 4) {
                str = "COMPLETING";
            } else {
                str = "???" + this.f63200l;
            }
            sb2.append(str);
            sb2.append(this.f63201m ? ",initial" : "");
            sb2.append(this.f63202n ? ",resumed" : "");
            sb2.append(this.f63203o ? ",timeout" : "");
            sb = sb2.toString();
        }
        return sb;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4997a(AbstractC20519c cVar) {
        if (this.f63206r == null) {
            this.f63206r = new ArrayList<>();
        }
        this.f63206r.add(cVar);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: b */
    public Object mo4994b(String str) {
        return this.f63198j.mo3907a(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: c */
    public void mo4991c(String str) {
        this.f63198j.mo4134e(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5004a(String str, Object obj) {
        this.f63198j.mo4182a(str, obj);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: o */
    public void mo4979o() {
        if (!mo4985i()) {
            throw new IllegalStateException("!suspended");
        } else if (C20517b.f63179b) {
            throw new ContinuationThrowable();
        } else {
            throw f63190b;
        }
    }
}
