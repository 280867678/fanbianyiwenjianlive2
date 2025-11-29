package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Semaphore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class ChannelFlowMerge$collectTo$$inlined$collect$1 implements FlowCollector<Flow<? extends T>> {
    final /* synthetic */ SendingCollector $collector$inlined;
    final /* synthetic */ Job $job$inlined;
    final /* synthetic */ ProducerScope $scope$inlined;
    final /* synthetic */ Semaphore $semaphore$inlined;

    @Nullable
    public Object emit(Object obj, @NotNull Continuation continuation) {
        Continuation continuation2;
        Object coroutine_suspended;
        int i;
        Flow flow;
        Job job;
        Semaphore semaphore;
        ChannelFlowMerge$collectTo$$inlined$collect$1 channelFlowMerge$collectTo$$inlined$collect$1;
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
                    flow = (Flow) obj;
                    job = this.$job$inlined;
                    if (job != null) {
                        JobKt.ensureActive(job);
                    }
                    semaphore = this.$semaphore$inlined;
                    continuation2.L$0 = this;
                    continuation2.L$1 = obj;
                    continuation2.L$2 = continuation2;
                    continuation2.L$3 = flow;
                    continuation2.label = 1;
                    if (semaphore.acquire(continuation2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    channelFlowMerge$collectTo$$inlined$collect$1 = this;
                    obj = flow;
                } else if (i != 1) {
                    obj = (Flow) continuation2.L$3;
                    Continuation continuation3 = (Continuation) continuation2.L$2;
                    coroutine_suspended = continuation2.L$1;
                    channelFlowMerge$collectTo$$inlined$collect$1 = (ChannelFlowMerge$collectTo$$inlined$collect$1) continuation2.L$0;
                    ResultKt.throwOnFailure(continuation);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                BuildersKt__Builders_commonKt.launch$default(channelFlowMerge$collectTo$$inlined$collect$1.$scope$inlined, null, null, new ChannelFlowMerge$collectTo$$inlined$collect$1$lambda$1(obj, null, channelFlowMerge$collectTo$$inlined$collect$1), 3, null);
                return Unit.INSTANCE;
            }
        }
        continuation2 = new ContinuationImpl(continuation) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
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
            flow = (Flow) obj;
            job = this.$job$inlined;
            if (job != null) {
                JobKt.ensureActive(job);
            }
            semaphore = this.$semaphore$inlined;
            continuation2.L$0 = this;
            continuation2.L$1 = obj;
            continuation2.L$2 = continuation2;
            continuation2.L$3 = flow;
            continuation2.label = 1;
            if (semaphore.acquire(continuation2) == coroutine_suspended) {
                return coroutine_suspended;
            }
            channelFlowMerge$collectTo$$inlined$collect$1 = this;
            obj = flow;
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            obj = (Flow) continuation2.L$3;
            Continuation continuation32 = (Continuation) continuation2.L$2;
            coroutine_suspended = continuation2.L$1;
            channelFlowMerge$collectTo$$inlined$collect$1 = (ChannelFlowMerge$collectTo$$inlined$collect$1) continuation2.L$0;
            ResultKt.throwOnFailure(continuation);
        }
        BuildersKt__Builders_commonKt.launch$default(channelFlowMerge$collectTo$$inlined$collect$1.$scope$inlined, null, null, new ChannelFlowMerge$collectTo$$inlined$collect$1$lambda$1(obj, null, channelFlowMerge$collectTo$$inlined$collect$1), 3, null);
        return Unit.INSTANCE;
    }

    public ChannelFlowMerge$collectTo$$inlined$collect$1(Job job, Semaphore semaphore, ProducerScope producerScope, SendingCollector sendingCollector) {
        this.$job$inlined = job;
        this.$semaphore$inlined = semaphore;
        this.$scope$inlined = producerScope;
        this.$collector$inlined = sendingCollector;
    }
}
