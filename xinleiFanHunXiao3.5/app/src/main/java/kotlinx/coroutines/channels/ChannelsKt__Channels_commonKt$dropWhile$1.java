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
@DebugMetadata(m96c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$dropWhile$1", m95f = "Channels.common.kt", m94i = {0, 1, 1, 2, 2, 3, 4, 4}, m93l = {725, 726, 727, 731, 732}, m92m = "invokeSuspend", m91n = {"$this$produce", "$this$produce", "e", "$this$produce", "e", "$this$produce", "$this$produce", "e"}, m90s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1"})
/* loaded from: classes12.dex */
public final class ChannelsKt__Channels_commonKt$dropWhile$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2 $predicate;
    final /* synthetic */ ReceiveChannel $this_dropWhile;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* renamed from: p$ */
    private ProducerScope f4447p$;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__Channels_commonKt$dropWhile$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.$this_dropWhile = receiveChannel;
        this.$predicate = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ChannelsKt__Channels_commonKt$dropWhile$1 channelsKt__Channels_commonKt$dropWhile$1 = new ChannelsKt__Channels_commonKt$dropWhile$1(this.$this_dropWhile, this.$predicate, continuation);
        channelsKt__Channels_commonKt$dropWhile$1.f4447p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$dropWhile$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((ChannelsKt__Channels_commonKt$dropWhile$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a6 -> B:27:0x00a9). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00f3 -> B:34:0x00c7). Please submit an issue!!! */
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
        ChannelsKt__Channels_commonKt$dropWhile$1 channelsKt__Channels_commonKt$dropWhile$1;
        ChannelIterator channelIterator2;
        ProducerScope producerScope2;
        Object hasNext;
        ChannelIterator channelIterator3;
        ChannelsKt__Channels_commonKt$dropWhile$1 channelsKt__Channels_commonKt$dropWhile$12;
        Object hasNext2;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            producerScope2 = this.f4447p$;
            channelIterator3 = this.$this_dropWhile.iterator();
            channelsKt__Channels_commonKt$dropWhile$12 = this;
            channelsKt__Channels_commonKt$dropWhile$12.L$0 = producerScope2;
            channelsKt__Channels_commonKt$dropWhile$12.L$1 = channelIterator3;
            channelsKt__Channels_commonKt$dropWhile$12.label = 1;
            hasNext2 = channelIterator3.hasNext(channelsKt__Channels_commonKt$dropWhile$12);
            if (hasNext2 != coroutine_suspended) {
            }
        } else if (i == 1) {
            channelIterator3 = (ChannelIterator) this.L$1;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$dropWhile$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
            channelIterator2 = channelsKt__Channels_commonKt$dropWhile$1.$this_dropWhile.iterator();
            channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$dropWhile$1.L$1 = channelIterator2;
            channelsKt__Channels_commonKt$dropWhile$1.label = 4;
            hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$dropWhile$1);
            if (hasNext != obj2) {
            }
        } else if (i == 2) {
            channelIterator3 = (ChannelIterator) this.L$2;
            Object obj3 = this.L$1;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$dropWhile$1 = this;
            if (((Boolean) obj).booleanValue()) {
                channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
                channelsKt__Channels_commonKt$dropWhile$1.L$1 = obj3;
                channelsKt__Channels_commonKt$dropWhile$1.label = 3;
                if (producerScope2.send(obj3, channelsKt__Channels_commonKt$dropWhile$1) == obj2) {
                    return obj2;
                }
                channelIterator2 = channelsKt__Channels_commonKt$dropWhile$1.$this_dropWhile.iterator();
                channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
                channelsKt__Channels_commonKt$dropWhile$1.L$1 = channelIterator2;
                channelsKt__Channels_commonKt$dropWhile$1.label = 4;
                hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$dropWhile$1);
                if (hasNext != obj2) {
                }
            } else {
                channelsKt__Channels_commonKt$dropWhile$12 = channelsKt__Channels_commonKt$dropWhile$1;
                coroutine_suspended = obj2;
                channelsKt__Channels_commonKt$dropWhile$12.L$0 = producerScope2;
                channelsKt__Channels_commonKt$dropWhile$12.L$1 = channelIterator3;
                channelsKt__Channels_commonKt$dropWhile$12.label = 1;
                hasNext2 = channelIterator3.hasNext(channelsKt__Channels_commonKt$dropWhile$12);
                if (hasNext2 != coroutine_suspended) {
                    return coroutine_suspended;
                }
                channelsKt__Channels_commonKt$dropWhile$1 = channelsKt__Channels_commonKt$dropWhile$12;
                obj = hasNext2;
                obj2 = coroutine_suspended;
                if (((Boolean) obj).booleanValue()) {
                    Object next = channelIterator3.next();
                    Function2 function2 = channelsKt__Channels_commonKt$dropWhile$1.$predicate;
                    channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
                    channelsKt__Channels_commonKt$dropWhile$1.L$1 = next;
                    channelsKt__Channels_commonKt$dropWhile$1.L$2 = channelIterator3;
                    channelsKt__Channels_commonKt$dropWhile$1.label = 2;
                    Object invoke = function2.invoke(next, channelsKt__Channels_commonKt$dropWhile$1);
                    if (invoke == obj2) {
                        return obj2;
                    }
                    obj3 = next;
                    obj = invoke;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                channelIterator2 = channelsKt__Channels_commonKt$dropWhile$1.$this_dropWhile.iterator();
                channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
                channelsKt__Channels_commonKt$dropWhile$1.L$1 = channelIterator2;
                channelsKt__Channels_commonKt$dropWhile$1.label = 4;
                hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$dropWhile$1);
                if (hasNext != obj2) {
                }
            }
        } else if (i == 3) {
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$dropWhile$1 = this;
            channelIterator2 = channelsKt__Channels_commonKt$dropWhile$1.$this_dropWhile.iterator();
            channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$dropWhile$1.L$1 = channelIterator2;
            channelsKt__Channels_commonKt$dropWhile$1.label = 4;
            hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$dropWhile$1);
            if (hasNext != obj2) {
            }
        } else if (i == 4) {
            channelIterator = (ChannelIterator) this.L$1;
            producerScope = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$dropWhile$1 = this;
            if (((Boolean) obj).booleanValue()) {
            }
        } else if (i == 5) {
            channelIterator2 = (ChannelIterator) this.L$2;
            producerScope2 = (ProducerScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            obj2 = coroutine_suspended;
            channelsKt__Channels_commonKt$dropWhile$1 = this;
            channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$dropWhile$1.L$1 = channelIterator2;
            channelsKt__Channels_commonKt$dropWhile$1.label = 4;
            hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$dropWhile$1);
            if (hasNext != obj2) {
                return obj2;
            }
            producerScope = producerScope2;
            channelIterator = channelIterator2;
            obj = hasNext;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            Object next2 = channelIterator.next();
            channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope;
            channelsKt__Channels_commonKt$dropWhile$1.L$1 = next2;
            channelsKt__Channels_commonKt$dropWhile$1.L$2 = channelIterator;
            channelsKt__Channels_commonKt$dropWhile$1.label = 5;
            if (producerScope.send(next2, channelsKt__Channels_commonKt$dropWhile$1) == obj2) {
                return obj2;
            }
            channelIterator2 = channelIterator;
            producerScope2 = producerScope;
            channelsKt__Channels_commonKt$dropWhile$1.L$0 = producerScope2;
            channelsKt__Channels_commonKt$dropWhile$1.L$1 = channelIterator2;
            channelsKt__Channels_commonKt$dropWhile$1.label = 4;
            hasNext = channelIterator2.hasNext(channelsKt__Channels_commonKt$dropWhile$1);
            if (hasNext != obj2) {
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
