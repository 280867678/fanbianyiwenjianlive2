package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job.DefaultImpls;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PublishedApi
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000z2\b\u0012\u0004\u0012\u00028\u00000{2\u00060bj\u0002`cB\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J!\u0010\u0016\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001d\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\n\u0018\u00010(j\u0004\u0018\u0001`)H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u0010\u001cJ\u001e\u00102\u001a\u00020\n2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\n00H\b¢\u0006\u0004\b2\u00103J8\u00109\u001a\u00020\n2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n04j\u0002`7H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u000fH\u0002¢\u0006\u0004\b;\u0010\u0018J8\u0010=\u001a\u00020<2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n04j\u0002`7H\u0002¢\u0006\u0004\b=\u0010>JB\u0010?\u001a\u00020\n2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n04j\u0002`72\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0014¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020\u000fH\u0001¢\u0006\u0004\bG\u0010\u0018J:\u0010J\u001a\u00020\n2\u0006\u0010H\u001a\u00028\u00002!\u0010I\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\n04H\u0016¢\u0006\u0004\bJ\u0010KJ#\u0010M\u001a\u0004\u0018\u00010L2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bM\u0010NJ \u0010Q\u001a\u00020\n2\f\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00000OH\u0016ø\u0001\u0000¢\u0006\u0004\bQ\u0010\fJ\u000f\u0010R\u001a\u00020\nH\u0002¢\u0006\u0004\bR\u0010\u001cJ\u0011\u0010T\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\bS\u0010'J\u000f\u0010U\u001a\u00020AH\u0016¢\u0006\u0004\bU\u0010CJ\u000f\u0010V\u001a\u00020\u000fH\u0002¢\u0006\u0004\bV\u0010\u0018J#\u0010V\u001a\u0004\u0018\u00010\b2\u0006\u0010H\u001a\u00028\u00002\b\u0010W\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bV\u0010XJ\u0019\u0010Z\u001a\u0004\u0018\u00010\b2\u0006\u0010Y\u001a\u00020\rH\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\\\u0010\u0018J\u001b\u0010^\u001a\u00020\n*\u00020]2\u0006\u0010H\u001a\u00028\u0000H\u0016¢\u0006\u0004\b^\u0010_J\u001b\u0010`\u001a\u00020\n*\u00020]2\u0006\u0010Y\u001a\u00020\rH\u0016¢\u0006\u0004\b`\u0010aR\u001e\u0010f\u001a\n\u0018\u00010bj\u0004\u0018\u0001`c8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\bd\u0010eR\u001c\u0010h\u001a\u00020g8\u0016@\u0016X\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000@\u0000X\u0004¢\u0006\f\n\u0004\b\u0003\u0010l\u001a\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\u000f8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u0018R\u0016\u0010p\u001a\u00020\u000f8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u0018R\u0016\u0010q\u001a\u00020\u000f8V@\u0016X\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u0018R(\u0010w\u001a\u0004\u0018\u00010r2\b\u0010H\u001a\u0004\u0018\u00010r8B@BX\u000e¢\u0006\f\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\b8@@\u0000X\u0004¢\u0006\u0006\u001a\u0004\bx\u0010'\u0002\u0004\n\u0002\b\u0019¨\u0006y"}, d2 = {"Lkotlinx/coroutines/CancellableContinuationImpl;", "T", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "proposedUpdate", "", "alreadyResumedError", "(Ljava/lang/Object;)V", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "cancelLater", "state", "cancelResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelResult", "checkCompleted", "()Z", "token", "completeResume", "detachChild$kotlinx_coroutines_core", "()V", "detachChild", "detachChildIfNonResuable", "mode", "dispatchResume", "(I)V", "Lkotlinx/coroutines/Job;", "parent", "getContinuationCancellationCause", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getSuccessfulResult", "initCancellability", "Lkotlin/Function0;", "block", "invokeHandlerSafely", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "invokeOnCancellation", "(Lkotlin/jvm/functions/Function1;)V", "isReusable", "Lkotlinx/coroutines/CancelHandler;", "makeHandler", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CancelHandler;", "multipleHandlersError", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "", "nameString", "()Ljava/lang/String;", "parentCancelled$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)V", "parentCancelled", "resetState", "value", "onCancellation", "resume", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancelledContinuation;", "resumeImpl", "(Ljava/lang/Object;I)Lkotlinx/coroutines/CancelledContinuation;", "Lkotlin/Result;", "result", "resumeWith", "setupCancellation", "takeState$kotlinx_coroutines_core", "takeState", "toString", "tryResume", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "exception", "tryResumeWithException", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "trySuspend", "Lkotlinx/coroutines/CoroutineDispatcher;", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Throwable;)V", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "isActive", "isCancelled", "isCompleted", "Lkotlinx/coroutines/DisposableHandle;", "getParentHandle", "()Lkotlinx/coroutines/DisposableHandle;", "setParentHandle", "(Lkotlinx/coroutines/DisposableHandle;)V", "parentHandle", "getState$kotlinx_coroutines_core", "kotlinx-coroutines-core", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;"}, k = 1, mv = {1, 1, 16})
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CancellableContinuation<T>, CoroutineStackFrame {
    private static final AtomicIntegerFieldUpdater _decision$FU = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decision");
    private static final AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state");
    private volatile int _decision = null;
    private volatile Object _parentHandle = null;
    private volatile Object _state = Active.INSTANCE;
    @NotNull
    private final CoroutineContext context = this.delegate.getContext();
    @NotNull
    private final Continuation<T> delegate;

    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    public /* synthetic */ void initCancellability() {
    }

    @NotNull
    protected String nameString() {
        return "CancellableContinuation";
    }

    @NotNull
    public final Continuation<T> getDelegate$kotlinx_coroutines_core() {
        return this.delegate;
    }

    public CancellableContinuationImpl(@NotNull Continuation<? super T> continuation, int i) {
        super(i);
        this.delegate = continuation;
    }

    @NotNull
    public CoroutineContext getContext() {
        return this.context;
    }

    private final DisposableHandle getParentHandle() {
        return (DisposableHandle) this._parentHandle;
    }

    private final void setParentHandle(DisposableHandle disposableHandle) {
        this._parentHandle = disposableHandle;
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        return this._state;
    }

    public boolean isActive() {
        return getState$kotlinx_coroutines_core() instanceof NotCompleted;
    }

    public boolean isCompleted() {
        return (getState$kotlinx_coroutines_core() instanceof NotCompleted) ^ 1;
    }

    public boolean isCancelled() {
        return getState$kotlinx_coroutines_core() instanceof CancelledContinuation;
    }

    private final boolean isReusable() {
        Continuation continuation = this.delegate;
        return (continuation instanceof DispatchedContinuation) && ((DispatchedContinuation) continuation).isReusable(this);
    }

    @JvmName(name = "resetState")
    public final boolean resetState() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((getParentHandle() != NonDisposableHandle.INSTANCE ? 1 : null) == null) {
                throw new AssertionError();
            }
        }
        Object obj = this._state;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (((obj instanceof NotCompleted) ^ 1) == 0) {
                throw new AssertionError();
            }
        }
        if (obj instanceof CompletedIdempotentResult) {
            detachChild$kotlinx_coroutines_core();
            return false;
        }
        this._decision = 0;
        this._state = Active.INSTANCE;
        return true;
    }

    private final void setupCancellation() {
        if (!checkCompleted() && getParentHandle() == null) {
            Job job = (Job) this.delegate.getContext().get(Job.Key);
            if (job != null) {
                job.start();
                DisposableHandle invokeOnCompletion$default = DefaultImpls.invokeOnCompletion$default(job, true, false, new ChildContinuation(job, this), 2, null);
                setParentHandle(invokeOnCompletion$default);
                if (isCompleted() && !isReusable()) {
                    invokeOnCompletion$default.dispose();
                    setParentHandle(NonDisposableHandle.INSTANCE);
                }
            }
        }
    }

    private final boolean checkCompleted() {
        boolean isCompleted = isCompleted();
        if (this.resumeMode != 0) {
            return isCompleted;
        }
        Continuation continuation = this.delegate;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation = null;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        if (dispatchedContinuation != null) {
            Throwable checkPostponedCancellation = dispatchedContinuation.checkPostponedCancellation(this);
            if (checkPostponedCancellation != null) {
                if (!isCompleted) {
                    cancel(checkPostponedCancellation);
                }
                isCompleted = true;
            }
        }
        return isCompleted;
    }

    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.delegate;
        if (!(continuation instanceof CoroutineStackFrame)) {
            continuation = null;
        }
        return (CoroutineStackFrame) continuation;
    }

    @Nullable
    public Object takeState$kotlinx_coroutines_core() {
        return getState$kotlinx_coroutines_core();
    }

    public void cancelResult$kotlinx_coroutines_core(@Nullable Object obj, @NotNull Throwable th) {
        if (obj instanceof CompletedWithCancellation) {
            try {
                ((CompletedWithCancellation) obj).onCancellation.invoke(th);
            } catch (Object obj2) {
                th = getContext();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exception in cancellation handler for ");
                stringBuilder.append(this);
                CoroutineExceptionHandlerKt.handleCoroutineException(th, new CompletionHandlerException(stringBuilder.toString(), obj2));
            }
        }
    }

    private final boolean cancelLater(Throwable th) {
        if (this.resumeMode != 0) {
            return false;
        }
        Continuation continuation = this.delegate;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation = null;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        if (dispatchedContinuation != null) {
            return dispatchedContinuation.postponeCancellation(th);
        }
        return false;
    }

    public final void parentCancelled$kotlinx_coroutines_core(@NotNull Throwable th) {
        if (!cancelLater(th)) {
            cancel(th);
            detachChildIfNonResuable();
        }
    }

    private final void invokeHandlerSafely(Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Function0<Unit> function02) {
            CoroutineContext context = getContext();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception in cancellation handler for ");
            stringBuilder.append(this);
            CoroutineExceptionHandlerKt.handleCoroutineException(context, new CompletionHandlerException(stringBuilder.toString(), function02));
        }
    }

    @NotNull
    public Throwable getContinuationCancellationCause(@NotNull Job job) {
        return job.getCancellationException();
    }

    @Nullable
    @PublishedApi
    public final Object getResult() {
        setupCancellation();
        if (trySuspend()) {
            return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            Throwable th = ((CompletedExceptionally) state$kotlinx_coroutines_core).cause;
            if (DebugKt.getRECOVER_STACK_TRACES()) {
                th = StackTraceRecoveryKt.recoverFromStackFrame(th, this);
            }
            throw th;
        }
        if (this.resumeMode == 1) {
            Job job = (Job) getContext().get(Job.Key);
            if (!(job == null || job.isActive())) {
                Throwable cancellationException = job.getCancellationException();
                cancelResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core, cancellationException);
                if (DebugKt.getRECOVER_STACK_TRACES()) {
                    cancellationException = StackTraceRecoveryKt.recoverFromStackFrame(cancellationException, this);
                }
                throw cancellationException;
            }
        }
        return getSuccessfulResult$kotlinx_coroutines_core(state$kotlinx_coroutines_core);
    }

    public void resumeWith(@NotNull Object obj) {
        resumeImpl(CompletedExceptionallyKt.toState(obj, this), this.resumeMode);
    }

    public void resume(T t, @NotNull Function1<? super Throwable, Unit> function1) {
        t = resumeImpl(new CompletedWithCancellation(t, function1), this.resumeMode);
        if (t != null) {
            try {
                function1.invoke(t.cause);
            } catch (T t2) {
                function1 = getContext();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exception in cancellation handler for ");
                stringBuilder.append(this);
                CoroutineExceptionHandlerKt.handleCoroutineException(function1, new CompletionHandlerException(stringBuilder.toString(), t2));
            }
        }
    }

    private final void multipleHandlersError(Function1<? super Throwable, Unit> function1, Object obj) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("It's prohibited to register multiple handlers, tried to register ");
        stringBuilder.append(function1);
        stringBuilder.append(", already has ");
        stringBuilder.append(obj);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    private final CancelHandler makeHandler(Function1<? super Throwable, Unit> function1) {
        return function1 instanceof CancelHandler ? (CancelHandler) function1 : new InvokeOnCancel(function1);
    }

    private final void dispatchResume(int i) {
        if (!tryResume()) {
            DispatchedTaskKt.dispatch(this, i);
        }
    }

    private final void alreadyResumedError(Object obj) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Already resumed, but proposed with update ");
        stringBuilder.append(obj);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    private final void detachChildIfNonResuable() {
        if (!isReusable()) {
            detachChild$kotlinx_coroutines_core();
        }
    }

    public final void detachChild$kotlinx_coroutines_core() {
        DisposableHandle parentHandle = getParentHandle();
        if (parentHandle != null) {
            parentHandle.dispose();
        }
        setParentHandle(NonDisposableHandle.INSTANCE);
    }

    public void completeResume(@NotNull Object obj) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((obj == CancellableContinuationImplKt.RESUME_TOKEN ? true : null) == null) {
                throw new AssertionError();
            }
        }
        dispatchResume(this.resumeMode);
    }

    public void resumeUndispatched(@NotNull CoroutineDispatcher coroutineDispatcher, T t) {
        Continuation continuation = this.delegate;
        CoroutineDispatcher coroutineDispatcher2 = null;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation = null;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        if (dispatchedContinuation != null) {
            coroutineDispatcher2 = dispatchedContinuation.dispatcher;
        }
        resumeImpl(t, coroutineDispatcher2 == coroutineDispatcher ? 2 : this.resumeMode);
    }

    public void resumeUndispatchedWithException(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Throwable th) {
        Continuation continuation = this.delegate;
        CoroutineDispatcher coroutineDispatcher2 = null;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation = null;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        int i = 2;
        CompletedExceptionally completedExceptionally = new CompletedExceptionally(th, false, 2, null);
        if (dispatchedContinuation != null) {
            coroutineDispatcher2 = dispatchedContinuation.dispatcher;
        }
        if (coroutineDispatcher2 != coroutineDispatcher) {
            i = this.resumeMode;
        }
        resumeImpl(completedExceptionally, i);
    }

    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable Object obj) {
        if (obj instanceof CompletedIdempotentResult) {
            return ((CompletedIdempotentResult) obj).result;
        }
        return obj instanceof CompletedWithCancellation ? ((CompletedWithCancellation) obj).result : obj;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(nameString());
        stringBuilder.append('(');
        stringBuilder.append(DebugStringsKt.toDebugString(this.delegate));
        stringBuilder.append("){");
        stringBuilder.append(getState$kotlinx_coroutines_core());
        stringBuilder.append("}@");
        stringBuilder.append(DebugStringsKt.getHexAddress(this));
        return stringBuilder.toString();
    }

    public boolean cancel(@Nullable Throwable th) {
        while (true) {
            boolean z;
            Object obj = this._state;
            if (obj instanceof NotCompleted) {
                z = obj instanceof CancelHandler;
                if (_state$FU.compareAndSet(this, obj, new CancelledContinuation(this, th, z))) {
                    break;
                }
            } else {
                return false;
            }
        }
        if (z) {
            try {
                ((CancelHandler) obj).invoke(th);
            } catch (Throwable th2) {
                CoroutineContext context = getContext();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exception in cancellation handler for ");
                stringBuilder.append(this);
                CoroutineExceptionHandlerKt.handleCoroutineException(context, new CompletionHandlerException(stringBuilder.toString(), th2));
            }
        }
        detachChildIfNonResuable();
        dispatchResume(0);
        return true;
    }

    private final boolean trySuspend() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!_decision$FU.compareAndSet(this, 0, 1));
        return true;
    }

    private final boolean tryResume() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!_decision$FU.compareAndSet(this, 0, 2));
        return true;
    }

    public void invokeOnCancellation(@NotNull Function1<? super Throwable, Unit> function1) {
        Object obj = null;
        Object obj2 = null;
        while (true) {
            Object obj3 = this._state;
            if (!(obj3 instanceof Active)) {
                if (!(obj3 instanceof CancelHandler)) {
                    break;
                }
                multipleHandlersError(function1, obj3);
            } else {
                if (obj2 == null) {
                    obj2 = makeHandler(function1);
                }
                if (_state$FU.compareAndSet(this, obj3, obj2)) {
                    return;
                }
            }
        }
        if (obj3 instanceof CancelledContinuation) {
            if (!((CancelledContinuation) obj3).makeHandled()) {
                multipleHandlersError(function1, obj3);
            }
            try {
                if (!(obj3 instanceof CompletedExceptionally)) {
                    obj3 = null;
                }
                CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj3;
                if (completedExceptionally != null) {
                    obj = completedExceptionally.cause;
                }
                function1.invoke(obj);
            } catch (Function1<? super Throwable, Unit> function12) {
                CoroutineContext context = getContext();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exception in cancellation handler for ");
                stringBuilder.append(this);
                CoroutineExceptionHandlerKt.handleCoroutineException(context, new CompletionHandlerException(stringBuilder.toString(), function12));
            }
        }
    }

    private final CancelledContinuation resumeImpl(Object obj, int i) {
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof NotCompleted)) {
                if (obj2 instanceof CancelledContinuation) {
                    CancelledContinuation cancelledContinuation = (CancelledContinuation) obj2;
                    if (cancelledContinuation.makeResumed()) {
                        return cancelledContinuation;
                    }
                }
                alreadyResumedError(obj);
            } else if (_state$FU.compareAndSet(this, obj2, obj)) {
                detachChildIfNonResuable();
                dispatchResume(i);
                return null;
            }
        }
    }

    @Nullable
    public Object tryResume(T t, @Nullable Object obj) {
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof NotCompleted)) {
                break;
            }
            Object obj3;
            if (obj == null) {
                obj3 = t;
            } else {
                obj3 = new CompletedIdempotentResult(obj, t);
            }
            if (_state$FU.compareAndSet(this, obj2, obj3)) {
                detachChildIfNonResuable();
                return CancellableContinuationImplKt.RESUME_TOKEN;
            }
        }
        Object obj4 = null;
        if (obj2 instanceof CompletedIdempotentResult) {
            CompletedIdempotentResult completedIdempotentResult = (CompletedIdempotentResult) obj2;
            if (completedIdempotentResult.idempotentResume == obj) {
                if (DebugKt.getASSERTIONS_ENABLED() != null) {
                    if ((completedIdempotentResult.result == t ? true : null) == null) {
                        throw new AssertionError();
                    }
                }
                obj4 = CancellableContinuationImplKt.RESUME_TOKEN;
            }
        }
        return obj4;
    }

    @Nullable
    public Object tryResumeWithException(@NotNull Throwable th) {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof NotCompleted)) {
                return null;
            }
            if (_state$FU.compareAndSet(this, obj, new CompletedExceptionally(th, false, 2, null))) {
                detachChildIfNonResuable();
                return CancellableContinuationImplKt.RESUME_TOKEN;
            }
        }
    }
}
