package tencent.p620t7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.d0 */
/* loaded from: classes.dex */
public final class C5410d0<TResult> extends AbstractC5415h<TResult> {

    /* renamed from: a */
    public final Object f20525a = new Object();

    /* renamed from: b */
    public final C5404a0<TResult> f20526b = new C5404a0<>();
    @GuardedBy("mLock")

    /* renamed from: c */
    public boolean f20527c;

    /* renamed from: d */
    public volatile boolean f20528d;
    @GuardedBy("mLock")

    /* renamed from: e */
    public TResult f20529e;
    @GuardedBy("mLock")

    /* renamed from: f */
    public Exception f20530f;

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: a */
    public final AbstractC5415h<TResult> mo3380a(Executor executor, AbstractC5407c cVar) {
        this.f20526b.m3387a(new C5426s(executor, cVar));
        m3381q();
        return this;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: b */
    public final AbstractC5415h<TResult> mo3379b(Executor executor, AbstractC5409d dVar) {
        this.f20526b.m3387a(new C5428u(executor, dVar));
        m3381q();
        return this;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: c */
    public final AbstractC5415h<TResult> mo3378c(Executor executor, AbstractC5411e<? super TResult> eVar) {
        this.f20526b.m3387a(new C5430w(executor, eVar));
        m3381q();
        return this;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: d */
    public final <TContinuationResult> AbstractC5415h<TContinuationResult> mo3377d(AbstractC5403a<TResult, TContinuationResult> aVar) {
        return mo3376e(C5417j.f20534a, aVar);
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: e */
    public final <TContinuationResult> AbstractC5415h<TContinuationResult> mo3376e(Executor executor, AbstractC5403a<TResult, TContinuationResult> aVar) {
        C5410d0 d0Var = new C5410d0();
        this.f20526b.m3387a(new C5422o(executor, aVar, d0Var));
        m3381q();
        return d0Var;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: f */
    public final <TContinuationResult> AbstractC5415h<TContinuationResult> mo3375f(Executor executor, AbstractC5403a<TResult, AbstractC5415h<TContinuationResult>> aVar) {
        C5410d0 d0Var = new C5410d0();
        this.f20526b.m3387a(new C5424q(executor, aVar, d0Var));
        m3381q();
        return d0Var;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: g */
    public final Exception mo3374g() {
        Exception exc;
        synchronized (this.f20525a) {
            exc = this.f20530f;
        }
        return exc;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: h */
    public final TResult mo3373h() {
        TResult tresult;
        synchronized (this.f20525a) {
            C5817h0.m2420u(this.f20527c, "Task is not yet complete");
            if (!this.f20528d) {
                Exception exc = this.f20530f;
                if (exc == null) {
                    tresult = this.f20529e;
                } else {
                    throw new C5413f(exc);
                }
            } else {
                throw new CancellationException("Task is already canceled.");
            }
        }
        return tresult;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: i */
    public final boolean mo3372i() {
        return this.f20528d;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: j */
    public final boolean mo3371j() {
        boolean z;
        synchronized (this.f20525a) {
            z = this.f20527c;
        }
        return z;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: k */
    public final boolean mo3370k() {
        boolean z;
        synchronized (this.f20525a) {
            z = false;
            if (this.f20527c && !this.f20528d && this.f20530f == null) {
                z = true;
            }
        }
        return z;
    }

    @Override // tencent.p620t7.AbstractC5415h
    /* renamed from: l */
    public final <TContinuationResult> AbstractC5415h<TContinuationResult> mo3369l(Executor executor, AbstractC5414g<TResult, TContinuationResult> gVar) {
        C5410d0 d0Var = new C5410d0();
        this.f20526b.m3387a(new C5432y(executor, gVar, d0Var));
        m3381q();
        return d0Var;
    }

    /* renamed from: m */
    public final void m3385m(Exception exc) {
        C5817h0.m2430p(exc, "Exception must not be null");
        synchronized (this.f20525a) {
            m3382p();
            this.f20527c = true;
            this.f20530f = exc;
        }
        this.f20526b.m3386b(this);
    }

    /* renamed from: n */
    public final void m3384n(TResult tresult) {
        synchronized (this.f20525a) {
            m3382p();
            this.f20527c = true;
            this.f20529e = tresult;
        }
        this.f20526b.m3386b(this);
    }

    /* renamed from: o */
    public final boolean m3383o() {
        synchronized (this.f20525a) {
            if (this.f20527c) {
                return false;
            }
            this.f20527c = true;
            this.f20528d = true;
            this.f20526b.m3386b(this);
            return true;
        }
    }

    @GuardedBy("mLock")
    /* renamed from: p */
    public final void m3382p() {
        String str;
        if (this.f20527c) {
            int i = C5405b.f20523a;
            if (mo3371j()) {
                Exception g = mo3374g();
                if (g != null) {
                    str = "failure";
                } else if (mo3370k()) {
                    String valueOf = String.valueOf(mo3373h());
                    valueOf.length();
                    str = "result ".concat(valueOf);
                } else {
                    str = mo3372i() ? "cancellation" : "unknown issue";
                }
                throw new C5405b(str.length() != 0 ? "Complete with: ".concat(str) : new String("Complete with: "), g);
            }
            throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
    }

    /* renamed from: q */
    public final void m3381q() {
        synchronized (this.f20525a) {
            if (this.f20527c) {
                this.f20526b.m3386b(this);
            }
        }
    }
}
