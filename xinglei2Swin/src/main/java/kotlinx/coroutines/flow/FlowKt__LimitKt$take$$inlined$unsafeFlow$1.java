package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.IntRef;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__LimitKt$take$$inlined$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ int $count$inlined;
    final /* synthetic */ Flow $this_take$inlined;

    @Nullable
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        Continuation continuation2;
        FlowCollector coroutine_suspended;
        int i;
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
                    continuation = new IntRef();
                    continuation.element = 0;
                    Flow flow = this.$this_take$inlined;
                    FlowCollector flowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1(flowCollector, continuation, this);
                    continuation2.L$0 = this;
                    continuation2.L$1 = flowCollector;
                    continuation2.L$2 = continuation2;
                    continuation2.L$3 = flowCollector;
                    continuation2.L$4 = continuation;
                    continuation2.L$5 = flow;
                    continuation2.label = 1;
                    flowCollector = flow.collect(flowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1, continuation2);
                    if (flowCollector == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i != 1) {
                    Flow flow2 = (Flow) continuation2.L$5;
                    IntRef intRef = (IntRef) continuation2.L$4;
                    flowCollector = continuation2.L$3;
                    Continuation continuation3 = (Continuation) continuation2.L$2;
                    coroutine_suspended = (FlowCollector) continuation2.L$1;
                    FlowKt__LimitKt$take$$inlined$unsafeFlow$1 flowKt__LimitKt$take$$inlined$unsafeFlow$1 = (FlowKt__LimitKt$take$$inlined$unsafeFlow$1) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation);
                    } catch (Continuation continuation4) {
                        FlowExceptions_commonKt.checkOwnership(continuation4, flowCollector);
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }
        continuation2 = new ContinuationImpl(continuation4) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object result;

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.collect(null, this);
            }
        };
        continuation4 = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation4);
            continuation4 = new IntRef();
            continuation4.element = 0;
            Flow flow3 = this.$this_take$inlined;
            FlowCollector flowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$12 = new FlowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$1(flowCollector, continuation4, this);
            continuation2.L$0 = this;
            continuation2.L$1 = flowCollector;
            continuation2.L$2 = continuation2;
            continuation2.L$3 = flowCollector;
            continuation2.L$4 = continuation4;
            continuation2.L$5 = flow3;
            continuation2.label = 1;
            flowCollector = flow3.collect(flowKt__LimitKt$take$$inlined$unsafeFlow$1$lambda$12, continuation2);
            if (flowCollector == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            Flow flow22 = (Flow) continuation2.L$5;
            IntRef intRef2 = (IntRef) continuation2.L$4;
            flowCollector = continuation2.L$3;
            Continuation continuation32 = (Continuation) continuation2.L$2;
            coroutine_suspended = (FlowCollector) continuation2.L$1;
            FlowKt__LimitKt$take$$inlined$unsafeFlow$1 flowKt__LimitKt$take$$inlined$unsafeFlow$12 = (FlowKt__LimitKt$take$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation4);
        }
        return Unit.INSTANCE;
    }

    public FlowKt__LimitKt$take$$inlined$unsafeFlow$1(Flow flow, int i) {
        this.$this_take$inlined = flow;
        this.$count$inlined = i;
    }
}
