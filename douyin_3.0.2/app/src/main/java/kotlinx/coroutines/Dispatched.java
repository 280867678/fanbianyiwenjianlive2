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

@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0000\u001a;\u0010\n\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0082\b\u001a.\u0010\u0012\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0000\u001a%\u0010\u0016\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0017\u001a\u0002H\u0006H\u0000¢\u0006\u0002\u0010\u0018\u001a \u0010\u0019\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\u001a%\u0010\u001c\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0017\u001a\u0002H\u0006H\u0000¢\u0006\u0002\u0010\u0018\u001a \u0010\u001d\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\u001a\u0010\u0010\u001e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0007H\u0002\u001a\u0019\u0010\u001f\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0080\b\u001a'\u0010 \u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010!\u001a\u00020\"2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0082\b\u001a\u0012\u0010#\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00050\fH\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003¨\u0006$"}, m3936d2 = {"UNDEFINED", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED$annotations", "()V", "dispatch", "", ExifInterface.f4753er, "Lkotlinx/coroutines/DispatchedTask;", "mode", "", "executeUnconfined", "", "Lkotlinx/coroutines/DispatchedContinuation;", "contState", "", "doYield", "block", "Lkotlin/Function0;", "resume", "delegate", "Lkotlin/coroutines/Continuation;", "useMode", "resumeCancellable", "value", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "resumeCancellableWithException", "exception", "", "resumeDirect", "resumeDirectWithException", "resumeUnconfined", "resumeWithStackTrace", "runUnconfinedEventLoop", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "yieldUndispatched", "kotlinx-coroutines-core"}, m3935k = 2, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bc */
/* loaded from: classes2.dex */
public final class Dispatched {

    /* renamed from: a */
    private static final Symbol f31945a = new Symbol("UNDEFINED");

    /* renamed from: a */
    public static final /* synthetic */ Symbol m3771a() {
        return f31945a;
    }

    /* renamed from: b */
    private static /* synthetic */ void m3760b() {
    }

    /* renamed from: a */
    private static final boolean m3767a(@NotNull DispatchedContinuation<?> baVar, Object obj, int i, boolean z, Functions<Unit> function0) {
        EventLoop a = ThreadLocalEventLoop.f32153a.m2946a();
        if (z && a.m3735j()) {
            return false;
        }
        if (a.m3736i()) {
            baVar.f31939a = obj;
            baVar.f31946e = i;
            a.m3745a(baVar);
            return true;
        }
        DispatchedContinuation<?> baVar2 = baVar;
        a.m3743a(true);
        try {
            function0.invoke();
            do {
            } while (a.m3739f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                baVar2.m3755a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                a.m3741b(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        a.m3741b(true);
        InlineMarker.finallyEnd(1);
        return false;
    }

    /* renamed from: a */
    private static final void m3765a(@NotNull DispatchedTask<?> bdVar) {
        EventLoop a = ThreadLocalEventLoop.f32153a.m2946a();
        if (a.m3736i()) {
            a.m3745a(bdVar);
            return;
        }
        a.m3743a(true);
        try {
            m3762a(bdVar, bdVar.mo2214i(), 3);
            do {
            } while (a.m3739f());
        } catch (Throwable th) {
            try {
                bdVar.m3755a(th, (Throwable) null);
            } finally {
                a.m3741b(true);
            }
        }
    }

    /* renamed from: b */
    public static final void m3757b(@NotNull DispatchedTask<?> bdVar, EventLoop bmVar, Functions<Unit> function0) {
        bmVar.m3743a(true);
        try {
            function0.invoke();
            do {
            } while (bmVar.m3739f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                bdVar.m3755a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                bmVar.m3741b(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        bmVar.m3741b(true);
        InlineMarker.finallyEnd(1);
    }

    /* renamed from: a */
    public static final <T> void m3770a(@NotNull Continuation<? super T> resumeCancellable, T t) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(resumeCancellable, "$this$resumeCancellable");
        if (resumeCancellable instanceof DispatchedContinuation) {
            DispatchedContinuation baVar = (DispatchedContinuation) resumeCancellable;
            if (baVar.f31941c.mo2264a(baVar.getContext())) {
                baVar.f31939a = t;
                baVar.f31946e = 1;
                baVar.f31941c.mo1971a(baVar.getContext(), baVar);
                return;
            }
            EventLoop a = ThreadLocalEventLoop.f32153a.m2946a();
            if (a.m3736i()) {
                baVar.f31939a = t;
                baVar.f31946e = 1;
                a.m3745a(baVar);
                return;
            }
            DispatchedContinuation baVar2 = baVar;
            a.m3743a(true);
            try {
                Job cdVar = (Job) baVar.getContext().get(Job.f31993b);
                if (cdVar == null || cdVar.mo2996c()) {
                    z = false;
                } else {
                    Result.Companion companion = Result.Companion;
                    baVar.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(cdVar.mo2993m())));
                    z = true;
                }
                if (!z) {
                    CoroutineContext context = baVar.getContext();
                    Object a2 = ThreadContext.m2420a(context, baVar.f31940b);
                    Continuation<T> continuation = baVar.f31942d;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m39008constructorimpl(t));
                    Unit unit = Unit.INSTANCE;
                    ThreadContext.m2419b(context, a2);
                }
                do {
                } while (a.m3739f());
            } catch (Throwable th) {
                try {
                    baVar2.m3755a(th, (Throwable) null);
                } finally {
                    a.m3741b(true);
                }
            }
            return;
        }
        Result.Companion companion3 = Result.Companion;
        resumeCancellable.resumeWith(Result.m39008constructorimpl(t));
    }

    /* renamed from: a */
    public static final <T> void m3769a(@NotNull Continuation<? super T> resumeCancellableWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeCancellableWithException, "$this$resumeCancellableWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (resumeCancellableWithException instanceof DispatchedContinuation) {
            DispatchedContinuation baVar = (DispatchedContinuation) resumeCancellableWithException;
            CoroutineContext context = baVar.f31942d.getContext();
            boolean z = false;
            CompletedExceptionally abVar = new CompletedExceptionally(exception, false, 2, null);
            if (baVar.f31941c.mo2264a(context)) {
                baVar.f31939a = new CompletedExceptionally(exception, false, 2, null);
                baVar.f31946e = 1;
                baVar.f31941c.mo1971a(context, baVar);
                return;
            }
            EventLoop a = ThreadLocalEventLoop.f32153a.m2946a();
            if (a.m3736i()) {
                baVar.f31939a = abVar;
                baVar.f31946e = 1;
                a.m3745a(baVar);
                return;
            }
            DispatchedContinuation baVar2 = baVar;
            a.m3743a(true);
            try {
                Job cdVar = (Job) baVar.getContext().get(Job.f31993b);
                if (cdVar != null && !cdVar.mo2996c()) {
                    Result.Companion companion = Result.Companion;
                    baVar.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(cdVar.mo2993m())));
                    z = true;
                }
                if (!z) {
                    CoroutineContext context2 = baVar.getContext();
                    Object a2 = ThreadContext.m2420a(context2, baVar.f31940b);
                    Continuation<T> continuation = baVar.f31942d;
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(exception, (Continuation<?>) continuation))));
                    Unit unit = Unit.INSTANCE;
                    ThreadContext.m2419b(context2, a2);
                }
                do {
                } while (a.m3739f());
            } catch (Throwable th) {
                try {
                    baVar2.m3755a(th, (Throwable) null);
                } finally {
                    a.m3741b(true);
                }
            }
            return;
        }
        Result.Companion companion3 = Result.Companion;
        resumeCancellableWithException.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(exception, resumeCancellableWithException))));
    }

    /* renamed from: b */
    public static final <T> void m3759b(@NotNull Continuation<? super T> resumeDirect, T t) {
        Intrinsics.checkParameterIsNotNull(resumeDirect, "$this$resumeDirect");
        if (resumeDirect instanceof DispatchedContinuation) {
            Continuation<T> continuation = ((DispatchedContinuation) resumeDirect).f31942d;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m39008constructorimpl(t));
            return;
        }
        Result.Companion companion2 = Result.Companion;
        resumeDirect.resumeWith(Result.m39008constructorimpl(t));
    }

    /* renamed from: b */
    public static final <T> void m3758b(@NotNull Continuation<? super T> resumeDirectWithException, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeDirectWithException, "$this$resumeDirectWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (resumeDirectWithException instanceof DispatchedContinuation) {
            Continuation<T> continuation = ((DispatchedContinuation) resumeDirectWithException).f31942d;
            Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(exception, (Continuation<?>) continuation))));
            return;
        }
        Result.Companion companion2 = Result.Companion;
        resumeDirectWithException.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(exception, resumeDirectWithException))));
    }

    /* renamed from: a */
    public static final boolean m3768a(@NotNull DispatchedContinuation<? super Unit> yieldUndispatched) {
        Intrinsics.checkParameterIsNotNull(yieldUndispatched, "$this$yieldUndispatched");
        Unit unit = Unit.INSTANCE;
        EventLoop a = ThreadLocalEventLoop.f32153a.m2946a();
        if (a.m3735j()) {
            return false;
        }
        if (a.m3736i()) {
            yieldUndispatched.f31939a = unit;
            yieldUndispatched.f31946e = 1;
            a.m3745a(yieldUndispatched);
            return true;
        }
        DispatchedContinuation<? super Unit> baVar = yieldUndispatched;
        a.m3743a(true);
        try {
            yieldUndispatched.run();
            do {
            } while (a.m3739f());
        } catch (Throwable th) {
            try {
                baVar.m3755a(th, (Throwable) null);
            } finally {
                a.m3741b(true);
            }
        }
        return false;
    }

    /* renamed from: a */
    public static /* synthetic */ void m3763a(DispatchedTask bdVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        m3764a(bdVar, i);
    }

    /* renamed from: a */
    public static final <T> void m3764a(@NotNull DispatchedTask<? super T> dispatch, int i) {
        Intrinsics.checkParameterIsNotNull(dispatch, "$this$dispatch");
        Continuation<? super T> i2 = dispatch.mo2214i();
        if (!ResumeMode.m2976b(i) || !(i2 instanceof DispatchedContinuation) || ResumeMode.m2980a(i) != ResumeMode.m2980a(dispatch.f31946e)) {
            m3762a(dispatch, i2, i);
            return;
        }
        CoroutineDispatcher akVar = ((DispatchedContinuation) i2).f31941c;
        CoroutineContext context = i2.getContext();
        if (akVar.mo2264a(context)) {
            akVar.mo1971a(context, dispatch);
        } else {
            m3765a(dispatch);
        }
    }

    /* renamed from: a */
    public static final <T> void m3762a(@NotNull DispatchedTask<? super T> resume, @NotNull Continuation<? super T> delegate, int i) {
        Intrinsics.checkParameterIsNotNull(resume, "$this$resume");
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        Object f = resume.mo2217f();
        Throwable e = resume.m3754e(f);
        if (e != null) {
            if (!(delegate instanceof DispatchedTask)) {
                e = StackTraceRecovery.m2451a(e, delegate);
            }
            ResumeMode.m2978a((Continuation) delegate, e, i);
            return;
        }
        ResumeMode.m2979a(delegate, resume.mo2224b(f), i);
    }

    /* renamed from: c */
    public static final void m3756c(@NotNull Continuation<?> resumeWithStackTrace, @NotNull Throwable exception) {
        Intrinsics.checkParameterIsNotNull(resumeWithStackTrace, "$this$resumeWithStackTrace");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Result.Companion companion = Result.Companion;
        resumeWithStackTrace.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(exception, resumeWithStackTrace))));
    }

    /* renamed from: a */
    static /* synthetic */ boolean m3766a(DispatchedContinuation baVar, Object obj, int i, boolean z, Functions function0, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        EventLoop a = ThreadLocalEventLoop.f32153a.m2946a();
        if (z && a.m3735j()) {
            return false;
        }
        if (a.m3736i()) {
            baVar.f31939a = obj;
            baVar.f31946e = i;
            a.m3745a(baVar);
            return true;
        }
        DispatchedContinuation baVar2 = baVar;
        a.m3743a(true);
        try {
            function0.invoke();
            do {
            } while (a.m3739f());
            InlineMarker.finallyStart(1);
        } catch (Throwable th) {
            try {
                baVar2.m3755a(th, (Throwable) null);
                InlineMarker.finallyStart(1);
            } catch (Throwable th2) {
                InlineMarker.finallyStart(1);
                a.m3741b(true);
                InlineMarker.finallyEnd(1);
                throw th2;
            }
        }
        a.m3741b(true);
        InlineMarker.finallyEnd(1);
        return false;
    }
}
