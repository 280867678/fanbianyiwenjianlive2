package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ Function3 $action$inlined;
    final /* synthetic */ Flow $this_catch$inlined;

    @Nullable
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        Object coroutine_suspended;
        int i;
        FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
        Object obj;
        Object obj2;
        Throwable th;
        Function3 function3;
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
                    continuation = this.$this_catch$inlined;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = flowCollector;
                    anonymousClass1.L$2 = anonymousClass1;
                    anonymousClass1.L$3 = flowCollector;
                    anonymousClass1.label = 1;
                    continuation = FlowKt.catchImpl(continuation, flowCollector, anonymousClass1);
                    if (continuation == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = this;
                    obj = flowCollector;
                    obj2 = anonymousClass1;
                } else if (i != 1) {
                    flowCollector = anonymousClass1.L$3;
                    obj2 = (Continuation) anonymousClass1.L$2;
                    obj = (FlowCollector) anonymousClass1.L$1;
                    flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else if (i != 2) {
                    Throwable th2 = (Throwable) anonymousClass1.L$4;
                    flowCollector = anonymousClass1.L$3;
                    Continuation continuation2 = (Continuation) anonymousClass1.L$2;
                    flowCollector = anonymousClass1.L$1;
                    FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$12 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(continuation);
                    return Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) continuation;
                if (th != null) {
                    function3 = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.$action$inlined;
                    anonymousClass1.L$0 = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
                    anonymousClass1.L$1 = obj;
                    anonymousClass1.L$2 = obj2;
                    anonymousClass1.L$3 = flowCollector;
                    anonymousClass1.L$4 = th;
                    anonymousClass1.label = 2;
                    if (function3.invoke(flowCollector, th, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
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
                return this.collect(null, this);
            }
        };
        continuation = anonymousClass1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = anonymousClass1.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = this.$this_catch$inlined;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = flowCollector;
            anonymousClass1.L$2 = anonymousClass1;
            anonymousClass1.L$3 = flowCollector;
            anonymousClass1.label = 1;
            continuation = FlowKt.catchImpl(continuation, flowCollector, anonymousClass1);
            if (continuation == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = this;
            obj = flowCollector;
            obj2 = anonymousClass1;
        } else if (i != 1) {
            flowCollector = anonymousClass1.L$3;
            obj2 = (Continuation) anonymousClass1.L$2;
            obj = (FlowCollector) anonymousClass1.L$1;
            flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) anonymousClass1.L$0;
            ResultKt.throwOnFailure(continuation);
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            Throwable th22 = (Throwable) anonymousClass1.L$4;
            flowCollector = anonymousClass1.L$3;
            Continuation continuation22 = (Continuation) anonymousClass1.L$2;
            flowCollector = anonymousClass1.L$1;
            FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$122 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) anonymousClass1.L$0;
            ResultKt.throwOnFailure(continuation);
            return Unit.INSTANCE;
        }
        th = (Throwable) continuation;
        if (th != null) {
            function3 = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.$action$inlined;
            anonymousClass1.L$0 = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
            anonymousClass1.L$1 = obj;
            anonymousClass1.L$2 = obj2;
            anonymousClass1.L$3 = flowCollector;
            anonymousClass1.L$4 = th;
            anonymousClass1.label = 2;
            if (function3.invoke(flowCollector, th, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(Flow flow, Function3 function3) {
        this.$this_catch$inlined = flow;
        this.$action$inlined = function3;
    }
}
