package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.internal.v;
import kotlinx.coroutines.u3.a;
import kotlinx.coroutines.u3.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Builders.common.kt */
/* loaded from: classes2.dex */
public final /* synthetic */ class i {

    /* renamed from: a */
    private static final int f10150a = 0;

    /* renamed from: b */
    private static final int f10151b = 1;

    /* renamed from: c */
    private static final int f10152c = 2;

    public static /* synthetic */ w0 a(p0 p0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return g.a(p0Var, coroutineContext, coroutineStart, function2);
    }

    public static /* synthetic */ d2 b(p0 p0Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return g.b(p0Var, coroutineContext, coroutineStart, function2);
    }

    @NotNull
    public static final <T> w0<T> a(@NotNull p0 async, @NotNull CoroutineContext context, @NotNull CoroutineStart start, @NotNull Function2<? super p0, ? super Continuation<? super T>, ? extends Object> block) {
        x0 x0Var;
        Intrinsics.checkParameterIsNotNull(async, "$this$async");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        CoroutineContext a2 = j0.a(async, context);
        if (start.isLazy()) {
            x0Var = new m2(a2, block);
        } else {
            x0Var = new x0(a2, true);
        }
        ((a) x0Var).a(start, (CoroutineStart) x0Var, (Function2<? super CoroutineStart, ? super Continuation<? super T>, ? extends Object>) block);
        return x0Var;
    }

    @NotNull
    public static final d2 b(@NotNull p0 launch, @NotNull CoroutineContext context, @NotNull CoroutineStart start, @NotNull Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> block) {
        a aVar;
        Intrinsics.checkParameterIsNotNull(launch, "$this$launch");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        CoroutineContext a2 = j0.a(launch, context);
        if (start.isLazy()) {
            aVar = new n2(a2, block);
        } else {
            aVar = new e3(a2, true);
        }
        aVar.a(start, (CoroutineStart) aVar, (Function2<? super CoroutineStart, ? super Continuation<? super T>, ? extends Object>) block);
        return aVar;
    }

    /* JADX WARN: Finally extract failed */
    @Nullable
    public static final <T> Object a(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        Object obj;
        Object coroutine_suspended;
        CoroutineContext context = continuation.getContext();
        CoroutineContext plus = context.plus(coroutineContext);
        t3.a(plus);
        if (plus == context) {
            v vVar = new v(plus, continuation);
            obj = b.a((a) vVar, vVar, (Function2<? super v, ? super Continuation<? super T>, ? extends Object>) function2);
        } else if (Intrinsics.areEqual((ContinuationInterceptor) plus.get(ContinuationInterceptor.Key), (ContinuationInterceptor) context.get(ContinuationInterceptor.Key))) {
            s3 s3Var = new s3(plus, continuation);
            Object b2 = f0.b(plus, null);
            try {
                Object a2 = b.a((a) s3Var, s3Var, (Function2<? super s3, ? super Continuation<? super T>, ? extends Object>) function2);
                f0.a(plus, b2);
                obj = a2;
            } catch (Throwable th) {
                f0.a(plus, b2);
                throw th;
            }
        } else {
            b1 b1Var = new b1(plus, continuation);
            b1Var.x();
            a.a(function2, b1Var, b1Var);
            obj = b1Var.B();
        }
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (obj == coroutine_suspended) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return obj;
    }

    @ExperimentalCoroutinesApi
    @Nullable
    private static final Object b(@NotNull k0 k0Var, @NotNull Function2 function2, @NotNull Continuation continuation) {
        InlineMarker.mark(0);
        Object a2 = g.a((CoroutineContext) k0Var, function2, continuation);
        InlineMarker.mark(1);
        return a2;
    }

    @ExperimentalCoroutinesApi
    @Nullable
    public static final <T> Object a(@NotNull k0 k0Var, @NotNull Function2<? super p0, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) {
        return g.a((CoroutineContext) k0Var, (Function2) function2, (Continuation) continuation);
    }
}
