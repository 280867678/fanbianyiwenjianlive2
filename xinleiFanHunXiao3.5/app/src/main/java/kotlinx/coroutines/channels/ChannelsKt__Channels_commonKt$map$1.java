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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m104d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "R", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$map$1", m95f = "Channels.common.kt", m94i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, m93l = {2201, 1400, 1400}, m92m = "invokeSuspend", m91n = {"$this$produce", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "$this$produce", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "it", "$this$produce", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "it"}, m90s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8", "L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$map$1 extends SuspendLambda implements Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $this_map;
    final /* synthetic */ Function2 $transform;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4451p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$map$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_map = receiveChannel;
        this.$transform = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$map$1 channelsKt__Channels_commonKt$map$1 = new ChannelsKt__Channels_commonKt$map$1(this.$this_map, this.$transform, continuation);
        channelsKt__Channels_commonKt$map$1.f4451p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$map$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$map$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:8:0x002f, B:18:0x009b, B:21:0x00ad, B:22:0x00bc, B:26:0x00db, B:28:0x00e3, B:32:0x010a, B:37:0x012d), top: B:46:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x012d A[Catch: all -> 0x0135, TRY_LEAVE, TryCatch #0 {all -> 0x0135, blocks: (B:8:0x002f, B:18:0x009b, B:21:0x00ad, B:22:0x00bc, B:26:0x00db, B:28:0x00e3, B:32:0x010a, B:37:0x012d), top: B:46:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0125 -> B:36:0x012b). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        ReceiveChannel receiveChannel;
        Throwable th;
        Object obj2;
        ReceiveChannel receiveChannel2;
        ReceiveChannel receiveChannel3;
        Throwable th2;
        ProducerScope producerScope;
        ChannelsKt__Channels_commonKt$map$1 channelsKt__Channels_commonKt$map$1;
        ChannelIterator channelIterator;
        ChannelsKt__Channels_commonKt$map$1 channelsKt__Channels_commonKt$map$12;
        Object obj3;
        Object obj4;
        Object obj5;
        ChannelsKt__Channels_commonKt$map$1 channelsKt__Channels_commonKt$map$13;
        ProducerScope producerScope2;
        ChannelIterator channelIterator2;
        Throwable th3;
        Object obj6;
        ProducerScope producerScope3;
        ReceiveChannel receiveChannel4;
        Object obj7;
        Object obj8;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 2;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope4 = this.f4451p$;
                receiveChannel = this.$this_map;
                th2 = null;
                obj2 = coroutine_suspended;
                channelsKt__Channels_commonKt$map$12 = this;
                receiveChannel3 = receiveChannel;
                receiveChannel2 = receiveChannel3;
                channelsKt__Channels_commonKt$map$1 = channelsKt__Channels_commonKt$map$12;
                producerScope = producerScope4;
                channelIterator = receiveChannel.iterator();
                channelsKt__Channels_commonKt$map$1.L$0 = producerScope;
                channelsKt__Channels_commonKt$map$1.L$1 = receiveChannel3;
                channelsKt__Channels_commonKt$map$1.L$2 = channelsKt__Channels_commonKt$map$12;
                channelsKt__Channels_commonKt$map$1.L$3 = receiveChannel;
                channelsKt__Channels_commonKt$map$1.L$4 = th2;
                channelsKt__Channels_commonKt$map$1.L$5 = receiveChannel2;
                channelsKt__Channels_commonKt$map$1.L$6 = channelIterator;
                channelsKt__Channels_commonKt$map$1.label = 1;
                obj7 = channelIterator.hasNext(channelsKt__Channels_commonKt$map$12);
                if (obj7 == obj2) {
                }
            } else if (i == 1) {
                channelIterator = (ChannelIterator) this.L$6;
                receiveChannel4 = (ReceiveChannel) this.L$5;
                th3 = (Throwable) this.L$4;
                receiveChannel = (ReceiveChannel) this.L$3;
                channelsKt__Channels_commonKt$map$13 = (ChannelsKt__Channels_commonKt$map$1) this.L$2;
                receiveChannel3 = (ReceiveChannel) this.L$1;
                producerScope2 = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj7 = obj;
                obj8 = coroutine_suspended;
                channelsKt__Channels_commonKt$map$1 = this;
                if (!((Boolean) obj7).booleanValue()) {
                }
            } else if (i == 2) {
                producerScope3 = (ProducerScope) this.L$9;
                Object obj9 = this.L$8;
                Object obj10 = this.L$7;
                channelIterator2 = (ChannelIterator) this.L$6;
                receiveChannel4 = (ReceiveChannel) this.L$5;
                th3 = (Throwable) this.L$4;
                ReceiveChannel receiveChannel5 = (ReceiveChannel) this.L$3;
                channelsKt__Channels_commonKt$map$13 = (ChannelsKt__Channels_commonKt$map$1) this.L$2;
                receiveChannel3 = (ReceiveChannel) this.L$1;
                producerScope2 = (ProducerScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    obj6 = coroutine_suspended;
                    obj3 = obj9;
                    channelsKt__Channels_commonKt$map$1 = this;
                    receiveChannel = receiveChannel5;
                    obj4 = obj;
                    obj5 = obj10;
                    channelsKt__Channels_commonKt$map$1.L$0 = producerScope2;
                    channelsKt__Channels_commonKt$map$1.L$1 = receiveChannel3;
                    channelsKt__Channels_commonKt$map$1.L$2 = channelsKt__Channels_commonKt$map$13;
                    channelsKt__Channels_commonKt$map$1.L$3 = receiveChannel;
                    channelsKt__Channels_commonKt$map$1.L$4 = th3;
                    channelsKt__Channels_commonKt$map$1.L$5 = receiveChannel4;
                    channelsKt__Channels_commonKt$map$1.L$6 = channelIterator2;
                    channelsKt__Channels_commonKt$map$1.L$7 = obj5;
                    channelsKt__Channels_commonKt$map$1.L$8 = obj3;
                    channelsKt__Channels_commonKt$map$1.label = 3;
                    if (producerScope3.send(obj4, channelsKt__Channels_commonKt$map$1) != obj6) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    receiveChannel = receiveChannel5;
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        ChannelsKt.cancelConsumed(receiveChannel, th);
                        throw th5;
                    }
                }
            } else if (i == 3) {
                channelIterator = (ChannelIterator) this.L$6;
                receiveChannel2 = (ReceiveChannel) this.L$5;
                th2 = (Throwable) this.L$4;
                receiveChannel = (ReceiveChannel) this.L$3;
                channelsKt__Channels_commonKt$map$12 = (ChannelsKt__Channels_commonKt$map$1) this.L$2;
                receiveChannel3 = (ReceiveChannel) this.L$1;
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = coroutine_suspended;
                channelsKt__Channels_commonKt$map$1 = this;
                i2 = 2;
                channelsKt__Channels_commonKt$map$1.L$0 = producerScope;
                channelsKt__Channels_commonKt$map$1.L$1 = receiveChannel3;
                channelsKt__Channels_commonKt$map$1.L$2 = channelsKt__Channels_commonKt$map$12;
                channelsKt__Channels_commonKt$map$1.L$3 = receiveChannel;
                channelsKt__Channels_commonKt$map$1.L$4 = th2;
                channelsKt__Channels_commonKt$map$1.L$5 = receiveChannel2;
                channelsKt__Channels_commonKt$map$1.L$6 = channelIterator;
                channelsKt__Channels_commonKt$map$1.label = 1;
                obj7 = channelIterator.hasNext(channelsKt__Channels_commonKt$map$12);
                if (obj7 == obj2) {
                    return obj2;
                }
                channelsKt__Channels_commonKt$map$13 = channelsKt__Channels_commonKt$map$12;
                receiveChannel4 = receiveChannel2;
                producerScope2 = producerScope;
                th3 = th2;
                obj8 = obj2;
                if (!((Boolean) obj7).booleanValue()) {
                    obj5 = channelIterator.next();
                    Function2 function2 = channelsKt__Channels_commonKt$map$1.$transform;
                    channelsKt__Channels_commonKt$map$1.L$0 = producerScope2;
                    channelsKt__Channels_commonKt$map$1.L$1 = receiveChannel3;
                    channelsKt__Channels_commonKt$map$1.L$2 = channelsKt__Channels_commonKt$map$13;
                    channelsKt__Channels_commonKt$map$1.L$3 = receiveChannel;
                    channelsKt__Channels_commonKt$map$1.L$4 = th3;
                    channelsKt__Channels_commonKt$map$1.L$5 = receiveChannel4;
                    channelsKt__Channels_commonKt$map$1.L$6 = channelIterator;
                    channelsKt__Channels_commonKt$map$1.L$7 = obj5;
                    channelsKt__Channels_commonKt$map$1.L$8 = obj5;
                    channelsKt__Channels_commonKt$map$1.L$9 = producerScope2;
                    channelsKt__Channels_commonKt$map$1.label = i2;
                    obj4 = function2.invoke(obj5, channelsKt__Channels_commonKt$map$1);
                    if (obj4 == obj8) {
                        return obj8;
                    }
                    obj6 = obj8;
                    obj3 = obj5;
                    channelIterator2 = channelIterator;
                    producerScope3 = producerScope2;
                    channelsKt__Channels_commonKt$map$1.L$0 = producerScope2;
                    channelsKt__Channels_commonKt$map$1.L$1 = receiveChannel3;
                    channelsKt__Channels_commonKt$map$1.L$2 = channelsKt__Channels_commonKt$map$13;
                    channelsKt__Channels_commonKt$map$1.L$3 = receiveChannel;
                    channelsKt__Channels_commonKt$map$1.L$4 = th3;
                    channelsKt__Channels_commonKt$map$1.L$5 = receiveChannel4;
                    channelsKt__Channels_commonKt$map$1.L$6 = channelIterator2;
                    channelsKt__Channels_commonKt$map$1.L$7 = obj5;
                    channelsKt__Channels_commonKt$map$1.L$8 = obj3;
                    channelsKt__Channels_commonKt$map$1.label = 3;
                    if (producerScope3.send(obj4, channelsKt__Channels_commonKt$map$1) != obj6) {
                        return obj6;
                    }
                    channelIterator = channelIterator2;
                    th2 = th3;
                    producerScope = producerScope2;
                    receiveChannel2 = receiveChannel4;
                    channelsKt__Channels_commonKt$map$12 = channelsKt__Channels_commonKt$map$13;
                    obj2 = obj6;
                    i2 = 2;
                    channelsKt__Channels_commonKt$map$1.L$0 = producerScope;
                    channelsKt__Channels_commonKt$map$1.L$1 = receiveChannel3;
                    channelsKt__Channels_commonKt$map$1.L$2 = channelsKt__Channels_commonKt$map$12;
                    channelsKt__Channels_commonKt$map$1.L$3 = receiveChannel;
                    channelsKt__Channels_commonKt$map$1.L$4 = th2;
                    channelsKt__Channels_commonKt$map$1.L$5 = receiveChannel2;
                    channelsKt__Channels_commonKt$map$1.L$6 = channelIterator;
                    channelsKt__Channels_commonKt$map$1.label = 1;
                    obj7 = channelIterator.hasNext(channelsKt__Channels_commonKt$map$12);
                    if (obj7 == obj2) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    ChannelsKt.cancelConsumed(receiveChannel, th3);
                    return Unit.INSTANCE;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
