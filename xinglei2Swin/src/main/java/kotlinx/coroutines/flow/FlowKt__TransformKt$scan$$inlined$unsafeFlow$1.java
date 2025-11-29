package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__TransformKt$scan$$inlined$unsafeFlow$1 implements Flow<R> {
    final /* synthetic */ Object $initial$inlined;
    final /* synthetic */ Function3 $operation$inlined;
    final /* synthetic */ Flow $this_scan$inlined;

    @Nullable
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        Continuation continuation2;
        FlowCollector coroutine_suspended;
        int i;
        Object obj;
        FlowKt__TransformKt$scan$$inlined$unsafeFlow$1 flowKt__TransformKt$scan$$inlined$unsafeFlow$1;
        Object obj2;
        Object obj3;
        ObjectRef objectRef;
        Flow flow;
        FlowCollector flowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1;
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
                    continuation = new ObjectRef();
                    continuation.element = this.$initial$inlined;
                    obj = continuation.element;
                    continuation2.L$0 = this;
                    continuation2.L$1 = flowCollector;
                    continuation2.L$2 = continuation2;
                    continuation2.L$3 = flowCollector;
                    continuation2.L$4 = continuation;
                    continuation2.label = 1;
                    if (flowCollector.emit(obj, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flowKt__TransformKt$scan$$inlined$unsafeFlow$1 = this;
                    obj2 = flowCollector;
                    obj3 = continuation2;
                } else if (i != 1) {
                    objectRef = (ObjectRef) continuation2.L$4;
                    FlowCollector flowCollector2 = (FlowCollector) continuation2.L$3;
                    obj3 = (Continuation) continuation2.L$2;
                    obj2 = (FlowCollector) continuation2.L$1;
                    flowKt__TransformKt$scan$$inlined$unsafeFlow$1 = (FlowKt__TransformKt$scan$$inlined$unsafeFlow$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    continuation = objectRef;
                    flowCollector = flowCollector2;
                } else if (i != 2) {
                    Flow flow2 = (Flow) continuation2.L$5;
                    objectRef = (ObjectRef) continuation2.L$4;
                    flowCollector = continuation2.L$3;
                    Continuation continuation3 = (Continuation) continuation2.L$2;
                    flowCollector = continuation2.L$1;
                    FlowKt__TransformKt$scan$$inlined$unsafeFlow$1 flowKt__TransformKt$scan$$inlined$unsafeFlow$12 = (FlowKt__TransformKt$scan$$inlined$unsafeFlow$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    return Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flow = flowKt__TransformKt$scan$$inlined$unsafeFlow$1.$this_scan$inlined;
                flowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1 = new FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1(flowCollector, continuation, flowKt__TransformKt$scan$$inlined$unsafeFlow$1);
                continuation2.L$0 = flowKt__TransformKt$scan$$inlined$unsafeFlow$1;
                continuation2.L$1 = obj2;
                continuation2.L$2 = obj3;
                continuation2.L$3 = flowCollector;
                continuation2.L$4 = continuation;
                continuation2.L$5 = flow;
                continuation2.label = 2;
                if (flow.collect(flowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1, continuation2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
        continuation2 = new ContinuationImpl(continuation) {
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
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = new ObjectRef();
            continuation.element = this.$initial$inlined;
            obj = continuation.element;
            continuation2.L$0 = this;
            continuation2.L$1 = flowCollector;
            continuation2.L$2 = continuation2;
            continuation2.L$3 = flowCollector;
            continuation2.L$4 = continuation;
            continuation2.label = 1;
            if (flowCollector.emit(obj, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowKt__TransformKt$scan$$inlined$unsafeFlow$1 = this;
            obj2 = flowCollector;
            obj3 = continuation2;
        } else if (i != 1) {
            objectRef = (ObjectRef) continuation2.L$4;
            FlowCollector flowCollector22 = (FlowCollector) continuation2.L$3;
            obj3 = (Continuation) continuation2.L$2;
            obj2 = (FlowCollector) continuation2.L$1;
            flowKt__TransformKt$scan$$inlined$unsafeFlow$1 = (FlowKt__TransformKt$scan$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            continuation = objectRef;
            flowCollector = flowCollector22;
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            Flow flow22 = (Flow) continuation2.L$5;
            objectRef = (ObjectRef) continuation2.L$4;
            flowCollector = continuation2.L$3;
            Continuation continuation32 = (Continuation) continuation2.L$2;
            flowCollector = continuation2.L$1;
            FlowKt__TransformKt$scan$$inlined$unsafeFlow$1 flowKt__TransformKt$scan$$inlined$unsafeFlow$122 = (FlowKt__TransformKt$scan$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            return Unit.INSTANCE;
        }
        flow = flowKt__TransformKt$scan$$inlined$unsafeFlow$1.$this_scan$inlined;
        flowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1 = new FlowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1(flowCollector, continuation, flowKt__TransformKt$scan$$inlined$unsafeFlow$1);
        continuation2.L$0 = flowKt__TransformKt$scan$$inlined$unsafeFlow$1;
        continuation2.L$1 = obj2;
        continuation2.L$2 = obj3;
        continuation2.L$3 = flowCollector;
        continuation2.L$4 = continuation;
        continuation2.L$5 = flow;
        continuation2.label = 2;
        if (flow.collect(flowKt__TransformKt$scan$$inlined$unsafeFlow$1$lambda$1, continuation2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public FlowKt__TransformKt$scan$$inlined$unsafeFlow$1(Flow flow, Object obj, Function3 function3) {
        this.$this_scan$inlined = flow;
        this.$initial$inlined = obj;
        this.$operation$inlined = function3;
    }
}
