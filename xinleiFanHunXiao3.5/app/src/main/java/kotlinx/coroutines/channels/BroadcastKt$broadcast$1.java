package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m104d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
@DebugMetadata(m96c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$1", m95f = "Broadcast.kt", m94i = {0, 1, 1}, m93l = {50, 51}, m92m = "invokeSuspend", m91n = {"$this$broadcast", "$this$broadcast", "e"}, m90s = {"L$0", "L$0", "L$1"})
/* loaded from: classes12.dex */
final class BroadcastKt$broadcast$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $this_broadcast;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4442p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BroadcastKt$broadcast$1(ReceiveChannel receiveChannel, Continuation continuation) {
        super(2, continuation);
        this.$this_broadcast = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        BroadcastKt$broadcast$1 broadcastKt$broadcast$1 = new BroadcastKt$broadcast$1(this.$this_broadcast, continuation);
        broadcastKt$broadcast$1.f4442p$ = (ProducerScope) obj;
        return broadcastKt$broadcast$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((BroadcastKt$broadcast$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006f -> B:11:0x0042). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        Object obj2;
        ProducerScope producerScope;
        ChannelIterator channelIterator;
        BroadcastKt$broadcast$1 broadcastKt$broadcast$1;
        BroadcastKt$broadcast$1 broadcastKt$broadcast$12;
        ProducerScope producerScope2;
        Object obj3;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope2 = this.f4442p$;
            channelIterator = this.$this_broadcast.iterator();
            obj3 = coroutine_suspended;
            broadcastKt$broadcast$12 = this;
        } else if (i == 1) {
            channelIterator = (ChannelIterator) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            broadcastKt$broadcast$1 = this;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next = channelIterator.next();
            broadcastKt$broadcast$1.L$0 = producerScope;
            broadcastKt$broadcast$1.L$1 = next;
            broadcastKt$broadcast$1.L$2 = channelIterator;
            broadcastKt$broadcast$1.label = 2;
            if (producerScope.send(next, broadcastKt$broadcast$1) == obj2) {
                return obj2;
            }
            broadcastKt$broadcast$12 = broadcastKt$broadcast$1;
            producerScope2 = producerScope;
            obj3 = obj2;
        } else if (i == 2) {
            channelIterator = (ChannelIterator) this.L$2;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            broadcastKt$broadcast$12 = this;
            obj3 = coroutine_suspended;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        broadcastKt$broadcast$12.L$0 = producerScope2;
        broadcastKt$broadcast$12.L$1 = channelIterator;
        broadcastKt$broadcast$12.label = 1;
        Object hasNext = channelIterator.hasNext(broadcastKt$broadcast$12);
        if (hasNext == obj3) {
            return obj3;
        }
        broadcastKt$broadcast$1 = broadcastKt$broadcast$12;
        obj = hasNext;
        obj2 = obj3;
        producerScope = producerScope2;
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
