package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m104d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "R", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexed$1", m95f = "Channels.common.kt", m94i = {0, 0, 1, 1, 1, 2, 2, 2}, m93l = {1423, 1424, 1424}, m92m = "invokeSuspend", m91n = {"$this$produce", "index", "$this$produce", "index", "e", "$this$produce", "index", "e"}, m90s = {"L$0", "I$0", "L$0", "I$0", "L$1", "L$0", "I$0", "L$1"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$mapIndexed$1 extends SuspendLambda implements Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $this_mapIndexed;
    final /* synthetic */ Function3 $transform;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4452p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$mapIndexed$1(ReceiveChannel receiveChannel, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_mapIndexed = receiveChannel;
        this.$transform = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$mapIndexed$1 channelsKt__Channels_commonKt$mapIndexed$1 = new ChannelsKt__Channels_commonKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, continuation);
        channelsKt__Channels_commonKt$mapIndexed$1.f4452p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$mapIndexed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$mapIndexed$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00bb -> B:13:0x0069). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        Object obj2;
        ChannelIterator channelIterator;
        int i;
        ProducerScope producerScope;
        ChannelsKt__Channels_commonKt$mapIndexed$1 channelsKt__Channels_commonKt$mapIndexed$1;
        Object obj3;
        ProducerScope producerScope2;
        ChannelsKt__Channels_commonKt$mapIndexed$1 channelsKt__Channels_commonKt$mapIndexed$12;
        int i2;
        ChannelIterator channelIterator2;
        Object obj4;
        Object obj5;
        int i3;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope2 = this.f4452p$;
            channelIterator2 = this.$this_mapIndexed.iterator();
            obj4 = coroutine_suspended;
            i2 = 0;
            channelsKt__Channels_commonKt$mapIndexed$12 = this;
        } else if (i4 == 1) {
            channelIterator2 = (ChannelIterator) this.L$1;
            i3 = this.I$0;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj5 = coroutine_suspended;
            channelsKt__Channels_commonKt$mapIndexed$1 = this;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next = channelIterator2.next();
            Function3 function3 = channelsKt__Channels_commonKt$mapIndexed$1.$transform;
            Integer boxInt = Boxing.boxInt(i3);
            int i5 = i3 + 1;
            channelsKt__Channels_commonKt$mapIndexed$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$mapIndexed$1.I$0 = i5;
            channelsKt__Channels_commonKt$mapIndexed$1.L$1 = next;
            channelsKt__Channels_commonKt$mapIndexed$1.L$2 = channelIterator2;
            channelsKt__Channels_commonKt$mapIndexed$1.L$3 = producerScope2;
            channelsKt__Channels_commonKt$mapIndexed$1.label = 2;
            Object invoke = function3.invoke(boxInt, next, channelsKt__Channels_commonKt$mapIndexed$1);
            if (invoke == obj5) {
                return obj5;
            }
            obj2 = obj5;
            i = i5;
            producerScope = producerScope2;
            obj3 = next;
            obj = invoke;
            channelIterator = channelIterator2;
            channelsKt__Channels_commonKt$mapIndexed$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$mapIndexed$1.I$0 = i;
            channelsKt__Channels_commonKt$mapIndexed$1.L$1 = obj3;
            channelsKt__Channels_commonKt$mapIndexed$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$mapIndexed$1.label = 3;
            if (producerScope2.send(obj, channelsKt__Channels_commonKt$mapIndexed$1) != obj2) {
            }
        } else if (i4 == 2) {
            producerScope2 = (ProducerScope) this.L$3;
            channelIterator = (ChannelIterator) this.L$2;
            obj3 = this.L$1;
            i = this.I$0;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$mapIndexed$1 = this;
            channelsKt__Channels_commonKt$mapIndexed$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$mapIndexed$1.I$0 = i;
            channelsKt__Channels_commonKt$mapIndexed$1.L$1 = obj3;
            channelsKt__Channels_commonKt$mapIndexed$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$mapIndexed$1.label = 3;
            if (producerScope2.send(obj, channelsKt__Channels_commonKt$mapIndexed$1) != obj2) {
                return obj2;
            }
            channelsKt__Channels_commonKt$mapIndexed$12 = channelsKt__Channels_commonKt$mapIndexed$1;
            producerScope2 = producerScope;
            i2 = i;
            channelIterator2 = channelIterator;
            obj4 = obj2;
        } else if (i4 == 3) {
            channelIterator2 = (ChannelIterator) this.L$2;
            i2 = this.I$0;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            channelsKt__Channels_commonKt$mapIndexed$12 = this;
            obj4 = coroutine_suspended;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        channelsKt__Channels_commonKt$mapIndexed$12.L$0 = producerScope2;
        channelsKt__Channels_commonKt$mapIndexed$12.I$0 = i2;
        channelsKt__Channels_commonKt$mapIndexed$12.L$1 = channelIterator2;
        channelsKt__Channels_commonKt$mapIndexed$12.label = 1;
        Object hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$mapIndexed$12);
        if (hasNext == obj4) {
            return obj4;
        }
        channelsKt__Channels_commonKt$mapIndexed$1 = channelsKt__Channels_commonKt$mapIndexed$12;
        obj = hasNext;
        obj5 = obj4;
        i3 = i2;
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
