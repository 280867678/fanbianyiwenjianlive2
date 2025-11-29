package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1708j;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.StackTraceRecovery;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CancellableContinuationImpl.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005B\u001d\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0010¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010 J\u001e\u00102\u001a\u00020\u000e2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e00H\u0082\b¢\u0006\u0004\b2\u00103J8\u00109\u001a\u00020\u000e2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04j\u0002`7H\u0016¢\u0006\u0004\b9\u0010:J8\u0010<\u001a\u00020;2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04j\u0002`7H\u0002¢\u0006\u0004\b<\u0010=JB\u0010>\u001a\u00020\u000e2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04j\u0002`72\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0014¢\u0006\u0004\bA\u0010BJ:\u0010E\u001a\u00020\u000e2\u0006\u0010C\u001a\u00028\u00002!\u0010D\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04H\u0016¢\u0006\u0004\bE\u0010FJ#\u0010H\u001a\u0004\u0018\u00010G2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010IJ \u0010L\u001a\u00020\u000e2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000JH\u0016ø\u0001\u0000¢\u0006\u0004\bL\u0010\u0010J!\u0010P\u001a\u0004\u0018\u00010G2\u0006\u0010M\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\bH\u0000¢\u0006\u0004\bN\u0010OJ\u0011\u0010R\u001a\u0004\u0018\u00010\fH\u0010¢\u0006\u0004\bQ\u0010&J\u000f\u0010S\u001a\u00020@H\u0016¢\u0006\u0004\bS\u0010BJ\u000f\u0010T\u001a\u00020\u0013H\u0002¢\u0006\u0004\bT\u0010UJ#\u0010T\u001a\u0004\u0018\u00010\f2\u0006\u0010C\u001a\u00028\u00002\b\u0010V\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bT\u0010WJ\u0019\u0010X\u001a\u0004\u0018\u00010\f2\u0006\u0010M\u001a\u00020\u0011H\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0013H\u0002¢\u0006\u0004\bZ\u0010UJ\u001b\u0010\\\u001a\u00020\u000e*\u00020[2\u0006\u0010C\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\\\u0010]J\u001b\u0010^\u001a\u00020\u000e*\u00020[2\u0006\u0010M\u001a\u00020\u0011H\u0016¢\u0006\u0004\b^\u0010_R\u001e\u0010b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u001c\u0010d\u001a\u00020c8\u0016@\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0000@\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010h\u001a\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u00138V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010UR\u0016\u0010l\u001a\u00020\u00138V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010UR\u0016\u0010m\u001a\u00020\u00138V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010UR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u0010&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006r"}, m3940d2 = {"Lkotlinx/coroutines/CancellableContinuationImpl;", ExifInterface.f6164ex, "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "proposedUpdate", "", "alreadyResumedError", "(Ljava/lang/Object;)V", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "state", "cancelResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelResult", "token", "completeResume", "mode", "dispatchResume", "(I)V", "disposeParentHandle", "()V", "Lkotlinx/coroutines/Job;", "parent", "getContinuationCancellationCause", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getSuccessfulResult", "initCancellability", "installParentCancellationHandler", "Lkotlin/Function0;", "block", "invokeHandlerSafely", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "invokeOnCancellation", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancelHandler;", "makeHandler", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CancelHandler;", "multipleHandlersError", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "", "nameString", "()Ljava/lang/String;", "value", "onCancellation", "resume", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancelledContinuation;", "resumeImpl", "(Ljava/lang/Object;I)Lkotlinx/coroutines/CancelledContinuation;", "Lkotlin/Result;", C1708j.f11548c, "resumeWith", "exception", "resumeWithExceptionMode$kotlinx_coroutines_core", "(Ljava/lang/Throwable;I)Lkotlinx/coroutines/CancelledContinuation;", "resumeWithExceptionMode", "takeState$kotlinx_coroutines_core", "takeState", "toString", "tryResume", "()Z", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryResumeWithException", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "trySuspend", "Lkotlinx/coroutines/CoroutineDispatcher;", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Throwable;)V", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "isActive", "isCancelled", "isCompleted", "Lkotlinx/coroutines/DisposableHandle;", "parentHandle", "Lkotlinx/coroutines/DisposableHandle;", "getState$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
@PublishedApi
/* renamed from: kotlinx.coroutines.o  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CoroutineStackFrame, CancellableContinuation<T> {

    /* renamed from: b */
    private static final AtomicIntegerFieldUpdater f36134b = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decision");

    /* renamed from: c */
    private static final AtomicReferenceFieldUpdater f36135c = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state");
    private volatile int _decision = 0;
    private volatile Object _state = Active.f35438a;
    @NotNull

    /* renamed from: a */
    private final CoroutineContext f36136a;
    @NotNull

    /* renamed from: d */
    private final Continuation<T> f36137d;
    private volatile DisposableHandle parentHandle;

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: d */
    public /* synthetic */ void mo2218d() {
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @NotNull
    /* renamed from: h */
    protected String mo2214h() {
        return "CancellableContinuation";
    }

    @Override // kotlinx.coroutines.DispatchedTask
    @NotNull
    /* renamed from: i */
    public final Continuation<T> mo2213i() {
        return this.f36137d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CancellableContinuationImpl(@NotNull Continuation<? super T> delegate, int i) {
        super(i);
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        this.f36137d = delegate;
        this.f36136a = this.f36137d.getContext();
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.f36136a;
    }

    @Nullable
    /* renamed from: e */
    public final Object m2217e() {
        return this._state;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: a */
    public boolean mo2239a() {
        return m2217e() instanceof NotCompleted;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: b */
    public boolean mo2224b() {
        return !(m2217e() instanceof NotCompleted);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: c */
    public boolean mo2220c() {
        return m2217e() instanceof CancelledContinuation;
    }

    /* renamed from: k */
    private final void m2212k() {
        Job cdVar;
        if (!mo2224b() && (cdVar = (Job) this.f36137d.getContext().get(Job.f35511b)) != null) {
            cdVar.mo2991n();
            DisposableHandle a = Job.C7047a.m3683a(cdVar, true, false, new ChildContinuation(cdVar, this), 2, null);
            this.parentHandle = a;
            if (mo2224b()) {
                a.mo2036a();
                this.parentHandle = NonDisposableHandle.f35654a;
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.f36137d;
        if (!(continuation instanceof CoroutineStackFrame)) {
            continuation = null;
        }
        return (CoroutineStackFrame) continuation;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    @Nullable
    /* renamed from: f */
    public Object mo2216f() {
        return m2217e();
    }

    @Override // kotlinx.coroutines.DispatchedTask
    /* renamed from: a */
    public void mo2234a(@Nullable Object obj, @NotNull Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        if (obj instanceof CompletedWithCancellation) {
            try {
                ((CompletedWithCancellation) obj).f35396b.invoke(cause);
            } catch (Throwable th) {
                CoroutineContext context = getContext();
                C7013am.m3874a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th));
            }
        }
    }

    /* renamed from: a */
    private final void m2230a(Functions<Unit> function0) {
        try {
            function0.invoke();
        } catch (Throwable th) {
            CoroutineContext context = getContext();
            C7013am.m3874a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th));
        }
    }

    @NotNull
    /* renamed from: a */
    public Throwable mo2225a(@NotNull Job parent) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return parent.mo2992m();
    }

    @PublishedApi
    @Nullable
    /* renamed from: g */
    public final Object m2215g() {
        Job cdVar;
        m2212k();
        if (m2211l()) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object e = m2217e();
        if (e instanceof CompletedExceptionally) {
            throw StackTraceRecovery.m2450a(((CompletedExceptionally) e).f35391a, (Continuation<?>) this);
        } else if (this.f35464e != 1 || (cdVar = (Job) getContext().get(Job.f35511b)) == null || cdVar.mo2995c()) {
            return mo2223b(e);
        } else {
            CancellationException m = cdVar.mo2992m();
            mo2234a(e, (Throwable) m);
            throw StackTraceRecovery.m2450a(m, (Continuation<?>) this);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object obj) {
        m2236a(C7011ac.m3887a(obj), this.f35464e);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: a */
    public void mo2233a(T t, @NotNull Function1<? super Throwable, Unit> onCancellation) {
        Intrinsics.checkParameterIsNotNull(onCancellation, "onCancellation");
        CancelledContinuation a = m2236a(new CompletedWithCancellation(t, onCancellation), this.f35464e);
        if (a != null) {
            try {
                onCancellation.invoke(a.f35391a);
            } catch (Throwable th) {
                CoroutineContext context = getContext();
                C7013am.m3874a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th));
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public final CancelledContinuation m2231a(@NotNull Throwable exception, int i) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return m2236a(new CompletedExceptionally(exception, false, 2, null), i);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: a */
    public void mo2229a(@NotNull Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        Throwable th = null;
        CancelHandler lVar = null;
        while (true) {
            Object obj = this._state;
            if (obj instanceof Active) {
                if (lVar == null) {
                    lVar = m2221b(handler);
                }
                if (f36135c.compareAndSet(this, obj, lVar)) {
                    return;
                }
            } else if (obj instanceof CancelHandler) {
                m2228a(handler, obj);
            } else if (obj instanceof CancelledContinuation) {
                if (!((CancelledContinuation) obj).m3888c()) {
                    m2228a(handler, obj);
                }
                try {
                    if (!(obj instanceof CompletedExceptionally)) {
                        obj = null;
                    }
                    CompletedExceptionally abVar = (CompletedExceptionally) obj;
                    if (abVar != null) {
                        th = abVar.f35391a;
                    }
                    handler.invoke(th);
                    return;
                } catch (Throwable th2) {
                    C7013am.m3874a(getContext(), new CompletionHandlerException("Exception in cancellation handler for " + this, th2));
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private final void m2228a(Function1<? super Throwable, Unit> function1, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + function1 + ", already has " + obj).toString());
    }

    /* renamed from: b */
    private final CancelHandler m2221b(Function1<? super Throwable, Unit> function1) {
        return function1 instanceof CancelHandler ? (CancelHandler) function1 : new InvokeOnCancel(function1);
    }

    /* renamed from: a */
    private final void m2238a(int i) {
        if (!m2210m()) {
            Dispatched.m3762a(this, i);
        }
    }

    /* renamed from: c */
    private final void m2219c(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    /* renamed from: n */
    private final void m2209n() {
        DisposableHandle biVar = this.parentHandle;
        if (biVar != null) {
            biVar.mo2036a();
            this.parentHandle = NonDisposableHandle.f35654a;
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: a */
    public void mo2237a(@NotNull Object token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        m2238a(this.f35464e);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: a */
    public void mo2227a(@NotNull CoroutineDispatcher resumeUndispatched, T t) {
        Intrinsics.checkParameterIsNotNull(resumeUndispatched, "$this$resumeUndispatched");
        Continuation<T> continuation = this.f36137d;
        CoroutineDispatcher akVar = null;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation = null;
        }
        DispatchedContinuation baVar = (DispatchedContinuation) continuation;
        if (baVar != null) {
            akVar = baVar.f35459c;
        }
        m2236a(t, akVar == resumeUndispatched ? 3 : this.f35464e);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: a */
    public void mo2226a(@NotNull CoroutineDispatcher resumeUndispatchedWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeUndispatchedWithException, "$this$resumeUndispatchedWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Continuation<T> continuation = this.f36137d;
        CoroutineDispatcher akVar = null;
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation = null;
        }
        DispatchedContinuation baVar = (DispatchedContinuation) continuation;
        CompletedExceptionally abVar = new CompletedExceptionally(exception, false, 2, null);
        if (baVar != null) {
            akVar = baVar.f35459c;
        }
        m2236a(abVar, akVar == resumeUndispatchedWithException ? 3 : this.f35464e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.DispatchedTask
    /* renamed from: b */
    public <T> T mo2223b(@Nullable Object obj) {
        return obj instanceof CompletedIdempotentResult ? (T) ((CompletedIdempotentResult) obj).f35393b : obj instanceof CompletedWithCancellation ? (T) ((CompletedWithCancellation) obj).f35395a : obj;
    }

    @NotNull
    public String toString() {
        return mo2214h() + '(' + DebugStrings.m3830a((Continuation<?>) this.f36137d) + "){" + m2217e() + "}@" + DebugStrings.m3831a((Object) this);
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    /* renamed from: b */
    public boolean mo2222b(@Nullable Throwable th) {
        Object obj;
        boolean z;
        do {
            obj = this._state;
            if (!(obj instanceof NotCompleted)) {
                return false;
            }
            z = obj instanceof CancelHandler;
        } while (!f36135c.compareAndSet(this, obj, new CancelledContinuation(this, th, z)));
        if (z) {
            try {
                ((CancelHandler) obj).mo2049a(th);
            } catch (Throwable th2) {
                CoroutineContext context = getContext();
                C7013am.m3874a(context, new CompletionHandlerException("Exception in cancellation handler for " + this, th2));
            }
        }
        m2209n();
        m2238a(0);
        return true;
    }

    /* renamed from: l */
    private final boolean m2211l() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f36134b.compareAndSet(this, 0, 1));
        return true;
    }

    /* renamed from: m */
    private final boolean m2210m() {
        do {
            switch (this._decision) {
                case 0:
                    break;
                case 1:
                    return false;
                default:
                    throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f36134b.compareAndSet(this, 0, 2));
        return true;
    }

    /* renamed from: a */
    private final CancelledContinuation m2236a(Object obj, int i) {
        while (true) {
            Object obj2 = this._state;
            if (!(obj2 instanceof NotCompleted)) {
                if (obj2 instanceof CancelledContinuation) {
                    CancelledContinuation rVar = (CancelledContinuation) obj2;
                    if (rVar.m2199a()) {
                        return rVar;
                    }
                }
                m2219c(obj);
            } else if (f36135c.compareAndSet(this, obj2, obj)) {
                m2209n();
                m2238a(i);
                return null;
            }
        }
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    @Nullable
    /* renamed from: a */
    public Object mo2235a(T t, @Nullable Object obj) {
        Object obj2;
        do {
            obj2 = this._state;
            if (!(obj2 instanceof NotCompleted)) {
                if (!(obj2 instanceof CompletedIdempotentResult)) {
                    return null;
                }
                CompletedIdempotentResult adVar = (CompletedIdempotentResult) obj2;
                if (adVar.f35392a != obj) {
                    return null;
                }
                if (C7025as.m3837a()) {
                    if (!(adVar.f35393b == t)) {
                        throw new AssertionError();
                    }
                }
                return adVar.f35394c;
            }
        } while (!f36135c.compareAndSet(this, obj2, obj == null ? t : new CompletedIdempotentResult(obj, t, (NotCompleted) obj2)));
        m2209n();
        return obj2;
    }

    @Override // kotlinx.coroutines.CancellableContinuation
    @Nullable
    /* renamed from: a */
    public Object mo2232a(@NotNull Throwable exception) {
        Object obj;
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        do {
            obj = this._state;
            if (!(obj instanceof NotCompleted)) {
                return null;
            }
        } while (!f36135c.compareAndSet(this, obj, new CompletedExceptionally(exception, false, 2, null)));
        m2209n();
        return obj;
    }
}
