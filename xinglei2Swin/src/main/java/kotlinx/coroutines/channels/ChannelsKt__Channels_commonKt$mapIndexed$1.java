package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "E", "R", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexed$1", f = "Channels.common.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {1423, 1424, 1424}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index", "e", "$this$produce", "index", "e"}, s = {"L$0", "I$0", "L$0", "I$0", "L$1", "L$0", "I$0", "L$1"})
final class ChannelsKt__Channels_commonKt$mapIndexed$1 extends SuspendLambda implements Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $this_mapIndexed;
    final /* synthetic */ Function3 $transform;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    private ProducerScope p$;

    ChannelsKt__Channels_commonKt$mapIndexed$1(ReceiveChannel receiveChannel, Function3 function3, Continuation continuation) {
        this.$this_mapIndexed = receiveChannel;
        this.$transform = function3;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$mapIndexed$1 = new ChannelsKt__Channels_commonKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, continuation);
        channelsKt__Channels_commonKt$mapIndexed$1.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$mapIndexed$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$mapIndexed$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        r2 = 3;
        r3 = 2;
        r4 = 1;
        if (r1 == 0) goto L_0x0058;
    L_0x000b:
        if (r1 == r4) goto L_0x0046;
    L_0x000d:
        if (r1 == r3) goto L_0x002b;
    L_0x000f:
        if (r1 != r2) goto L_0x0023;
    L_0x0011:
        r1 = r11.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r11.I$0;
        r6 = r11.L$0;
        r6 = (kotlinx.coroutines.channels.ProducerScope) r6;
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r11;
        r10 = r6;
        r6 = r0;
        r0 = r10;
        goto L_0x0069;
    L_0x0023:
        r12 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r0);
        throw r12;
    L_0x002b:
        r1 = r11.L$3;
        r1 = (kotlinx.coroutines.channels.ProducerScope) r1;
        r5 = r11.L$2;
        r5 = (kotlinx.coroutines.channels.ChannelIterator) r5;
        r6 = r11.L$1;
        r7 = r11.I$0;
        r8 = r11.L$0;
        r8 = (kotlinx.coroutines.channels.ProducerScope) r8;
        kotlin.ResultKt.throwOnFailure(r12);
        r9 = r0;
        r0 = r1;
        r1 = r6;
        r6 = r8;
        r8 = r5;
        r5 = r11;
        goto L_0x00aa;
    L_0x0046:
        r1 = r11.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r11.I$0;
        r6 = r11.L$0;
        r6 = (kotlinx.coroutines.channels.ProducerScope) r6;
        kotlin.ResultKt.throwOnFailure(r12);
        r7 = r0;
        r0 = r6;
        r6 = r5;
        r5 = r11;
        goto L_0x007d;
    L_0x0058:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r11.p$;
        r1 = 0;
        r5 = r11.$this_mapIndexed;
        r5 = r5.iterator();
        r6 = r0;
        r1 = r5;
        r5 = 0;
        r0 = r12;
        r12 = r11;
    L_0x0069:
        r12.L$0 = r0;
        r12.I$0 = r5;
        r12.L$1 = r1;
        r12.label = r4;
        r7 = r1.hasNext(r12);
        if (r7 != r6) goto L_0x0078;
    L_0x0077:
        return r6;
    L_0x0078:
        r10 = r5;
        r5 = r12;
        r12 = r7;
        r7 = r6;
        r6 = r10;
    L_0x007d:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x00c1;
    L_0x0085:
        r12 = r1.next();
        r8 = r5.$transform;
        r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6);
        r6 = r6 + r4;
        r5.L$0 = r0;
        r5.I$0 = r6;
        r5.L$1 = r12;
        r5.L$2 = r1;
        r5.L$3 = r0;
        r5.label = r3;
        r8 = r8.invoke(r9, r12, r5);
        if (r8 != r7) goto L_0x00a3;
    L_0x00a2:
        return r7;
    L_0x00a3:
        r9 = r7;
        r7 = r6;
        r6 = r0;
        r10 = r1;
        r1 = r12;
        r12 = r8;
        r8 = r10;
    L_0x00aa:
        r5.L$0 = r6;
        r5.I$0 = r7;
        r5.L$1 = r1;
        r5.L$2 = r8;
        r5.label = r2;
        r12 = r0.send(r12, r5);
        if (r12 != r9) goto L_0x00bb;
    L_0x00ba:
        return r9;
    L_0x00bb:
        r12 = r5;
        r0 = r6;
        r5 = r7;
        r1 = r8;
        r6 = r9;
        goto L_0x0069;
    L_0x00c1:
        r12 = kotlin.Unit.INSTANCE;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$mapIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
