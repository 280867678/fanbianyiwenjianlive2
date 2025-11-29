package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$combine$3"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__MigrationKt$combineLatest$$inlined$combine$3 implements Flow<R> {
    final /* synthetic */ Flow[] $flows$inlined;
    final /* synthetic */ Function6 $transform$inlined$1;

    public FlowKt__MigrationKt$combineLatest$$inlined$combine$3(Flow[] flowArr, Function6 function6) {
        this.$flows$inlined = flowArr;
        this.$transform$inlined$1 = function6;
    }

    @Nullable
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        flowCollector = CombineKt.combineInternal(flowCollector, this.$flows$inlined, new Function0<Object[]>() {
            @NotNull
            public final Object[] invoke() {
                return new Object[this.$flows$inlined.length];
            }
        }, new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            private FlowCollector p$;
            private Object[] p$0;

            @NotNull
            public final Continuation<Unit> create(@NotNull FlowCollector<? super R> flowCollector, @NotNull Object[] objArr, @NotNull Continuation<? super Unit> continuation) {
                Continuation anonymousClass3 = /* anonymous class already generated */;
                anonymousClass3.p$ = flowCollector;
                anonymousClass3.p$0 = objArr;
                return anonymousClass3;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ((AnonymousClass3) create((FlowCollector) obj, (Object[]) obj2, (Continuation) obj3)).invokeSuspend(Unit.INSTANCE);
            }

            @Nullable
            public final Object invokeSuspend$$forInline(@NotNull Object obj) {
                obj = this.p$;
                Object[] objArr = this.p$0;
                Function6 function6 = this.$transform$inlined$1;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                Object obj4 = objArr[2];
                Object obj5 = objArr[3];
                Object obj6 = objArr[4];
                InlineMarker.mark(0);
                Object invoke = function6.invoke(obj2, obj3, obj4, obj5, obj6, this);
                InlineMarker.mark(1);
                InlineMarker.mark(0);
                obj.emit(invoke, this);
                InlineMarker.mark(2);
                InlineMarker.mark(1);
                return Unit.INSTANCE;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                FlowCollector flowCollector;
                Object invoke;
                Object obj2;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    flowCollector = this.p$;
                    obj = this.p$0;
                    Function6 function6 = this.$transform$inlined$1;
                    Object obj3 = obj[0];
                    Object obj4 = obj[1];
                    Object obj5 = obj[2];
                    Object obj6 = obj[3];
                    Object obj7 = obj[4];
                    this.L$0 = flowCollector;
                    this.L$1 = obj;
                    this.L$2 = this;
                    this.L$3 = obj;
                    this.L$4 = flowCollector;
                    this.label = 1;
                    invoke = function6.invoke(obj3, obj4, obj5, obj6, obj7, this);
                    if (invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = flowCollector;
                    Object obj8 = invoke;
                    invoke = obj;
                    obj = obj8;
                } else if (i == 1) {
                    flowCollector = (FlowCollector) this.L$4;
                    Object[] objArr = (Object[]) this.L$3;
                    Continuation continuation = (Continuation) this.L$2;
                    invoke = (Object[]) this.L$1;
                    obj2 = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    Object[] objArr2 = (Object[]) this.L$1;
                    FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this.L$0 = obj2;
                this.L$1 = invoke;
                this.label = 2;
                if (flowCollector.emit(obj, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }, continuation);
        if (flowCollector == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return flowCollector;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object collect$$forInline(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        InlineMarker.mark(4);
        AnonymousClass1 anonymousClass1 = new ContinuationImpl(continuation) {
            int label;
            /* synthetic */ Object result;

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.collect(null, this);
            }
        };
        InlineMarker.mark(5);
        Flow[] flowArr = this.$flows$inlined;
        Function0 anonymousClass2 = /* anonymous class already generated */;
        Function3 anonymousClass3 = /* anonymous class already generated */;
        InlineMarker.mark(0);
        CombineKt.combineInternal(flowCollector, flowArr, anonymousClass2, anonymousClass3, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }
}
