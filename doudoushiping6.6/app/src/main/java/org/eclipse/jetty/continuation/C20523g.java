package org.eclipse.jetty.continuation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.AsyncContext;
import javax.servlet.AsyncEvent;
import javax.servlet.AsyncListener;
import javax.servlet.DispatcherType;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletResponseWrapper;

/* renamed from: org.eclipse.jetty.continuation.g */
/* loaded from: classes.dex */
public class C20523g implements AbstractC20516a {

    /* renamed from: b */
    private static final ContinuationThrowable f63220b = new ContinuationThrowable();

    /* renamed from: c */
    private final ServletRequest f63221c;

    /* renamed from: d */
    private ServletResponse f63222d;

    /* renamed from: e */
    private AsyncContext f63223e;

    /* renamed from: f */
    private List<AsyncListener> f63224f = new ArrayList();

    /* renamed from: g */
    private volatile boolean f63225g = true;

    /* renamed from: h */
    private volatile boolean f63226h = false;

    /* renamed from: i */
    private volatile boolean f63227i = false;

    /* renamed from: j */
    private volatile boolean f63228j = false;

    /* renamed from: k */
    private long f63229k = -1;

    public C20523g(ServletRequest servletRequest) {
        this.f63221c = servletRequest;
        this.f63224f.add(new AsyncListener() { // from class: org.eclipse.jetty.continuation.g.1
            @Override // javax.servlet.AsyncListener
            public void onComplete(AsyncEvent asyncEvent) throws IOException {
            }

            @Override // javax.servlet.AsyncListener
            public void onError(AsyncEvent asyncEvent) throws IOException {
            }

            @Override // javax.servlet.AsyncListener
            public void onStartAsync(AsyncEvent asyncEvent) throws IOException {
                asyncEvent.m14990a().mo5002a(this);
            }

            @Override // javax.servlet.AsyncListener
            public void onTimeout(AsyncEvent asyncEvent) throws IOException {
                C20523g.this.f63225g = false;
                asyncEvent.m14990a().mo4990d();
            }
        });
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4997a(final AbstractC20519c cVar) {
        AsyncListener asyncListener = new AsyncListener() { // from class: org.eclipse.jetty.continuation.g.2
            @Override // javax.servlet.AsyncListener
            public void onComplete(AsyncEvent asyncEvent) throws IOException {
                cVar.mo4272a(C20523g.this);
            }

            @Override // javax.servlet.AsyncListener
            public void onError(AsyncEvent asyncEvent) throws IOException {
                cVar.mo4272a(C20523g.this);
            }

            @Override // javax.servlet.AsyncListener
            public void onStartAsync(AsyncEvent asyncEvent) throws IOException {
                asyncEvent.m14990a().mo5002a(this);
            }

            @Override // javax.servlet.AsyncListener
            public void onTimeout(AsyncEvent asyncEvent) throws IOException {
                C20523g.this.f63227i = true;
                cVar.mo4271b(C20523g.this);
            }
        };
        AsyncContext asyncContext = this.f63223e;
        if (asyncContext != null) {
            asyncContext.mo5002a(asyncListener);
        } else {
            this.f63224f.add(asyncListener);
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: e */
    public void mo4989e() {
        AsyncContext asyncContext = this.f63223e;
        if (asyncContext != null) {
            asyncContext.mo4989e();
            return;
        }
        throw new IllegalStateException();
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: n */
    public ServletResponse mo4980n() {
        return this.f63222d;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: k */
    public boolean mo4983k() {
        return this.f63227i;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: l */
    public boolean mo4982l() {
        return this.f63225g && this.f63221c.mo4195A() != DispatcherType.ASYNC;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: j */
    public boolean mo4984j() {
        return this.f63226h;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: i */
    public boolean mo4985i() {
        return this.f63221c.mo4103x();
    }

    /* renamed from: a */
    public void m5815a() {
        this.f63228j = true;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: h */
    public void mo4986h() {
        AsyncContext asyncContext = this.f63223e;
        if (asyncContext != null) {
            this.f63226h = true;
            asyncContext.mo4990d();
            return;
        }
        throw new IllegalStateException();
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5008a(long j) {
        this.f63229k = j;
        AsyncContext asyncContext = this.f63223e;
        if (asyncContext != null) {
            asyncContext.mo5008a(j);
        }
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo4998a(ServletResponse servletResponse) {
        this.f63222d = servletResponse;
        this.f63228j = servletResponse instanceof ServletResponseWrapper;
        this.f63226h = false;
        this.f63227i = false;
        this.f63223e = this.f63221c.mo4105w();
        this.f63223e.mo5008a(this.f63229k);
        for (AsyncListener asyncListener : this.f63224f) {
            this.f63223e.mo5002a(asyncListener);
        }
        this.f63224f.clear();
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: g */
    public void mo4987g() {
        this.f63226h = false;
        this.f63227i = false;
        this.f63223e = this.f63221c.mo4105w();
        this.f63223e.mo5008a(this.f63229k);
        for (AsyncListener asyncListener : this.f63224f) {
            this.f63223e.mo5002a(asyncListener);
        }
        this.f63224f.clear();
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: m */
    public boolean mo4981m() {
        return this.f63228j;
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: b */
    public Object mo4994b(String str) {
        return this.f63221c.mo3907a(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: c */
    public void mo4991c(String str) {
        this.f63221c.mo4134e(str);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: a */
    public void mo5004a(String str, Object obj) {
        this.f63221c.mo4182a(str, obj);
    }

    @Override // org.eclipse.jetty.continuation.AbstractC20516a
    /* renamed from: o */
    public void mo4979o() {
        if (!mo4985i()) {
            throw new IllegalStateException("!suspended");
        } else if (C20517b.f63179b) {
            throw new ContinuationThrowable();
        } else {
            throw f63220b;
        }
    }
}
