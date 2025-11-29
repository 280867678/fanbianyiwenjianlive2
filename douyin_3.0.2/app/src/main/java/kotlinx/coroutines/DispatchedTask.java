package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.CancellationException;
import kotlin.Exceptions;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.StackTraceRecovery;
import kotlinx.coroutines.internal.ThreadContext;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Dispatched.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0013J\u001f\u0010\u0014\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u001aJ\u0006\u0010\u001b\u001a\u00020\fJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u000eH ¢\u0006\u0002\b\u001dR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m3936d2 = {"Lkotlinx/coroutines/DispatchedTask;", ExifInterface.f4753er, "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", "", "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelResult", "", "state", "", "cause", "", "cancelResult$kotlinx_coroutines_core", "getExceptionalResult", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "handleFatalException$kotlinx_coroutines_core", "run", "takeState", "takeState$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.bd  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public abstract class DispatchedTask<T> extends Task {
    @JvmPlatformAnnotations

    /* renamed from: e */
    public int f31946e;

    /* renamed from: a */
    public void mo2235a(@Nullable Object obj, @NotNull Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public <T> T mo2224b(@Nullable Object obj) {
        return obj;
    }

    @Nullable
    /* renamed from: f */
    public abstract Object mo2217f();

    @NotNull
    /* renamed from: i */
    public abstract Continuation<T> mo2214i();

    public DispatchedTask(int i) {
        this.f31946e = i;
    }

    @Nullable
    /* renamed from: e */
    public final Throwable m3754e(@Nullable Object obj) {
        if (!(obj instanceof CompletedExceptionally)) {
            obj = null;
        }
        CompletedExceptionally abVar = (CompletedExceptionally) obj;
        if (abVar != null) {
            return abVar.f31873a;
        }
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        TaskContext iVar = this.f32683g;
        Job cdVar = null;
        Throwable th = null;
        try {
            Continuation<T> i = mo2214i();
            if (i != null) {
                DispatchedContinuation baVar = (DispatchedContinuation) i;
                Continuation<T> continuation = baVar.f31942d;
                CoroutineContext context = continuation.getContext();
                Object f = mo2217f();
                Object a = ThreadContext.m2420a(context, baVar.f31940b);
                Throwable e = m3754e(f);
                if (ResumeMode.m2980a(this.f31946e)) {
                    cdVar = (Job) context.get(Job.f31993b);
                }
                if (e == null && cdVar != null && !cdVar.mo2996c()) {
                    CancellationException m = cdVar.mo2993m();
                    mo2235a(f, m);
                    Result.Companion companion = Result.Companion;
                    continuation.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(m, (Continuation<?>) continuation))));
                } else if (e != null) {
                    Result.Companion companion2 = Result.Companion;
                    continuation.resumeWith(Result.m39008constructorimpl(ResultKt.createFailure(StackTraceRecovery.m2451a(e, (Continuation<?>) continuation))));
                } else {
                    T b = mo2224b(f);
                    Result.Companion companion3 = Result.Companion;
                    continuation.resumeWith(Result.m39008constructorimpl(b));
                }
                Unit unit = Unit.INSTANCE;
                ThreadContext.m2419b(context, a);
                try {
                    Result.Companion companion4 = Result.Companion;
                    DispatchedTask<T> bdVar = this;
                    iVar.mo2110b();
                    obj2 = Result.m39008constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.Companion;
                    obj2 = Result.m39008constructorimpl(ResultKt.createFailure(th2));
                }
                m3755a(th, Result.m39011exceptionOrNullimpl(obj2));
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.DispatchedContinuation<T>");
        } catch (Throwable th3) {
            try {
                Result.Companion companion6 = Result.Companion;
                DispatchedTask<T> bdVar2 = this;
                iVar.mo2110b();
                obj = Result.m39008constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion7 = Result.Companion;
                obj = Result.m39008constructorimpl(ResultKt.createFailure(th4));
            }
            m3755a(th3, Result.m39011exceptionOrNullimpl(obj));
        }
    }

    /* renamed from: a */
    public final void m3755a(@Nullable Throwable th, @Nullable Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                Exceptions.addSuppressed(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            String str = "Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers";
            if (th == null) {
                Intrinsics.throwNpe();
            }
            C5946am.m3876a(mo2214i().getContext(), new CoroutinesInternalError(str, th));
        }
    }
}
