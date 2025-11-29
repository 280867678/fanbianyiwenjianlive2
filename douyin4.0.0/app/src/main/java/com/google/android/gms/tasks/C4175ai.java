package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.internal.AbstractC3067k;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.internal.C3156aa;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.ai */
/* loaded from: classes.dex */
public final class C4175ai<TResult> extends AbstractC4189k<TResult> {

    /* renamed from: a */
    private final Object f23649a = new Object();

    /* renamed from: b */
    private final C4172af<TResult> f23650b = new C4172af<>();
    @GuardedBy("mLock")

    /* renamed from: c */
    private boolean f23651c;

    /* renamed from: d */
    private volatile boolean f23652d;
    @GuardedBy("mLock")

    /* renamed from: e */
    private TResult f23653e;
    @GuardedBy("mLock")

    /* renamed from: f */
    private Exception f23654f;

    @Override // com.google.android.gms.tasks.AbstractC4189k
    /* renamed from: a */
    public final boolean mo18176a() {
        boolean z;
        synchronized (this.f23649a) {
            z = this.f23651c;
        }
        return z;
    }

    /* renamed from: com.google.android.gms.tasks.ai$a */
    /* loaded from: classes.dex */
    private static class C4176a extends LifecycleCallback {

        /* renamed from: b */
        private final List<WeakReference<AbstractC4171ae<?>>> f23655b = new ArrayList();

        /* renamed from: b */
        public static C4176a m18182b(Activity activity) {
            AbstractC3067k a = m22345a(activity);
            C4176a aVar = (C4176a) a.mo21932a("TaskOnStopCallback", C4176a.class);
            return aVar == null ? new C4176a(a) : aVar;
        }

        private C4176a(AbstractC3067k kVar) {
            super(kVar);
            this.f20942a.mo21933a("TaskOnStopCallback", this);
        }

        /* renamed from: a */
        public final <T> void m18183a(AbstractC4171ae<T> aeVar) {
            synchronized (this.f23655b) {
                this.f23655b.add(new WeakReference<>(aeVar));
            }
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        /* renamed from: d */
        public void mo18181d() {
            synchronized (this.f23655b) {
                for (WeakReference<AbstractC4171ae<?>> weakReference : this.f23655b) {
                    AbstractC4171ae<?> aeVar = weakReference.get();
                    if (aeVar != null) {
                        aeVar.mo18114a();
                    }
                }
                this.f23655b.clear();
            }
        }
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    /* renamed from: c */
    public final boolean mo18155c() {
        return this.f23652d;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    /* renamed from: b */
    public final boolean mo18158b() {
        boolean z;
        synchronized (this.f23649a) {
            z = this.f23651c && !this.f23652d && this.f23654f == null;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    /* renamed from: d */
    public final TResult mo18154d() {
        TResult tresult;
        synchronized (this.f23649a) {
            m18187g();
            m18185i();
            if (this.f23654f == null) {
                tresult = this.f23653e;
            } else {
                throw new RuntimeExecutionException(this.f23654f);
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    /* renamed from: a */
    public final <X extends Throwable> TResult mo18165a(@NonNull Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f23649a) {
            m18187g();
            m18185i();
            if (cls.isInstance(this.f23654f)) {
                throw cls.cast(this.f23654f);
            } else if (this.f23654f == null) {
                tresult = this.f23653e;
            } else {
                throw new RuntimeExecutionException(this.f23654f);
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @Nullable
    /* renamed from: e */
    public final Exception mo18153e() {
        Exception exc;
        synchronized (this.f23649a) {
            exc = this.f23654f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18167a(@NonNull AbstractC4185g<? super TResult> gVar) {
        return mo18160a(C4191m.f23662a, gVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18160a(@NonNull Executor executor, @NonNull AbstractC4185g<? super TResult> gVar) {
        this.f23650b.m18194a(new C4167aa(executor, gVar));
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18172a(@NonNull Activity activity, @NonNull AbstractC4185g<? super TResult> gVar) {
        C4167aa aaVar = new C4167aa(C4191m.f23662a, gVar);
        this.f23650b.m18194a(aaVar);
        C4176a.m18182b(activity).m18183a(aaVar);
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18168a(@NonNull AbstractC4184f fVar) {
        return mo18161a(C4191m.f23662a, fVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18161a(@NonNull Executor executor, @NonNull AbstractC4184f fVar) {
        this.f23650b.m18194a(new C4207y(executor, fVar));
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18173a(@NonNull Activity activity, @NonNull AbstractC4184f fVar) {
        C4207y yVar = new C4207y(C4191m.f23662a, fVar);
        this.f23650b.m18194a(yVar);
        C4176a.m18182b(activity).m18183a(yVar);
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18169a(@NonNull AbstractC4183e<TResult> eVar) {
        return mo18162a(C4191m.f23662a, eVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18162a(@NonNull Executor executor, @NonNull AbstractC4183e<TResult> eVar) {
        this.f23650b.m18194a(new C4205w(executor, eVar));
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18174a(@NonNull Activity activity, @NonNull AbstractC4183e<TResult> eVar) {
        C4205w wVar = new C4205w(C4191m.f23662a, eVar);
        this.f23650b.m18194a(wVar);
        C4176a.m18182b(activity).m18183a(wVar);
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC4189k<TContinuationResult> mo18171a(@NonNull AbstractC4181c<TResult, TContinuationResult> cVar) {
        return mo18164a(C4191m.f23662a, cVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC4189k<TContinuationResult> mo18164a(@NonNull Executor executor, @NonNull AbstractC4181c<TResult, TContinuationResult> cVar) {
        C4175ai aiVar = new C4175ai();
        this.f23650b.m18194a(new C4199q(executor, cVar, aiVar));
        m18184j();
        return aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: b */
    public final <TContinuationResult> AbstractC4189k<TContinuationResult> mo18157b(@NonNull AbstractC4181c<TResult, AbstractC4189k<TContinuationResult>> cVar) {
        return mo18156b(C4191m.f23662a, cVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18170a(@NonNull AbstractC4182d dVar) {
        return mo18163a(C4191m.f23662a, dVar);
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18163a(@NonNull Executor executor, @NonNull AbstractC4182d dVar) {
        this.f23650b.m18194a(new C4203u(executor, dVar));
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final AbstractC4189k<TResult> mo18175a(@NonNull Activity activity, @NonNull AbstractC4182d dVar) {
        C4203u uVar = new C4203u(C4191m.f23662a, dVar);
        this.f23650b.m18194a(uVar);
        C4176a.m18182b(activity).m18183a(uVar);
        m18184j();
        return this;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: b */
    public final <TContinuationResult> AbstractC4189k<TContinuationResult> mo18156b(@NonNull Executor executor, @NonNull AbstractC4181c<TResult, AbstractC4189k<TContinuationResult>> cVar) {
        C4175ai aiVar = new C4175ai();
        this.f23650b.m18194a(new C4201s(executor, cVar, aiVar));
        m18184j();
        return aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC4189k<TContinuationResult> mo18159a(Executor executor, AbstractC4188j<TResult, TContinuationResult> jVar) {
        C4175ai aiVar = new C4175ai();
        this.f23650b.m18194a(new C4169ac(executor, jVar, aiVar));
        m18184j();
        return aiVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4189k
    @NonNull
    /* renamed from: a */
    public final <TContinuationResult> AbstractC4189k<TContinuationResult> mo18166a(@NonNull AbstractC4188j<TResult, TContinuationResult> jVar) {
        return mo18159a(C4191m.f23662a, jVar);
    }

    /* renamed from: a */
    public final void m18191a(TResult tresult) {
        synchronized (this.f23649a) {
            m18186h();
            this.f23651c = true;
            this.f23653e = tresult;
        }
        this.f23650b.m18193a(this);
    }

    /* renamed from: b */
    public final boolean m18189b(TResult tresult) {
        synchronized (this.f23649a) {
            if (this.f23651c) {
                return false;
            }
            this.f23651c = true;
            this.f23653e = tresult;
            this.f23650b.m18193a(this);
            return true;
        }
    }

    /* renamed from: a */
    public final void m18192a(@NonNull Exception exc) {
        C3156aa.m21634a(exc, "Exception must not be null");
        synchronized (this.f23649a) {
            m18186h();
            this.f23651c = true;
            this.f23654f = exc;
        }
        this.f23650b.m18193a(this);
    }

    /* renamed from: b */
    public final boolean m18190b(@NonNull Exception exc) {
        C3156aa.m21634a(exc, "Exception must not be null");
        synchronized (this.f23649a) {
            if (this.f23651c) {
                return false;
            }
            this.f23651c = true;
            this.f23654f = exc;
            this.f23650b.m18193a(this);
            return true;
        }
    }

    /* renamed from: f */
    public final boolean m18188f() {
        synchronized (this.f23649a) {
            if (this.f23651c) {
                return false;
            }
            this.f23651c = true;
            this.f23652d = true;
            this.f23650b.m18193a(this);
            return true;
        }
    }

    @GuardedBy("mLock")
    /* renamed from: g */
    private final void m18187g() {
        C3156aa.m21630a(this.f23651c, "Task is not yet complete");
    }

    @GuardedBy("mLock")
    /* renamed from: h */
    private final void m18186h() {
        C3156aa.m21630a(!this.f23651c, "Task is already complete");
    }

    @GuardedBy("mLock")
    /* renamed from: i */
    private final void m18185i() {
        if (this.f23652d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* renamed from: j */
    private final void m18184j() {
        synchronized (this.f23649a) {
            if (this.f23651c) {
                this.f23650b.m18193a(this);
            }
        }
    }
}
