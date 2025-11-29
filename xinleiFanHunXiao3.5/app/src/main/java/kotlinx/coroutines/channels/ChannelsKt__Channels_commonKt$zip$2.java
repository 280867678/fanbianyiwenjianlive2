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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m104d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "R", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$zip$2", m95f = "Channels.common.kt", m94i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, m93l = {2201, 2191, 2193}, m92m = "invokeSuspend", m91n = {"$this$produce", "otherIterator", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "$this$produce", "otherIterator", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "element1", "$this$produce", "otherIterator", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "element1", "element2"}, m90s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$8", "L$9", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$zip$2 extends SuspendLambda implements Function2<ProducerScope<? super V>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $other;
    final /* synthetic */ ReceiveChannel $this_zip;
    final /* synthetic */ Function2 $transform;
    Object L$0;
    Object L$1;
    Object L$10;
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
    private ProducerScope f4457p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$zip$2(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_zip = receiveChannel;
        this.$other = receiveChannel2;
        this.$transform = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$zip$2 channelsKt__Channels_commonKt$zip$2 = new ChannelsKt__Channels_commonKt$zip$2(this.$this_zip, this.$other, this.$transform, continuation);
        channelsKt__Channels_commonKt$zip$2.f4457p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$zip$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$zip$2) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e1 A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:8:0x0033, B:18:0x009e, B:21:0x00b4, B:22:0x00c0, B:25:0x00d9, B:27:0x00e1, B:31:0x0103, B:34:0x010d, B:38:0x0139), top: B:47:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010d A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:8:0x0033, B:18:0x009e, B:21:0x00b4, B:22:0x00c0, B:25:0x00d9, B:27:0x00e1, B:31:0x0103, B:34:0x010d, B:38:0x0139), top: B:47:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0139 A[Catch: all -> 0x0141, TRY_LEAVE, TryCatch #0 {all -> 0x0141, blocks: (B:8:0x0033, B:18:0x009e, B:21:0x00b4, B:22:0x00c0, B:25:0x00d9, B:27:0x00e1, B:31:0x0103, B:34:0x010d, B:38:0x0139), top: B:47:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x010b -> B:22:0x00c0). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0133 -> B:37:0x0136). Please submit an issue!!! */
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
        ProducerScope producerScope;
        ChannelIterator channelIterator;
        ReceiveChannel receiveChannel2;
        ChannelsKt__Channels_commonKt$zip$2 channelsKt__Channels_commonKt$zip$2;
        Throwable th2;
        ReceiveChannel receiveChannel3;
        ChannelIterator channelIterator2;
        ChannelsKt__Channels_commonKt$zip$2 channelsKt__Channels_commonKt$zip$22;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 2;
        int i3 = 1;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope2 = this.f4457p$;
                channelIterator = this.$other.iterator();
                receiveChannel = this.$this_zip;
                th2 = null;
                obj2 = coroutine_suspended;
                channelsKt__Channels_commonKt$zip$22 = this;
                producerScope = producerScope2;
                receiveChannel3 = receiveChannel;
                receiveChannel2 = receiveChannel3;
                channelIterator2 = receiveChannel.iterator();
                channelsKt__Channels_commonKt$zip$2 = channelsKt__Channels_commonKt$zip$22;
                channelsKt__Channels_commonKt$zip$22.L$0 = producerScope;
                channelsKt__Channels_commonKt$zip$22.L$1 = channelIterator;
                channelsKt__Channels_commonKt$zip$22.L$2 = receiveChannel2;
                channelsKt__Channels_commonKt$zip$22.L$3 = channelsKt__Channels_commonKt$zip$2;
                channelsKt__Channels_commonKt$zip$22.L$4 = receiveChannel;
                channelsKt__Channels_commonKt$zip$22.L$5 = th2;
                channelsKt__Channels_commonKt$zip$22.L$6 = receiveChannel3;
                channelsKt__Channels_commonKt$zip$22.L$7 = channelIterator2;
                channelsKt__Channels_commonKt$zip$22.label = i3;
                obj6 = channelIterator2.hasNext(channelsKt__Channels_commonKt$zip$2);
                if (obj6 == obj2) {
                }
                if (((Boolean) obj6).booleanValue()) {
                }
            } else if (i == 1) {
                channelIterator2 = (ChannelIterator) this.L$7;
                receiveChannel3 = (ReceiveChannel) this.L$6;
                th2 = (Throwable) this.L$5;
                receiveChannel = (ReceiveChannel) this.L$4;
                channelsKt__Channels_commonKt$zip$2 = (ChannelsKt__Channels_commonKt$zip$2) this.L$3;
                receiveChannel2 = (ReceiveChannel) this.L$2;
                channelIterator = (ChannelIterator) this.L$1;
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj6 = obj;
                obj2 = coroutine_suspended;
                channelsKt__Channels_commonKt$zip$22 = this;
                if (((Boolean) obj6).booleanValue()) {
                }
            } else if (i == 2) {
                Object obj7 = this.L$9;
                Object obj8 = this.L$8;
                channelIterator2 = (ChannelIterator) this.L$7;
                receiveChannel3 = (ReceiveChannel) this.L$6;
                th2 = (Throwable) this.L$5;
                ReceiveChannel receiveChannel4 = (ReceiveChannel) this.L$4;
                channelsKt__Channels_commonKt$zip$2 = (ChannelsKt__Channels_commonKt$zip$2) this.L$3;
                receiveChannel2 = (ReceiveChannel) this.L$2;
                channelIterator = (ChannelIterator) this.L$1;
                producerScope = (ProducerScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    obj3 = obj;
                    obj5 = obj8;
                    receiveChannel = receiveChannel4;
                    obj4 = obj7;
                    obj2 = coroutine_suspended;
                    channelsKt__Channels_commonKt$zip$22 = this;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    receiveChannel = receiveChannel4;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        ChannelsKt.cancelConsumed(receiveChannel, th);
                        throw th4;
                    }
                }
            } else if (i == 3) {
                channelIterator2 = (ChannelIterator) this.L$7;
                receiveChannel3 = (ReceiveChannel) this.L$6;
                th2 = (Throwable) this.L$5;
                receiveChannel = (ReceiveChannel) this.L$4;
                channelsKt__Channels_commonKt$zip$2 = (ChannelsKt__Channels_commonKt$zip$2) this.L$3;
                receiveChannel2 = (ReceiveChannel) this.L$2;
                channelIterator = (ChannelIterator) this.L$1;
                producerScope = (ProducerScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                obj2 = coroutine_suspended;
                channelsKt__Channels_commonKt$zip$22 = this;
                i2 = 2;
                i3 = 1;
                channelsKt__Channels_commonKt$zip$22.L$0 = producerScope;
                channelsKt__Channels_commonKt$zip$22.L$1 = channelIterator;
                channelsKt__Channels_commonKt$zip$22.L$2 = receiveChannel2;
                channelsKt__Channels_commonKt$zip$22.L$3 = channelsKt__Channels_commonKt$zip$2;
                channelsKt__Channels_commonKt$zip$22.L$4 = receiveChannel;
                channelsKt__Channels_commonKt$zip$22.L$5 = th2;
                channelsKt__Channels_commonKt$zip$22.L$6 = receiveChannel3;
                channelsKt__Channels_commonKt$zip$22.L$7 = channelIterator2;
                channelsKt__Channels_commonKt$zip$22.label = i3;
                obj6 = channelIterator2.hasNext(channelsKt__Channels_commonKt$zip$2);
                if (obj6 == obj2) {
                    return obj2;
                }
                if (((Boolean) obj6).booleanValue()) {
                    obj4 = channelIterator2.next();
                    channelsKt__Channels_commonKt$zip$22.L$0 = producerScope;
                    channelsKt__Channels_commonKt$zip$22.L$1 = channelIterator;
                    channelsKt__Channels_commonKt$zip$22.L$2 = receiveChannel2;
                    channelsKt__Channels_commonKt$zip$22.L$3 = channelsKt__Channels_commonKt$zip$2;
                    channelsKt__Channels_commonKt$zip$22.L$4 = receiveChannel;
                    channelsKt__Channels_commonKt$zip$22.L$5 = th2;
                    channelsKt__Channels_commonKt$zip$22.L$6 = receiveChannel3;
                    channelsKt__Channels_commonKt$zip$22.L$7 = channelIterator2;
                    channelsKt__Channels_commonKt$zip$22.L$8 = obj4;
                    channelsKt__Channels_commonKt$zip$22.L$9 = obj4;
                    channelsKt__Channels_commonKt$zip$22.label = i2;
                    obj3 = channelIterator.hasNext(channelsKt__Channels_commonKt$zip$22);
                    if (obj3 == obj2) {
                        return obj2;
                    }
                    obj5 = obj4;
                    if (((Boolean) obj3).booleanValue()) {
                        i2 = 2;
                        channelsKt__Channels_commonKt$zip$22.L$0 = producerScope;
                        channelsKt__Channels_commonKt$zip$22.L$1 = channelIterator;
                        channelsKt__Channels_commonKt$zip$22.L$2 = receiveChannel2;
                        channelsKt__Channels_commonKt$zip$22.L$3 = channelsKt__Channels_commonKt$zip$2;
                        channelsKt__Channels_commonKt$zip$22.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$zip$22.L$5 = th2;
                        channelsKt__Channels_commonKt$zip$22.L$6 = receiveChannel3;
                        channelsKt__Channels_commonKt$zip$22.L$7 = channelIterator2;
                        channelsKt__Channels_commonKt$zip$22.label = i3;
                        obj6 = channelIterator2.hasNext(channelsKt__Channels_commonKt$zip$2);
                        if (obj6 == obj2) {
                        }
                        if (((Boolean) obj6).booleanValue()) {
                            Unit unit = Unit.INSTANCE;
                            ChannelsKt.cancelConsumed(receiveChannel, th2);
                            return Unit.INSTANCE;
                        }
                    } else {
                        Object next = channelIterator.next();
                        Object invoke = channelsKt__Channels_commonKt$zip$22.$transform.invoke(obj4, next);
                        channelsKt__Channels_commonKt$zip$22.L$0 = producerScope;
                        channelsKt__Channels_commonKt$zip$22.L$1 = channelIterator;
                        channelsKt__Channels_commonKt$zip$22.L$2 = receiveChannel2;
                        channelsKt__Channels_commonKt$zip$22.L$3 = channelsKt__Channels_commonKt$zip$2;
                        channelsKt__Channels_commonKt$zip$22.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$zip$22.L$5 = th2;
                        channelsKt__Channels_commonKt$zip$22.L$6 = receiveChannel3;
                        channelsKt__Channels_commonKt$zip$22.L$7 = channelIterator2;
                        channelsKt__Channels_commonKt$zip$22.L$8 = obj5;
                        channelsKt__Channels_commonKt$zip$22.L$9 = obj4;
                        channelsKt__Channels_commonKt$zip$22.L$10 = next;
                        channelsKt__Channels_commonKt$zip$22.label = 3;
                        if (producerScope.send(invoke, channelsKt__Channels_commonKt$zip$22) == obj2) {
                            return obj2;
                        }
                        i2 = 2;
                        i3 = 1;
                        channelsKt__Channels_commonKt$zip$22.L$0 = producerScope;
                        channelsKt__Channels_commonKt$zip$22.L$1 = channelIterator;
                        channelsKt__Channels_commonKt$zip$22.L$2 = receiveChannel2;
                        channelsKt__Channels_commonKt$zip$22.L$3 = channelsKt__Channels_commonKt$zip$2;
                        channelsKt__Channels_commonKt$zip$22.L$4 = receiveChannel;
                        channelsKt__Channels_commonKt$zip$22.L$5 = th2;
                        channelsKt__Channels_commonKt$zip$22.L$6 = receiveChannel3;
                        channelsKt__Channels_commonKt$zip$22.L$7 = channelIterator2;
                        channelsKt__Channels_commonKt$zip$22.label = i3;
                        obj6 = channelIterator2.hasNext(channelsKt__Channels_commonKt$zip$2);
                        if (obj6 == obj2) {
                        }
                        if (((Boolean) obj6).booleanValue()) {
                        }
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
