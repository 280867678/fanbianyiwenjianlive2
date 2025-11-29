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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexed$1", f = "Channels.common.kt", i = {0, 0, 1, 1, 1, 2, 2, 2}, l = {774, 775, 775}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index", "e", "$this$produce", "index", "e"}, s = {"L$0", "I$0", "L$0", "I$0", "L$1", "L$0", "I$0", "L$1"})
final class ChannelsKt__Channels_commonKt$filterIndexed$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function3 $predicate;
    final /* synthetic */ ReceiveChannel $this_filterIndexed;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    private ProducerScope p$;

    ChannelsKt__Channels_commonKt$filterIndexed$1(ReceiveChannel receiveChannel, Function3 function3, Continuation continuation) {
        this.$this_filterIndexed = receiveChannel;
        this.$predicate = function3;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$filterIndexed$1 = new ChannelsKt__Channels_commonKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, continuation);
        channelsKt__Channels_commonKt$filterIndexed$1.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$filterIndexed$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$filterIndexed$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        if (r1 == 0) goto L_0x004c;
    L_0x000b:
        if (r1 == r4) goto L_0x003c;
    L_0x000d:
        if (r1 == r3) goto L_0x0027;
    L_0x000f:
        if (r1 != r2) goto L_0x001f;
    L_0x0011:
        r1 = r11.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r11.I$0;
        r6 = r11.L$0;
        r6 = (kotlinx.coroutines.channels.ProducerScope) r6;
        kotlin.ResultKt.throwOnFailure(r12);
        goto L_0x005b;
    L_0x001f:
        r12 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r0);
        throw r12;
    L_0x0027:
        r1 = r11.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r11.L$1;
        r6 = r11.I$0;
        r7 = r11.L$0;
        r7 = (kotlinx.coroutines.channels.ProducerScope) r7;
        kotlin.ResultKt.throwOnFailure(r12);
        r8 = r5;
        r5 = r6;
        r6 = r7;
        r7 = r0;
        r0 = r11;
        goto L_0x0096;
    L_0x003c:
        r1 = r11.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r11.I$0;
        r6 = r11.L$0;
        r6 = (kotlinx.coroutines.channels.ProducerScope) r6;
        kotlin.ResultKt.throwOnFailure(r12);
        r7 = r0;
        r0 = r11;
        goto L_0x006f;
    L_0x004c:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r11.p$;
        r1 = 0;
        r5 = r11.$this_filterIndexed;
        r5 = r5.iterator();
        r6 = r12;
        r1 = r5;
        r5 = 0;
    L_0x005b:
        r12 = r11;
    L_0x005c:
        r12.L$0 = r6;
        r12.I$0 = r5;
        r12.L$1 = r1;
        r12.label = r4;
        r7 = r1.hasNext(r12);
        if (r7 != r0) goto L_0x006b;
    L_0x006a:
        return r0;
    L_0x006b:
        r10 = r0;
        r0 = r12;
        r12 = r7;
        r7 = r10;
    L_0x006f:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x00b2;
    L_0x0077:
        r12 = r1.next();
        r8 = r0.$predicate;
        r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5);
        r5 = r5 + r4;
        r0.L$0 = r6;
        r0.I$0 = r5;
        r0.L$1 = r12;
        r0.L$2 = r1;
        r0.label = r3;
        r8 = r8.invoke(r9, r12, r0);
        if (r8 != r7) goto L_0x0093;
    L_0x0092:
        return r7;
    L_0x0093:
        r10 = r8;
        r8 = r12;
        r12 = r10;
    L_0x0096:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x00af;
    L_0x009e:
        r0.L$0 = r6;
        r0.I$0 = r5;
        r0.L$1 = r8;
        r0.L$2 = r1;
        r0.label = r2;
        r12 = r6.send(r8, r0);
        if (r12 != r7) goto L_0x00af;
    L_0x00ae:
        return r7;
    L_0x00af:
        r12 = r0;
        r0 = r7;
        goto L_0x005c;
    L_0x00b2:
        r12 = kotlin.Unit.INSTANCE;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$filterIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
