package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ Function2 $action$inlined;
    final /* synthetic */ Flow $this_onStart$inlined;

    @Nullable
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        Continuation continuation2;
        Object coroutine_suspended;
        int i;
        SafeCollector safeCollector;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        Object obj;
        Object obj2;
        FlowCollector flowCollector2;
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
                    safeCollector = new SafeCollector(flowCollector, continuation2.getContext());
                    try {
                        continuation = this.$action$inlined;
                        continuation2.L$0 = this;
                        continuation2.L$1 = flowCollector;
                        continuation2.L$2 = continuation2;
                        continuation2.L$3 = flowCollector;
                        continuation2.L$4 = safeCollector;
                        continuation2.label = 1;
                        if (continuation.invoke(safeCollector, continuation2) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this;
                        obj = flowCollector;
                        obj2 = continuation2;
                        flowCollector = safeCollector;
                        flowCollector2 = obj;
                    } catch (Throwable th) {
                        continuation = th;
                        safeCollector.releaseIntercepted();
                        throw continuation;
                    }
                } else if (i != 1) {
                    flowCollector = (SafeCollector) continuation2.L$4;
                    flowCollector2 = (FlowCollector) continuation2.L$3;
                    obj2 = (Continuation) continuation2.L$2;
                    obj = (FlowCollector) continuation2.L$1;
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) continuation2.L$0;
                    try {
                        ResultKt.throwOnFailure(continuation);
                    } catch (Throwable th2) {
                        continuation = th2;
                        safeCollector = flowCollector;
                        safeCollector.releaseIntercepted();
                        throw continuation;
                    }
                } else if (i != 2) {
                    SafeCollector safeCollector2 = (SafeCollector) continuation2.L$4;
                    flowCollector = continuation2.L$3;
                    Continuation continuation3 = (Continuation) continuation2.L$2;
                    flowCollector = continuation2.L$1;
                    FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$12 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    return Unit.INSTANCE;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flowCollector.releaseIntercepted();
                continuation = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.$this_onStart$inlined;
                continuation2.L$0 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
                continuation2.L$1 = obj;
                continuation2.L$2 = obj2;
                continuation2.L$3 = flowCollector2;
                continuation2.L$4 = flowCollector;
                continuation2.label = 2;
                if (continuation.collect(flowCollector2, continuation2) == coroutine_suspended) {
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
                return this.collect(null, this);
            }
        };
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            safeCollector = new SafeCollector(flowCollector, continuation2.getContext());
            continuation = this.$action$inlined;
            continuation2.L$0 = this;
            continuation2.L$1 = flowCollector;
            continuation2.L$2 = continuation2;
            continuation2.L$3 = flowCollector;
            continuation2.L$4 = safeCollector;
            continuation2.label = 1;
            if (continuation.invoke(safeCollector, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this;
            obj = flowCollector;
            obj2 = continuation2;
            flowCollector = safeCollector;
            flowCollector2 = obj;
        } else if (i != 1) {
            flowCollector = (SafeCollector) continuation2.L$4;
            flowCollector2 = (FlowCollector) continuation2.L$3;
            obj2 = (Continuation) continuation2.L$2;
            obj = (FlowCollector) continuation2.L$1;
            flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        } else if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            SafeCollector safeCollector22 = (SafeCollector) continuation2.L$4;
            flowCollector = continuation2.L$3;
            Continuation continuation32 = (Continuation) continuation2.L$2;
            flowCollector = continuation2.L$1;
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$122 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
            return Unit.INSTANCE;
        }
        flowCollector.releaseIntercepted();
        continuation = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.$this_onStart$inlined;
        continuation2.L$0 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        continuation2.L$1 = obj;
        continuation2.L$2 = obj2;
        continuation2.L$3 = flowCollector2;
        continuation2.L$4 = flowCollector;
        continuation2.label = 2;
        if (continuation.collect(flowCollector2, continuation2) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1(Flow flow, Function2 function2) {
        this.$this_onStart$inlined = flow;
        this.$action$inlined = function2;
    }
}
