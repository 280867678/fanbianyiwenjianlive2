package kotlin.coroutines.experimental.jvm.internal;

import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.experimental.CoroutineContext;
import kotlin.coroutines.experimental.Coroutines;
import kotlin.coroutines.experimental.intrinsics.IntrinsicsJvm;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoroutineImpl.kt */
public abstract class CoroutineImpl extends Lambda<Object> implements Coroutines<Object> {
    private final CoroutineContext _context;
    private Coroutines<Object> _facade;
    protected Coroutines<Object> completion;
    protected int label;

    /* access modifiers changed from: protected */
    public abstract Object doResume(Object obj, Throwable th);

    public CoroutineImpl(int i, Coroutines<Object> continuation) {
        super(i);
        this.completion = continuation;
        this.label = this.completion != null ? 0 : -1;
        Coroutines<Object> continuation2 = this.completion;
        this._context = continuation2 != null ? continuation2.getContext() : null;
    }

    @Override // kotlin.coroutines.experimental.Coroutines
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public final Coroutines<Object> getFacade() {
        if (this._facade == null) {
            CoroutineContext coroutineContext = this._context;
            if (coroutineContext != null) {
                this._facade = CoroutineIntrinsics.interceptContinuationIfNeeded(coroutineContext, this);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        Coroutines<Object> continuation = this._facade;
        if (continuation != null) {
            return continuation;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    @Override // kotlin.coroutines.experimental.Coroutines
    public void resume(Object obj) {
        Coroutines<Object> continuation = this.completion;
        if (continuation != null) {
            try {
                Object doResume = doResume(obj, null);
                if (doResume == IntrinsicsJvm.getCOROUTINE_SUSPENDED()) {
                    return;
                }
                if (continuation != null) {
                    continuation.resume(doResume);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.Continuation<kotlin.Any?>");
            } catch (Throwable th) {
                continuation.resumeWithException(th);
            }
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // kotlin.coroutines.experimental.Coroutines
    public void resumeWithException(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "exception");
        Coroutines<Object> continuation = this.completion;
        if (continuation != null) {
            try {
                Object doResume = doResume(null, th);
                if (doResume == IntrinsicsJvm.getCOROUTINE_SUSPENDED()) {
                    return;
                }
                if (continuation != null) {
                    continuation.resume(doResume);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.coroutines.experimental.Continuation<kotlin.Any?>");
            } catch (Throwable th2) {
                continuation.resumeWithException(th2);
            }
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }

    public Coroutines<Unit> create(Coroutines<?> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "completion");
        throw new IllegalStateException("create(Continuation) has not been overridden");
    }

    public Coroutines<Unit> create(Object obj, Coroutines<?> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "completion");
        throw new IllegalStateException("create(Any?;Continuation) has not been overridden");
    }
}
