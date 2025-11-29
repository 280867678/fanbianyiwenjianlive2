package kotlinx.coroutines.flow;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.ranges.LongRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10 implements Flow<Long> {
    final /* synthetic */ LongRange $this_asFlow$inlined;

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10(LongRange longRange) {
        this.$this_asFlow$inlined = longRange;
    }

    @Nullable
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        Continuation continuation2;
        Object coroutine_suspended;
        int i;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Long boxLong;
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
                    continuation = this.$this_asFlow$inlined;
                    Iterator it = continuation.iterator();
                    obj = continuation;
                    obj2 = continuation2;
                    obj3 = coroutine_suspended;
                    coroutine_suspended = this;
                    continuation = flowCollector;
                    flowCollector = it;
                    obj4 = continuation;
                } else if (i != 1) {
                    long j = continuation2.J$0;
                    flowCollector = continuation2.L$6;
                    flowCollector = (Iterator) continuation2.L$5;
                    Iterable iterable = (Iterable) continuation2.L$4;
                    FlowCollector flowCollector2 = (FlowCollector) continuation2.L$3;
                    Continuation continuation3 = (Continuation) continuation2.L$2;
                    FlowCollector flowCollector3 = (FlowCollector) continuation2.L$1;
                    FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10 = (FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    continuation = flowCollector2;
                    obj2 = continuation3;
                    obj = iterable;
                    obj4 = flowCollector3;
                    obj3 = coroutine_suspended;
                    coroutine_suspended = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                while (flowCollector.hasNext()) {
                    Object next = flowCollector.next();
                    long longValue = ((Number) next).longValue();
                    boxLong = Boxing.boxLong(longValue);
                    continuation2.L$0 = coroutine_suspended;
                    continuation2.L$1 = obj4;
                    continuation2.L$2 = obj2;
                    continuation2.L$3 = continuation;
                    continuation2.L$4 = obj;
                    continuation2.L$5 = flowCollector;
                    continuation2.L$6 = next;
                    continuation2.J$0 = longValue;
                    continuation2.label = 1;
                    if (continuation.emit(boxLong, continuation2) == obj3) {
                        return obj3;
                    }
                }
                return Unit.INSTANCE;
            }
        }
        continuation2 = new ContinuationImpl(continuation) {
            long J$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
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
            continuation = this.$this_asFlow$inlined;
            Iterator it2 = continuation.iterator();
            obj = continuation;
            obj2 = continuation2;
            obj3 = coroutine_suspended;
            coroutine_suspended = this;
            continuation = flowCollector;
            flowCollector = it2;
            obj4 = continuation;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            long j2 = continuation2.J$0;
            flowCollector = continuation2.L$6;
            flowCollector = (Iterator) continuation2.L$5;
            Iterable iterable2 = (Iterable) continuation2.L$4;
            FlowCollector flowCollector22 = (FlowCollector) continuation2.L$3;
            Continuation continuation32 = (Continuation) continuation2.L$2;
            FlowCollector flowCollector32 = (FlowCollector) continuation2.L$1;
            FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$102 = (FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$10) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            continuation = flowCollector22;
            obj2 = continuation32;
            obj = iterable2;
            obj4 = flowCollector32;
            obj3 = coroutine_suspended;
            coroutine_suspended = flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$102;
        }
        while (flowCollector.hasNext()) {
            Object next2 = flowCollector.next();
            long longValue2 = ((Number) next2).longValue();
            boxLong = Boxing.boxLong(longValue2);
            continuation2.L$0 = coroutine_suspended;
            continuation2.L$1 = obj4;
            continuation2.L$2 = obj2;
            continuation2.L$3 = continuation;
            continuation2.L$4 = obj;
            continuation2.L$5 = flowCollector;
            continuation2.L$6 = next2;
            continuation2.J$0 = longValue2;
            continuation2.label = 1;
            if (continuation.emit(boxLong, continuation2) == obj3) {
                return obj3;
            }
        }
        return Unit.INSTANCE;
    }
}
