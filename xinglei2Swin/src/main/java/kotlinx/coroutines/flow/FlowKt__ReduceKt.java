package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a!\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001aE\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001a'\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\b*\b\u0012\u0004\u0012\u0002H\u00010\u0002H@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001aK\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\b*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001ay\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\f*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\r\u001a\u0002H\f2H\b\u0004\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u0011H\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fHHø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001as\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u0016\"\b\b\u0001\u0010\u0001*\u0002H\u0016*\b\u0012\u0004\u0012\u0002H\u00010\u00022F\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0016¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u0011H\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH@ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a!\u0010\u0019\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001a'\u0010\u001a\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\b*\b\u0012\u0004\u0012\u0002H\u00010\u0002H@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"first", "T", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstOrNull", "fold", "R", "initial", "operation", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "acc", "value", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reduce", "S", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "single", "singleOrNull", "kotlinx-coroutines-core"}, k = 5, mv = {1, 1, 16}, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class FlowKt__ReduceKt {
    @org.jetbrains.annotations.Nullable
    public static final <T> java.lang.Object first(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.Flow<? extends T> r1, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: kotlinx.coroutines.flow.FlowKt__ReduceKt.first(kotlinx.coroutines.flow.Flow, kotlin.coroutines.Continuation):java.lang.Object
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = r5 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1;
        if (r0 == 0) goto L_0x0013;
        r0 = r5;
        r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
        r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$1;
        r0.<init>(r5);
        r5 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x003f;
        if (r2 != r3) goto L_0x0037;
        r4 = r0.L$2;
        r4 = (kotlinx.coroutines.flow.Flow) r4;
        r4 = r0.L$1;
        r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4;
        r0 = r0.L$0;
        r0 = (kotlinx.coroutines.flow.Flow) r0;
        kotlin.ResultKt.throwOnFailure(r5);
        goto L_0x0060;
        goto L_0x0060;
        r4 = new java.lang.IllegalStateException;
        r5 = "call to 'resume' before 'invoke' with coroutine";
        r4.<init>(r5);
        throw r4;
        kotlin.ResultKt.throwOnFailure(r5);
        r5 = new kotlin.jvm.internal.Ref$ObjectRef;
        r5.<init>();
        r2 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL;
        r5.element = r2;
        r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collect$1;
        r2.<init>(r5);
        r0.L$0 = r4;
        r0.L$1 = r5;
        r0.L$2 = r4;
        r0.label = r3;
        r4 = r4.collect(r2, r0);
        if (r4 != r1) goto L_0x005f;
        return r1;
        r4 = r5;
        r4 = r4.element;
        r5 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL;
        if (r4 == r5) goto L_0x0067;
        return r4;
        r4 = new java.util.NoSuchElementException;
        r5 = "Expected at least one element";
        r4.<init>(r5);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ReduceKt.first(kotlinx.coroutines.flow.Flow, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @org.jetbrains.annotations.Nullable
    public static final <T> java.lang.Object first(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.Flow<? extends T> r1, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r2, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r3) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: kotlinx.coroutines.flow.FlowKt__ReduceKt.first(kotlinx.coroutines.flow.Flow, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3;
        if (r0 == 0) goto L_0x0013;
        r0 = r6;
        r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
        r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$3;
        r0.<init>(r6);
        r6 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0043;
        if (r2 != r3) goto L_0x003b;
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.flow.Flow) r4;
        r4 = r0.L$2;
        r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4;
        r5 = r0.L$1;
        r5 = (kotlin.jvm.functions.Function2) r5;
        r0 = r0.L$0;
        r0 = (kotlinx.coroutines.flow.Flow) r0;
        kotlin.ResultKt.throwOnFailure(r6);
        goto L_0x0066;
        goto L_0x0066;
        r4 = new java.lang.IllegalStateException;
        r5 = "call to 'resume' before 'invoke' with coroutine";
        r4.<init>(r5);
        throw r4;
        kotlin.ResultKt.throwOnFailure(r6);
        r6 = new kotlin.jvm.internal.Ref$ObjectRef;
        r6.<init>();
        r2 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL;
        r6.element = r2;
        r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collect$2;
        r2.<init>(r5, r6);
        r0.L$0 = r4;
        r0.L$1 = r5;
        r0.L$2 = r6;
        r0.L$3 = r4;
        r0.label = r3;
        r4 = r4.collect(r2, r0);
        if (r4 != r1) goto L_0x0065;
        return r1;
        r4 = r6;
        r4 = r4.element;
        r6 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL;
        if (r4 == r6) goto L_0x006d;
        return r4;
        r4 = new java.util.NoSuchElementException;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r0 = "Expected at least one element matching the predicate ";
        r6.append(r0);
        r6.append(r5);
        r5 = r6.toString();
        r4.<init>(r5);
        throw r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ReduceKt.first(kotlinx.coroutines.flow.Flow, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    @ExperimentalCoroutinesApi
    public static final <S, T extends S> Object reduce(@NotNull Flow<? extends T> flow, @NotNull Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> function3, @NotNull Continuation<? super S> continuation) {
        Continuation continuation2;
        Flow<? extends T> coroutine_suspended;
        int i;
        FlowCollector flowKt__ReduceKt$reduce$$inlined$collect$1;
        if (continuation instanceof FlowKt__ReduceKt$reduce$1) {
            continuation2 = (FlowKt__ReduceKt$reduce$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    continuation = new ObjectRef();
                    continuation.element = NullSurrogateKt.NULL;
                    flowKt__ReduceKt$reduce$$inlined$collect$1 = new FlowKt__ReduceKt$reduce$$inlined$collect$1(continuation, function3);
                    continuation2.L$0 = flow;
                    continuation2.L$1 = function3;
                    continuation2.L$2 = continuation;
                    continuation2.L$3 = flow;
                    continuation2.label = 1;
                    if (flow.collect(flowKt__ReduceKt$reduce$$inlined$collect$1, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flow = continuation;
                } else if (i != 1) {
                    flow = continuation2.L$3;
                    flow = (ObjectRef) continuation2.L$2;
                    function3 = continuation2.L$1;
                    Flow flow2 = (Flow) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flow = flow.element;
                if (flow != NullSurrogateKt.NULL) {
                    return flow;
                }
                throw new NoSuchElementException("Empty flow can't be reduced");
            }
        }
        continuation2 = new FlowKt__ReduceKt$reduce$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = new ObjectRef();
            continuation.element = NullSurrogateKt.NULL;
            flowKt__ReduceKt$reduce$$inlined$collect$1 = new FlowKt__ReduceKt$reduce$$inlined$collect$1(continuation, function3);
            continuation2.L$0 = flow;
            continuation2.L$1 = function3;
            continuation2.L$2 = continuation;
            continuation2.L$3 = flow;
            continuation2.label = 1;
            if (flow.collect(flowKt__ReduceKt$reduce$$inlined$collect$1, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flow = continuation;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flow = continuation2.L$3;
            flow = (ObjectRef) continuation2.L$2;
            function3 = continuation2.L$1;
            Flow flow22 = (Flow) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        flow = flow.element;
        if (flow != NullSurrogateKt.NULL) {
            return flow;
        }
        throw new NoSuchElementException("Empty flow can't be reduced");
    }

    @Nullable
    @ExperimentalCoroutinesApi
    public static final <T, R> Object fold(@NotNull Flow<? extends T> flow, R r, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, @NotNull Continuation<? super R> continuation) {
        Continuation continuation2;
        Flow<? extends T> coroutine_suspended;
        int i;
        FlowCollector flowKt__ReduceKt$fold$$inlined$collect$1;
        if (continuation instanceof FlowKt__ReduceKt$fold$1) {
            continuation2 = (FlowKt__ReduceKt$fold$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    continuation = new ObjectRef();
                    continuation.element = r;
                    flowKt__ReduceKt$fold$$inlined$collect$1 = new FlowKt__ReduceKt$fold$$inlined$collect$1(continuation, function3);
                    continuation2.L$0 = flow;
                    continuation2.L$1 = r;
                    continuation2.L$2 = function3;
                    continuation2.L$3 = continuation;
                    continuation2.L$4 = flow;
                    continuation2.label = 1;
                    if (flow.collect(flowKt__ReduceKt$fold$$inlined$collect$1, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flow = continuation;
                } else if (i != 1) {
                    flow = continuation2.L$4;
                    flow = (ObjectRef) continuation2.L$3;
                    Function3 function32 = (Function3) continuation2.L$2;
                    r = continuation2.L$1;
                    Flow flow2 = (Flow) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return flow.element;
            }
        }
        continuation2 = new FlowKt__ReduceKt$fold$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = new ObjectRef();
            continuation.element = r;
            flowKt__ReduceKt$fold$$inlined$collect$1 = new FlowKt__ReduceKt$fold$$inlined$collect$1(continuation, function3);
            continuation2.L$0 = flow;
            continuation2.L$1 = r;
            continuation2.L$2 = function3;
            continuation2.L$3 = continuation;
            continuation2.L$4 = flow;
            continuation2.label = 1;
            if (flow.collect(flowKt__ReduceKt$fold$$inlined$collect$1, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flow = continuation;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flow = continuation2.L$4;
            flow = (ObjectRef) continuation2.L$3;
            Function3 function322 = (Function3) continuation2.L$2;
            r = continuation2.L$1;
            Flow flow22 = (Flow) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        return flow.element;
    }

    @Nullable
    @ExperimentalCoroutinesApi
    private static final Object fold$$forInline(@NotNull Flow flow, Object obj, @NotNull Function3 function3, @NotNull Continuation continuation) {
        ObjectRef objectRef = new ObjectRef();
        objectRef.element = obj;
        obj = new FlowKt__ReduceKt$fold$$inlined$collect$1(objectRef, function3);
        InlineMarker.mark((int) null);
        flow.collect(obj, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return objectRef.element;
    }

    @Nullable
    public static final <T> Object single(@NotNull Flow<? extends T> flow, @NotNull Continuation<? super T> continuation) {
        Continuation continuation2;
        Flow<? extends T> coroutine_suspended;
        int i;
        FlowCollector flowKt__ReduceKt$single$$inlined$collect$1;
        if (continuation instanceof FlowKt__ReduceKt$single$1) {
            continuation2 = (FlowKt__ReduceKt$single$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    continuation = new ObjectRef();
                    continuation.element = NullSurrogateKt.NULL;
                    flowKt__ReduceKt$single$$inlined$collect$1 = new FlowKt__ReduceKt$single$$inlined$collect$1(continuation);
                    continuation2.L$0 = flow;
                    continuation2.L$1 = continuation;
                    continuation2.L$2 = flow;
                    continuation2.label = 1;
                    if (flow.collect(flowKt__ReduceKt$single$$inlined$collect$1, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flow = continuation;
                } else if (i != 1) {
                    flow = continuation2.L$2;
                    flow = (ObjectRef) continuation2.L$1;
                    Flow flow2 = (Flow) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                flow = flow.element;
                if (flow != NullSurrogateKt.NULL) {
                    return flow;
                }
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        continuation2 = new FlowKt__ReduceKt$single$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = new ObjectRef();
            continuation.element = NullSurrogateKt.NULL;
            flowKt__ReduceKt$single$$inlined$collect$1 = new FlowKt__ReduceKt$single$$inlined$collect$1(continuation);
            continuation2.L$0 = flow;
            continuation2.L$1 = continuation;
            continuation2.L$2 = flow;
            continuation2.label = 1;
            if (flow.collect(flowKt__ReduceKt$single$$inlined$collect$1, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flow = continuation;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flow = continuation2.L$2;
            flow = (ObjectRef) continuation2.L$1;
            Flow flow22 = (Flow) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        flow = flow.element;
        if (flow != NullSurrogateKt.NULL) {
            return flow;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    @Nullable
    public static final <T> Object singleOrNull(@NotNull Flow<? extends T> flow, @NotNull Continuation<? super T> continuation) {
        Continuation continuation2;
        Flow<? extends T> coroutine_suspended;
        int i;
        FlowCollector flowKt__ReduceKt$singleOrNull$$inlined$collect$1;
        if (continuation instanceof FlowKt__ReduceKt$singleOrNull$1) {
            continuation2 = (FlowKt__ReduceKt$singleOrNull$1) continuation;
            int i2 = continuation2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                continuation2.label = i2 - Integer.MIN_VALUE;
                continuation = continuation2.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = continuation2.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(continuation);
                    continuation = new ObjectRef();
                    continuation.element = null;
                    flowKt__ReduceKt$singleOrNull$$inlined$collect$1 = new FlowKt__ReduceKt$singleOrNull$$inlined$collect$1(continuation);
                    continuation2.L$0 = flow;
                    continuation2.L$1 = continuation;
                    continuation2.L$2 = flow;
                    continuation2.label = 1;
                    if (flow.collect(flowKt__ReduceKt$singleOrNull$$inlined$collect$1, continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    flow = continuation;
                } else if (i != 1) {
                    flow = continuation2.L$2;
                    flow = (ObjectRef) continuation2.L$1;
                    Flow flow2 = (Flow) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return flow.element;
            }
        }
        continuation2 = new FlowKt__ReduceKt$singleOrNull$1(continuation);
        continuation = continuation2.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = continuation2.label;
        if (i != 0) {
            ResultKt.throwOnFailure(continuation);
            continuation = new ObjectRef();
            continuation.element = null;
            flowKt__ReduceKt$singleOrNull$$inlined$collect$1 = new FlowKt__ReduceKt$singleOrNull$$inlined$collect$1(continuation);
            continuation2.L$0 = flow;
            continuation2.L$1 = continuation;
            continuation2.L$2 = flow;
            continuation2.label = 1;
            if (flow.collect(flowKt__ReduceKt$singleOrNull$$inlined$collect$1, continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            flow = continuation;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            flow = continuation2.L$2;
            flow = (ObjectRef) continuation2.L$1;
            Flow flow22 = (Flow) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        return flow.element;
    }

    @org.jetbrains.annotations.Nullable
    public static final <T> java.lang.Object firstOrNull(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.Flow<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r5 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r5;
        r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$1;
        r0.<init>(r5);
    L_0x0018:
        r5 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x003d;
    L_0x0023:
        if (r2 != r3) goto L_0x0035;
    L_0x0025:
        r4 = r0.L$2;
        r4 = (kotlinx.coroutines.flow.Flow) r4;
        r4 = r0.L$1;
        r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4;
        r0 = r0.L$0;
        r0 = (kotlinx.coroutines.flow.Flow) r0;
        kotlin.ResultKt.throwOnFailure(r5);	 Catch:{ AbortFlowException -> 0x005d }
        goto L_0x005d;
    L_0x0035:
        r4 = new java.lang.IllegalStateException;
        r5 = "call to 'resume' before 'invoke' with coroutine";
        r4.<init>(r5);
        throw r4;
    L_0x003d:
        kotlin.ResultKt.throwOnFailure(r5);
        r5 = new kotlin.jvm.internal.Ref$ObjectRef;
        r5.<init>();
        r2 = 0;
        r5.element = r2;
        r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collect$1;	 Catch:{ AbortFlowException -> 0x005c }
        r2.<init>(r5);	 Catch:{ AbortFlowException -> 0x005c }
        r0.L$0 = r4;	 Catch:{ AbortFlowException -> 0x005c }
        r0.L$1 = r5;	 Catch:{ AbortFlowException -> 0x005c }
        r0.L$2 = r4;	 Catch:{ AbortFlowException -> 0x005c }
        r0.label = r3;	 Catch:{ AbortFlowException -> 0x005c }
        r4 = r4.collect(r2, r0);	 Catch:{ AbortFlowException -> 0x005c }
        if (r4 != r1) goto L_0x005c;
    L_0x005b:
        return r1;
    L_0x005c:
        r4 = r5;
    L_0x005d:
        r4 = r4.element;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull(kotlinx.coroutines.flow.Flow, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @org.jetbrains.annotations.Nullable
    public static final <T> java.lang.Object firstOrNull(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.Flow<? extends T> r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super T, ? super kotlin.coroutines.Continuation<? super java.lang.Boolean>, ? extends java.lang.Object> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super T> r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r6;
        r0 = (kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$3;
        r0.<init>(r6);
    L_0x0018:
        r6 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0041;
    L_0x0023:
        if (r2 != r3) goto L_0x0039;
    L_0x0025:
        r4 = r0.L$3;
        r4 = (kotlinx.coroutines.flow.Flow) r4;
        r4 = r0.L$2;
        r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4;
        r5 = r0.L$1;
        r5 = (kotlin.jvm.functions.Function2) r5;
        r5 = r0.L$0;
        r5 = (kotlinx.coroutines.flow.Flow) r5;
        kotlin.ResultKt.throwOnFailure(r6);	 Catch:{ AbortFlowException -> 0x0063 }
        goto L_0x0063;
    L_0x0039:
        r4 = new java.lang.IllegalStateException;
        r5 = "call to 'resume' before 'invoke' with coroutine";
        r4.<init>(r5);
        throw r4;
    L_0x0041:
        kotlin.ResultKt.throwOnFailure(r6);
        r6 = new kotlin.jvm.internal.Ref$ObjectRef;
        r6.<init>();
        r2 = 0;
        r6.element = r2;
        r2 = new kotlinx.coroutines.flow.FlowKt__ReduceKt$firstOrNull$$inlined$collect$2;	 Catch:{ AbortFlowException -> 0x0062 }
        r2.<init>(r5, r6);	 Catch:{ AbortFlowException -> 0x0062 }
        r0.L$0 = r4;	 Catch:{ AbortFlowException -> 0x0062 }
        r0.L$1 = r5;	 Catch:{ AbortFlowException -> 0x0062 }
        r0.L$2 = r6;	 Catch:{ AbortFlowException -> 0x0062 }
        r0.L$3 = r4;	 Catch:{ AbortFlowException -> 0x0062 }
        r0.label = r3;	 Catch:{ AbortFlowException -> 0x0062 }
        r4 = r4.collect(r2, r0);	 Catch:{ AbortFlowException -> 0x0062 }
        if (r4 != r1) goto L_0x0062;
    L_0x0061:
        return r1;
    L_0x0062:
        r4 = r6;
    L_0x0063:
        r4 = r4.element;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ReduceKt.firstOrNull(kotlinx.coroutines.flow.Flow, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
