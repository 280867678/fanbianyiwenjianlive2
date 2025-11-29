package com.huawei.hmf.tasks.p303a;

import com.huawei.hmf.tasks.AbstractC3207b;
import com.huawei.hmf.tasks.AbstractC3208c;
import com.huawei.hmf.tasks.AbstractC3209d;
import com.huawei.hmf.tasks.AbstractC3210e;
import com.huawei.hmf.tasks.C3213g;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.d */
/* loaded from: classes.dex */
public final class C3202d<TResult> extends AbstractC3210e<TResult> {

    /* renamed from: b */
    private boolean f15282b;

    /* renamed from: c */
    private volatile boolean f15283c;

    /* renamed from: d */
    private TResult f15284d;

    /* renamed from: e */
    private Exception f15285e;

    /* renamed from: a */
    private final Object f15281a = new Object();

    /* renamed from: f */
    private List<AbstractC3207b<TResult>> f15286f = new ArrayList();

    /* renamed from: a */
    private AbstractC3210e<TResult> m9439a(AbstractC3207b<TResult> bVar) {
        boolean a;
        synchronized (this.f15281a) {
            a = mo9427a();
            if (!a) {
                this.f15286f.add(bVar);
            }
        }
        if (a) {
            bVar.mo9428a(this);
        }
        return this;
    }

    /* renamed from: g */
    private void m9433g() {
        synchronized (this.f15281a) {
            for (AbstractC3207b<TResult> bVar : this.f15286f) {
                try {
                    bVar.mo9428a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f15286f = null;
        }
    }

    @Override // com.huawei.hmf.tasks.AbstractC3210e
    /* renamed from: a */
    public final AbstractC3210e<TResult> mo9426a(AbstractC3208c cVar) {
        return m9436a(C3213g.m9416a(), cVar);
    }

    @Override // com.huawei.hmf.tasks.AbstractC3210e
    /* renamed from: a */
    public final AbstractC3210e<TResult> mo9425a(AbstractC3209d<TResult> dVar) {
        return m9435a(C3213g.m9416a(), dVar);
    }

    /* renamed from: a */
    public final AbstractC3210e<TResult> m9436a(Executor executor, AbstractC3208c cVar) {
        return m9439a((AbstractC3207b) new C3198b(executor, cVar));
    }

    /* renamed from: a */
    public final AbstractC3210e<TResult> m9435a(Executor executor, AbstractC3209d<TResult> dVar) {
        return m9439a((AbstractC3207b) new C3200c(executor, dVar));
    }

    /* renamed from: a */
    public final void m9438a(Exception exc) {
        synchronized (this.f15281a) {
            if (!this.f15282b) {
                this.f15282b = true;
                this.f15285e = exc;
                this.f15281a.notifyAll();
                m9433g();
            }
        }
    }

    /* renamed from: a */
    public final void m9437a(TResult tresult) {
        synchronized (this.f15281a) {
            if (!this.f15282b) {
                this.f15282b = true;
                this.f15284d = tresult;
                this.f15281a.notifyAll();
                m9433g();
            }
        }
    }

    @Override // com.huawei.hmf.tasks.AbstractC3210e
    /* renamed from: a */
    public final boolean mo9427a() {
        boolean z;
        synchronized (this.f15281a) {
            z = this.f15282b;
        }
        return z;
    }

    @Override // com.huawei.hmf.tasks.AbstractC3210e
    /* renamed from: b */
    public final boolean mo9424b() {
        boolean z;
        synchronized (this.f15281a) {
            z = this.f15282b && !mo9423c() && this.f15285e == null;
        }
        return z;
    }

    @Override // com.huawei.hmf.tasks.AbstractC3210e
    /* renamed from: c */
    public final boolean mo9423c() {
        return this.f15283c;
    }

    @Override // com.huawei.hmf.tasks.AbstractC3210e
    /* renamed from: d */
    public final TResult mo9422d() {
        TResult tresult;
        synchronized (this.f15281a) {
            if (this.f15285e == null) {
                tresult = this.f15284d;
            } else {
                throw new RuntimeException(this.f15285e);
            }
        }
        return tresult;
    }

    @Override // com.huawei.hmf.tasks.AbstractC3210e
    /* renamed from: e */
    public final Exception mo9421e() {
        Exception exc;
        synchronized (this.f15281a) {
            exc = this.f15285e;
        }
        return exc;
    }

    /* renamed from: f */
    public final boolean m9434f() {
        synchronized (this.f15281a) {
            if (this.f15282b) {
                return false;
            }
            this.f15282b = true;
            this.f15283c = true;
            this.f15281a.notifyAll();
            m9433g();
            return true;
        }
    }
}
