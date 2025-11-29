package org.eclipse.jetty.continuation;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletResponseWrapper;
import org.eclipse.jetty.continuation.C20517b;
import org.mortbay.log.Log;
import org.mortbay.log.Logger;
import org.mortbay.util.ajax.Continuation;

/* renamed from: org.eclipse.jetty.continuation.f */
/* loaded from: classes.dex */
public class C20522f implements C20517b.AbstractC20518a {

    /* renamed from: b */
    private static final Logger f63207b = Log.getLogger(C20522f.class.getName());

    /* renamed from: c */
    private static final ContinuationThrowable f63208c = new ContinuationThrowable();

    /* renamed from: d */
    private final ServletRequest f63209d;

    /* renamed from: e */
    private ServletResponse f63210e;

    /* renamed from: f */
    private final Continuation f63211f;

    /* renamed from: g */
    private Throwable f63212g;

    /* renamed from: h */
    private int f63213h;

    /* renamed from: i */
    private boolean f63214i = true;

    /* renamed from: j */
    private volatile boolean f63215j = false;

    /* renamed from: k */
    private volatile boolean f63216k = false;

    /* renamed from: l */
    private volatile boolean f63217l = false;

    /* renamed from: m */
    private boolean f63218m = false;

    /* renamed from: n */
    private List<AbstractC20519c> f63219n;

    public C20522f(ServletRequest servletRequest, Continuation continuation) {
        if (C20517b.f63178a) {
            this.f63209d = servletRequest;
            this.f63211f = continuation;
            return;
        }
        f63207b.warn("!ContinuationFilter installed", (Object) null, (Object) null);
        throw new IllegalStateException("!ContinuationFilter installed");
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4997a(AbstractC20519c cVar) {
        if (this.f63219n == null) {
            this.f63219n = new ArrayList();
        }
        this.f63219n.add(cVar);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: e */
    public void mo4989e() {
        synchronized (this) {
            if (!this.f63216k) {
                this.f63215j = true;
                if (this.f63211f.isPending()) {
                    this.f63211f.resume();
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: b */
    public Object mo4994b(String str) {
        return this.f63209d.mo3907a(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: c */
    public void mo4991c(String str) {
        this.f63209d.mo4134e(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5004a(String str, Object obj) {
        this.f63209d.mo4182a(str, obj);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: n */
    public ServletResponse mo4980n() {
        return this.f63210e;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: k */
    public boolean mo4983k() {
        return this.f63217l;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: l */
    public boolean mo4982l() {
        return this.f63214i;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: j */
    public boolean mo4984j() {
        return this.f63216k;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: i */
    public boolean mo4985i() {
        return this.f63212g != null;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: h */
    public void mo4986h() {
        synchronized (this) {
            if (!this.f63215j) {
                this.f63216k = true;
                if (this.f63211f.isPending()) {
                    this.f63211f.resume();
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5008a(long j) {
        this.f63213h = j > 2147483647L ? Integer.MAX_VALUE : (int) j;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4998a(ServletResponse servletResponse) {
        try {
            this.f63210e = servletResponse;
            this.f63218m = this.f63210e instanceof ServletResponseWrapper;
            this.f63216k = false;
            this.f63217l = false;
            this.f63215j = false;
            this.f63211f.suspend(this.f63213h);
        } catch (Throwable th) {
            this.f63212g = th;
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: g */
    public void mo4987g() {
        try {
            this.f63210e = null;
            this.f63218m = false;
            this.f63216k = false;
            this.f63217l = false;
            this.f63215j = false;
            this.f63211f.suspend(this.f63213h);
        } catch (Throwable th) {
            this.f63212g = th;
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: m */
    public boolean mo4981m() {
        return this.f63218m;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: o */
    public void mo4979o() {
        if (!mo4985i()) {
            throw new IllegalStateException("!suspended");
        } else if (C20517b.f63179b) {
            throw new ContinuationThrowable();
        } else {
            throw f63208c;
        }
    }

    @Override // org.eclipse.jetty.continuation.C20517b.AbstractC20518a
    /* renamed from: b */
    public boolean mo5816b(ServletResponse servletResponse) {
        List<AbstractC20519c> list;
        this.f63210e = servletResponse;
        this.f63217l = !this.f63211f.isResumed();
        if (this.f63214i) {
            return true;
        }
        this.f63211f.reset();
        if (this.f63217l && (list = this.f63219n) != null) {
            for (AbstractC20519c cVar : list) {
                cVar.mo4271b(this);
            }
        }
        return !this.f63215j;
    }

    @Override // org.eclipse.jetty.continuation.C20517b.AbstractC20518a
    /* renamed from: a */
    public boolean mo5817a() {
        this.f63214i = false;
        Throwable th = this.f63212g;
        this.f63212g = null;
        if (th instanceof Error) {
            throw ((Error) th);
        } else if (!(th instanceof RuntimeException)) {
            List<AbstractC20519c> list = this.f63219n;
            if (list == null) {
                return true;
            }
            for (AbstractC20519c cVar : list) {
                cVar.mo4272a(this);
            }
            return true;
        } else {
            throw ((RuntimeException) th);
        }
    }
}
