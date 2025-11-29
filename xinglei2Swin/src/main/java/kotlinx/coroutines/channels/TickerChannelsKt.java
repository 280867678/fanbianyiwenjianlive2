package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a/\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"fixedDelayTicker", "", "delayMillis", "", "initialDelayMillis", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "(JJLkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fixedPeriodTicker", "ticker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "context", "Lkotlin/coroutines/CoroutineContext;", "mode", "Lkotlinx/coroutines/channels/TickerMode;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class TickerChannelsKt {

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[TickerMode.values().length];

        static {
            $EnumSwitchMapping$0[TickerMode.FIXED_PERIOD.ordinal()] = 1;
            $EnumSwitchMapping$0[TickerMode.FIXED_DELAY.ordinal()] = 2;
        }
    }

    public static /* synthetic */ ReceiveChannel ticker$default(long j, long j2, CoroutineContext coroutineContext, TickerMode tickerMode, int i, Object obj) {
        if ((i & 2) != null) {
            j2 = j;
        }
        if ((i & 4) != null) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 8) != 0) {
            tickerMode = TickerMode.FIXED_PERIOD;
        }
        return ticker(j, j2, coroutineContext, tickerMode);
    }

    @NotNull
    @ObsoleteCoroutinesApi
    public static final ReceiveChannel<Unit> ticker(long j, long j2, @NotNull CoroutineContext coroutineContext, @NotNull TickerMode tickerMode) {
        long j3 = j2;
        Object obj = 1;
        String str = " ms";
        if ((j >= 0 ? 1 : null) != null) {
            if (j3 < 0) {
                obj = null;
            }
            if (obj != null) {
                CoroutineContext coroutineContext2 = coroutineContext;
                return ProduceKt.produce(GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(coroutineContext), 0, new TickerChannelsKt$ticker$3(tickerMode, j, j2, null));
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Expected non-negative initial delay, but has ");
            stringBuilder.append(j2);
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString().toString());
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("Expected non-negative delay, but has ");
        stringBuilder.append(j);
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    @org.jetbrains.annotations.Nullable
    static final /* synthetic */ java.lang.Object fixedPeriodTicker(long r21, long r23, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel<? super kotlin.Unit> r25, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r23;
        r2 = r26;
        r3 = r2 instanceof kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1;
        if (r3 == 0) goto L_0x0017;
    L_0x0008:
        r3 = r2;
        r3 = (kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1) r3;
        r4 = r3.label;
        r5 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r6 = r4 & r5;
        if (r6 == 0) goto L_0x0017;
    L_0x0013:
        r4 = r4 - r5;
        r3.label = r4;
        goto L_0x001c;
    L_0x0017:
        r3 = new kotlinx.coroutines.channels.TickerChannelsKt$fixedPeriodTicker$1;
        r3.<init>(r2);
    L_0x001c:
        r2 = r3.result;
        r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r5 = r3.label;
        r6 = 4;
        r7 = 3;
        r8 = 2;
        r9 = 1;
        if (r5 == 0) goto L_0x0095;
    L_0x002a:
        if (r5 == r9) goto L_0x0082;
    L_0x002c:
        if (r5 == r8) goto L_0x0071;
    L_0x002e:
        if (r5 == r7) goto L_0x0053;
    L_0x0030:
        if (r5 != r6) goto L_0x004b;
    L_0x0032:
        r0 = r3.J$5;
        r0 = r3.J$4;
        r0 = r3.J$3;
        r9 = r3.J$2;
        r5 = r3.L$0;
        r5 = (kotlinx.coroutines.channels.SendChannel) r5;
        r11 = r3.J$1;
        r13 = r3.J$0;
        kotlin.ResultKt.throwOnFailure(r2);
        r6 = r0;
        r0 = r9;
        r2 = 4;
        r10 = r3;
        goto L_0x0181;
    L_0x004b:
        r0 = new java.lang.IllegalStateException;
        r1 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r1);
        throw r0;
    L_0x0053:
        r0 = r3.J$6;
        r0 = r3.J$5;
        r0 = r3.J$4;
        r0 = r3.J$3;
        r9 = r3.J$2;
        r5 = r3.L$0;
        r5 = (kotlinx.coroutines.channels.SendChannel) r5;
        r11 = r3.J$1;
        r13 = r3.J$0;
        kotlin.ResultKt.throwOnFailure(r2);
        r8 = 3;
        r19 = r9;
        r10 = r3;
        r2 = r0;
        r0 = r19;
        goto L_0x014d;
    L_0x0071:
        r0 = r3.J$3;
        r9 = r3.J$2;
        r5 = r3.L$0;
        r5 = (kotlinx.coroutines.channels.SendChannel) r5;
        r11 = r3.J$1;
        r13 = r3.J$0;
        kotlin.ResultKt.throwOnFailure(r2);
        goto L_0x00ed;
    L_0x0082:
        r0 = r3.J$2;
        r5 = r3.L$0;
        r5 = (kotlinx.coroutines.channels.SendChannel) r5;
        r9 = r3.J$1;
        r11 = r3.J$0;
        kotlin.ResultKt.throwOnFailure(r2);
        r19 = r0;
        r0 = r9;
        r9 = r19;
        goto L_0x00cd;
    L_0x0095:
        kotlin.ResultKt.throwOnFailure(r2);
        r2 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r2 == 0) goto L_0x00ad;
    L_0x009e:
        r10 = r2.nanoTime();
        r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r10);
        if (r2 == 0) goto L_0x00ad;
    L_0x00a8:
        r10 = r2.longValue();
        goto L_0x00b1;
    L_0x00ad:
        r10 = java.lang.System.nanoTime();
    L_0x00b1:
        r12 = kotlinx.coroutines.EventLoop_commonKt.delayToNanos(r23);
        r10 = r10 + r12;
        r12 = r21;
        r3.J$0 = r12;
        r3.J$1 = r0;
        r5 = r25;
        r3.L$0 = r5;
        r3.J$2 = r10;
        r3.label = r9;
        r2 = kotlinx.coroutines.DelayKt.delay(r0, r3);
        if (r2 != r4) goto L_0x00cb;
    L_0x00ca:
        return r4;
    L_0x00cb:
        r9 = r10;
        r11 = r12;
    L_0x00cd:
        r13 = kotlinx.coroutines.EventLoop_commonKt.delayToNanos(r11);
    L_0x00d1:
        r9 = r9 + r13;
        r2 = kotlin.Unit.INSTANCE;
        r3.J$0 = r11;
        r3.J$1 = r0;
        r3.L$0 = r5;
        r3.J$2 = r9;
        r3.J$3 = r13;
        r3.label = r8;
        r2 = r5.send(r2, r3);
        if (r2 != r4) goto L_0x00e7;
    L_0x00e6:
        return r4;
    L_0x00e7:
        r19 = r0;
        r0 = r13;
        r13 = r11;
        r11 = r19;
    L_0x00ed:
        r2 = kotlinx.coroutines.TimeSourceKt.getTimeSource();
        if (r2 == 0) goto L_0x0102;
    L_0x00f3:
        r15 = r2.nanoTime();
        r2 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r15);
        if (r2 == 0) goto L_0x0102;
    L_0x00fd:
        r15 = r2.longValue();
        goto L_0x0106;
    L_0x0102:
        r15 = java.lang.System.nanoTime();
    L_0x0106:
        r6 = r15;
        r15 = r3;
        r2 = r9 - r6;
        r22 = r9;
        r8 = 0;
        r2 = kotlin.ranges.RangesKt___RangesKt.coerceAtLeast(r2, r8);
        r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1));
        if (r10 != 0) goto L_0x0157;
    L_0x0116:
        r10 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1));
        if (r10 == 0) goto L_0x0157;
    L_0x011a:
        r8 = r6 - r22;
        r8 = r8 % r0;
        r8 = r0 - r8;
        r24 = r2;
        r2 = r6 + r8;
        r17 = r6;
        r6 = kotlinx.coroutines.EventLoop_commonKt.delayNanosToMillis(r8);
        r10 = r15;
        r10.J$0 = r13;
        r10.J$1 = r11;
        r10.L$0 = r5;
        r10.J$2 = r2;
        r10.J$3 = r0;
        r22 = r2;
        r2 = r17;
        r10.J$4 = r2;
        r2 = r24;
        r10.J$5 = r2;
        r10.J$6 = r8;
        r8 = 3;
        r10.label = r8;
        r2 = kotlinx.coroutines.DelayKt.delay(r6, r10);
        if (r2 != r4) goto L_0x014a;
    L_0x0149:
        return r4;
    L_0x014a:
        r2 = r0;
        r0 = r22;
    L_0x014d:
        r19 = r2;
        r3 = r10;
        r9 = r0;
        r0 = r11;
        r11 = r13;
        r2 = 4;
        r13 = r19;
        goto L_0x0186;
    L_0x0157:
        r10 = r15;
        r19 = r2;
        r2 = r6;
        r6 = r19;
        r8 = kotlinx.coroutines.EventLoop_commonKt.delayNanosToMillis(r6);
        r10.J$0 = r13;
        r10.J$1 = r11;
        r10.L$0 = r5;
        r17 = r11;
        r11 = r22;
        r10.J$2 = r11;
        r10.J$3 = r0;
        r10.J$4 = r2;
        r10.J$5 = r6;
        r2 = 4;
        r10.label = r2;
        r3 = kotlinx.coroutines.DelayKt.delay(r8, r10);
        if (r3 != r4) goto L_0x017d;
    L_0x017c:
        return r4;
    L_0x017d:
        r6 = r0;
        r0 = r11;
        r11 = r17;
    L_0x0181:
        r3 = r10;
        r9 = r0;
        r0 = r11;
        r11 = r13;
        r13 = r6;
    L_0x0186:
        r6 = 4;
        r7 = 3;
        r8 = 2;
        goto L_0x00d1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.TickerChannelsKt.fixedPeriodTicker(long, long, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @org.jetbrains.annotations.Nullable
    static final /* synthetic */ java.lang.Object fixedDelayTicker(long r8, long r10, @org.jetbrains.annotations.NotNull kotlinx.coroutines.channels.SendChannel<? super kotlin.Unit> r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r13 instanceof kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r13;
        r0 = (kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.channels.TickerChannelsKt$fixedDelayTicker$1;
        r0.<init>(r13);
    L_0x0018:
        r13 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 3;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x005c;
    L_0x0025:
        if (r2 == r5) goto L_0x004f;
    L_0x0027:
        if (r2 == r4) goto L_0x0043;
    L_0x0029:
        if (r2 != r3) goto L_0x003b;
    L_0x002b:
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.SendChannel) r8;
        r9 = r0.J$1;
        r11 = r0.J$0;
        kotlin.ResultKt.throwOnFailure(r13);
    L_0x0036:
        r6 = r11;
        r12 = r8;
        r10 = r9;
        r8 = r6;
        goto L_0x006e;
    L_0x003b:
        r8 = new java.lang.IllegalStateException;
        r9 = "call to 'resume' before 'invoke' with coroutine";
        r8.<init>(r9);
        throw r8;
    L_0x0043:
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.channels.SendChannel) r8;
        r9 = r0.J$1;
        r11 = r0.J$0;
        kotlin.ResultKt.throwOnFailure(r13);
        goto L_0x0083;
    L_0x004f:
        r8 = r0.L$0;
        r12 = r8;
        r12 = (kotlinx.coroutines.channels.SendChannel) r12;
        r10 = r0.J$1;
        r8 = r0.J$0;
        kotlin.ResultKt.throwOnFailure(r13);
        goto L_0x006e;
    L_0x005c:
        kotlin.ResultKt.throwOnFailure(r13);
        r0.J$0 = r8;
        r0.J$1 = r10;
        r0.L$0 = r12;
        r0.label = r5;
        r13 = kotlinx.coroutines.DelayKt.delay(r10, r0);
        if (r13 != r1) goto L_0x006e;
    L_0x006d:
        return r1;
    L_0x006e:
        r13 = kotlin.Unit.INSTANCE;
        r0.J$0 = r8;
        r0.J$1 = r10;
        r0.L$0 = r12;
        r0.label = r4;
        r13 = r12.send(r13, r0);
        if (r13 != r1) goto L_0x007f;
    L_0x007e:
        return r1;
    L_0x007f:
        r6 = r8;
        r8 = r12;
        r9 = r10;
        r11 = r6;
    L_0x0083:
        r0.J$0 = r11;
        r0.J$1 = r9;
        r0.L$0 = r8;
        r0.label = r3;
        r13 = kotlinx.coroutines.DelayKt.delay(r11, r0);
        if (r13 != r1) goto L_0x0036;
    L_0x0091:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.TickerChannelsKt.fixedDelayTicker(long, long, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
