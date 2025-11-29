package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0011\u0010\u0003\u001a\u00020\u0004H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00028\u0000H¦\u0002¢\u0006\u0002\u0010\u0007J\u0013\u0010\b\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/channels/ChannelIterator;", "E", "", "hasNext", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "next", "()Ljava/lang/Object;", "next0", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public interface ChannelIterator<E> {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static final class DefaultImpls {
        @Nullable
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        @JvmName(name = "next")
        public static /* synthetic */ <E> Object next(ChannelIterator<? extends E> channelIterator, @NotNull Continuation<? super E> continuation) {
            Continuation continuation2;
            Continuation<? super E> coroutine_suspended;
            int i;
            if (continuation instanceof ChannelIterator$next0$1) {
                continuation2 = (ChannelIterator$next0$1) continuation;
                int i2 = continuation2.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    continuation2.label = i2 - Integer.MIN_VALUE;
                    continuation = continuation2.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = continuation2.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(continuation);
                        continuation2.L$0 = channelIterator;
                        continuation2.label = 1;
                        continuation = channelIterator.hasNext(continuation2);
                        if (continuation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i != 1) {
                        channelIterator = continuation2.L$0;
                        ResultKt.throwOnFailure(continuation);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    if (((Boolean) continuation).booleanValue() != null) {
                        return channelIterator.next();
                    }
                    throw new ClosedReceiveChannelException(ChannelsKt.DEFAULT_CLOSE_MESSAGE);
                }
            }
            continuation2 = new ChannelIterator$next0$1(channelIterator, continuation);
            continuation = continuation2.result;
            coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = continuation2.label;
            if (i != 0) {
                ResultKt.throwOnFailure(continuation);
                continuation2.L$0 = channelIterator;
                continuation2.label = 1;
                continuation = channelIterator.hasNext(continuation2);
                if (continuation == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                channelIterator = continuation2.L$0;
                ResultKt.throwOnFailure(continuation);
            }
            if (((Boolean) continuation).booleanValue() != null) {
                return channelIterator.next();
            }
            throw new ClosedReceiveChannelException(ChannelsKt.DEFAULT_CLOSE_MESSAGE);
        }
    }

    @Nullable
    Object hasNext(@NotNull Continuation<? super Boolean> continuation);

    E next();

    @Nullable
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
    @JvmName(name = "next")
    /* synthetic */ Object next(@NotNull Continuation<? super E> continuation);
}
