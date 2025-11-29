package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashSet;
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
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m104d2 = {"<anonymous>", "", ExifInterface.LONGITUDE_EAST, "K", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m103k = 3, m102mv = {1, 1, 16})
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$distinctBy$1", m95f = "Channels.common.kt", m94i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, m93l = {1700, 1701, 1703}, m92m = "invokeSuspend", m91n = {"$this$produce", "keys", "$this$produce", "keys", "e", "$this$produce", "keys", "e", "k"}, m90s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$distinctBy$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2 $selector;
    final /* synthetic */ ReceiveChannel $this_distinctBy;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4444p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$distinctBy$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_distinctBy = receiveChannel;
        this.$selector = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$distinctBy$1 channelsKt__Channels_commonKt$distinctBy$1 = new ChannelsKt__Channels_commonKt$distinctBy$1(this.$this_distinctBy, this.$selector, continuation);
        channelsKt__Channels_commonKt$distinctBy$1.f4444p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$distinctBy$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$distinctBy$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00aa -> B:29:0x00c2). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00bc -> B:28:0x00bf). Please submit an issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended;
        ChannelIterator channelIterator;
        HashSet hashSet;
        ProducerScope producerScope;
        ChannelsKt__Channels_commonKt$distinctBy$1 channelsKt__Channels_commonKt$distinctBy$1;
        Object obj2;
        Object obj3;
        Object obj4;
        Object hasNext;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope = this.f4444p$;
            HashSet hashSet2 = new HashSet();
            channelIterator = this.$this_distinctBy.iterator();
            channelsKt__Channels_commonKt$distinctBy$1 = this;
            hashSet = hashSet2;
            channelsKt__Channels_commonKt$distinctBy$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$distinctBy$1.L$1 = hashSet;
            channelsKt__Channels_commonKt$distinctBy$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$distinctBy$1.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$distinctBy$1);
            if (hasNext != coroutine_suspended) {
            }
        } else if (i == 1) {
            channelIterator = (ChannelIterator) this.L$2;
            hashSet = (HashSet) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj4 = coroutine_suspended;
            channelsKt__Channels_commonKt$distinctBy$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 2) {
            channelIterator = (ChannelIterator) this.L$3;
            obj3 = this.L$2;
            hashSet = (HashSet) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
            coroutine_suspended = coroutine_suspended;
            channelsKt__Channels_commonKt$distinctBy$1 = this;
            if (!hashSet.contains(obj2)) {
            }
            channelsKt__Channels_commonKt$distinctBy$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$distinctBy$1.L$1 = hashSet;
            channelsKt__Channels_commonKt$distinctBy$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$distinctBy$1.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$distinctBy$1);
            if (hasNext != coroutine_suspended) {
            }
        } else if (i == 3) {
            obj2 = this.L$4;
            channelIterator = (ChannelIterator) this.L$3;
            hashSet = (HashSet) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            coroutine_suspended = coroutine_suspended;
            channelsKt__Channels_commonKt$distinctBy$1 = this;
            hashSet.add(obj2);
            channelsKt__Channels_commonKt$distinctBy$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$distinctBy$1.L$1 = hashSet;
            channelsKt__Channels_commonKt$distinctBy$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$distinctBy$1.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$distinctBy$1);
            if (hasNext != coroutine_suspended) {
                return coroutine_suspended;
            }
            channelsKt__Channels_commonKt$distinctBy$1 = channelsKt__Channels_commonKt$distinctBy$1;
            obj = hasNext;
            obj4 = coroutine_suspended;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next = channelIterator.next();
            Function2 function2 = channelsKt__Channels_commonKt$distinctBy$1.$selector;
            channelsKt__Channels_commonKt$distinctBy$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$distinctBy$1.L$1 = hashSet;
            channelsKt__Channels_commonKt$distinctBy$1.L$2 = next;
            channelsKt__Channels_commonKt$distinctBy$1.L$3 = channelIterator;
            channelsKt__Channels_commonKt$distinctBy$1.label = 2;
            Object invoke = function2.invoke(next, channelsKt__Channels_commonKt$distinctBy$1);
            if (invoke == obj4) {
                return obj4;
            }
            obj3 = next;
            coroutine_suspended = obj4;
            producerScope = producerScope;
            hashSet = hashSet;
            channelIterator = channelIterator;
            obj2 = invoke;
            if (!hashSet.contains(obj2)) {
                channelsKt__Channels_commonKt$distinctBy$1.L$0 = producerScope;
                channelsKt__Channels_commonKt$distinctBy$1.L$1 = hashSet;
                channelsKt__Channels_commonKt$distinctBy$1.L$2 = obj3;
                channelsKt__Channels_commonKt$distinctBy$1.L$3 = channelIterator;
                channelsKt__Channels_commonKt$distinctBy$1.L$4 = obj2;
                channelsKt__Channels_commonKt$distinctBy$1.label = 3;
                if (producerScope.send(obj3, channelsKt__Channels_commonKt$distinctBy$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hashSet.add(obj2);
            }
            channelsKt__Channels_commonKt$distinctBy$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$distinctBy$1.L$1 = hashSet;
            channelsKt__Channels_commonKt$distinctBy$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$distinctBy$1.label = 1;
            hasNext = channelIterator.hasNext(channelsKt__Channels_commonKt$distinctBy$1);
            if (hasNext != coroutine_suspended) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
