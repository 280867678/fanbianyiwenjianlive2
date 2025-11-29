package org.jdeferred.impl;

import org.jdeferred.Deferred;
import org.jdeferred.Promise;

/* loaded from: classes3.dex */
public class DeferredObject<D, F, P> extends AbstractPromise<D, F, P> implements Deferred<D, F, P> {
    @Override // org.jdeferred.Deferred
    /* renamed from: a */
    public Deferred<D, F, P> mo332a(D d) {
        synchronized (this) {
            if (m341b()) {
                this.f44370b = Promise.State.RESOLVED;
                this.f44375g = d;
                m339c(d);
                m342a(this.f44370b, d, null);
            } else {
                throw new IllegalStateException("Deferred object already finished, cannot resolve again");
            }
        }
        return this;
    }

    @Override // org.jdeferred.Deferred
    /* renamed from: a */
    public Promise<D, F, P> mo333a() {
        return this;
    }

    @Override // org.jdeferred.Deferred
    /* renamed from: b */
    public Deferred<D, F, P> mo331b(F f) {
        synchronized (this) {
            if (m341b()) {
                this.f44370b = Promise.State.REJECTED;
                this.f44376h = f;
                m337d(f);
                m342a(this.f44370b, null, f);
            } else {
                throw new IllegalStateException("Deferred object already finished, cannot reject again");
            }
        }
        return this;
    }

    /* renamed from: f */
    public Deferred<D, F, P> m330f(P p) {
        synchronized (this) {
            if (m341b()) {
                m336e(p);
            } else {
                throw new IllegalStateException("Deferred object already finished, cannot notify progress");
            }
        }
        return this;
    }
}
