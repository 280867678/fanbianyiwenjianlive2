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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m104d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexed$1", m95f = "Channels.common.kt", m94i = {0, 0, 1, 1, 1, 2, 2, 2}, m93l = {774, 775, 775}, m92m = "invokeSuspend", m91n = {"$this$produce", "index", "$this$produce", "index", "e", "$this$produce", "index", "e"}, m90s = {"L$0", "I$0", "L$0", "I$0", "L$1", "L$0", "I$0", "L$1"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$filterIndexed$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3 $predicate;
    final /* synthetic */ ReceiveChannel $this_filterIndexed;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4449p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$filterIndexed$1(ReceiveChannel receiveChannel, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.$this_filterIndexed = receiveChannel;
        this.$predicate = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$filterIndexed$1 channelsKt__Channels_commonKt$filterIndexed$1 = new ChannelsKt__Channels_commonKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, continuation);
        channelsKt__Channels_commonKt$filterIndexed$1.f4449p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$filterIndexed$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$filterIndexed$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00af -> B:14:0x005c). Please submit an issue!!! */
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
        ChannelsKt__Channels_commonKt$filterIndexed$1 channelsKt__Channels_commonKt$filterIndexed$1;
        ChannelsKt__Channels_commonKt$filterIndexed$1 channelsKt__Channels_commonKt$filterIndexed$12;
        Object hasNext;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = this.f4449p$;
            channelIterator = this.$this_filterIndexed.iterator();
            i = 0;
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) this.L$1;
            i = this.I$0;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$filterIndexed$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i2 == 2) {
            channelIterator = (ChannelIterator) this.L$2;
            Object obj3 = this.L$1;
            i = this.I$0;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$filterIndexed$1 = this;
            if (((Boolean) obj).booleanValue()) {
                channelsKt__Channels_commonKt$filterIndexed$1.L$0 = producerScope;
                channelsKt__Channels_commonKt$filterIndexed$1.I$0 = i;
                channelsKt__Channels_commonKt$filterIndexed$1.L$1 = obj3;
                channelsKt__Channels_commonKt$filterIndexed$1.L$2 = channelIterator;
                channelsKt__Channels_commonKt$filterIndexed$1.label = 3;
                if (producerScope.send(obj3, channelsKt__Channels_commonKt$filterIndexed$1) == obj2) {
                    return obj2;
                }
            }
            channelsKt__Channels_commonKt$filterIndexed$12 = channelsKt__Channels_commonKt$filterIndexed$1;
            coroutine_suspended = obj2;
            channelsKt__Channels_commonKt$filterIndexed$12.L$0 = producerScope;
            channelsKt__Channels_commonKt$filterIndexed$12.I$0 = i;
            channelsKt__Channels_commonKt$filterIndexed$12.L$1 = channelIterator;
            channelsKt__Channels_commonKt$filterIndexed$12.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexed$12);
            if (hasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            channelsKt__Channels_commonKt$filterIndexed$1 = channelsKt__Channels_commonKt$filterIndexed$12;
            obj = hasNext;
            obj2 = coroutine_suspended;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next = channelIterator.next();
            Function3 function3 = channelsKt__Channels_commonKt$filterIndexed$1.$predicate;
            Integer boxInt = Boxing.boxInt(i);
            i++;
            channelsKt__Channels_commonKt$filterIndexed$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$filterIndexed$1.I$0 = i;
            channelsKt__Channels_commonKt$filterIndexed$1.L$1 = next;
            channelsKt__Channels_commonKt$filterIndexed$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$filterIndexed$1.label = 2;
            Object invoke = function3.invoke(boxInt, next, channelsKt__Channels_commonKt$filterIndexed$1);
            if (invoke == obj2) {
                return obj2;
            }
            obj3 = next;
            obj = invoke;
            if (((Boolean) obj).booleanValue()) {
            }
            channelsKt__Channels_commonKt$filterIndexed$12 = channelsKt__Channels_commonKt$filterIndexed$1;
            coroutine_suspended = obj2;
            channelsKt__Channels_commonKt$filterIndexed$12.L$0 = producerScope;
            channelsKt__Channels_commonKt$filterIndexed$12.I$0 = i;
            channelsKt__Channels_commonKt$filterIndexed$12.L$1 = channelIterator;
            channelsKt__Channels_commonKt$filterIndexed$12.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexed$12);
            if (hasNext == coroutine_suspended) {
            }
        } else if (i2 == 3) {
            channelIterator = (ChannelIterator) this.L$2;
            i = this.I$0;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        channelsKt__Channels_commonKt$filterIndexed$12 = this;
        channelsKt__Channels_commonKt$filterIndexed$12.L$0 = producerScope;
        channelsKt__Channels_commonKt$filterIndexed$12.I$0 = i;
        channelsKt__Channels_commonKt$filterIndexed$12.L$1 = channelIterator;
        channelsKt__Channels_commonKt$filterIndexed$12.label = 1;
        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$filterIndexed$12);
        if (hasNext == coroutine_suspended) {
        }
    }
}
