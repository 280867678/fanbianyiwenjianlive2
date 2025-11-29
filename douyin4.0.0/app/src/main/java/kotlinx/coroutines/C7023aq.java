package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.p345a.Undispatched;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineScope.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b\u001a\u0006\u0010\t\u001a\u00020\u0002\u001a@\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r¢\u0006\u0002\b\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a\u001e\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u001a\u001c\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019\u001a\n\u0010\u001a\u001a\u00020\u0013*\u00020\u0002\u001a\u0015\u0010\u001b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002\"\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0000\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, m3940d2 = {"isActive", "", "Lkotlinx/coroutines/CoroutineScope;", "isActive$annotations", "(Lkotlinx/coroutines/CoroutineScope;)V", "(Lkotlinx/coroutines/CoroutineScope;)Z", "CoroutineScope", "context", "Lkotlin/coroutines/CoroutineContext;", "MainScope", "coroutineScope", "R", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "message", "", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "ensureActive", "plus", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.aq */
/* loaded from: classes2.dex */
public final class C7023aq {
    /* renamed from: a */
    public static /* synthetic */ void m3845a(CoroutineScope apVar) {
    }

    @NotNull
    /* renamed from: a */
    public static final CoroutineScope m3840a(@NotNull CoroutineScope plus, @NotNull CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(plus, "$this$plus");
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new ContextScope(plus.af_().plus(context));
    }

    @NotNull
    /* renamed from: a */
    public static final CoroutineScope m3848a() {
        return new ContextScope(Supervisor.m2958a(null, 1, null).plus(Dispatchers.m3748d()));
    }

    /* renamed from: b */
    public static final boolean m3839b(@NotNull CoroutineScope isActive) {
        Intrinsics.checkParameterIsNotNull(isActive, "$this$isActive");
        Job cdVar = (Job) isActive.af_().get(Job.f35511b);
        if (cdVar != null) {
            return cdVar.mo2995c();
        }
        return true;
    }

    @Nullable
    /* renamed from: a */
    public static final <R> Object m3846a(@NotNull Function2<? super CoroutineScope, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        ScopeCoroutine wVar = new ScopeCoroutine(continuation.getContext(), continuation);
        Object a = Undispatched.m3900a((AbstractCoroutine) wVar, wVar, (Function2<? super ScopeCoroutine, ? super Continuation<? super T>, ? extends Object>) function2);
        if (a == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return a;
    }

    @NotNull
    /* renamed from: a */
    public static final CoroutineScope m3847a(@NotNull CoroutineContext context) {
        CompletableJob a;
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (context.get(Job.f35511b) == null) {
            a = C7138ci.m3097a((Job) null, 1, (Object) null);
            context = context.plus(a);
        }
        return new ContextScope(context);
    }

    /* renamed from: a */
    public static /* synthetic */ void m3841a(CoroutineScope apVar, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        m3842a(apVar, cancellationException);
    }

    /* renamed from: a */
    public static final void m3842a(@NotNull CoroutineScope cancel, @Nullable CancellationException cancellationException) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        Job cdVar = (Job) cancel.af_().get(Job.f35511b);
        if (cdVar != null) {
            cdVar.mo3003a(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + cancel).toString());
    }

    /* renamed from: a */
    public static final void m3844a(@NotNull CoroutineScope cancel, @NotNull String message, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(cancel, "$this$cancel");
        Intrinsics.checkParameterIsNotNull(message, "message");
        m3842a(cancel, C7043br.m3703a(message, th));
    }

    /* renamed from: a */
    public static /* synthetic */ void m3843a(CoroutineScope apVar, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        m3844a(apVar, str, th);
    }

    /* renamed from: c */
    public static final void m3838c(@NotNull CoroutineScope ensureActive) {
        Intrinsics.checkParameterIsNotNull(ensureActive, "$this$ensureActive");
        C7049cg.m3651d(ensureActive.af_());
    }
}
