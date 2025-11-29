package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadContext;
import org.jetbrains.annotations.NotNull;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0000\u001a;\u0010\n\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0082\b\u001a.\u0010\u0012\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0000\u001a%\u0010\u0016\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0017\u001a\u0002H\u0006H\u0000¢\u0006\u0002\u0010\u0018\u001a \u0010\u0019\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\u001a%\u0010\u001c\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0017\u001a\u0002H\u0006H\u0000¢\u0006\u0002\u0010\u0018\u001a \u0010\u001d\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\u001a\u0010\u0010\u001e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0007H\u0002\u001a\u0019\u0010\u001f\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0080\b\u001a'\u0010 \u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010!\u001a\u00020\"2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0082\b\u001a\u0012\u0010#\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00050\fH\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003¨\u0006$"}, m3940d2 = {"UNDEFINED", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED$annotations", "()V", "dispatch", "", ExifInterface.f6164ex, "Lkotlinx/coroutines/DispatchedTask;", "mode", "", "executeUnconfined", "", "Lkotlinx/coroutines/DispatchedContinuation;", "contState", "", "doYield", "block", "Lkotlin/Function0;", "resume", "delegate", "Lkotlin/coroutines/Continuation;", "useMode", "resumeCancellable", "value", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "resumeCancellableWithException", "exception", "", "resumeDirect", "resumeDirectWithException", "resumeUnconfined", "resumeWithStackTrace", "runUnconfinedEventLoop", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "yieldUndispatched", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bc */
/* loaded from: classes2.dex */
public final class Dispatched {

    /* renamed from: a */
    private static final Symbol f35463a = new Symbol("UNDEFINED");

    /* renamed from: a */
    public static final /* synthetic */ Symbol m3769a() {
        return f35463a;
    }

    /* renamed from: b */
    private static /* synthetic */ void m3758b() {
    }

    /* renamed from: a */
    private static final boolean m3765a(@NotNull DispatchedContinuation<?> baVar, Object obj, int i, boolean z, Functions<Unit> function0) {
        EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
        if (z && a.m3733j()) {
            return false;
        }
        if (a.m3734i()) {
            baVar.f35457a = obj;
            baVar.f35464e = i;
            a.m3743a(baVar);
            return true;
        }
        DispatchedContinuation<?> baVar2 = baVar;
        a.m3741a(true);
        try {
            function0.invoke();
            do {
            } while (a.m3737f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                baVar2.m3753a(th, (Throwable) null);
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
        return false;
    }

    /* renamed from: a */
    private static final void m3763a(@NotNull DispatchedTask<?> bdVar) {
        EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
        if (a.m3734i()) {
            a.m3743a(bdVar);
            return;
        }
        a.m3741a(true);
        try {
            m3760a(bdVar, bdVar.mo2213i(), 3);
            do {
            } while (a.m3737f());
        } catch (Throwable th) {
            try {
                bdVar.m3753a(th, (Throwable) null);
            } finally {
                a.m3739b(true);
            }
        }
    }

    /* renamed from: b */
    public static final void m3755b(@NotNull DispatchedTask<?> bdVar, EventLoop bmVar, Functions<Unit> function0) {
        bmVar.m3741a(true);
        try {
            function0.invoke();
            do {
            } while (bmVar.m3737f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                bdVar.m3753a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                bmVar.m3739b(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        bmVar.m3739b(true);
        InlineMarker.finallyEnd(1);
    }

    /* renamed from: a */
    public static final <T> void m3768a(@NotNull Continuation<? super T> resumeCancellable, T t) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(resumeCancellable, "$this$resumeCancellable");
        if (resumeCancellable instanceof DispatchedContinuation) {
            DispatchedContinuation baVar = (DispatchedContinuation) resumeCancellable;
            if (baVar.f35459c.mo2263a(baVar.getContext())) {
                baVar.f35457a = t;
                baVar.f35464e = 1;
                baVar.f35459c.mo1970a(baVar.getContext(), baVar);
                return;
            }
            EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
            if (a.m3734i()) {
                baVar.f35457a = t;
                baVar.f35464e = 1;
                a.m3743a(baVar);
                return;
            }
            DispatchedContinuation baVar2 = baVar;
            a.m3741a(true);
            try {
                Job cdVar = (Job) baVar.getContext().get(Job.f35511b);
                if (cdVar == null || cdVar.mo2995c()) {
                    z = false;
                } else {
                    Result.Companion companion = Result.Companion;
                    baVar.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(cdVar.mo2992m())));
                    z = true;
                }
                if (!z) {
                    CoroutineContext context = baVar.getContext();
                    Object a2 = ThreadContext.m2419a(context, baVar.f35458b);
                    Continuation<T> continuation = baVar.f35460d;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m43944constructorimpl(t));
                    Unit unit = Unit.INSTANCE;
                    ThreadContext.m2418b(context, a2);
                }
                do {
                } while (a.m3737f());
            } catch (Throwable th) {
                try {
                    baVar2.m3753a(th, (Throwable) null);
                } finally {
                    a.m3739b(true);
                }
            }
            return;
        }
        Result.Companion companion3 = Result.Companion;
        resumeCancellable.resumeWith(Result.m43944constructorimpl(t));
    }

    /* renamed from: a */
    public static final <T> void m3767a(@NotNull Continuation<? super T> resumeCancellableWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeCancellableWithException, "$this$resumeCancellableWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (resumeCancellableWithException instanceof DispatchedContinuation) {
            DispatchedContinuation baVar = (DispatchedContinuation) resumeCancellableWithException;
            CoroutineContext context = baVar.f35460d.getContext();
            boolean z = false;
            CompletedExceptionally abVar = new CompletedExceptionally(exception, false, 2, null);
            if (baVar.f35459c.mo2263a(context)) {
                baVar.f35457a = new CompletedExceptionally(exception, false, 2, null);
                baVar.f35464e = 1;
                baVar.f35459c.mo1970a(context, baVar);
                return;
            }
            EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
            if (a.m3734i()) {
                baVar.f35457a = abVar;
                baVar.f35464e = 1;
                a.m3743a(baVar);
                return;
            }
            DispatchedContinuation baVar2 = baVar;
            a.m3741a(true);
            try {
                Job cdVar = (Job) baVar.getContext().get(Job.f35511b);
                if (cdVar != null && !cdVar.mo2995c()) {
                    Result.Companion companion = Result.Companion;
                    baVar.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(cdVar.mo2992m())));
                    z = true;
                }
                if (!z) {
                    CoroutineContext context2 = baVar.getContext();
                    Object a2 = ThreadContext.m2419a(context2, baVar.f35458b);
                    Continuation<T> continuation = baVar.f35460d;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(exception, (Continuation<?>) continuation))));
                    Unit unit = Unit.INSTANCE;
                    ThreadContext.m2418b(context2, a2);
                }
                do {
                } while (a.m3737f());
            } catch (Throwable th) {
                try {
                    baVar2.m3753a(th, (Throwable) null);
                } finally {
                    a.m3739b(true);
                }
            }
            return;
        }
        Result.Companion companion3 = Result.Companion;
        resumeCancellableWithException.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(exception, resumeCancellableWithException))));
    }

    /* renamed from: b */
    public static final <T> void m3757b(@NotNull Continuation<? super T> resumeDirect, T t) {
        Intrinsics.checkParameterIsNotNull(resumeDirect, "$this$resumeDirect");
        if (resumeDirect instanceof DispatchedContinuation) {
            Continuation<T> continuation = ((DispatchedContinuation) resumeDirect).f35460d;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m43944constructorimpl(t));
            return;
        }
        Result.Companion companion2 = Result.Companion;
        resumeDirect.resumeWith(Result.m43944constructorimpl(t));
    }

    /* renamed from: b */
    public static final <T> void m3756b(@NotNull Continuation<? super T> resumeDirectWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeDirectWithException, "$this$resumeDirectWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (resumeDirectWithException instanceof DispatchedContinuation) {
            Continuation<T> continuation = ((DispatchedContinuation) resumeDirectWithException).f35460d;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(exception, (Continuation<?>) continuation))));
            return;
        }
        Result.Companion companion2 = Result.Companion;
        resumeDirectWithException.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(exception, resumeDirectWithException))));
    }

    /* renamed from: a */
    public static final boolean m3766a(@NotNull DispatchedContinuation<? super Unit> yieldUndispatched) {
        Intrinsics.checkParameterIsNotNull(yieldUndispatched, "$this$yieldUndispatched");
        Unit unit = Unit.INSTANCE;
        EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
        if (a.m3733j()) {
            return false;
        }
        if (a.m3734i()) {
            yieldUndispatched.f35457a = unit;
            yieldUndispatched.f35464e = 1;
            a.m3743a(yieldUndispatched);
            return true;
        }
        DispatchedContinuation<? super Unit> baVar = yieldUndispatched;
        a.m3741a(true);
        try {
            yieldUndispatched.run();
            do {
            } while (a.m3737f());
        } catch (Throwable th) {
            try {
                baVar.m3753a(th, (Throwable) null);
            } finally {
                a.m3739b(true);
            }
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ void m3761a(DispatchedTask bdVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        m3762a(bdVar, i);
    }

    /* renamed from: a */
    public static final <T> void m3762a(@NotNull DispatchedTask<? super T> dispatch, int i) {
        Intrinsics.checkParameterIsNotNull(dispatch, "$this$dispatch");
        Continuation<? super T> i2 = dispatch.mo2213i();
        if (!ResumeMode.m2975b(i) || !(i2 instanceof DispatchedContinuation) || ResumeMode.m2979a(i) != ResumeMode.m2979a(dispatch.f35464e)) {
            m3760a(dispatch, i2, i);
            return;
        }
        CoroutineDispatcher akVar = ((DispatchedContinuation) i2).f35459c;
        CoroutineContext context = i2.getContext();
        if (akVar.mo2263a(context)) {
            akVar.mo1970a(context, dispatch);
        } else {
            m3763a(dispatch);
        }
    }

    /* renamed from: a */
    public static final <T> void m3760a(@NotNull DispatchedTask<? super T> resume, @NotNull Continuation<? super T> delegate, int i) {
        Intrinsics.checkParameterIsNotNull(resume, "$this$resume");
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Object f = resume.mo2216f();
        Throwable e = resume.m3752e(f);
        if (e != null) {
            if (!(delegate instanceof DispatchedTask)) {
                e = StackTraceRecovery.m2450a(e, delegate);
            }
            ResumeMode.m2977a((Continuation) delegate, e, i);
            return;
        }
        ResumeMode.m2978a(delegate, resume.mo2223b(f), i);
    }

    /* renamed from: c */
    public static final void m3754c(@NotNull Continuation<?> resumeWithStackTrace, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeWithStackTrace, "$this$resumeWithStackTrace");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Result.Companion companion = Result.Companion;
        resumeWithStackTrace.resumeWith(Result.m43944constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2450a(exception, resumeWithStackTrace))));
    }

    /* renamed from: a */
    static /* synthetic */ boolean m3764a(DispatchedContinuation baVar, Object obj, int i, boolean z, Functions function0, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        EventLoop a = ThreadLocalEventLoop.f35671a.m2945a();
        if (z && a.m3733j()) {
            return false;
        }
        if (a.m3734i()) {
            baVar.f35457a = obj;
            baVar.f35464e = i;
            a.m3743a(baVar);
            return true;
        }
        DispatchedContinuation baVar2 = baVar;
        a.m3741a(true);
        try {
            function0.invoke();
            do {
            } while (a.m3737f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                baVar2.m3753a(th, (Throwable) null);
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
        return false;
    }
}
