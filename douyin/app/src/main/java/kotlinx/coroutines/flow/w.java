package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt__ZipKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Zip.kt */
/* loaded from: classes2.dex */
final class w extends SuspendLambda implements Function4<f<? super R>, T1, T2, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    private f p$;
    private Object p$0;
    private Object p$1;
    final /* synthetic */ FlowKt__ZipKt.a this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Continuation continuation, FlowKt__ZipKt.a aVar) {
        super(4, continuation);
        this.this$0 = aVar;
    }

    @NotNull
    public final Continuation<Unit> a(@NotNull f<? super R> create, T1 t1, T2 t2, @NotNull Continuation<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(create, "$this$create");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        w wVar = new w(continuation, this.this$0);
        wVar.p$ = create;
        wVar.p$0 = t1;
        wVar.p$1 = t2;
        return wVar;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Continuation<? super Unit> continuation) {
        return ((w) a((f) obj, obj2, obj3, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        f fVar;
        Object obj2;
        Object obj3;
        f fVar2;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            fVar2 = this.p$;
            obj2 = this.p$0;
            Object obj4 = this.p$1;
            Function3 function3 = this.this$0.f10059c;
            this.L$0 = fVar2;
            this.L$1 = obj2;
            this.L$2 = obj4;
            this.L$3 = fVar2;
            this.label = 1;
            Object invoke = function3.invoke(obj2, obj4, this);
            if (invoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            fVar = fVar2;
            obj3 = obj4;
            obj = invoke;
        } else if (i == 1) {
            fVar2 = (f) this.L$3;
            obj3 = this.L$2;
            obj2 = this.L$1;
            fVar = (f) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            f fVar3 = (f) this.L$0;
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.L$0 = fVar;
        this.L$1 = obj2;
        this.L$2 = obj3;
        this.label = 2;
        if (fVar2.a(obj, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
