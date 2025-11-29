package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__DistinctKt$$special$$inlined$collect$1"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1 implements FlowCollector<T> {
    final /* synthetic */ ObjectRef $previousKey$inlined;
    final /* synthetic */ FlowCollector $this_unsafeFlow$inlined;
    final /* synthetic */ FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1 this$0;

    @Nullable
    public Object emit(Object obj, @NotNull Continuation continuation) {
        Continuation continuation2;
        Object coroutine_suspended;
        int i;
        FlowCollector flowCollector;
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
                    continuation = this.this$0.$keySelector$inlined.invoke(obj);
                    Symbol symbol = this.$previousKey$inlined.element;
                    if (symbol == NullSurrogateKt.NULL || !((Boolean) this.this$0.$areEquivalent$inlined.invoke(symbol, continuation)).booleanValue()) {
                        this.$previousKey$inlined.element = continuation;
                        flowCollector = this.$this_unsafeFlow$inlined;
                        continuation2.L$0 = this;
                        continuation2.L$1 = obj;
                        continuation2.L$2 = continuation2;
                        continuation2.L$3 = obj;
                        continuation2.L$4 = continuation;
                        continuation2.label = 1;
                        if (flowCollector.emit(obj, continuation2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (i != 1) {
                    obj = continuation2.L$4;
                    obj = continuation2.L$3;
                    AnonymousClass1 anonymousClass1 = (AnonymousClass1) continuation2.L$2;
                    obj = continuation2.L$1;
                    FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1 flowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1 = (FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
            continuation = this.this$0.$keySelector$inlined.invoke(obj);
            Symbol symbol2 = this.$previousKey$inlined.element;
            this.$previousKey$inlined.element = continuation;
            flowCollector = this.$this_unsafeFlow$inlined;
            continuation2.L$0 = this;
            continuation2.L$1 = obj;
            continuation2.L$2 = continuation2;
            continuation2.L$3 = obj;
            continuation2.L$4 = continuation;
            continuation2.label = 1;
            if (flowCollector.emit(obj, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            obj = continuation2.L$4;
            obj = continuation2.L$3;
            AnonymousClass1 anonymousClass12 = (AnonymousClass1) continuation2.L$2;
            obj = continuation2.L$1;
            FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1 flowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$12 = (FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        return Unit.INSTANCE;
    }

    public FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1$lambda$1(FlowCollector flowCollector, ObjectRef objectRef, FlowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1 flowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1) {
        this.$this_unsafeFlow$inlined = flowCollector;
        this.$previousKey$inlined = objectRef;
        this.this$0 = flowKt__DistinctKt$distinctUntilChangedBy$$inlined$unsafeFlow$1;
    }

    @Nullable
    public Object emit$$forInline(Object obj, @NotNull Continuation continuation) {
        InlineMarker.mark(4);
        AnonymousClass1 anonymousClass1 = /* anonymous class already generated */;
        InlineMarker.mark(5);
        Object invoke = this.this$0.$keySelector$inlined.invoke(obj);
        Symbol symbol = this.$previousKey$inlined.element;
        if (symbol == NullSurrogateKt.NULL || !((Boolean) this.this$0.$areEquivalent$inlined.invoke(symbol, invoke)).booleanValue()) {
            this.$previousKey$inlined.element = invoke;
            FlowCollector flowCollector = this.$this_unsafeFlow$inlined;
            InlineMarker.mark(0);
            obj = flowCollector.emit(obj, continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            Unit unit = (Unit) obj;
        }
        return Unit.INSTANCE;
    }
}
