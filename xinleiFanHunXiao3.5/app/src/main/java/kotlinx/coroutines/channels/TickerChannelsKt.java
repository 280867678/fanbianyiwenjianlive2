package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.EventLoop_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlinx.coroutines.TimeSource;
import kotlinx.coroutines.TimeSourceKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a/\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m104d2 = {"fixedDelayTicker", "", "delayMillis", "", "initialDelayMillis", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "(JJLkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fixedPeriodTicker", "ticker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "context", "Lkotlin/coroutines/CoroutineContext;", "mode", "Lkotlinx/coroutines/channels/TickerMode;", "kotlinx-coroutines-core"}, m103k = 2, m102mv = {1, 1, 16})
/* loaded from: classes12.dex */
public final class TickerChannelsKt {

    @Metadata(m106bv = {1, 0, 3}, m103k = 3, m102mv = {1, 1, 16})
    /* loaded from: classes12.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[TickerMode.values().length];

        static {
            $EnumSwitchMapping$0[TickerMode.FIXED_PERIOD.ordinal()] = 1;
            $EnumSwitchMapping$0[TickerMode.FIXED_DELAY.ordinal()] = 2;
        }
    }

    public static /* synthetic */ ReceiveChannel ticker$default(long j, long j2, CoroutineContext coroutineContext, TickerMode tickerMode, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = j;
        }
        if ((i & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 8) != 0) {
            tickerMode = TickerMode.FIXED_PERIOD;
        }
        return ticker(j, j2, coroutineContext, tickerMode);
    }

    @ObsoleteCoroutinesApi
    @NotNull
    public static final ReceiveChannel<Unit> ticker(long j, long j2, @NotNull CoroutineContext coroutineContext, @NotNull TickerMode tickerMode) {
        boolean z = true;
        if (j >= 0) {
            if (j2 < 0) {
                z = false;
            }
            if (z) {
                return ProduceKt.produce(GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(coroutineContext), 0, new TickerChannelsKt$ticker$3(tickerMode, j, j2, null));
            }
            throw new IllegalArgumentException(("Expected non-negative initial delay, but has " + j2 + " ms").toString());
        }
        throw new IllegalArgumentException(("Expected non-negative delay, but has " + j + " ms").toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x017c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x014d -> B:55:0x0186). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x017d -> B:54:0x0181). Please submit an issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object fixedPeriodTicker(long j, long j2, @NotNull SendChannel<? super Unit> sendChannel, @NotNull Continuation<? super Unit> continuation) {
        TickerChannelsKt$fixedPeriodTicker$1 tickerChannelsKt$fixedPeriodTicker$1;
        Object coroutine_suspended;
        int i;
        long j3;
        long j4;
        long j5;
        SendChannel<? super Unit> sendChannel2;
        SendChannel<? super Unit> sendChannel3;
        long j6;
        SendChannel<? super Unit> sendChannel4;
        long j7;
        long nanoTime;
        long coerceAtLeast;
        long delayNanosToMillis;
        Long boxLong;
        SendChannel<? super Unit> sendChannel5;
        Unit unit;
        SendChannel<? super Unit> sendChannel6;
        Long boxLong2;
        long j8 = j2;
        if (continuation instanceof TickerChannelsKt$fixedPeriodTicker$1) {
            tickerChannelsKt$fixedPeriodTicker$1 = (TickerChannelsKt$fixedPeriodTicker$1) continuation;
            int i2 = tickerChannelsKt$fixedPeriodTicker$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tickerChannelsKt$fixedPeriodTicker$1.label = i2 - Integer.MIN_VALUE;
                Object obj = tickerChannelsKt$fixedPeriodTicker$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = tickerChannelsKt$fixedPeriodTicker$1.label;
                int i3 = 2;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    TimeSource timeSource = TimeSourceKt.getTimeSource();
                    long nanoTime2 = ((timeSource == null || (boxLong2 = Boxing.boxLong(timeSource.nanoTime())) == null) ? System.nanoTime() : boxLong2.longValue()) + EventLoop_commonKt.delayToNanos(j2);
                    tickerChannelsKt$fixedPeriodTicker$1.J$0 = j;
                    tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                    sendChannel6 = sendChannel;
                    tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel6;
                    tickerChannelsKt$fixedPeriodTicker$1.J$2 = nanoTime2;
                    tickerChannelsKt$fixedPeriodTicker$1.label = 1;
                    if (DelayKt.delay(j8, tickerChannelsKt$fixedPeriodTicker$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j5 = nanoTime2;
                    j4 = j;
                } else if (i == 1) {
                    j5 = tickerChannelsKt$fixedPeriodTicker$1.J$2;
                    sendChannel6 = (SendChannel) tickerChannelsKt$fixedPeriodTicker$1.L$0;
                    j8 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
                    j4 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    j7 = tickerChannelsKt$fixedPeriodTicker$1.J$3;
                    j6 = tickerChannelsKt$fixedPeriodTicker$1.J$2;
                    j8 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
                    j4 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
                    ResultKt.throwOnFailure(obj);
                    sendChannel4 = (SendChannel) tickerChannelsKt$fixedPeriodTicker$1.L$0;
                    TimeSource timeSource2 = TimeSourceKt.getTimeSource();
                    if (timeSource2 != null) {
                    }
                    coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j6 - nanoTime, 0L);
                    if (coerceAtLeast == 0) {
                    }
                    tickerChannelsKt$fixedPeriodTicker$1 = tickerChannelsKt$fixedPeriodTicker$1;
                    delayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(coerceAtLeast);
                    tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                    tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                    tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel4;
                    tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
                    tickerChannelsKt$fixedPeriodTicker$1.J$3 = j7;
                    tickerChannelsKt$fixedPeriodTicker$1.J$4 = nanoTime;
                    tickerChannelsKt$fixedPeriodTicker$1.J$5 = coerceAtLeast;
                    tickerChannelsKt$fixedPeriodTicker$1.label = 4;
                    if (DelayKt.delay(delayNanosToMillis, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
                    }
                } else if (i == 3) {
                    long j9 = tickerChannelsKt$fixedPeriodTicker$1.J$6;
                    long j10 = tickerChannelsKt$fixedPeriodTicker$1.J$5;
                    long j11 = tickerChannelsKt$fixedPeriodTicker$1.J$4;
                    j3 = tickerChannelsKt$fixedPeriodTicker$1.J$3;
                    j5 = tickerChannelsKt$fixedPeriodTicker$1.J$2;
                    j8 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
                    j4 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
                    ResultKt.throwOnFailure(obj);
                    tickerChannelsKt$fixedPeriodTicker$1 = tickerChannelsKt$fixedPeriodTicker$1;
                    sendChannel3 = (SendChannel) tickerChannelsKt$fixedPeriodTicker$1.L$0;
                    sendChannel2 = sendChannel3;
                    i3 = 2;
                    sendChannel5 = sendChannel2;
                    j6 = j5 + j3;
                    unit = Unit.INSTANCE;
                    tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                    tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                    tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel5;
                    tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
                    tickerChannelsKt$fixedPeriodTicker$1.J$3 = j3;
                    tickerChannelsKt$fixedPeriodTicker$1.label = i3;
                    if (sendChannel5.send(unit, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
                    }
                } else if (i == 4) {
                    long j12 = tickerChannelsKt$fixedPeriodTicker$1.J$5;
                    long j13 = tickerChannelsKt$fixedPeriodTicker$1.J$4;
                    j3 = tickerChannelsKt$fixedPeriodTicker$1.J$3;
                    j5 = tickerChannelsKt$fixedPeriodTicker$1.J$2;
                    j8 = tickerChannelsKt$fixedPeriodTicker$1.J$1;
                    j4 = tickerChannelsKt$fixedPeriodTicker$1.J$0;
                    ResultKt.throwOnFailure(obj);
                    tickerChannelsKt$fixedPeriodTicker$1 = tickerChannelsKt$fixedPeriodTicker$1;
                    SendChannel<? super Unit> sendChannel7 = (SendChannel) tickerChannelsKt$fixedPeriodTicker$1.L$0;
                    sendChannel2 = sendChannel7;
                    i3 = 2;
                    sendChannel5 = sendChannel2;
                    j6 = j5 + j3;
                    unit = Unit.INSTANCE;
                    tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                    tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                    tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel5;
                    tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
                    tickerChannelsKt$fixedPeriodTicker$1.J$3 = j3;
                    tickerChannelsKt$fixedPeriodTicker$1.label = i3;
                    if (sendChannel5.send(unit, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j7 = j3;
                    j4 = j4;
                    j8 = j8;
                    sendChannel4 = sendChannel5;
                    TimeSource timeSource22 = TimeSourceKt.getTimeSource();
                    nanoTime = (timeSource22 != null || (boxLong = Boxing.boxLong(timeSource22.nanoTime())) == null) ? System.nanoTime() : boxLong.longValue();
                    coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j6 - nanoTime, 0L);
                    if (coerceAtLeast == 0 || j7 == 0) {
                        tickerChannelsKt$fixedPeriodTicker$1 = tickerChannelsKt$fixedPeriodTicker$1;
                        delayNanosToMillis = EventLoop_commonKt.delayNanosToMillis(coerceAtLeast);
                        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                        tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                        tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel4;
                        tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
                        tickerChannelsKt$fixedPeriodTicker$1.J$3 = j7;
                        tickerChannelsKt$fixedPeriodTicker$1.J$4 = nanoTime;
                        tickerChannelsKt$fixedPeriodTicker$1.J$5 = coerceAtLeast;
                        tickerChannelsKt$fixedPeriodTicker$1.label = 4;
                        if (DelayKt.delay(delayNanosToMillis, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j3 = j7;
                        j5 = j6;
                        j8 = j8;
                        sendChannel7 = sendChannel4;
                        sendChannel2 = sendChannel7;
                        i3 = 2;
                        sendChannel5 = sendChannel2;
                        j6 = j5 + j3;
                        unit = Unit.INSTANCE;
                        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                        tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                        tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel5;
                        tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
                        tickerChannelsKt$fixedPeriodTicker$1.J$3 = j3;
                        tickerChannelsKt$fixedPeriodTicker$1.label = i3;
                        if (sendChannel5.send(unit, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
                        }
                    } else {
                        long j14 = j7 - ((nanoTime - j6) % j7);
                        long j15 = nanoTime + j14;
                        long delayNanosToMillis2 = EventLoop_commonKt.delayNanosToMillis(j14);
                        tickerChannelsKt$fixedPeriodTicker$1 = tickerChannelsKt$fixedPeriodTicker$1;
                        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                        tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                        tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel4;
                        tickerChannelsKt$fixedPeriodTicker$1.J$2 = j15;
                        tickerChannelsKt$fixedPeriodTicker$1.J$3 = j7;
                        tickerChannelsKt$fixedPeriodTicker$1.J$4 = nanoTime;
                        tickerChannelsKt$fixedPeriodTicker$1.J$5 = coerceAtLeast;
                        tickerChannelsKt$fixedPeriodTicker$1.J$6 = j14;
                        tickerChannelsKt$fixedPeriodTicker$1.label = 3;
                        if (DelayKt.delay(delayNanosToMillis2, tickerChannelsKt$fixedPeriodTicker$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j3 = j7;
                        j5 = j15;
                        sendChannel3 = sendChannel4;
                        sendChannel2 = sendChannel3;
                        i3 = 2;
                        sendChannel5 = sendChannel2;
                        j6 = j5 + j3;
                        unit = Unit.INSTANCE;
                        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                        tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                        tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel5;
                        tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
                        tickerChannelsKt$fixedPeriodTicker$1.J$3 = j3;
                        tickerChannelsKt$fixedPeriodTicker$1.label = i3;
                        if (sendChannel5.send(unit, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = EventLoop_commonKt.delayToNanos(j4);
                sendChannel5 = sendChannel6;
                j6 = j5 + j3;
                unit = Unit.INSTANCE;
                tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
                tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
                tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel5;
                tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
                tickerChannelsKt$fixedPeriodTicker$1.J$3 = j3;
                tickerChannelsKt$fixedPeriodTicker$1.label = i3;
                if (sendChannel5.send(unit, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
                }
            }
        }
        tickerChannelsKt$fixedPeriodTicker$1 = new TickerChannelsKt$fixedPeriodTicker$1(continuation);
        Object obj2 = tickerChannelsKt$fixedPeriodTicker$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = tickerChannelsKt$fixedPeriodTicker$1.label;
        int i32 = 2;
        if (i != 0) {
        }
        j3 = EventLoop_commonKt.delayToNanos(j4);
        sendChannel5 = sendChannel6;
        j6 = j5 + j3;
        unit = Unit.INSTANCE;
        tickerChannelsKt$fixedPeriodTicker$1.J$0 = j4;
        tickerChannelsKt$fixedPeriodTicker$1.J$1 = j8;
        tickerChannelsKt$fixedPeriodTicker$1.L$0 = sendChannel5;
        tickerChannelsKt$fixedPeriodTicker$1.J$2 = j6;
        tickerChannelsKt$fixedPeriodTicker$1.J$3 = j3;
        tickerChannelsKt$fixedPeriodTicker$1.label = i32;
        if (sendChannel5.send(unit, tickerChannelsKt$fixedPeriodTicker$1) != coroutine_suspended) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008f -> B:14:0x0036). Please submit an issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object fixedDelayTicker(long j, long j2, @NotNull SendChannel<? super Unit> sendChannel, @NotNull Continuation<? super Unit> continuation) {
        TickerChannelsKt$fixedDelayTicker$1 tickerChannelsKt$fixedDelayTicker$1;
        Object coroutine_suspended;
        int i;
        Unit unit;
        if (continuation instanceof TickerChannelsKt$fixedDelayTicker$1) {
            tickerChannelsKt$fixedDelayTicker$1 = (TickerChannelsKt$fixedDelayTicker$1) continuation;
            int i2 = tickerChannelsKt$fixedDelayTicker$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tickerChannelsKt$fixedDelayTicker$1.label = i2 - Integer.MIN_VALUE;
                Object obj = tickerChannelsKt$fixedDelayTicker$1.result;
                coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = tickerChannelsKt$fixedDelayTicker$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
                    tickerChannelsKt$fixedDelayTicker$1.J$1 = j2;
                    tickerChannelsKt$fixedDelayTicker$1.L$0 = sendChannel;
                    tickerChannelsKt$fixedDelayTicker$1.label = 1;
                    if (DelayKt.delay(j2, tickerChannelsKt$fixedDelayTicker$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 1) {
                    sendChannel = (SendChannel) tickerChannelsKt$fixedDelayTicker$1.L$0;
                    j2 = tickerChannelsKt$fixedDelayTicker$1.J$1;
                    j = tickerChannelsKt$fixedDelayTicker$1.J$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    sendChannel = (SendChannel) tickerChannelsKt$fixedDelayTicker$1.L$0;
                    j2 = tickerChannelsKt$fixedDelayTicker$1.J$1;
                    j = tickerChannelsKt$fixedDelayTicker$1.J$0;
                    ResultKt.throwOnFailure(obj);
                    tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
                    tickerChannelsKt$fixedDelayTicker$1.J$1 = j2;
                    tickerChannelsKt$fixedDelayTicker$1.L$0 = sendChannel;
                    tickerChannelsKt$fixedDelayTicker$1.label = 3;
                    if (DelayKt.delay(j, tickerChannelsKt$fixedDelayTicker$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    sendChannel = (SendChannel) tickerChannelsKt$fixedDelayTicker$1.L$0;
                    j2 = tickerChannelsKt$fixedDelayTicker$1.J$1;
                    j = tickerChannelsKt$fixedDelayTicker$1.J$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                unit = Unit.INSTANCE;
                tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
                tickerChannelsKt$fixedDelayTicker$1.J$1 = j2;
                tickerChannelsKt$fixedDelayTicker$1.L$0 = sendChannel;
                tickerChannelsKt$fixedDelayTicker$1.label = 2;
                if (sendChannel.send(unit, tickerChannelsKt$fixedDelayTicker$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sendChannel = sendChannel;
                j2 = j2;
                j = j;
                tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
                tickerChannelsKt$fixedDelayTicker$1.J$1 = j2;
                tickerChannelsKt$fixedDelayTicker$1.L$0 = sendChannel;
                tickerChannelsKt$fixedDelayTicker$1.label = 3;
                if (DelayKt.delay(j, tickerChannelsKt$fixedDelayTicker$1) == coroutine_suspended) {
                }
                unit = Unit.INSTANCE;
                tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
                tickerChannelsKt$fixedDelayTicker$1.J$1 = j2;
                tickerChannelsKt$fixedDelayTicker$1.L$0 = sendChannel;
                tickerChannelsKt$fixedDelayTicker$1.label = 2;
                if (sendChannel.send(unit, tickerChannelsKt$fixedDelayTicker$1) == coroutine_suspended) {
                }
            }
        }
        tickerChannelsKt$fixedDelayTicker$1 = new TickerChannelsKt$fixedDelayTicker$1(continuation);
        Object obj2 = tickerChannelsKt$fixedDelayTicker$1.result;
        coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = tickerChannelsKt$fixedDelayTicker$1.label;
        if (i != 0) {
        }
        unit = Unit.INSTANCE;
        tickerChannelsKt$fixedDelayTicker$1.J$0 = j;
        tickerChannelsKt$fixedDelayTicker$1.J$1 = j2;
        tickerChannelsKt$fixedDelayTicker$1.L$0 = sendChannel;
        tickerChannelsKt$fixedDelayTicker$1.label = 2;
        if (sendChannel.send(unit, tickerChannelsKt$fixedDelayTicker$1) == coroutine_suspended) {
        }
    }
}
