package org.jdeferred.impl;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.jdeferred.AlwaysCallback;
import org.jdeferred.DoneCallback;
import org.jdeferred.FailCallback;
import org.jdeferred.ProgressCallback;
import org.jdeferred.Promise;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* loaded from: classes3.dex */
public abstract class AbstractPromise<D, F, P> implements Promise<D, F, P> {

    /* renamed from: a */
    public final Logger f44369a = LoggerFactory.m285a(AbstractPromise.class);

    /* renamed from: b */
    public volatile Promise.State f44370b = Promise.State.PENDING;

    /* renamed from: c */
    public final List<DoneCallback<D>> f44371c = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final List<FailCallback<F>> f44372d = new CopyOnWriteArrayList();

    /* renamed from: e */
    public final List<ProgressCallback<P>> f44373e = new CopyOnWriteArrayList();

    /* renamed from: f */
    public final List<AlwaysCallback<D, F>> f44374f = new CopyOnWriteArrayList();

    /* renamed from: g */
    public D f44375g;

    /* renamed from: h */
    public F f44376h;

    @Override // org.jdeferred.Promise
    /* renamed from: a */
    public Promise<D, F, P> mo328a(FailCallback<F> failCallback) {
        synchronized (this) {
            if (m340c()) {
                mo344a((FailCallback<FailCallback<F>>) failCallback, (FailCallback<F>) this.f44376h);
            } else {
                this.f44372d.add(failCallback);
            }
        }
        return this;
    }

    @Override // org.jdeferred.Promise
    /* renamed from: b */
    public Promise<D, F, P> mo326b(DoneCallback<D> doneCallback) {
        synchronized (this) {
            if (m338d()) {
                mo345a((DoneCallback<DoneCallback<D>>) doneCallback, (DoneCallback<D>) this.f44375g);
            } else {
                this.f44371c.add(doneCallback);
            }
        }
        return this;
    }

    /* renamed from: c */
    public void m339c(D d) {
        for (DoneCallback<D> doneCallback : this.f44371c) {
            try {
                mo345a((DoneCallback<DoneCallback<D>>) doneCallback, (DoneCallback<D>) d);
            } catch (Exception e) {
                this.f44369a.mo268a("an uncaught exception occured in a DoneCallback", e);
            }
        }
        this.f44371c.clear();
    }

    /* renamed from: d */
    public void m337d(F f) {
        for (FailCallback<F> failCallback : this.f44372d) {
            try {
                mo344a((FailCallback<FailCallback<F>>) failCallback, (FailCallback<F>) f);
            } catch (Exception e) {
                this.f44369a.mo268a("an uncaught exception occured in a FailCallback", e);
            }
        }
        this.f44372d.clear();
    }

    /* renamed from: e */
    public void m336e(P p) {
        for (ProgressCallback<P> progressCallback : this.f44373e) {
            try {
                mo343a((ProgressCallback<ProgressCallback<P>>) progressCallback, (ProgressCallback<P>) p);
            } catch (Exception e) {
                this.f44369a.mo268a("an uncaught exception occured in a ProgressCallback", e);
            }
        }
    }

    /* renamed from: c */
    public boolean m340c() {
        return this.f44370b == Promise.State.REJECTED;
    }

    /* renamed from: d */
    public boolean m338d() {
        return this.f44370b == Promise.State.RESOLVED;
    }

    /* renamed from: a */
    public void mo345a(DoneCallback<D> doneCallback, D d) {
        doneCallback.mo314a(d);
    }

    /* renamed from: b */
    public boolean m341b() {
        return this.f44370b == Promise.State.PENDING;
    }

    /* renamed from: a */
    public void mo344a(FailCallback<F> failCallback, F f) {
        failCallback.mo312a(f);
    }

    /* renamed from: a */
    public void mo343a(ProgressCallback<P> progressCallback, P p) {
        progressCallback.mo313a(p);
    }

    /* renamed from: a */
    public void m342a(Promise.State state, D d, F f) {
        for (AlwaysCallback<D, F> alwaysCallback : this.f44374f) {
            try {
                mo346a(alwaysCallback, state, d, f);
            } catch (Exception e) {
                this.f44369a.mo268a("an uncaught exception occured in a AlwaysCallback", e);
            }
        }
        this.f44374f.clear();
        synchronized (this) {
            notifyAll();
        }
    }

    /* renamed from: a */
    public void mo346a(AlwaysCallback<D, F> alwaysCallback, Promise.State state, D d, F f) {
        alwaysCallback.m358a(state, d, f);
    }

    @Override // org.jdeferred.Promise
    /* renamed from: a */
    public Promise<D, F, P> mo327a(ProgressCallback<P> progressCallback) {
        this.f44373e.add(progressCallback);
        return this;
    }

    @Override // org.jdeferred.Promise
    /* renamed from: a */
    public Promise<D, F, P> mo329a(DoneCallback<D> doneCallback) {
        return mo326b(doneCallback);
    }
}
