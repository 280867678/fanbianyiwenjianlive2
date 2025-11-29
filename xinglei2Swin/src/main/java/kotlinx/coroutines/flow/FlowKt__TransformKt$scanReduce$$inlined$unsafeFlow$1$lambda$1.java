package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__TransformKt$$special$$inlined$collect$10"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 implements FlowCollector<T> {
    final /* synthetic */ ObjectRef $accumulator$inlined;
    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
    final /* synthetic */ FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1 this$0;

    public FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1(FlowCollector flowCollector, ObjectRef objectRef, FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1 flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1) {
        this.$this_unsafeFlow$inlined = flowCollector;
        this.$accumulator$inlined = objectRef;
        this.this$0 = flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1;
    }

    @Nullable
    public Object emit(Object obj, @NotNull Continuation continuation) {
        Continuation continuation2;
        Object coroutine_suspended;
        int i;
        Symbol symbol;
        FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1;
        Object obj2;
        Object obj3;
        Object obj4;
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
                    continuation = this.$accumulator$inlined;
                    symbol = continuation.element;
                    if (symbol != NullSurrogateKt.NULL) {
                        flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 = this;
                        obj2 = obj;
                        obj3 = obj2;
                        obj4 = continuation2;
                    } else {
                        Function3 function3 = this.this$0.$operation$inlined;
                        continuation2.L$0 = this;
                        continuation2.L$1 = obj;
                        continuation2.L$2 = continuation2;
                        continuation2.L$3 = obj;
                        continuation2.L$4 = continuation;
                        continuation2.label = 1;
                        obj2 = function3.invoke(symbol, obj, continuation2);
                        if (obj2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 = this;
                        obj3 = obj;
                        obj4 = continuation2;
                        obj = obj2;
                        obj2 = obj3;
                    }
                } else if (i != 1) {
                    ObjectRef objectRef = (ObjectRef) continuation2.L$4;
                    obj2 = continuation2.L$3;
                    obj4 = (Continuation) continuation2.L$2;
                    obj3 = continuation2.L$1;
                    flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 = (FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    Continuation continuation3 = continuation;
                    continuation = objectRef;
                    obj = continuation3;
                } else if (i != 2) {
                    obj = continuation2.L$3;
                    Continuation continuation4 = (Continuation) continuation2.L$2;
                    obj = continuation2.L$1;
                    FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$12 = (FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    return Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                continuation.element = obj;
                obj = flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined;
                continuation = flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1.$accumulator$inlined.element;
                continuation2.L$0 = flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1;
                continuation2.L$1 = obj3;
                continuation2.L$2 = obj4;
                continuation2.L$3 = obj2;
                continuation2.label = 2;
                if (obj.emit(continuation, continuation2) == coroutine_suspended) {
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
            continuation = this.$accumulator$inlined;
            symbol = continuation.element;
            if (symbol != NullSurrogateKt.NULL) {
                Function3 function32 = this.this$0.$operation$inlined;
                continuation2.L$0 = this;
                continuation2.L$1 = obj;
                continuation2.L$2 = continuation2;
                continuation2.L$3 = obj;
                continuation2.L$4 = continuation;
                continuation2.label = 1;
                obj2 = function32.invoke(symbol, obj, continuation2);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 = this;
                obj3 = obj;
                obj4 = continuation2;
                obj = obj2;
                obj2 = obj3;
            } else {
                flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 = this;
                obj2 = obj;
                obj3 = obj2;
                obj4 = continuation2;
            }
        } else if (i != 1) {
            ObjectRef objectRef2 = (ObjectRef) continuation2.L$4;
            obj2 = continuation2.L$3;
            obj4 = (Continuation) continuation2.L$2;
            obj3 = continuation2.L$1;
            flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 = (FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            Continuation continuation32 = continuation;
            continuation = objectRef2;
            obj = continuation32;
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            obj = continuation2.L$3;
            Continuation continuation42 = (Continuation) continuation2.L$2;
            obj = continuation2.L$1;
            FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1 flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$122 = (FlowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            return Unit.INSTANCE;
        }
        continuation.element = obj;
        obj = flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined;
        continuation = flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1.$accumulator$inlined.element;
        continuation2.L$0 = flowKt__TransformKt$scanReduce$$inlined$unsafeFlow$1$lambda$1;
        continuation2.L$1 = obj3;
        continuation2.L$2 = obj4;
        continuation2.L$3 = obj2;
        continuation2.label = 2;
        if (obj.emit(continuation, continuation2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
