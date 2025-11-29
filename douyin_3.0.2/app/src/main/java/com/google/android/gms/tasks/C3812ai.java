package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.internal.AbstractC2704k;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.internal.C2793aa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.ai */
/* loaded from: classes.dex */
public final class C3812ai<TResult> extends AbstractC3826k<TResult> {

    /* renamed from: a */
    private final Object f21623a = new Object();

    /* renamed from: b */
    private final C3809af<TResult> f21624b = new C3809af<>();
    @GuardedBy("mLock")

    /* renamed from: c */
    private boolean f21625c;

    /* renamed from: d */
    private volatile boolean f21626d;
    @GuardedBy("mLock")

    /* renamed from: e */
    private TResult f21627e;
    @GuardedBy("mLock")

    /* renamed from: f */
    private Exception f21628f;

    @Override // com.google.android.gms.tasks.AbstractC3826k
    /* renamed from: a */
    public final boolean mo15591a() {
        boolean z;
        synchronized (this.f21623a) {
            z = this.f21625c;
        }
        return z;
    }

    /* renamed from: com.google.android.gms.tasks.ai$a */
    /* loaded from: classes.dex */
    private static class C3813a extends LifecycleCallback {

        /* renamed from: b */
        private final List<WeakReference<AbstractC3808ae<?>>> f21629b = new ArrayList();

        /* renamed from: b */
        public static C3813a m15597b(Activity activity) {
            AbstractC2704k a = m19760a(activity);
            C3813a aVar = (C3813a) a.mo19347a("TaskOnStopCallback", C3813a.class);
            return aVar == null ? new C3813a(a) : aVar;
        }

        private C3813a(AbstractC2704k kVar) {
            super(kVar);
            this.f18916a.mo19348a("TaskOnStopCallback", this);
        }

        /* renamed from: a */
        public final <T> void m15598a(AbstractC3808ae<T> aeVar) {
            synchronized (this.f21629b) {
                this.f21629b.add(new WeakReference<>(aeVar));
            }
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        /* renamed from: d */
        public void mo15596d() {
            synchronized (this.f21629b) {
                for (WeakReference<AbstractC3808ae<?>> weakReference : this.f21629b) {
                    AbstractC3808ae<?> aeVar = weakReference.get();
                    if (aeVar != null) {
                        aeVar.mo15529a();
                    }
                }
                this.f21629b.clear();
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    /* renamed from: c */
    public final boolean mo15570c() {
        return this.f21626d;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    /* renamed from: b */
    public final boolean mo15573b() {
        boolean z;
        synchronized (this.f21623a) {
            z = this.f21625c && !this.f21626d && this.f21628f == null;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    /* renamed from: d */
    public final TResult mo15569d() {
        TResult tresult;
        synchronized (this.f21623a) {
            m15602g();
            m15600i();
            if (this.f21628f == null) {
                tresult = this.f21627e;
            } else {
                throw new RuntimeExecutionException(this.f21628f);
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    /* renamed from: a */
    public final <X extends Throwable> TResult mo15580a(@NonNull Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f21623a) {
            m15602g();
            m15600i();
            if (cls.isInstance(this.f21628f)) {
                throw cls.cast(this.f21628f);
            } else if (this.f21628f == null) {
                tresult = this.f21627e;
            } else {
                throw new RuntimeExecutionException(this.f21628f);
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @Nullable
    /* renamed from: e */
    public final Exception mo15568e() {
        Exception exc;
        synchronized (this.f21623a) {
            exc = this.f21628f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15582a(@NonNull AbstractC3822g<? super TResult> gVar) {
        return mo15575a(C3828m.f21636a, gVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15575a(@NonNull Executor executor, @NonNull AbstractC3822g<? super TResult> gVar) {
        this.f21624b.m15609a(new C3804aa(executor, gVar));
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15587a(@NonNull Activity activity, @NonNull AbstractC3822g<? super TResult> gVar) {
        C3804aa aaVar = new C3804aa(C3828m.f21636a, gVar);
        this.f21624b.m15609a(aaVar);
        C3813a.m15597b(activity).m15598a(aaVar);
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15583a(@NonNull AbstractC3821f fVar) {
        return mo15576a(C3828m.f21636a, fVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15576a(@NonNull Executor executor, @NonNull AbstractC3821f fVar) {
        this.f21624b.m15609a(new C3844y(executor, fVar));
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15588a(@NonNull Activity activity, @NonNull AbstractC3821f fVar) {
        C3844y yVar = new C3844y(C3828m.f21636a, fVar);
        this.f21624b.m15609a(yVar);
        C3813a.m15597b(activity).m15598a(yVar);
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15584a(@NonNull AbstractC3820e<TResult> eVar) {
        return mo15577a(C3828m.f21636a, eVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15577a(@NonNull Executor executor, @NonNull AbstractC3820e<TResult> eVar) {
        this.f21624b.m15609a(new C3842w(executor, eVar));
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15589a(@NonNull Activity activity, @NonNull AbstractC3820e<TResult> eVar) {
        C3842w wVar = new C3842w(C3828m.f21636a, eVar);
        this.f21624b.m15609a(wVar);
        C3813a.m15597b(activity).m15598a(wVar);
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC3826k<TContinuationResult> mo15586a(@NonNull AbstractC3818c<TResult, TContinuationResult> cVar) {
        return mo15579a(C3828m.f21636a, cVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC3826k<TContinuationResult> mo15579a(@NonNull Executor executor, @NonNull AbstractC3818c<TResult, TContinuationResult> cVar) {
        C3812ai aiVar = new C3812ai();
        this.f21624b.m15609a(new C3836q(executor, cVar, aiVar));
        m15599j();
        return aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: b */
    public final <TContinuationResult> AbstractC3826k<TContinuationResult> mo15572b(@NonNull AbstractC3818c<TResult, AbstractC3826k<TContinuationResult>> cVar) {
        return mo15571b(C3828m.f21636a, cVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15585a(@NonNull AbstractC3819d dVar) {
        return mo15578a(C3828m.f21636a, dVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15578a(@NonNull Executor executor, @NonNull AbstractC3819d dVar) {
        this.f21624b.m15609a(new C3840u(executor, dVar));
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final AbstractC3826k<TResult> mo15590a(@NonNull Activity activity, @NonNull AbstractC3819d dVar) {
        C3840u uVar = new C3840u(C3828m.f21636a, dVar);
        this.f21624b.m15609a(uVar);
        C3813a.m15597b(activity).m15598a(uVar);
        m15599j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: b */
    public final <TContinuationResult> AbstractC3826k<TContinuationResult> mo15571b(@NonNull Executor executor, @NonNull AbstractC3818c<TResult, AbstractC3826k<TContinuationResult>> cVar) {
        C3812ai aiVar = new C3812ai();
        this.f21624b.m15609a(new C3838s(executor, cVar, aiVar));
        m15599j();
        return aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC3826k<TContinuationResult> mo15574a(Executor executor, AbstractC3825j<TResult, TContinuationResult> jVar) {
        C3812ai aiVar = new C3812ai();
        this.f21624b.m15609a(new C3806ac(executor, jVar, aiVar));
        m15599j();
        return aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3826k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC3826k<TContinuationResult> mo15581a(@NonNull AbstractC3825j<TResult, TContinuationResult> jVar) {
        return mo15574a(C3828m.f21636a, jVar);
    }

    /* renamed from: a */
    public final void m15606a(TResult tresult) {
        synchronized (this.f21623a) {
            m15601h();
            this.f21625c = true;
            this.f21627e = tresult;
        }
        this.f21624b.m15608a(this);
    }

    /* renamed from: b */
    public final boolean m15604b(TResult tresult) {
        synchronized (this.f21623a) {
            if (this.f21625c) {
                return false;
            }
            this.f21625c = true;
            this.f21627e = tresult;
            this.f21624b.m15608a(this);
            return true;
        }
    }

    /* renamed from: a */
    public final void m15607a(@NonNull Exception exc) {
        C2793aa.m19049a(exc, "Exception must not be null");
        synchronized (this.f21623a) {
            m15601h();
            this.f21625c = true;
            this.f21628f = exc;
        }
        this.f21624b.m15608a(this);
    }

    /* renamed from: b */
    public final boolean m15605b(@NonNull Exception exc) {
        C2793aa.m19049a(exc, "Exception must not be null");
        synchronized (this.f21623a) {
            if (this.f21625c) {
                return false;
            }
            this.f21625c = true;
            this.f21628f = exc;
            this.f21624b.m15608a(this);
            return true;
        }
    }

    /* renamed from: f */
    public final boolean m15603f() {
        synchronized (this.f21623a) {
            if (this.f21625c) {
                return false;
            }
            this.f21625c = true;
            this.f21626d = true;
            this.f21624b.m15608a(this);
            return true;
        }
    }

    @GuardedBy("mLock")
    /* renamed from: g */
    private final void m15602g() {
        C2793aa.m19045a(this.f21625c, "Task is not yet complete");
    }

    @GuardedBy("mLock")
    /* renamed from: h */
    private final void m15601h() {
        C2793aa.m19045a(!this.f21625c, "Task is already complete");
    }

    @GuardedBy("mLock")
    /* renamed from: i */
    private final void m15600i() {
        if (this.f21626d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* renamed from: j */
    private final void m15599j() {
        synchronized (this.f21623a) {
            if (this.f21625c) {
                this.f21624b.m15608a(this);
            }
        }
    }
}
