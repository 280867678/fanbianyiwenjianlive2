package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FlowPreview
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lkotlinx/coroutines/flow/AbstractFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "()V", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectSafely", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public abstract class AbstractFlow<T> implements Flow<T> {
    @Nullable
    public abstract Object collectSafely(@NotNull FlowCollector<? super T> flowCollector, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    @InternalCoroutinesApi
    public final Object collect(@NotNull FlowCollector<? super T> flowCollector, @NotNull Continuation<? super Unit> continuation) {
        Continuation continuation2;
        FlowCollector<? super T> coroutine_suspended;
        int i;
        SafeCollector safeCollector;
        if (continuation instanceof AbstractFlow$collect$1) {
            continuation2 = (AbstractFlow$collect$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    safeCollector = new SafeCollector(flowCollector, continuation2.getContext());
                    try {
                        continuation2.L$0 = this;
                        continuation2.L$1 = flowCollector;
                        continuation2.L$2 = safeCollector;
                        continuation2.label = 1;
                        if (collectSafely(safeCollector, continuation2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        flowCollector = safeCollector;
                    } catch (Throwable th) {
                        continuation = th;
                        safeCollector.releaseIntercepted();
                        throw continuation;
                    }
                } else if (i != 1) {
                    flowCollector = (SafeCollector) continuation2.L$2;
                    FlowCollector flowCollector2 = (FlowCollector) continuation2.L$1;
                    AbstractFlow abstractFlow = (AbstractFlow) continuation2.L$0;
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
        continuation2 = new AbstractFlow$collect$1(this, continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            safeCollector = new SafeCollector(flowCollector, continuation2.getContext());
            continuation2.L$0 = this;
            continuation2.L$1 = flowCollector;
            continuation2.L$2 = safeCollector;
            continuation2.label = 1;
            if (collectSafely(safeCollector, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowCollector = safeCollector;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flowCollector = (SafeCollector) continuation2.L$2;
            FlowCollector flowCollector22 = (FlowCollector) continuation2.L$1;
            AbstractFlow abstractFlow2 = (AbstractFlow) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        flowCollector.releaseIntercepted();
        return Unit.INSTANCE;
    }
}
