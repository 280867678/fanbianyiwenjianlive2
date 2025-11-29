package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.selects.SelectBuilderImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "downstream", "Lkotlinx/coroutines/flow/FlowCollector;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounce$2", f = "Delay.kt", i = {0, 0, 0, 0}, l = {185}, m = "invokeSuspend", n = {"$this$scopedFlow", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3"})
final class FlowKt__DelayKt$debounce$2 extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow $this_debounce;
    final /* synthetic */ long $timeoutMillis;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    private CoroutineScope p$;
    private FlowCollector p$0;

    FlowKt__DelayKt$debounce$2(Flow flow, long j, Continuation continuation) {
        this.$this_debounce = flow;
        this.$timeoutMillis = j;
        super(3, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull CoroutineScope coroutineScope, @NotNull FlowCollector<? super T> flowCollector, @NotNull Continuation<? super Unit> continuation) {
        Continuation flowKt__DelayKt$debounce$2 = new FlowKt__DelayKt$debounce$2(this.$this_debounce, this.$timeoutMillis, continuation);
        flowKt__DelayKt$debounce$2.p$ = coroutineScope;
        flowKt__DelayKt$debounce$2.p$0 = flowCollector;
        return flowKt__DelayKt$debounce$2;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((FlowKt__DelayKt$debounce$2) create((CoroutineScope) obj, (FlowCollector) obj2, (Continuation) obj3)).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        FlowCollector flowCollector;
        ReceiveChannel produce$default;
        ObjectRef objectRef;
        Object obj2;
        Object obj3;
        FlowKt__DelayKt$debounce$2 flowKt__DelayKt$debounce$2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = r1.p$;
            flowCollector = r1.p$0;
            produce$default = ProduceKt.produce$default(coroutineScope, null, -1, new FlowKt__DelayKt$debounce$2$values$1(r1, null), 1, null);
            objectRef = new ObjectRef();
            objectRef.element = null;
            obj2 = coroutine_suspended;
            obj3 = coroutineScope;
        } else if (i == 1) {
            flowKt__DelayKt$debounce$2 = (FlowKt__DelayKt$debounce$2) r1.L$4;
            ObjectRef objectRef2 = (ObjectRef) r1.L$3;
            produce$default = (ReceiveChannel) r1.L$2;
            FlowCollector flowCollector2 = (FlowCollector) r1.L$1;
            obj3 = (CoroutineScope) r1.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            flowCollector = flowCollector2;
            objectRef = objectRef2;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        flowKt__DelayKt$debounce$2 = r1;
        while (objectRef.element != NullSurrogateKt.DONE) {
            flowKt__DelayKt$debounce$2.L$0 = obj3;
            flowKt__DelayKt$debounce$2.L$1 = flowCollector;
            flowKt__DelayKt$debounce$2.L$2 = produce$default;
            flowKt__DelayKt$debounce$2.L$3 = objectRef;
            flowKt__DelayKt$debounce$2.L$4 = flowKt__DelayKt$debounce$2;
            flowKt__DelayKt$debounce$2.label = 1;
            SelectBuilderImpl selectBuilderImpl = new SelectBuilderImpl(flowKt__DelayKt$debounce$2);
            try {
                selectBuilderImpl.invoke(produce$default.getOnReceiveOrNull(), new FlowKt__DelayKt$debounce$2$invokeSuspend$$inlined$select$lambda$1(null, flowKt__DelayKt$debounce$2, produce$default, objectRef, flowCollector));
                Object obj4 = objectRef.element;
                if (obj4 != null) {
                    selectBuilderImpl.onTimeout(flowKt__DelayKt$debounce$2.$timeoutMillis, new FlowKt__DelayKt$debounce$2$invokeSuspend$$inlined$select$lambda$2(obj4, null, selectBuilderImpl, flowKt__DelayKt$debounce$2, produce$default, objectRef, flowCollector));
                }
            } catch (Throwable th) {
                selectBuilderImpl.handleBuilderException(th);
            }
            coroutine_suspended = selectBuilderImpl.getResult();
            if (coroutine_suspended == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(flowKt__DelayKt$debounce$2);
                continue;
            }
            if (coroutine_suspended == obj2) {
                return obj2;
            }
        }
        return Unit.INSTANCE;
    }
}
