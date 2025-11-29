package com.coloros.ocs.base.p129b;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.p128a.C4015c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: com.coloros.ocs.base.b.j */
/* loaded from: classes2.dex */
public class C4036j<TResult> extends AbstractC4032g<TResult> {
    @GuardedBy("mLock")

    /* renamed from: b */
    private TResult f11746b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private Exception f11747c;
    @GuardedBy("mLock")

    /* renamed from: e */
    private volatile boolean f11749e;

    /* renamed from: f */
    private volatile boolean f11750f;

    /* renamed from: a */
    private final Object f11745a = new Object();

    /* renamed from: d */
    private C4025ab<TResult> f11748d = new C4025ab<>();

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    /* renamed from: a */
    public boolean mo57105a() {
        boolean z;
        synchronized (this.f11745a) {
            z = this.f11749e;
        }
        return z;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    /* renamed from: c */
    public boolean mo57084c() {
        return this.f11750f;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    /* renamed from: b */
    public boolean mo57089b() {
        boolean z;
        synchronized (this.f11745a) {
            z = this.f11749e && !this.f11750f && this.f11747c == null;
        }
        return z;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    /* renamed from: d */
    public TResult mo57083d() {
        TResult tresult;
        synchronized (this.f11745a) {
            m57080g();
            m57078i();
            if (this.f11747c == null) {
                tresult = this.f11746b;
            } else {
                throw new RuntimeException(this.f11747c);
            }
        }
        return tresult;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    /* renamed from: a */
    public <X extends Throwable> TResult mo57098a(@NonNull Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f11745a) {
            m57080g();
            m57078i();
            if (cls.isInstance(this.f11747c)) {
                throw cls.cast(this.f11747c);
            } else if (this.f11747c == null) {
                tresult = this.f11746b;
            } else {
                throw new RuntimeException(this.f11747c);
            }
        }
        return tresult;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @Nullable
    /* renamed from: e */
    public Exception mo57082e() {
        Exception exc;
        synchronized (this.f11745a) {
            exc = this.f11747c;
        }
        return exc;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57100a(@NonNull AbstractC4030e<? super TResult> eVar) {
        return mo57091a(C4034i.f11742a, eVar);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57091a(@NonNull Executor executor, @NonNull AbstractC4030e<? super TResult> eVar) {
        this.f11748d.m57119a(new C4050u(executor, eVar));
        m57077j();
        return this;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57101a(@NonNull AbstractC4029d dVar) {
        return mo57092a(C4034i.f11742a, dVar);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57092a(@NonNull Executor executor, @NonNull AbstractC4029d dVar) {
        this.f11748d.m57119a(new C4048s(executor, dVar));
        m57077j();
        return this;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57102a(@NonNull AbstractC4028c<TResult> cVar) {
        return mo57093a(C4034i.f11742a, cVar);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57093a(@NonNull Executor executor, @NonNull AbstractC4028c<TResult> cVar) {
        this.f11748d.m57119a(new C4046q(executor, cVar));
        m57077j();
        return this;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4032g<TContinuationResult> mo57104a(@NonNull AbstractC4023a<TResult, TContinuationResult> aVar) {
        return mo57095a(C4034i.f11742a, aVar);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4032g<TContinuationResult> mo57095a(@NonNull Executor executor, @NonNull AbstractC4023a<TResult, TContinuationResult> aVar) {
        C4036j jVar = new C4036j();
        this.f11748d.m57119a(new C4043n(executor, aVar, jVar));
        m57077j();
        return jVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: b */
    public <TContinuationResult> AbstractC4032g<TContinuationResult> mo57088b(@NonNull AbstractC4023a<TResult, AbstractC4032g<TContinuationResult>> aVar) {
        return mo57085b(C4034i.f11742a, aVar);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57103a(@NonNull AbstractC4027b bVar) {
        return mo57094a(C4034i.f11742a, bVar);
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public AbstractC4032g<TResult> mo57094a(@NonNull Executor executor, @NonNull AbstractC4027b bVar) {
        this.f11748d.m57119a(new C4044o(executor, bVar));
        m57077j();
        return this;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: b */
    public <TContinuationResult> AbstractC4032g<TContinuationResult> mo57085b(@NonNull Executor executor, @NonNull AbstractC4023a<TResult, AbstractC4032g<TContinuationResult>> aVar) {
        C4036j jVar = new C4036j();
        this.f11748d.m57119a(new C4043n(executor, aVar, jVar));
        m57077j();
        return jVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4032g<TContinuationResult> mo57090a(Executor executor, AbstractC4031f<TResult, TContinuationResult> fVar) {
        C4036j jVar = new C4036j();
        this.f11748d.m57119a(new C4053x(executor, fVar, jVar));
        m57077j();
        return jVar;
    }

    @Override // com.coloros.ocs.base.p129b.AbstractC4032g
    @NonNull
    /* renamed from: a */
    public <TContinuationResult> AbstractC4032g<TContinuationResult> mo57099a(@NonNull AbstractC4031f<TResult, TContinuationResult> fVar) {
        return mo57090a(C4034i.f11742a, fVar);
    }

    /* renamed from: a */
    public void m57096a(TResult tresult) {
        synchronized (this.f11745a) {
            m57079h();
            this.f11749e = true;
            this.f11746b = tresult;
        }
        this.f11748d.m57120a(this);
    }

    /* renamed from: b */
    public boolean m57086b(TResult tresult) {
        boolean z;
        synchronized (this.f11745a) {
            z = true;
            if (this.f11749e) {
                z = false;
            } else {
                this.f11749e = true;
                this.f11746b = tresult;
                this.f11748d.m57120a(this);
            }
        }
        return z;
    }

    /* renamed from: a */
    public void m57097a(@NonNull Exception exc) {
        C4015c.m57128a(exc, "Exception must not be null");
        synchronized (this.f11745a) {
            m57079h();
            this.f11749e = true;
            this.f11747c = exc;
        }
        this.f11748d.m57120a(this);
    }

    /* renamed from: b */
    public boolean m57087b(@NonNull Exception exc) {
        boolean z;
        C4015c.m57128a(exc, "Exception must not be null");
        synchronized (this.f11745a) {
            z = true;
            if (this.f11749e) {
                z = false;
            } else {
                this.f11749e = true;
                this.f11747c = exc;
                this.f11748d.m57120a(this);
            }
        }
        return z;
    }

    /* renamed from: f */
    public boolean m57081f() {
        boolean z;
        synchronized (this.f11745a) {
            z = true;
            if (this.f11749e) {
                z = false;
            } else {
                this.f11749e = true;
                this.f11750f = true;
                this.f11748d.m57120a(this);
            }
        }
        return z;
    }

    @GuardedBy("mLock")
    /* renamed from: g */
    private void m57080g() {
        synchronized (this.f11745a) {
            C4015c.m57126a(this.f11749e, "Task is not yet complete");
        }
    }

    @GuardedBy("mLock")
    /* renamed from: h */
    private void m57079h() {
        synchronized (this.f11745a) {
            C4015c.m57126a(!this.f11749e, "Task is already complete");
        }
    }

    @GuardedBy("mLock")
    /* renamed from: i */
    private void m57078i() {
        if (this.f11750f) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* renamed from: j */
    private void m57077j() {
        synchronized (this.f11745a) {
            if (this.f11749e) {
                this.f11748d.m57120a(this);
            }
        }
    }
}
