package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CancellableContinuationImpl.kt */
@PublishedApi
/* loaded from: classes2.dex */
public class o<T> extends d1<T> implements n<T>, CoroutineStackFrame {
    private static final AtomicIntegerFieldUpdater t0 = AtomicIntegerFieldUpdater.newUpdater(o.class, "_decision");
    private static final AtomicReferenceFieldUpdater u0 = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_state");
    private volatile int _decision = 0;
    private volatile Object _state = b.o0;
    private volatile i1 parentHandle;
    @NotNull
    private final CoroutineContext r0;
    @NotNull
    private final Continuation<T> s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull Continuation<? super T> delegate, int i) {
        super(i);
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        this.s0 = delegate;
        this.r0 = this.s0.getContext();
    }

    private final l b(Function1<? super Throwable, Unit> function1) {
        return function1 instanceof l ? (l) function1 : new a2(function1);
    }

    private final void h() {
        i1 i1Var = this.parentHandle;
        if (i1Var != null) {
            i1Var.b();
            this.parentHandle = r2.o0;
        }
    }

    private final void i() {
        d2 d2Var;
        if (!Q() && (d2Var = (d2) this.s0.getContext().get(d2.y)) != null) {
            d2Var.start();
            i1 a2 = d2.a.a(d2Var, true, false, new s(d2Var, this), 2, null);
            this.parentHandle = a2;
            if (Q()) {
                a2.b();
                this.parentHandle = r2.o0;
            }
        }
    }

    private final boolean j() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!t0.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean k() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!t0.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // kotlinx.coroutines.n
    public boolean Q() {
        return !(f() instanceof s2);
    }

    @Override // kotlinx.coroutines.n
    public /* synthetic */ void a() {
    }

    @Override // kotlinx.coroutines.d1
    public void a(@Nullable Object obj, @NotNull Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        if (obj instanceof e0) {
            try {
                ((e0) obj).f9870b.invoke(cause);
            } catch (Throwable th) {
                CoroutineContext context = getContext();
                m0.a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th));
            }
        }
    }

    @Override // kotlinx.coroutines.d1
    @NotNull
    public final Continuation<T> c() {
        return this.s0;
    }

    @Override // kotlinx.coroutines.d1
    @Nullable
    public Object d() {
        return f();
    }

    @PublishedApi
    @Nullable
    public final Object e() {
        d2 d2Var;
        Object coroutine_suspended;
        i();
        if (k()) {
            coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            return coroutine_suspended;
        }
        Object f = f();
        if (f instanceof b0) {
            throw z.c(((b0) f).f9837a, this);
        } else if (this.q0 != 1 || (d2Var = (d2) getContext().get(d2.y)) == null || d2Var.isActive()) {
            return c(f);
        } else {
            CancellationException T = d2Var.T();
            a(f, (Throwable) T);
            throw z.c(T, this);
        }
    }

    @Nullable
    public final Object f() {
        return this._state;
    }

    @NotNull
    protected String g() {
        return "CancellableContinuation";
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.s0;
        if (!(continuation instanceof CoroutineStackFrame)) {
            continuation = null;
        }
        return (CoroutineStackFrame) continuation;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.r0;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.n
    public boolean isActive() {
        return f() instanceof s2;
    }

    @Override // kotlinx.coroutines.n
    public boolean isCancelled() {
        return f() instanceof r;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object obj) {
        a(c0.a(obj), this.q0);
    }

    @NotNull
    public String toString() {
        return g() + '(' + t0.a((Continuation<?>) this.s0) + "){" + f() + "}@" + t0.b(this);
    }

    private final void d(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    @Override // kotlinx.coroutines.n
    @Nullable
    public Object b(@NotNull Throwable exception) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        do {
            obj = this._state;
            if (!(obj instanceof s2)) {
                return null;
            }
        } while (!u0.compareAndSet(this, obj, new b0(exception, false, 2, null)));
        h();
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.d1
    public <T> T c(@Nullable Object obj) {
        return obj instanceof d0 ? (T) ((d0) obj).f9866b : obj instanceof e0 ? (T) ((e0) obj).f9869a : obj;
    }

    private final void a(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CoroutineContext context = getContext();
            m0.a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th));
        }
    }

    @NotNull
    public Throwable a(@NotNull d2 parent) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return parent.T();
    }

    @Override // kotlinx.coroutines.n
    public void a(T t, @NotNull Function1<? super Throwable, Unit> onCancellation) {
        Intrinsics.checkParameterIsNotNull(onCancellation, "onCancellation");
        r a2 = a(new e0(t, onCancellation), this.q0);
        if (a2 != null) {
            try {
                onCancellation.invoke(a2.f9837a);
            } catch (Throwable th) {
                CoroutineContext context = getContext();
                m0.a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th));
            }
        }
    }

    @Nullable
    public final r a(@NotNull Throwable exception, int i) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return a(new b0(exception, false, 2, null), i);
    }

    private final void a(Function1<? super Throwable, Unit> function1, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + function1 + ", already has " + obj).toString());
    }

    private final void a(int i) {
        if (!j()) {
            c1.a(this, i);
        }
    }

    @Override // kotlinx.coroutines.n
    public void a(@NotNull Object token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        a(this.q0);
    }

    @Override // kotlinx.coroutines.n
    public void a(@NotNull k0 resumeUndispatched, T t) {
        Intrinsics.checkParameterIsNotNull(resumeUndispatched, "$this$resumeUndispatched");
        Continuation<T> continuation = this.s0;
        k0 k0Var = null;
        if (!(continuation instanceof a1)) {
            continuation = null;
        }
        a1 a1Var = (a1) continuation;
        if (a1Var != null) {
            k0Var = a1Var.u0;
        }
        a(t, k0Var == resumeUndispatched ? 3 : this.q0);
    }

    @Override // kotlinx.coroutines.n
    public void a(@NotNull k0 resumeUndispatchedWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeUndispatchedWithException, "$this$resumeUndispatchedWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Continuation<T> continuation = this.s0;
        k0 k0Var = null;
        if (!(continuation instanceof a1)) {
            continuation = null;
        }
        a1 a1Var = (a1) continuation;
        b0 b0Var = new b0(exception, false, 2, null);
        if (a1Var != null) {
            k0Var = a1Var.u0;
        }
        a(b0Var, k0Var == resumeUndispatchedWithException ? 3 : this.q0);
    }

    @Override // kotlinx.coroutines.n
    public boolean a(@Nullable Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof s2)) {
                return false;
            }
            z = obj instanceof l;
        } while (!u0.compareAndSet(this, obj, new r(this, th, z)));
        if (z) {
            try {
                ((l) obj).a(th);
            } catch (Throwable th2) {
                CoroutineContext context = getContext();
                m0.a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th2));
            }
        }
        h();
        a(0);
        return true;
    }

    @Override // kotlinx.coroutines.n
    public void a(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        Throwable th = null;
        l lVar = null;
        while (true) {
            Object obj = this._state;
            if (obj instanceof b) {
                if (lVar == null) {
                    lVar = b(handler);
                }
                if (u0.compareAndSet(this, obj, lVar)) {
                    return;
                }
            } else if (obj instanceof l) {
                a(handler, obj);
            } else if (obj instanceof r) {
                if (!((r) obj).b()) {
                    a(handler, obj);
                }
                try {
                    if (!(obj instanceof b0)) {
                        obj = null;
                    }
                    b0 b0Var = (b0) obj;
                    if (b0Var != null) {
                        th = b0Var.f9837a;
                    }
                    handler.invoke(th);
                    return;
                } catch (Throwable th2) {
                    m0.a(getContext(), new CompletionHandlerException("Exception in cancellation handler for " + this, th2));
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final r a(Object obj, int i) {
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof s2)) {
                if (obj2 instanceof r) {
                    r rVar = (r) obj2;
                    if (rVar.c()) {
                        return rVar;
                    }
                }
                d(obj);
            } else if (u0.compareAndSet(this, obj2, obj)) {
                h();
                a(i);
                return null;
            }
        }
    }

    @Override // kotlinx.coroutines.n
    @Nullable
    public Object a(T t, @Nullable Object obj) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof s2)) {
                if (!(obj2 instanceof d0)) {
                    return null;
                }
                d0 d0Var = (d0) obj2;
                if (d0Var.f9865a != obj) {
                    return null;
                }
                if (s0.a()) {
                    if (!(d0Var.f9866b == t)) {
                        throw new AssertionError();
                    }
                }
                return d0Var.f9867c;
            }
        } while (!u0.compareAndSet(this, obj2, obj == null ? t : new d0(obj, t, (s2) obj2)));
        h();
        return obj2;
    }
}
