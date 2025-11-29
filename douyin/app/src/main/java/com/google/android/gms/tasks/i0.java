package com.google.android.gms.tasks;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.common.internal.a0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class i0<TResult> extends k<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Object f6724a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final f0<TResult> f6725b = new f0<>();
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private boolean f6726c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f6727d;
    @GuardedBy("mLock")
    private TResult e;
    @GuardedBy("mLock")
    private Exception f;

    /* loaded from: classes.dex */
    private static class a extends LifecycleCallback {
        private final List<WeakReference<e0<?>>> p0 = new ArrayList();

        private a(k kVar) {
            super(kVar);
            this.o0.a("TaskOnStopCallback", this);
        }

        public static a b(Activity activity) {
            k a2 = LifecycleCallback.a(activity);
            a aVar = (a) a2.a("TaskOnStopCallback", a.class);
            return aVar == null ? new a(a2) : aVar;
        }

        public final <T> void a(e0<T> e0Var) {
            synchronized (this.p0) {
                this.p0.add(new WeakReference<>(e0Var));
            }
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        public void e() {
            synchronized (this.p0) {
                for (WeakReference<e0<?>> weakReference : this.p0) {
                    e0<?> e0Var = weakReference.get();
                    if (e0Var != null) {
                        e0Var.cancel();
                    }
                }
                this.p0.clear();
            }
        }
    }

    @GuardedBy("mLock")
    private final void g() {
        a0.b(this.f6726c, "Task is not yet complete");
    }

    @GuardedBy("mLock")
    private final void h() {
        a0.b(!this.f6726c, "Task is already complete");
    }

    @GuardedBy("mLock")
    private final void i() {
        if (this.f6727d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void j() {
        synchronized (this.f6724a) {
            if (this.f6726c) {
                this.f6725b.a(this);
            }
        }
    }

    @Override // com.google.android.gms.tasks.k
    public final <X extends Throwable> TResult a(@NonNull Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f6724a) {
            g();
            i();
            if (cls.isInstance(this.f)) {
                throw cls.cast(this.f);
            } else if (this.f == null) {
                tresult = this.e;
            } else {
                throw new RuntimeExecutionException(this.f);
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.k
    public final TResult b() {
        TResult tresult;
        synchronized (this.f6724a) {
            g();
            i();
            if (this.f == null) {
                tresult = this.e;
            } else {
                throw new RuntimeExecutionException(this.f);
            }
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.k
    public final boolean c() {
        return this.f6727d;
    }

    @Override // com.google.android.gms.tasks.k
    public final boolean d() {
        boolean z;
        synchronized (this.f6724a) {
            z = this.f6726c;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.k
    public final boolean e() {
        boolean z;
        synchronized (this.f6724a) {
            z = this.f6726c && !this.f6727d && this.f == null;
        }
        return z;
    }

    public final boolean f() {
        synchronized (this.f6724a) {
            if (this.f6726c) {
                return false;
            }
            this.f6726c = true;
            this.f6727d = true;
            this.f6725b.a(this);
            return true;
        }
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final <TContinuationResult> k<TContinuationResult> b(@NonNull c<TResult, k<TContinuationResult>> cVar) {
        return b(m.f6731a, cVar);
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final <TContinuationResult> k<TContinuationResult> b(@NonNull Executor executor, @NonNull c<TResult, k<TContinuationResult>> cVar) {
        i0 i0Var = new i0();
        this.f6725b.a(new s(executor, cVar, i0Var));
        j();
        return i0Var;
    }

    @Override // com.google.android.gms.tasks.k
    @Nullable
    public final Exception a() {
        Exception exc;
        synchronized (this.f6724a) {
            exc = this.f;
        }
        return exc;
    }

    public final boolean b(TResult tresult) {
        synchronized (this.f6724a) {
            if (this.f6726c) {
                return false;
            }
            this.f6726c = true;
            this.e = tresult;
            this.f6725b.a(this);
            return true;
        }
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull g<? super TResult> gVar) {
        return a(m.f6731a, gVar);
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Executor executor, @NonNull g<? super TResult> gVar) {
        this.f6725b.a(new a0(executor, gVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Activity activity, @NonNull g<? super TResult> gVar) {
        a0 a0Var = new a0(m.f6731a, gVar);
        this.f6725b.a(a0Var);
        a.b(activity).a(a0Var);
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull f fVar) {
        return a(m.f6731a, fVar);
    }

    public final boolean b(@NonNull Exception exc) {
        a0.a(exc, "Exception must not be null");
        synchronized (this.f6724a) {
            if (this.f6726c) {
                return false;
            }
            this.f6726c = true;
            this.f = exc;
            this.f6725b.a(this);
            return true;
        }
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Executor executor, @NonNull f fVar) {
        this.f6725b.a(new y(executor, fVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Activity activity, @NonNull f fVar) {
        y yVar = new y(m.f6731a, fVar);
        this.f6725b.a(yVar);
        a.b(activity).a(yVar);
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull e<TResult> eVar) {
        return a(m.f6731a, eVar);
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Executor executor, @NonNull e<TResult> eVar) {
        this.f6725b.a(new w(executor, eVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Activity activity, @NonNull e<TResult> eVar) {
        w wVar = new w(m.f6731a, eVar);
        this.f6725b.a(wVar);
        a.b(activity).a(wVar);
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final <TContinuationResult> k<TContinuationResult> a(@NonNull c<TResult, TContinuationResult> cVar) {
        return a(m.f6731a, cVar);
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final <TContinuationResult> k<TContinuationResult> a(@NonNull Executor executor, @NonNull c<TResult, TContinuationResult> cVar) {
        i0 i0Var = new i0();
        this.f6725b.a(new q(executor, cVar, i0Var));
        j();
        return i0Var;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull d dVar) {
        return a(m.f6731a, dVar);
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Executor executor, @NonNull d dVar) {
        this.f6725b.a(new u(executor, dVar));
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final k<TResult> a(@NonNull Activity activity, @NonNull d dVar) {
        u uVar = new u(m.f6731a, dVar);
        this.f6725b.a(uVar);
        a.b(activity).a(uVar);
        j();
        return this;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final <TContinuationResult> k<TContinuationResult> a(Executor executor, j<TResult, TContinuationResult> jVar) {
        i0 i0Var = new i0();
        this.f6725b.a(new c0(executor, jVar, i0Var));
        j();
        return i0Var;
    }

    @Override // com.google.android.gms.tasks.k
    @NonNull
    public final <TContinuationResult> k<TContinuationResult> a(@NonNull j<TResult, TContinuationResult> jVar) {
        return a(m.f6731a, jVar);
    }

    public final void a(TResult tresult) {
        synchronized (this.f6724a) {
            h();
            this.f6726c = true;
            this.e = tresult;
        }
        this.f6725b.a(this);
    }

    public final void a(@NonNull Exception exc) {
        a0.a(exc, "Exception must not be null");
        synchronized (this.f6724a) {
            h();
            this.f6726c = true;
            this.f = exc;
        }
        this.f6725b.a(this);
    }
}
