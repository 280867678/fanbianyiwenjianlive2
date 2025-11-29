package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\t"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MergeKt$unsafeTransform$$inlined$unsafeFlow$1", "kotlinx/coroutines/flow/FlowKt__MergeKt$map$$inlined$unsafeTransform$1"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__MergeKt$flatMapConcat$$inlined$map$1 implements Flow<Flow<? extends R>> {
    final /* synthetic */ Flow $this_unsafeTransform$inlined;
    final /* synthetic */ Function2 $transform$inlined$1;

    public FlowKt__MergeKt$flatMapConcat$$inlined$map$1(Flow flow, Function2 function2) {
        this.$this_unsafeTransform$inlined = flow;
        this.$transform$inlined$1 = function2;
    }

    @Nullable
    public Object collect(@NotNull final FlowCollector flowCollector, @NotNull Continuation continuation) {
        flowCollector = this.$this_unsafeTransform$inlined.collect(new FlowCollector<T>() {
            @Nullable
            public Object emit(Object obj, @NotNull Continuation continuation) {
                Continuation continuation2;
                Continuation coroutine_suspended;
                int i;
                Continuation invoke;
                Object obj2;
                Object obj3;
                Object obj4;
                Object obj5;
                Object obj6;
                Object obj7;
                Object obj8;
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
                            continuation = flowCollector;
                            Function2 function2 = this.$transform$inlined$1;
                            continuation2.L$0 = this;
                            continuation2.L$1 = obj;
                            continuation2.L$2 = continuation2;
                            continuation2.L$3 = obj;
                            continuation2.L$4 = continuation2;
                            continuation2.L$5 = obj;
                            continuation2.L$6 = continuation;
                            continuation2.L$7 = continuation;
                            continuation2.label = 1;
                            invoke = function2.invoke(obj, continuation2);
                            if (invoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = this;
                            obj3 = obj;
                            obj4 = obj3;
                            obj5 = obj4;
                            obj = continuation;
                            obj6 = continuation2;
                            obj7 = obj6;
                            continuation = invoke;
                            obj8 = obj;
                        } else if (i != 1) {
                            obj = (FlowCollector) continuation2.L$7;
                            obj8 = (FlowCollector) continuation2.L$6;
                            obj3 = continuation2.L$5;
                            obj6 = (AnonymousClass1) continuation2.L$4;
                            obj4 = continuation2.L$3;
                            obj7 = (AnonymousClass1) continuation2.L$2;
                            obj5 = continuation2.L$1;
                            obj2 = (AnonymousClass2) continuation2.L$0;
                            ResultKt.throwOnFailure(continuation);
                        } else if (i != 2) {
                            FlowCollector flowCollector = (FlowCollector) continuation2.L$6;
                            obj = continuation2.L$5;
                            AnonymousClass1 anonymousClass1 = (AnonymousClass1) continuation2.L$4;
                            obj = continuation2.L$3;
                            anonymousClass1 = (AnonymousClass1) continuation2.L$2;
                            obj = continuation2.L$1;
                            AnonymousClass2 anonymousClass2 = (AnonymousClass2) continuation2.L$0;
                            ResultKt.throwOnFailure(continuation);
                            return Unit.INSTANCE;
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        continuation2.L$0 = obj2;
                        continuation2.L$1 = obj5;
                        continuation2.L$2 = obj7;
                        continuation2.L$3 = obj4;
                        continuation2.L$4 = obj6;
                        continuation2.L$5 = obj3;
                        continuation2.L$6 = obj8;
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
                    Object L$5;
                    Object L$6;
                    Object L$7;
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
                    continuation = flowCollector;
                    Function2 function22 = this.$transform$inlined$1;
                    continuation2.L$0 = this;
                    continuation2.L$1 = obj;
                    continuation2.L$2 = continuation2;
                    continuation2.L$3 = obj;
                    continuation2.L$4 = continuation2;
                    continuation2.L$5 = obj;
                    continuation2.L$6 = continuation;
                    continuation2.L$7 = continuation;
                    continuation2.label = 1;
                    invoke = function22.invoke(obj, continuation2);
                    if (invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = this;
                    obj3 = obj;
                    obj4 = obj3;
                    obj5 = obj4;
                    obj = continuation;
                    obj6 = continuation2;
                    obj7 = obj6;
                    continuation = invoke;
                    obj8 = obj;
                } else if (i != 1) {
                    obj = (FlowCollector) continuation2.L$7;
                    obj8 = (FlowCollector) continuation2.L$6;
                    obj3 = continuation2.L$5;
                    obj6 = (AnonymousClass1) continuation2.L$4;
                    obj4 = continuation2.L$3;
                    obj7 = (AnonymousClass1) continuation2.L$2;
                    obj5 = continuation2.L$1;
                    obj2 = (AnonymousClass2) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                } else {
                    FlowCollector flowCollector2 = (FlowCollector) continuation2.L$6;
                    obj = continuation2.L$5;
                    AnonymousClass1 anonymousClass12 = (AnonymousClass1) continuation2.L$4;
                    obj = continuation2.L$3;
                    anonymousClass12 = (AnonymousClass1) continuation2.L$2;
                    obj = continuation2.L$1;
                    AnonymousClass2 anonymousClass22 = (AnonymousClass2) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                    return Unit.INSTANCE;
                }
                continuation2.L$0 = obj2;
                continuation2.L$1 = obj5;
                continuation2.L$2 = obj7;
                continuation2.L$3 = obj4;
                continuation2.L$4 = obj6;
                continuation2.L$5 = obj3;
                continuation2.L$6 = obj8;
                continuation2.label = 2;
                if (obj.emit(continuation, continuation2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }, continuation);
        return flowCollector == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? flowCollector : Unit.INSTANCE;
    }
}
