package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$drop$1", f = "Channels.common.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {700, 705, 706}, m = "invokeSuspend", n = {"$this$produce", "remaining", "$this$produce", "remaining", "$this$produce", "remaining", "e"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$1"})
final class ChannelsKt__Channels_commonKt$drop$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $n;
    final /* synthetic */ ReceiveChannel $this_drop;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    private ProducerScope p$;

    ChannelsKt__Channels_commonKt$drop$1(ReceiveChannel receiveChannel, int i, Continuation continuation) {
        this.$this_drop = receiveChannel;
        this.$n = i;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$drop$1 = new ChannelsKt__Channels_commonKt$drop$1(this.$this_drop, this.$n, continuation);
        channelsKt__Channels_commonKt$drop$1.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$drop$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$drop$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r9 = this;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r1 = r9.label;
        r2 = 3;
        r3 = 2;
        r4 = 1;
        if (r1 == 0) goto L_0x004e;
    L_0x000b:
        if (r1 == r4) goto L_0x003e;
    L_0x000d:
        if (r1 == r3) goto L_0x002d;
    L_0x000f:
        if (r1 != r2) goto L_0x0025;
    L_0x0011:
        r1 = r9.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r9.I$0;
        r5 = r9.L$0;
        r5 = (kotlinx.coroutines.channels.ProducerScope) r5;
        kotlin.ResultKt.throwOnFailure(r10);
        r7 = r0;
        r10 = r1;
        r6 = r5;
        r0 = r9;
    L_0x0022:
        r5 = r4;
        goto L_0x009b;
    L_0x0025:
        r10 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r0);
        throw r10;
    L_0x002d:
        r1 = r9.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r9.I$0;
        r5 = r9.L$0;
        r5 = (kotlinx.coroutines.channels.ProducerScope) r5;
        kotlin.ResultKt.throwOnFailure(r10);
        r7 = r0;
        r0 = r9;
        goto L_0x00af;
    L_0x003e:
        r1 = r9.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r9.I$0;
        r6 = r9.L$0;
        r6 = (kotlinx.coroutines.channels.ProducerScope) r6;
        kotlin.ResultKt.throwOnFailure(r10);
        r7 = r0;
        r0 = r9;
        goto L_0x007e;
    L_0x004e:
        kotlin.ResultKt.throwOnFailure(r10);
        r10 = r9.p$;
        r1 = r9.$n;
        if (r1 < 0) goto L_0x0059;
    L_0x0057:
        r1 = 1;
        goto L_0x005a;
    L_0x0059:
        r1 = 0;
    L_0x005a:
        if (r1 == 0) goto L_0x00d3;
    L_0x005c:
        r1 = r9.$n;
        if (r1 <= 0) goto L_0x0091;
    L_0x0060:
        r5 = r9.$this_drop;
        r5 = r5.iterator();
        r6 = r10;
        r10 = r9;
        r8 = r5;
        r5 = r1;
        r1 = r8;
    L_0x006b:
        r10.L$0 = r6;
        r10.I$0 = r5;
        r10.L$1 = r1;
        r10.label = r4;
        r7 = r1.hasNext(r10);
        if (r7 != r0) goto L_0x007a;
    L_0x0079:
        return r0;
    L_0x007a:
        r8 = r0;
        r0 = r10;
        r10 = r7;
        r7 = r8;
    L_0x007e:
        r10 = (java.lang.Boolean) r10;
        r10 = r10.booleanValue();
        if (r10 == 0) goto L_0x0095;
    L_0x0086:
        r1.next();
        r5 = r5 + -1;
        if (r5 != 0) goto L_0x008e;
    L_0x008d:
        goto L_0x0095;
    L_0x008e:
        r10 = r0;
        r0 = r7;
        goto L_0x006b;
    L_0x0091:
        r6 = r10;
        r7 = r0;
        r5 = r1;
        r0 = r9;
    L_0x0095:
        r10 = r0.$this_drop;
        r10 = r10.iterator();
    L_0x009b:
        r0.L$0 = r6;
        r0.I$0 = r5;
        r0.L$1 = r10;
        r0.label = r3;
        r1 = r10.hasNext(r0);
        if (r1 != r7) goto L_0x00aa;
    L_0x00a9:
        return r7;
    L_0x00aa:
        r4 = r5;
        r5 = r6;
        r8 = r1;
        r1 = r10;
        r10 = r8;
    L_0x00af:
        r10 = (java.lang.Boolean) r10;
        r10 = r10.booleanValue();
        if (r10 == 0) goto L_0x00d0;
    L_0x00b7:
        r10 = r1.next();
        r0.L$0 = r5;
        r0.I$0 = r4;
        r0.L$1 = r10;
        r0.L$2 = r1;
        r0.label = r2;
        r10 = r5.send(r10, r0);
        if (r10 != r7) goto L_0x00cc;
    L_0x00cb:
        return r7;
    L_0x00cc:
        r10 = r1;
        r6 = r5;
        goto L_0x0022;
    L_0x00d0:
        r10 = kotlin.Unit.INSTANCE;
        return r10;
    L_0x00d3:
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r0 = "Requested element count ";
        r10.append(r0);
        r0 = r9.$n;
        r10.append(r0);
        r0 = " is less than zero.";
        r10.append(r0);
        r10 = r10.toString();
        r0 = new java.lang.IllegalArgumentException;
        r10 = r10.toString();
        r0.<init>(r10);
        goto L_0x00f6;
    L_0x00f5:
        throw r0;
    L_0x00f6:
        goto L_0x00f5;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$drop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
