package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.flow.internal.CombineKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__ZipKt$combineTransform$6"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4", f = "Zip.kt", i = {0}, l = {265}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
public final class FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4 extends SuspendLambda implements Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow[] $flows;
    final /* synthetic */ Function7 $transform$inlined;
    Object L$0;
    int label;
    private FlowCollector p$;

    public FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4(Flow[] flowArr, Continuation continuation, Function7 function7) {
        this.$flows = flowArr;
        this.$transform$inlined = function7;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation flowKt__ZipKt$combineTransform$$inlined$combineTransform$4 = new FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4(this.$flows, continuation, this.$transform$inlined);
        flowKt__ZipKt$combineTransform$$inlined$combineTransform$4.p$ = (FlowCollector) obj;
        return flowKt__ZipKt$combineTransform$$inlined$combineTransform$4;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            obj = this.p$;
            Flow[] flowArr = this.$flows;
            Function0 flowKt__ZipKt$combineTransform$$inlined$combineTransform$4$1 = new FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4$1(this);
            Function3 anonymousClass2 = new Function3<FlowCollector<? super R>, Object[], Continuation<? super Unit>, Object>(null) {
                Object L$0;
                Object L$1;
                int label;
                private FlowCollector p$;
                private Object[] p$0;

                @NotNull
                public final Continuation<Unit> create(@NotNull FlowCollector<? super R> flowCollector, @NotNull Object[] objArr, @NotNull Continuation<? super Unit> continuation) {
                    Continuation anonymousClass2 = /* anonymous class already generated */;
                    anonymousClass2.p$ = flowCollector;
                    anonymousClass2.p$0 = objArr;
                    return anonymousClass2;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ((AnonymousClass2) create((FlowCollector) obj, (Object[]) obj2, (Continuation) obj3)).invokeSuspend(Unit.INSTANCE);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector flowCollector = this.p$;
                        obj = this.p$0;
                        this.$transform$inlined.invoke(flowCollector, obj[0], obj[1], obj[2], obj[3], obj[4], this);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                @Nullable
                public final Object invokeSuspend$$forInline(@NotNull Object obj) {
                    FlowCollector flowCollector = this.p$;
                    obj = this.p$0;
                    this.$transform$inlined.invoke(flowCollector, obj[0], obj[1], obj[2], obj[3], obj[4], this);
                    return Unit.INSTANCE;
                }
            };
            this.L$0 = obj;
            this.label = 1;
            if (CombineKt.combineInternal(obj, flowArr, flowKt__ZipKt$combineTransform$$inlined$combineTransform$4$1, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        obj = this.p$;
        Flow[] flowArr = this.$flows;
        Function0 flowKt__ZipKt$combineTransform$$inlined$combineTransform$4$1 = new FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4$1(this);
        Function3 anonymousClass2 = /* anonymous class already generated */;
        InlineMarker.mark(0);
        CombineKt.combineInternal(obj, flowArr, flowKt__ZipKt$combineTransform$$inlined$combineTransform$4$1, anonymousClass2, this);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        return Unit.INSTANCE;
    }
}
