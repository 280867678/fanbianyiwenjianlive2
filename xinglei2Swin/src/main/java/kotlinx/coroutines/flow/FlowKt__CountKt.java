package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref.IntRef;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u001aE\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"count", "", "T", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 16}, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__CountKt {
    @Nullable
    @ExperimentalCoroutinesApi
    public static final <T> Object count(@NotNull Flow<? extends T> flow, @NotNull Continuation<? super Integer> continuation) {
        Continuation continuation2;
        Flow<? extends T> coroutine_suspended;
        int i;
        FlowCollector flowKt__CountKt$count$$inlined$collect$1;
        if (continuation instanceof FlowKt__CountKt$count$1) {
            continuation2 = (FlowKt__CountKt$count$1) continuation;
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
                    flowKt__CountKt$count$$inlined$collect$1 = new FlowKt__CountKt$count$$inlined$collect$1(continuation);
                    continuation2.L$0 = flow;
                    continuation2.L$1 = continuation;
                    continuation2.L$2 = flow;
                    continuation2.label = 1;
                    if (flow.collect(flowKt__CountKt$count$$inlined$collect$1, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flow = continuation;
                } else if (i != 1) {
                    flow = continuation2.L$2;
                    flow = (IntRef) continuation2.L$1;
                    Flow flow2 = (Flow) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Boxing.boxInt(flow.element);
            }
        }
        continuation2 = new FlowKt__CountKt$count$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = new IntRef();
            continuation.element = 0;
            flowKt__CountKt$count$$inlined$collect$1 = new FlowKt__CountKt$count$$inlined$collect$1(continuation);
            continuation2.L$0 = flow;
            continuation2.L$1 = continuation;
            continuation2.L$2 = flow;
            continuation2.label = 1;
            if (flow.collect(flowKt__CountKt$count$$inlined$collect$1, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flow = continuation;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flow = continuation2.L$2;
            flow = (IntRef) continuation2.L$1;
            Flow flow22 = (Flow) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        return Boxing.boxInt(flow.element);
    }

    @Nullable
    @ExperimentalCoroutinesApi
    public static final <T> Object count(@NotNull Flow<? extends T> flow, @NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super Integer> continuation) {
        Continuation continuation2;
        Flow<? extends T> coroutine_suspended;
        int i;
        FlowCollector flowKt__CountKt$count$$inlined$collect$2;
        if (continuation instanceof FlowKt__CountKt$count$3) {
            continuation2 = (FlowKt__CountKt$count$3) continuation;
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
                    flowKt__CountKt$count$$inlined$collect$2 = new FlowKt__CountKt$count$$inlined$collect$2(function2, continuation);
                    continuation2.L$0 = flow;
                    continuation2.L$1 = function2;
                    continuation2.L$2 = continuation;
                    continuation2.L$3 = flow;
                    continuation2.label = 1;
                    if (flow.collect(flowKt__CountKt$count$$inlined$collect$2, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flow = continuation;
                } else if (i != 1) {
                    flow = continuation2.L$3;
                    flow = (IntRef) continuation2.L$2;
                    function2 = continuation2.L$1;
                    Flow flow2 = (Flow) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Boxing.boxInt(flow.element);
            }
        }
        continuation2 = new FlowKt__CountKt$count$3(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = new IntRef();
            continuation.element = 0;
            flowKt__CountKt$count$$inlined$collect$2 = new FlowKt__CountKt$count$$inlined$collect$2(function2, continuation);
            continuation2.L$0 = flow;
            continuation2.L$1 = function2;
            continuation2.L$2 = continuation;
            continuation2.L$3 = flow;
            continuation2.label = 1;
            if (flow.collect(flowKt__CountKt$count$$inlined$collect$2, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flow = continuation;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flow = continuation2.L$3;
            flow = (IntRef) continuation2.L$2;
            function2 = continuation2.L$1;
            Flow flow22 = (Flow) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        return Boxing.boxInt(flow.element);
    }
}
