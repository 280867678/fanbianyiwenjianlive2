package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.NopCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__ReduceKt$firstOrNull$$inlined$collect$2 implements FlowCollector<T> {
    final /* synthetic */ Function2 $predicate$inlined;
    final /* synthetic */ ObjectRef $result$inlined;

    public FlowKt__ReduceKt$firstOrNull$$inlined$collect$2(Function2 function2, ObjectRef objectRef) {
        this.$predicate$inlined = function2;
        this.$result$inlined = objectRef;
    }

    @Nullable
    public Object emit(Object obj, @NotNull Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        Continuation coroutine_suspended;
        int i;
        FlowKt__ReduceKt$firstOrNull$$inlined$collect$2 flowKt__ReduceKt$firstOrNull$$inlined$collect$2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                continuation = anonymousClass1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = anonymousClass1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    continuation = this.$predicate$inlined;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = obj;
                    anonymousClass1.L$2 = anonymousClass1;
                    anonymousClass1.L$3 = obj;
                    anonymousClass1.label = 1;
                    continuation = continuation.invoke(obj, anonymousClass1);
                    if (continuation == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flowKt__ReduceKt$firstOrNull$$inlined$collect$2 = this;
                } else if (i != 1) {
                    obj = anonymousClass1.L$3;
                    coroutine_suspended = (Continuation) anonymousClass1.L$2;
                    Object obj2 = anonymousClass1.L$1;
                    flowKt__ReduceKt$firstOrNull$$inlined$collect$2 = (FlowKt__ReduceKt$firstOrNull$$inlined$collect$2) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) continuation).booleanValue() == null) {
                    return Unit.INSTANCE;
                }
                flowKt__ReduceKt$firstOrNull$$inlined$collect$2.$result$inlined.element = obj;
                throw new AbortFlowException(NopCollector.INSTANCE);
            }
        }
        anonymousClass1 = new ContinuationImpl(continuation) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.emit(null, this);
            }
        };
        continuation = anonymousClass1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = anonymousClass1.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = this.$predicate$inlined;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = obj;
            anonymousClass1.L$2 = anonymousClass1;
            anonymousClass1.L$3 = obj;
            anonymousClass1.label = 1;
            continuation = continuation.invoke(obj, anonymousClass1);
            if (continuation == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowKt__ReduceKt$firstOrNull$$inlined$collect$2 = this;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            obj = anonymousClass1.L$3;
            coroutine_suspended = (Continuation) anonymousClass1.L$2;
            Object obj22 = anonymousClass1.L$1;
            flowKt__ReduceKt$firstOrNull$$inlined$collect$2 = (FlowKt__ReduceKt$firstOrNull$$inlined$collect$2) anonymousClass1.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        if (((Boolean) continuation).booleanValue() == null) {
            return Unit.INSTANCE;
        }
        flowKt__ReduceKt$firstOrNull$$inlined$collect$2.$result$inlined.element = obj;
        throw new AbortFlowException(NopCollector.INSTANCE);
    }
}
