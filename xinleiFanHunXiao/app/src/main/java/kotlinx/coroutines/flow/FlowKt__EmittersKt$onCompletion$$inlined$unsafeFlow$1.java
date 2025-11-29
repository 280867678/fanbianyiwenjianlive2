package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ Function3 $action$inlined;
    final /* synthetic */ Flow $this_onCompletion$inlined;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¨\u0006\b"}, d2 = {"collect", "", ExifInterface.GPS_DIRECTION_TRUE, "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "continuation", "Lkotlin/coroutines/Continuation;", "", "kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1"}, k = 3, mv = {1, 1, 16})
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {114, 122, 128}, m = "collect", n = {"this", "collector", "continuation", "$receiver", "this", "collector", "continuation", "$receiver", "e", "this", "collector", "continuation", "$receiver", "safeCollector", "exception"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(Flow flow, Function3 function3) {
        this.$this_onCompletion$inlined = flow;
        this.$action$inlined = function3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // kotlinx.coroutines.flow.Flow
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
        AnonymousClass1 r0;
        Object coroutine_suspended;
        int i;
        Throwable th;
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
        FlowCollector flowCollector2;
        Object obj;
        ThrowingCollector throwingCollector;
        Function3 function3;
        Throwable th2;
        SafeCollector safeCollector;
        Throwable th3;
        SafeCollector safeCollector2;
        Throwable th4;
        Function3 function32;
        try {
            if (continuation instanceof AnonymousClass1) {
                r0 = (AnonymousClass1) continuation;
                int i2 = r0.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    r0.label = i2 - Integer.MIN_VALUE;
                    Object obj2 = r0.result;
                    coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = r0.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj2);
                        try {
                            Flow flow = this.$this_onCompletion$inlined;
                            r0.L$0 = this;
                            r0.L$1 = flowCollector;
                            r0.L$2 = r0;
                            r0.L$3 = flowCollector;
                            r0.label = 1;
                            obj2 = FlowKt.catchImpl(flow, flowCollector, r0);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                            flowCollector2 = flowCollector;
                            obj = r0;
                        } catch (Throwable th5) {
                            th = th5;
                            flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                            flowCollector2 = flowCollector;
                            obj = r0;
                            flowCollector = flowCollector2;
                            throwingCollector = new ThrowingCollector(th);
                            function3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
                            r0.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
                            r0.L$1 = flowCollector2;
                            r0.L$2 = obj;
                            r0.L$3 = flowCollector;
                            r0.L$4 = th;
                            r0.label = 2;
                            if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(throwingCollector, function3, null, r0) != coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            throw th;
                        }
                    } else if (i == 1) {
                        flowCollector = (FlowCollector) r0.L$3;
                        obj = (Continuation) r0.L$2;
                        flowCollector2 = (FlowCollector) r0.L$1;
                        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) r0.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                        } catch (Throwable th6) {
                            th = th6;
                            throwingCollector = new ThrowingCollector(th);
                            function3 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
                            r0.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
                            r0.L$1 = flowCollector2;
                            r0.L$2 = obj;
                            r0.L$3 = flowCollector;
                            r0.L$4 = th;
                            r0.label = 2;
                            if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(throwingCollector, function3, null, r0) != coroutine_suspended) {
                            }
                        }
                    } else if (i == 2) {
                        Throwable th7 = (Throwable) r0.L$4;
                        FlowCollector flowCollector3 = (FlowCollector) r0.L$3;
                        Continuation continuation2 = (Continuation) r0.L$2;
                        FlowCollector flowCollector4 = (FlowCollector) r0.L$1;
                        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$12 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) r0.L$0;
                        ResultKt.throwOnFailure(obj2);
                        throw th7;
                    } else if (i == 3) {
                        th3 = (Throwable) r0.L$5;
                        safeCollector2 = (SafeCollector) r0.L$4;
                        FlowCollector flowCollector5 = (FlowCollector) r0.L$3;
                        Continuation continuation3 = (Continuation) r0.L$2;
                        FlowCollector flowCollector6 = (FlowCollector) r0.L$1;
                        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$13 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) r0.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            safeCollector2.releaseIntercepted();
                            if (th3 != null) {
                                return Unit.INSTANCE;
                            }
                            throw th3;
                        } catch (Throwable th8) {
                            th2 = th8;
                            safeCollector = safeCollector2;
                            safeCollector.releaseIntercepted();
                            throw th2;
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th4 = (Throwable) obj2;
                    safeCollector = new SafeCollector(flowCollector, r0.getContext());
                    function32 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
                    r0.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
                    r0.L$1 = flowCollector2;
                    r0.L$2 = obj;
                    r0.L$3 = flowCollector;
                    r0.L$4 = safeCollector;
                    r0.L$5 = th4;
                    r0.label = 3;
                    if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(safeCollector, function32, th4, r0) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    th3 = th4;
                    safeCollector2 = safeCollector;
                    safeCollector2.releaseIntercepted();
                    if (th3 != null) {
                    }
                }
            }
            function32 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.$action$inlined;
            r0.L$0 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
            r0.L$1 = flowCollector2;
            r0.L$2 = obj;
            r0.L$3 = flowCollector;
            r0.L$4 = safeCollector;
            r0.L$5 = th4;
            r0.label = 3;
            if (FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt(safeCollector, function32, th4, r0) != coroutine_suspended) {
            }
        } catch (Throwable th9) {
            th2 = th9;
            safeCollector.releaseIntercepted();
            throw th2;
        }
        r0 = new AnonymousClass1(continuation);
        Object obj22 = r0.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = r0.label;
        if (i != 0) {
        }
        th4 = (Throwable) obj22;
        safeCollector = new SafeCollector(flowCollector, r0.getContext());
    }
}
