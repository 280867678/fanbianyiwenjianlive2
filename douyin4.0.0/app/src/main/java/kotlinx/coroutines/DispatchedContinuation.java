package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1708j;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.internal.ThreadContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Dispatched.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\tJ\u0017\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` H\u0016J\u0016\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0086\b¢\u0006\u0002\u0010\u001dJ\u0011\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0086\bJ\t\u0010%\u001a\u00020&H\u0086\bJ\u0016\u0010'\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0086\b¢\u0006\u0002\u0010\u001dJ\u0011\u0010(\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0086\bJ\u001e\u0010)\u001a\u00020\u001a2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000+H\u0016ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u000f\u0010,\u001a\u0004\u0018\u00010\u000bH\u0010¢\u0006\u0002\b-J\b\u0010.\u001a\u00020/H\u0016R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u000b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060"}, m3940d2 = {"Lkotlinx/coroutines/DispatchedContinuation;", ExifInterface.f6164ex, "Lkotlinx/coroutines/DispatchedTask;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "continuation", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)V", "_state", "", "_state$annotations", "()V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "countOrElement", "delegate", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "dispatchYield", "", "value", "dispatchYield$kotlinx_coroutines_core", "(Ljava/lang/Object;)V", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "resumeCancellable", "resumeCancellableWithException", "exception", "", "resumeCancelled", "", "resumeUndispatched", "resumeUndispatchedWithException", "resumeWith", C1708j.f11548c, "Lkotlin/Result;", "takeState", "takeState$kotlinx_coroutines_core", "toString", "", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.ba  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class DispatchedContinuation<T> extends DispatchedTask<T> implements Continuation<T>, CoroutineStackFrame {
    @JvmPlatformAnnotations
    @Nullable

    /* renamed from: a */
    public Object f35457a = Dispatched.m3769a();
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: b */
    public final Object f35458b;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: c */
    public final CoroutineDispatcher f35459c;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: d */
    public final Continuation<T> f35460d;
    @Nullable

    /* renamed from: h */
    private final CoroutineStackFrame f35461h;

    /* renamed from: a */
    public static /* synthetic */ void m3779a() {
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    public CoroutineContext getContext() {
        return this.f35460d.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DispatchedContinuation(@NotNull CoroutineDispatcher dispatcher, @NotNull Continuation<? super T> continuation) {
        super(0);
        Intrinsics.checkParameterIsNotNull(dispatcher, "dispatcher");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        this.f35459c = dispatcher;
        this.f35460d = continuation;
        Continuation<T> continuation2 = this.f35460d;
        this.f35461h = (CoroutineStackFrame) (!(continuation2 instanceof CoroutineStackFrame) ? null : continuation2);
        this.f35458b = ThreadContext.m2420a(getContext());
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    @Nullable
    public CoroutineStackFrame getCallerFrame() {
        return this.f35461h;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    @Nullable
    /* renamed from: f */
    public Object mo2216f() {
        Object obj = this.f35457a;
        if (C7025as.m3837a()) {
            if (!(obj != Dispatched.m3769a())) {
                throw new AssertionError();
            }
        }
        this.f35457a = Dispatched.m3769a();
        return obj;
    }

    @Override // kotlinx.coroutines.DispatchedTask
    @NotNull
    /* renamed from: i */
    public Continuation<T> mo2213i() {
        return this;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object obj) {
        CoroutineContext context = this.f35460d.getContext();
        Object a = C7011ac.m3887a(obj);
        if (this.f35459c.mo2263a(context)) {
            this.f35457a = a;
            this.f35464e = 0;
            this.f35459c.mo1970a(context, this);
            return;
        }
        EventLoop a2 = ThreadLocalEventLoop.f35671a.m2945a();
        if (a2.m3734i()) {
            this.f35457a = a;
            this.f35464e = 0;
            a2.m3743a(this);
            return;
        }
        DispatchedContinuation<T> baVar = this;
        a2.m3741a(true);
        try {
            CoroutineContext context2 = getContext();
            Object a3 = ThreadContext.m2419a(context2, this.f35458b);
            this.f35460d.resumeWith(obj);
            Unit unit = Unit.INSTANCE;
            ThreadContext.m2418b(context2, a3);
            do {
            } while (a2.m3737f());
        } catch (Throwable th) {
            try {
                baVar.m3753a(th, (Throwable) null);
            } finally {
                a2.m3739b(true);
            }
        }
    }

    /* renamed from: a */
    public final void m3778a(T t) {
        boolean z;
        if (this.f35459c.mo2263a(getContext())) {
            this.f35457a = t;
            this.f35464e = 1;
            this.f35459c.mo1970a(getContext(), this);
            return;
        }
        EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
        if (a.m3734i()) {
            this.f35457a = t;
            this.f35464e = 1;
            a.m3743a(this);
            return;
        }
        DispatchedContinuation<T> baVar = this;
        a.m3741a(true);
        try {
            Job cdVar = (Job) getContext().get(Job.f35511b);
            if (cdVar == null || cdVar.mo2995c()) {
                z = false;
            } else {
                Result.Companion companion = Result.Companion;
                resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(cdVar.mo2992m())));
                z = true;
            }
            if (!z) {
                CoroutineContext context = getContext();
                Object a2 = ThreadContext.m2419a(context, this.f35458b);
                Continuation<T> continuation = this.f35460d;
                Result.Companion companion2 = Result.Companion;
                continuation.resumeWith(Result.m43944constructorimpl(t));
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                ThreadContext.m2418b(context, a2);
                InlineMarker.finallyEnd(1);
            }
            do {
            } while (a.m3737f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                baVar.m3753a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                a.m3739b(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        a.m3739b(true);
        InlineMarker.finallyEnd(1);
    }

    /* renamed from: a */
    public final void m3777a(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        CoroutineContext context = this.f35460d.getContext();
        boolean z = false;
        CompletedExceptionally abVar = new CompletedExceptionally(exception, false, 2, null);
        if (this.f35459c.mo2263a(context)) {
            this.f35457a = new CompletedExceptionally(exception, false, 2, null);
            this.f35464e = 1;
            this.f35459c.mo1970a(context, this);
            return;
        }
        EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
        if (a.m3734i()) {
            this.f35457a = abVar;
            this.f35464e = 1;
            a.m3743a(this);
            return;
        }
        DispatchedContinuation<T> baVar = this;
        a.m3741a(true);
        try {
            Job cdVar = (Job) getContext().get(Job.f35511b);
            if (cdVar != null && !cdVar.mo2995c()) {
                Result.Companion companion = Result.Companion;
                resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(cdVar.mo2992m())));
                z = true;
            }
            if (!z) {
                CoroutineContext context2 = getContext();
                Object a2 = ThreadContext.m2419a(context2, this.f35458b);
                Continuation<T> continuation = this.f35460d;
                Result.Companion companion2 = Result.Companion;
                continuation.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(exception, (Continuation<?>) continuation))));
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                ThreadContext.m2418b(context2, a2);
                InlineMarker.finallyEnd(1);
            }
            do {
            } while (a.m3737f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                baVar.m3753a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                a.m3739b(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        a.m3739b(true);
        InlineMarker.finallyEnd(1);
    }

    /* renamed from: b */
    public final boolean m3776b() {
        Job cdVar = (Job) getContext().get(Job.f35511b);
        if (cdVar == null || cdVar.mo2995c()) {
            return false;
        }
        Result.Companion companion = Result.Companion;
        resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(cdVar.mo2992m())));
        return true;
    }

    /* renamed from: c */
    public final void m3774c(T t) {
        CoroutineContext context = getContext();
        Object a = ThreadContext.m2419a(context, this.f35458b);
        try {
            Continuation<T> continuation = this.f35460d;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m43944constructorimpl(t));
            Unit unit = Unit.INSTANCE;
        } finally {
            InlineMarker.finallyStart(1);
            ThreadContext.m2418b(context, a);
            InlineMarker.finallyEnd(1);
        }
    }

    /* renamed from: b */
    public final void m3775b(@NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        CoroutineContext context = getContext();
        Object a = ThreadContext.m2419a(context, this.f35458b);
        try {
            Continuation<T> continuation = this.f35460d;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(exception, (Continuation<?>) continuation))));
            Unit unit = Unit.INSTANCE;
        } finally {
            InlineMarker.finallyStart(1);
            ThreadContext.m2418b(context, a);
            InlineMarker.finallyEnd(1);
        }
    }

    /* renamed from: d */
    public final void m3773d(T t) {
        CoroutineContext context = this.f35460d.getContext();
        this.f35457a = t;
        this.f35464e = 1;
        this.f35459c.mo2117b(context, this);
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.f35459c + ", " + DebugStrings.m3830a((Continuation<?>) this.f35460d) + ']';
    }
}
