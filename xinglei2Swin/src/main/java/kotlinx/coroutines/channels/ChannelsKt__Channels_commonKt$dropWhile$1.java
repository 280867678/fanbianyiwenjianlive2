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
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$dropWhile$1", f = "Channels.common.kt", i = {0, 1, 1, 2, 2, 3, 4, 4}, l = {725, 726, 727, 731, 732}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "e", "$this$produce", "e", "$this$produce", "$this$produce", "e"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1"})
final class ChannelsKt__Channels_commonKt$dropWhile$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2 $predicate;
    final /* synthetic */ ReceiveChannel $this_dropWhile;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    private ProducerScope p$;

    ChannelsKt__Channels_commonKt$dropWhile$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        this.$this_dropWhile = receiveChannel;
        this.$predicate = function2;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$dropWhile$1 = new ChannelsKt__Channels_commonKt$dropWhile$1(this.$this_dropWhile, this.$predicate, continuation);
        channelsKt__Channels_commonKt$dropWhile$1.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$dropWhile$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$dropWhile$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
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
        r11 = this;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r1 = r11.label;
        r2 = 5;
        r3 = 4;
        r4 = 3;
        r5 = 2;
        r6 = 1;
        if (r1 == 0) goto L_0x006b;
    L_0x000d:
        if (r1 == r6) goto L_0x005d;
    L_0x000f:
        if (r1 == r5) goto L_0x004b;
    L_0x0011:
        if (r1 == r4) goto L_0x003f;
    L_0x0013:
        if (r1 == r3) goto L_0x0030;
    L_0x0015:
        if (r1 != r2) goto L_0x0028;
    L_0x0017:
        r1 = r11.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r11.L$0;
        r4 = (kotlinx.coroutines.channels.ProducerScope) r4;
        kotlin.ResultKt.throwOnFailure(r12);
        r8 = r0;
        r12 = r1;
        r7 = r4;
        r0 = r11;
        goto L_0x00c7;
    L_0x0028:
        r12 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r0);
        throw r12;
    L_0x0030:
        r1 = r11.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r11.L$0;
        r4 = (kotlinx.coroutines.channels.ProducerScope) r4;
        kotlin.ResultKt.throwOnFailure(r12);
        r8 = r0;
        r0 = r11;
        goto L_0x00d8;
    L_0x003f:
        r1 = r11.L$0;
        r1 = (kotlinx.coroutines.channels.ProducerScope) r1;
        kotlin.ResultKt.throwOnFailure(r12);
        r8 = r0;
        r7 = r1;
        r0 = r11;
        goto L_0x00c1;
    L_0x004b:
        r1 = r11.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r7 = r11.L$1;
        r8 = r11.L$0;
        r8 = (kotlinx.coroutines.channels.ProducerScope) r8;
        kotlin.ResultKt.throwOnFailure(r12);
        r9 = r7;
        r7 = r8;
        r8 = r0;
        r0 = r11;
        goto L_0x00a9;
    L_0x005d:
        r1 = r11.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r7 = r11.L$0;
        r7 = (kotlinx.coroutines.channels.ProducerScope) r7;
        kotlin.ResultKt.throwOnFailure(r12);
        r8 = r0;
        r0 = r11;
        goto L_0x0089;
    L_0x006b:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r11.p$;
        r1 = r11.$this_dropWhile;
        r1 = r1.iterator();
        r7 = r12;
        r12 = r11;
    L_0x0078:
        r12.L$0 = r7;
        r12.L$1 = r1;
        r12.label = r6;
        r8 = r1.hasNext(r12);
        if (r8 != r0) goto L_0x0085;
    L_0x0084:
        return r0;
    L_0x0085:
        r10 = r0;
        r0 = r12;
        r12 = r8;
        r8 = r10;
    L_0x0089:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x00c1;
    L_0x0091:
        r12 = r1.next();
        r9 = r0.$predicate;
        r0.L$0 = r7;
        r0.L$1 = r12;
        r0.L$2 = r1;
        r0.label = r5;
        r9 = r9.invoke(r12, r0);
        if (r9 != r8) goto L_0x00a6;
    L_0x00a5:
        return r8;
    L_0x00a6:
        r10 = r9;
        r9 = r12;
        r12 = r10;
    L_0x00a9:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 != 0) goto L_0x00be;
    L_0x00b1:
        r0.L$0 = r7;
        r0.L$1 = r9;
        r0.label = r4;
        r12 = r7.send(r9, r0);
        if (r12 != r8) goto L_0x00c1;
    L_0x00bd:
        return r8;
    L_0x00be:
        r12 = r0;
        r0 = r8;
        goto L_0x0078;
    L_0x00c1:
        r12 = r0.$this_dropWhile;
        r12 = r12.iterator();
    L_0x00c7:
        r0.L$0 = r7;
        r0.L$1 = r12;
        r0.label = r3;
        r1 = r12.hasNext(r0);
        if (r1 != r8) goto L_0x00d4;
    L_0x00d3:
        return r8;
    L_0x00d4:
        r4 = r7;
        r10 = r1;
        r1 = r12;
        r12 = r10;
    L_0x00d8:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x00f6;
    L_0x00e0:
        r12 = r1.next();
        r0.L$0 = r4;
        r0.L$1 = r12;
        r0.L$2 = r1;
        r0.label = r2;
        r12 = r4.send(r12, r0);
        if (r12 != r8) goto L_0x00f3;
    L_0x00f2:
        return r8;
    L_0x00f3:
        r12 = r1;
        r7 = r4;
        goto L_0x00c7;
    L_0x00f6:
        r12 = kotlin.Unit.INSTANCE;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$dropWhile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
