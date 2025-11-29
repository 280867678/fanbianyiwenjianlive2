package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.smtt.utils.TbsLog;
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
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$take$1", m95f = "Channels.common.kt", m94i = {0, 0, 1, 1, 1}, m93l = {TbsLog.TBSLOG_CODE_SDK_NO_SHARE_X5CORE, TbsLog.TBSLOG_CODE_SDK_THIRD_MODE}, m92m = "invokeSuspend", m91n = {"$this$produce", "remaining", "$this$produce", "remaining", "e"}, m90s = {"L$0", "I$0", "L$0", "I$0", "L$1"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$take$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {

    /* renamed from: $n */
    final /* synthetic */ int f4453$n;
    final /* synthetic */ ReceiveChannel $this_take;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4454p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$take$1(ReceiveChannel receiveChannel, int i, Continuation continuation) {
        super(2, continuation);
        this.$this_take = receiveChannel;
        this.f4453$n = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$take$1 channelsKt__Channels_commonKt$take$1 = new ChannelsKt__Channels_commonKt$take$1(this.$this_take, this.f4453$n, continuation);
        channelsKt__Channels_commonKt$take$1.f4454p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$take$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$take$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008b -> B:29:0x008e). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        ChannelsKt__Channels_commonKt$take$1 channelsKt__Channels_commonKt$take$1;
        Object obj2;
        int i;
        ProducerScope producerScope;
        ChannelIterator channelIterator;
        int i2;
        Object obj3;
        ProducerScope producerScope2;
        ChannelsKt__Channels_commonKt$take$1 channelsKt__Channels_commonKt$take$12;
        Object hasNext;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = this.f4454p$;
            int i4 = this.f4453$n;
            if (i4 == 0) {
                return Unit.INSTANCE;
            }
            if (i4 >= 0) {
                i2 = this.f4453$n;
                channelIterator = this.$this_take.iterator();
                obj2 = coroutine_suspended;
                channelsKt__Channels_commonKt$take$1 = this;
                channelsKt__Channels_commonKt$take$1.L$0 = producerScope;
                channelsKt__Channels_commonKt$take$1.I$0 = i2;
                channelsKt__Channels_commonKt$take$1.L$1 = channelIterator;
                channelsKt__Channels_commonKt$take$1.label = 1;
                hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$take$1);
                if (hasNext != obj2) {
                }
            } else {
                throw new IllegalArgumentException(("Requested element count " + this.f4453$n + " is less than zero.").toString());
            }
        } else if (i3 == 1) {
            channelIterator = (ChannelIterator) this.L$1;
            i = this.I$0;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj3 = coroutine_suspended;
            channelsKt__Channels_commonKt$take$12 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i3 == 2) {
            channelIterator = (ChannelIterator) this.L$2;
            i = this.I$0;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            channelsKt__Channels_commonKt$take$1 = this;
            obj2 = coroutine_suspended;
            int i5 = i - 1;
            if (i5 != 0) {
                return Unit.INSTANCE;
            }
            i2 = i5;
            channelsKt__Channels_commonKt$take$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$take$1.I$0 = i2;
            channelsKt__Channels_commonKt$take$1.L$1 = channelIterator;
            channelsKt__Channels_commonKt$take$1.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$take$1);
            if (hasNext != obj2) {
                return obj2;
            }
            channelsKt__Channels_commonKt$take$12 = channelsKt__Channels_commonKt$take$1;
            obj = hasNext;
            obj3 = obj2;
            producerScope2 = producerScope;
            i = i2;
            channelIterator = channelIterator;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next = channelIterator.next();
            channelsKt__Channels_commonKt$take$12.L$0 = producerScope2;
            channelsKt__Channels_commonKt$take$12.I$0 = i;
            channelsKt__Channels_commonKt$take$12.L$1 = next;
            channelsKt__Channels_commonKt$take$12.L$2 = channelIterator;
            channelsKt__Channels_commonKt$take$12.label = 2;
            if (producerScope2.send(next, channelsKt__Channels_commonKt$take$12) == obj3) {
                return obj3;
            }
            channelsKt__Channels_commonKt$take$1 = channelsKt__Channels_commonKt$take$12;
            producerScope = producerScope2;
            obj2 = obj3;
            int i52 = i - 1;
            if (i52 != 0) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
