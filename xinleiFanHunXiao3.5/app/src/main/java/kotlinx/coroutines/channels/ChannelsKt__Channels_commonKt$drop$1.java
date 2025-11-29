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

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m104d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$drop$1", m95f = "Channels.common.kt", m94i = {0, 0, 1, 1, 2, 2, 2}, m93l = {700, 705, 706}, m92m = "invokeSuspend", m91n = {"$this$produce", "remaining", "$this$produce", "remaining", "$this$produce", "remaining", "e"}, m90s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$1"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$drop$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {

    /* renamed from: $n */
    final /* synthetic */ int f4445$n;
    final /* synthetic */ ReceiveChannel $this_drop;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4446p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$drop$1(ReceiveChannel receiveChannel, int i, Continuation continuation) {
        super(2, continuation);
        this.$this_drop = receiveChannel;
        this.f4445$n = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$drop$1 channelsKt__Channels_commonKt$drop$1 = new ChannelsKt__Channels_commonKt$drop$1(this.$this_drop, this.f4445$n, continuation);
        channelsKt__Channels_commonKt$drop$1.f4446p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$drop$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$drop$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007a -> B:25:0x007e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00cc -> B:8:0x0022). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        Object obj2;
        ProducerScope producerScope;
        int i;
        ChannelIterator channelIterator;
        ChannelsKt__Channels_commonKt$drop$1 channelsKt__Channels_commonKt$drop$1;
        ChannelIterator channelIterator2;
        ProducerScope producerScope2;
        Object hasNext;
        ChannelIterator channelIterator3;
        ChannelsKt__Channels_commonKt$drop$1 channelsKt__Channels_commonKt$drop$12;
        Object hasNext2;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope3 = this.f4446p$;
            if (this.f4445$n >= 0) {
                int i3 = this.f4445$n;
                if (i3 > 0) {
                    channelIterator3 = this.$this_drop.iterator();
                    producerScope2 = producerScope3;
                    channelsKt__Channels_commonKt$drop$12 = this;
                    i = i3;
                    channelsKt__Channels_commonKt$drop$12.L$0 = producerScope2;
                    channelsKt__Channels_commonKt$drop$12.I$0 = i;
                    channelsKt__Channels_commonKt$drop$12.L$1 = channelIterator3;
                    channelsKt__Channels_commonKt$drop$12.label = 1;
                    hasNext2 = channelIterator3.hasNext(channelsKt__Channels_commonKt$drop$12);
                    if (hasNext2 != coroutine_suspended) {
                    }
                } else {
                    producerScope2 = producerScope3;
                    obj2 = coroutine_suspended;
                    i = i3;
                    channelsKt__Channels_commonKt$drop$1 = this;
                    channelIterator2 = channelsKt__Channels_commonKt$drop$1.$this_drop.iterator();
                    channelsKt__Channels_commonKt$drop$1.L$0 = producerScope2;
                    channelsKt__Channels_commonKt$drop$1.I$0 = i;
                    channelsKt__Channels_commonKt$drop$1.L$1 = channelIterator2;
                    channelsKt__Channels_commonKt$drop$1.label = 2;
                    hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$drop$1);
                    if (hasNext != obj2) {
                    }
                }
            } else {
                throw new IllegalArgumentException(("Requested element count " + this.f4445$n + " is less than zero.").toString());
            }
        } else if (i2 == 1) {
            channelIterator3 = (ChannelIterator) this.L$1;
            i = this.I$0;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$drop$1 = this;
            if (((Boolean) obj).booleanValue()) {
                channelIterator3.next();
                i--;
                if (i != 0) {
                    channelsKt__Channels_commonKt$drop$12 = channelsKt__Channels_commonKt$drop$1;
                    coroutine_suspended = obj2;
                    channelsKt__Channels_commonKt$drop$12.L$0 = producerScope2;
                    channelsKt__Channels_commonKt$drop$12.I$0 = i;
                    channelsKt__Channels_commonKt$drop$12.L$1 = channelIterator3;
                    channelsKt__Channels_commonKt$drop$12.label = 1;
                    hasNext2 = channelIterator3.hasNext(channelsKt__Channels_commonKt$drop$12);
                    if (hasNext2 != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    channelsKt__Channels_commonKt$drop$1 = channelsKt__Channels_commonKt$drop$12;
                    obj = hasNext2;
                    obj2 = coroutine_suspended;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
            }
            channelIterator2 = channelsKt__Channels_commonKt$drop$1.$this_drop.iterator();
            channelsKt__Channels_commonKt$drop$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$drop$1.I$0 = i;
            channelsKt__Channels_commonKt$drop$1.L$1 = channelIterator2;
            channelsKt__Channels_commonKt$drop$1.label = 2;
            hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$drop$1);
            if (hasNext != obj2) {
            }
        } else if (i2 == 2) {
            channelIterator = (ChannelIterator) this.L$1;
            i = this.I$0;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$drop$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i2 == 3) {
            channelIterator2 = (ChannelIterator) this.L$2;
            i = this.I$0;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$drop$1 = this;
            channelsKt__Channels_commonKt$drop$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$drop$1.I$0 = i;
            channelsKt__Channels_commonKt$drop$1.L$1 = channelIterator2;
            channelsKt__Channels_commonKt$drop$1.label = 2;
            hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$drop$1);
            if (hasNext != obj2) {
                return obj2;
            }
            i = i;
            producerScope = producerScope2;
            channelIterator = channelIterator2;
            obj = hasNext;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next = channelIterator.next();
            channelsKt__Channels_commonKt$drop$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$drop$1.I$0 = i;
            channelsKt__Channels_commonKt$drop$1.L$1 = next;
            channelsKt__Channels_commonKt$drop$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$drop$1.label = 3;
            if (producerScope.send(next, channelsKt__Channels_commonKt$drop$1) == obj2) {
                return obj2;
            }
            channelIterator2 = channelIterator;
            producerScope2 = producerScope;
            channelsKt__Channels_commonKt$drop$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$drop$1.I$0 = i;
            channelsKt__Channels_commonKt$drop$1.L$1 = channelIterator2;
            channelsKt__Channels_commonKt$drop$1.label = 2;
            hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$drop$1);
            if (hasNext != obj2) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
