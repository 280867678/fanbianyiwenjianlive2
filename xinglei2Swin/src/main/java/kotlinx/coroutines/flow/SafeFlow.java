package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B7\u0012-\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\nJ\u001f\u0010\f\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR:\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tX\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u000b\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/flow/SafeFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "collect", "collector", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
final class SafeFlow<T> implements Flow<T> {
    private final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> block;

    public SafeFlow(@NotNull Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.block = function2;
    }

    @Nullable
    public Object collect(@NotNull FlowCollector<? super T> flowCollector, @NotNull Continuation<? super Unit> continuation) {
        SafeFlow$collect$1 safeFlow$collect$1;
        FlowCollector<? super T> coroutine_suspended;
        int i;
        SafeCollector safeCollector;
        if (continuation instanceof SafeFlow$collect$1) {
            safeFlow$collect$1 = (SafeFlow$collect$1) continuation;
            int i2 = safeFlow$collect$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                safeFlow$collect$1.label = i2 - Integer.MIN_VALUE;
                continuation = safeFlow$collect$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = safeFlow$collect$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    safeCollector = new SafeCollector(flowCollector, safeFlow$collect$1.getContext());
                    try {
                        continuation = this.block;
                        safeFlow$collect$1.L$0 = this;
                        safeFlow$collect$1.L$1 = flowCollector;
                        safeFlow$collect$1.L$2 = safeCollector;
                        safeFlow$collect$1.label = 1;
                        if (continuation.invoke(safeCollector, safeFlow$collect$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        flowCollector = safeCollector;
                    } catch (Throwable th) {
                        continuation = th;
                        safeCollector.releaseIntercepted();
                        throw continuation;
                    }
                } else if (i != 1) {
                    flowCollector = (SafeCollector) safeFlow$collect$1.L$2;
                    FlowCollector flowCollector2 = (FlowCollector) safeFlow$collect$1.L$1;
                    SafeFlow safeFlow = (SafeFlow) safeFlow$collect$1.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation);
                    } catch (Throwable th2) {
                        continuation = th2;
                        safeCollector = flowCollector;
                        safeCollector.releaseIntercepted();
                        throw continuation;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowCollector.releaseIntercepted();
                return Unit.INSTANCE;
            }
        }
        safeFlow$collect$1 = new SafeFlow$collect$1(this, continuation);
        continuation = safeFlow$collect$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = safeFlow$collect$1.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            safeCollector = new SafeCollector(flowCollector, safeFlow$collect$1.getContext());
            continuation = this.block;
            safeFlow$collect$1.L$0 = this;
            safeFlow$collect$1.L$1 = flowCollector;
            safeFlow$collect$1.L$2 = safeCollector;
            safeFlow$collect$1.label = 1;
            if (continuation.invoke(safeCollector, safeFlow$collect$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowCollector = safeCollector;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flowCollector = (SafeCollector) safeFlow$collect$1.L$2;
            FlowCollector flowCollector22 = (FlowCollector) safeFlow$collect$1.L$1;
            SafeFlow safeFlow2 = (SafeFlow) safeFlow$collect$1.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        flowCollector.releaseIntercepted();
        return Unit.INSTANCE;
    }
}
