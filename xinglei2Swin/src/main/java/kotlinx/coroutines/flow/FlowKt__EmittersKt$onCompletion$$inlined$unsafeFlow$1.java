package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ Function3 $action$inlined;
    final /* synthetic */ Flow $this_onCompletion$inlined;

    public FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(Flow flow, Function3 function3) {
        this.$this_onCompletion$inlined = flow;
        this.$action$inlined = function3;
    }

    @Nullable
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        Continuation continuation2;
        Continuation coroutine_suspended;
        int i;
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
        Object obj;
        Object obj2;
        FlowCollector throwingCollector;
        Function3 function3;
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$12;
        SafeCollector safeCollector;
        SafeCollector safeCollector2;
        Throwable th;
        Function3 function32;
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
                    try {
                        continuation = this.$this_onCompletion$inlined;
                        continuation2.L$0 = this;
                        continuation2.L$1 = flowCollector;
                        continuation2.L$2 = continuation2;
                        continuation2.L$3 = flowCollector;
                        continuation2.label = 1;
                        continuation = FlowKt.catchImpl(continuation, flowCollector, continuation2);
                        if (continuation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                        obj = flowCollector;
                        obj2 = continuation2;
                    } catch (Continuation continuation3) {
                        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                        obj = flowCollector;
                        obj2 = continuation2;
                        flowCollector = continuation3;
                        continuation3 = obj;
                        throwingCollector = new ThrowingCollector(flowCollector);
                        function3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
                        continuation2.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
                        continuation2.L$1 = obj;
                        continuation2.L$2 = obj2;
                        continuation2.L$3 = continuation3;
                        continuation2.L$4 = flowCollector;
                        continuation2.label = 2;
                        if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(throwingCollector, function3, null, continuation2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw flowCollector;
                    }
                } else if (i != 1) {
                    flowCollector = continuation2.L$3;
                    obj2 = (Continuation) continuation2.L$2;
                    obj = (FlowCollector) continuation2.L$1;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation3);
                    } catch (Continuation continuation32) {
                        Continuation continuation4 = continuation32;
                        continuation32 = flowCollector;
                        flowCollector = continuation4;
                        throwingCollector = new ThrowingCollector(flowCollector);
                        function3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
                        continuation2.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
                        continuation2.L$1 = obj;
                        continuation2.L$2 = obj2;
                        continuation2.L$3 = continuation32;
                        continuation2.L$4 = flowCollector;
                        continuation2.label = 2;
                        if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(throwingCollector, function3, null, continuation2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        throw flowCollector;
                    }
                } else if (i != 2) {
                    flowCollector = (Throwable) continuation2.L$4;
                    FlowCollector flowCollector2 = (FlowCollector) continuation2.L$3;
                    coroutine_suspended = (Continuation) continuation2.L$2;
                    flowCollector2 = (FlowCollector) continuation2.L$1;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$12 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation32);
                    throw flowCollector;
                } else if (i != 3) {
                    flowCollector = (Throwable) continuation2.L$5;
                    safeCollector = (SafeCollector) continuation2.L$4;
                    FlowCollector flowCollector3 = (FlowCollector) continuation2.L$3;
                    Continuation continuation5 = (Continuation) continuation2.L$2;
                    flowCollector3 = (FlowCollector) continuation2.L$1;
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$12 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation32);
                        safeCollector.releaseIntercepted();
                        if (flowCollector != null) {
                            return Unit.INSTANCE;
                        }
                        throw flowCollector;
                    } catch (Throwable th2) {
                        flowCollector = th2;
                        safeCollector2 = safeCollector;
                        safeCollector2.releaseIntercepted();
                        throw flowCollector;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) continuation32;
                safeCollector2 = new SafeCollector(flowCollector, continuation2.getContext());
                function32 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
                continuation2.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
                continuation2.L$1 = obj;
                continuation2.L$2 = obj2;
                continuation2.L$3 = flowCollector;
                continuation2.L$4 = safeCollector2;
                continuation2.L$5 = th;
                continuation2.label = 3;
                if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(safeCollector2, function32, th, continuation2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                flowCollector = th;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                if (flowCollector != null) {
                    return Unit.INSTANCE;
                }
                throw flowCollector;
            }
        }
        continuation2 = new ContinuationImpl(continuation32) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object result;

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.collect(null, this);
            }
        };
        continuation32 = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation32);
            continuation32 = this.$this_onCompletion$inlined;
            continuation2.L$0 = this;
            continuation2.L$1 = flowCollector;
            continuation2.L$2 = continuation2;
            continuation2.L$3 = flowCollector;
            continuation2.label = 1;
            continuation32 = FlowKt.catchImpl(continuation32, flowCollector, continuation2);
            if (continuation32 == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
            obj = flowCollector;
            obj2 = continuation2;
        } else if (i != 1) {
            flowCollector = continuation2.L$3;
            obj2 = (Continuation) continuation2.L$2;
            obj = (FlowCollector) continuation2.L$1;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation32);
        } else if (i != 2) {
            flowCollector = (Throwable) continuation2.L$4;
            FlowCollector flowCollector22 = (FlowCollector) continuation2.L$3;
            coroutine_suspended = (Continuation) continuation2.L$2;
            flowCollector22 = (FlowCollector) continuation2.L$1;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$12 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation32);
            throw flowCollector;
        } else if (i != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flowCollector = (Throwable) continuation2.L$5;
            safeCollector = (SafeCollector) continuation2.L$4;
            FlowCollector flowCollector32 = (FlowCollector) continuation2.L$3;
            Continuation continuation52 = (Continuation) continuation2.L$2;
            flowCollector32 = (FlowCollector) continuation2.L$1;
            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$12 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation32);
            safeCollector.releaseIntercepted();
            if (flowCollector != null) {
                return Unit.INSTANCE;
            }
            throw flowCollector;
        }
        th = (Throwable) continuation32;
        safeCollector2 = new SafeCollector(flowCollector, continuation2.getContext());
        try {
            function32 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
            continuation2.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
            continuation2.L$1 = obj;
            continuation2.L$2 = obj2;
            continuation2.L$3 = flowCollector;
            continuation2.L$4 = safeCollector2;
            continuation2.L$5 = th;
            continuation2.label = 3;
            if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(safeCollector2, function32, th, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowCollector = th;
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            if (flowCollector != null) {
                return Unit.INSTANCE;
            }
            throw flowCollector;
        } catch (Throwable th3) {
            flowCollector = th3;
            safeCollector2.releaseIntercepted();
            throw flowCollector;
        }
    }
}
