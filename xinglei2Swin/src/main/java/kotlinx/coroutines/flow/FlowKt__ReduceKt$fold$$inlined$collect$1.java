package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__ReduceKt$fold$$inlined$collect$1 implements FlowCollector<T> {
    final /* synthetic */ ObjectRef $accumulator$inlined;
    final /* synthetic */ Function3 $operation$inlined;

    @Nullable
    public Object emit(Object obj, @NotNull Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended;
        int i;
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
                    continuation = this.$accumulator$inlined;
                    Function3 function3 = this.$operation$inlined;
                    Object obj2 = continuation.element;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = obj;
                    anonymousClass1.L$2 = anonymousClass1;
                    anonymousClass1.L$3 = obj;
                    anonymousClass1.L$4 = continuation;
                    anonymousClass1.label = 1;
                    obj = function3.invoke(obj2, obj, anonymousClass1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i != 1) {
                    ObjectRef objectRef = (ObjectRef) anonymousClass1.L$4;
                    coroutine_suspended = anonymousClass1.L$3;
                    Continuation continuation2 = (Continuation) anonymousClass1.L$2;
                    coroutine_suspended = anonymousClass1.L$1;
                    FlowKt__ReduceKt$fold$$inlined$collect$1 flowKt__ReduceKt$fold$$inlined$collect$1 = (FlowKt__ReduceKt$fold$$inlined$collect$1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(continuation);
                    Continuation continuation3 = continuation;
                    continuation = objectRef;
                    obj = continuation3;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                continuation.element = obj;
                return Unit.INSTANCE;
            }
        }
        anonymousClass1 = new ContinuationImpl(continuation) {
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
        continuation = anonymousClass1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = anonymousClass1.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = this.$accumulator$inlined;
            Function3 function32 = this.$operation$inlined;
            Object obj22 = continuation.element;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = obj;
            anonymousClass1.L$2 = anonymousClass1;
            anonymousClass1.L$3 = obj;
            anonymousClass1.L$4 = continuation;
            anonymousClass1.label = 1;
            obj = function32.invoke(obj22, obj, anonymousClass1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ObjectRef objectRef2 = (ObjectRef) anonymousClass1.L$4;
            coroutine_suspended = anonymousClass1.L$3;
            Continuation continuation22 = (Continuation) anonymousClass1.L$2;
            coroutine_suspended = anonymousClass1.L$1;
            FlowKt__ReduceKt$fold$$inlined$collect$1 flowKt__ReduceKt$fold$$inlined$collect$12 = (FlowKt__ReduceKt$fold$$inlined$collect$1) anonymousClass1.L$0;
            ResultKt.throwOnFailure(continuation);
            Continuation continuation32 = continuation;
            continuation = objectRef2;
            obj = continuation32;
        }
        continuation.element = obj;
        return Unit.INSTANCE;
    }

    public FlowKt__ReduceKt$fold$$inlined$collect$1(ObjectRef objectRef, Function3 function3) {
        this.$accumulator$inlined = objectRef;
        this.$operation$inlined = function3;
    }

    @Nullable
    public Object emit$$forInline(Object obj, @NotNull Continuation continuation) {
        InlineMarker.mark(4);
        AnonymousClass1 anonymousClass1 = /* anonymous class already generated */;
        InlineMarker.mark(5);
        ObjectRef objectRef = this.$accumulator$inlined;
        objectRef.element = this.$operation$inlined.invoke(objectRef.element, obj, continuation);
        return Unit.INSTANCE;
    }
}
