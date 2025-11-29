package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref.BooleanRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__LimitKt$$special$$inlined$collect$2"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 implements FlowCollector<T> {
    final /* synthetic */ BooleanRef $matched$inlined;
    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
    final /* synthetic */ FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 this$0;

    @Nullable
    public Object emit(Object obj, @NotNull Continuation continuation) {
        Continuation continuation2;
        Continuation coroutine_suspended;
        int i;
        Object obj2;
        Object obj3;
        FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1;
        if (continuation instanceof AnonymousClass1) {
            continuation2 = (AnonymousClass1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i == 0) {
                    if (i != 1) {
                        if (i != 2) {
                            obj = continuation2.L$3;
                            obj2 = (Continuation) continuation2.L$2;
                            obj3 = continuation2.L$1;
                            flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 = (FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                            ResultKt.throwOnFailure(continuation);
                        } else if (i == 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    obj = continuation2.L$3;
                    Continuation continuation3 = (Continuation) continuation2.L$2;
                    obj = continuation2.L$1;
                    FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$12 = (FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(continuation);
                if (this.$matched$inlined.element == null) {
                    continuation = this.$this_unsafeFlow$inlined;
                    continuation2.L$0 = this;
                    continuation2.L$1 = obj;
                    continuation2.L$2 = continuation2;
                    continuation2.L$3 = obj;
                    continuation2.label = 1;
                    if (continuation.emit(obj, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                continuation = this.this$0.$predicate$inlined;
                continuation2.L$0 = this;
                continuation2.L$1 = obj;
                continuation2.L$2 = continuation2;
                continuation2.L$3 = obj;
                continuation2.label = 2;
                continuation = continuation.invoke(obj, continuation2);
                if (continuation == coroutine_suspended) {
                    return coroutine_suspended;
                }
                flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 = this;
                obj3 = obj;
                obj2 = continuation2;
                if (((Boolean) continuation).booleanValue() == null) {
                    flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1.$matched$inlined.element = true;
                    continuation = flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined;
                    continuation2.L$0 = flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1;
                    continuation2.L$1 = obj3;
                    continuation2.L$2 = obj2;
                    continuation2.L$3 = obj;
                    continuation2.label = 3;
                    if (continuation.emit(obj, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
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
        if (i == 0) {
            ResultKt.throwOnFailure(continuation);
            if (this.$matched$inlined.element == null) {
                continuation = this.this$0.$predicate$inlined;
                continuation2.L$0 = this;
                continuation2.L$1 = obj;
                continuation2.L$2 = continuation2;
                continuation2.L$3 = obj;
                continuation2.label = 2;
                continuation = continuation.invoke(obj, continuation2);
                if (continuation == coroutine_suspended) {
                    return coroutine_suspended;
                }
                flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 = this;
                obj3 = obj;
                obj2 = continuation2;
            } else {
                continuation = this.$this_unsafeFlow$inlined;
                continuation2.L$0 = this;
                continuation2.L$1 = obj;
                continuation2.L$2 = continuation2;
                continuation2.L$3 = obj;
                continuation2.label = 1;
                if (continuation.emit(obj, continuation2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }
        if (i != 1) {
            if (i != 2) {
                obj = continuation2.L$3;
                obj2 = (Continuation) continuation2.L$2;
                obj3 = continuation2.L$1;
                flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 = (FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                ResultKt.throwOnFailure(continuation);
            } else if (i == 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        obj = continuation2.L$3;
        Continuation continuation32 = (Continuation) continuation2.L$2;
        obj = continuation2.L$1;
        FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1 flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$122 = (FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
        ResultKt.throwOnFailure(continuation);
        return Unit.INSTANCE;
        if (((Boolean) continuation).booleanValue() == null) {
            flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1.$matched$inlined.element = true;
            continuation = flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1.$this_unsafeFlow$inlined;
            continuation2.L$0 = flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1;
            continuation2.L$1 = obj3;
            continuation2.L$2 = obj2;
            continuation2.L$3 = obj;
            continuation2.label = 3;
            if (continuation.emit(obj, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1$lambda$1(FlowCollector flowCollector, BooleanRef booleanRef, FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1) {
        this.$this_unsafeFlow$inlined = flowCollector;
        this.$matched$inlined = booleanRef;
        this.this$0 = flowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1;
    }
}
