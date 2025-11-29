package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__LimitKt$$special$$inlined$collect$4"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 implements FlowCollector<T> {
    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
    final /* synthetic */ FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1 this$0;

    public FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1(FlowCollector flowCollector, FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1) {
        this.$this_unsafeFlow$inlined = flowCollector;
        this.this$0 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1;
    }

    @Nullable
    public Object emit(Object obj, @NotNull Continuation continuation) {
        Continuation continuation2;
        Continuation coroutine_suspended;
        int i;
        FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1;
        Object obj2;
        Object obj3;
        if (continuation instanceof AnonymousClass1) {
            continuation2 = (AnonymousClass1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    continuation = this.this$0.$predicate$inlined;
                    continuation2.L$0 = this;
                    continuation2.L$1 = obj;
                    continuation2.L$2 = continuation2;
                    continuation2.L$3 = obj;
                    continuation2.label = 1;
                    continuation = continuation.invoke(obj, continuation2);
                    if (continuation == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 = this;
                    obj2 = obj;
                    obj3 = continuation2;
                } else if (i != 1) {
                    obj = continuation2.L$3;
                    obj3 = (Continuation) continuation2.L$2;
                    obj2 = continuation2.L$1;
                    flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 = (FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else if (i != 2) {
                    obj = continuation2.L$3;
                    Continuation continuation3 = (Continuation) continuation2.L$2;
                    obj = continuation2.L$1;
                    FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$12 = (FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    return Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (((Boolean) continuation).booleanValue() == null) {
                    continuation = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined;
                    continuation2.L$0 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1;
                    continuation2.L$1 = obj2;
                    continuation2.L$2 = obj3;
                    continuation2.L$3 = obj;
                    continuation2.label = 2;
                    if (continuation.emit(obj, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                throw new AbortFlowException(flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined);
            }
        }
        continuation2 = new ContinuationImpl(continuation) {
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
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = this.this$0.$predicate$inlined;
            continuation2.L$0 = this;
            continuation2.L$1 = obj;
            continuation2.L$2 = continuation2;
            continuation2.L$3 = obj;
            continuation2.label = 1;
            continuation = continuation.invoke(obj, continuation2);
            if (continuation == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 = this;
            obj2 = obj;
            obj3 = continuation2;
        } else if (i != 1) {
            obj = continuation2.L$3;
            obj3 = (Continuation) continuation2.L$2;
            obj2 = continuation2.L$1;
            flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 = (FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            obj = continuation2.L$3;
            Continuation continuation32 = (Continuation) continuation2.L$2;
            obj = continuation2.L$1;
            FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1 flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$122 = (FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            return Unit.INSTANCE;
        }
        if (((Boolean) continuation).booleanValue() == null) {
            throw new AbortFlowException(flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined);
        }
        continuation = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined;
        continuation2.L$0 = flowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1$lambda$1;
        continuation2.L$1 = obj2;
        continuation2.L$2 = obj3;
        continuation2.L$3 = obj;
        continuation2.label = 2;
        if (continuation.emit(obj, continuation2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
