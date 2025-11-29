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
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$takeWhile$1", m95f = "Channels.common.kt", m94i = {0, 1, 1, 2, 2}, m93l = {1017, 1018, 1019}, m92m = "invokeSuspend", m91n = {"$this$produce", "$this$produce", "e", "$this$produce", "e"}, m90s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$takeWhile$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2 $predicate;
    final /* synthetic */ ReceiveChannel $this_takeWhile;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4455p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$takeWhile$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_takeWhile = receiveChannel;
        this.$predicate = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$takeWhile$1 channelsKt__Channels_commonKt$takeWhile$1 = new ChannelsKt__Channels_commonKt$takeWhile$1(this.$this_takeWhile, this.$predicate, continuation);
        channelsKt__Channels_commonKt$takeWhile$1.f4455p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$takeWhile$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$takeWhile$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a1 -> B:14:0x0053). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        ProducerScope producerScope;
        ChannelsKt__Channels_commonKt$takeWhile$1 channelsKt__Channels_commonKt$takeWhile$1;
        ChannelIterator channelIterator;
        Object obj2;
        ChannelsKt__Channels_commonKt$takeWhile$1 channelsKt__Channels_commonKt$takeWhile$12;
        Object hasNext;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = this.f4455p$;
            channelIterator = this.$this_takeWhile.iterator();
        } else if (i == 1) {
            channelIterator = (ChannelIterator) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$takeWhile$12 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 2) {
            ChannelIterator channelIterator2 = (ChannelIterator) this.L$2;
            Object obj3 = this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            Object obj4 = coroutine_suspended;
            ChannelsKt__Channels_commonKt$takeWhile$1 channelsKt__Channels_commonKt$takeWhile$13 = this;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            channelsKt__Channels_commonKt$takeWhile$13.L$0 = producerScope;
            channelsKt__Channels_commonKt$takeWhile$13.L$1 = obj3;
            channelsKt__Channels_commonKt$takeWhile$13.L$2 = channelIterator2;
            channelsKt__Channels_commonKt$takeWhile$13.label = 3;
            if (producerScope.send(obj3, channelsKt__Channels_commonKt$takeWhile$13) == obj4) {
                return obj4;
            }
            channelsKt__Channels_commonKt$takeWhile$1 = channelsKt__Channels_commonKt$takeWhile$13;
            channelIterator = channelIterator2;
            coroutine_suspended = obj4;
            channelsKt__Channels_commonKt$takeWhile$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$takeWhile$1.L$1 = channelIterator;
            channelsKt__Channels_commonKt$takeWhile$1.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$takeWhile$1);
            if (hasNext != coroutine_suspended) {
                return coroutine_suspended;
            }
            channelsKt__Channels_commonKt$takeWhile$12 = channelsKt__Channels_commonKt$takeWhile$1;
            obj = hasNext;
            obj2 = coroutine_suspended;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next = channelIterator.next();
            Function2 function2 = channelsKt__Channels_commonKt$takeWhile$12.$predicate;
            channelsKt__Channels_commonKt$takeWhile$12.L$0 = producerScope;
            channelsKt__Channels_commonKt$takeWhile$12.L$1 = next;
            channelsKt__Channels_commonKt$takeWhile$12.L$2 = channelIterator;
            channelsKt__Channels_commonKt$takeWhile$12.label = 2;
            Object invoke = function2.invoke(next, channelsKt__Channels_commonKt$takeWhile$12);
            if (invoke == obj2) {
                return obj2;
            }
            obj3 = next;
            obj = invoke;
            obj4 = obj2;
            channelIterator2 = channelIterator;
            channelsKt__Channels_commonKt$takeWhile$13 = channelsKt__Channels_commonKt$takeWhile$12;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 3) {
            channelIterator = (ChannelIterator) this.L$2;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        channelsKt__Channels_commonKt$takeWhile$1 = this;
        channelsKt__Channels_commonKt$takeWhile$1.L$0 = producerScope;
        channelsKt__Channels_commonKt$takeWhile$1.L$1 = channelIterator;
        channelsKt__Channels_commonKt$takeWhile$1.label = 1;
        hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$takeWhile$1);
        if (hasNext != coroutine_suspended) {
        }
    }
}
