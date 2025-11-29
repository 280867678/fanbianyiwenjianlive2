package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u0004H@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "E", "R", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$map$1", f = "Channels.common.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, l = {2201, 1400, 1400}, m = "invokeSuspend", n = {"$this$produce", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "$this$produce", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "it", "$this$produce", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "it"}, s = {"L$0", "L$1", "L$3", "L$4", "L$5", "L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8", "L$0", "L$1", "L$3", "L$4", "L$5", "L$7", "L$8"})
final class ChannelsKt__Channels_commonKt$map$1 extends SuspendLambda implements Function2<ProducerScope<? super R>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $this_map;
    final /* synthetic */ Function2 $transform;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    private ProducerScope p$;

    ChannelsKt__Channels_commonKt$map$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        this.$this_map = receiveChannel;
        this.$transform = function2;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$map$1 = new ChannelsKt__Channels_commonKt$map$1(this.$this_map, this.$transform, continuation);
        channelsKt__Channels_commonKt$map$1.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$map$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$map$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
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
        r17 = this;
        r1 = r17;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r1.label;
        r3 = 3;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x00a5;
    L_0x000d:
        if (r2 == r5) goto L_0x007f;
    L_0x000f:
        if (r2 == r4) goto L_0x0042;
    L_0x0011:
        if (r2 != r3) goto L_0x003a;
    L_0x0013:
        r2 = r1.L$6;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r6 = r1.L$5;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$4;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$3;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$2;
        r9 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$map$1) r9;
        r10 = r1.L$1;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$0;
        r11 = (kotlinx.coroutines.channels.ProducerScope) r11;
        kotlin.ResultKt.throwOnFailure(r18);	 Catch:{ all -> 0x0135 }
        r12 = r0;
        r0 = r9;
        r9 = r7;
        r7 = r11;
        r11 = r6;
        r6 = r1;
        goto L_0x012b;
    L_0x003a:
        r0 = new java.lang.IllegalStateException;
        r2 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r2);
        throw r0;
    L_0x0042:
        r2 = r1.L$9;
        r2 = (kotlinx.coroutines.channels.ProducerScope) r2;
        r6 = r1.L$8;
        r7 = r1.L$7;
        r8 = r1.L$6;
        r8 = (kotlinx.coroutines.channels.ChannelIterator) r8;
        r9 = r1.L$5;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r10 = r1.L$4;
        r10 = (java.lang.Throwable) r10;
        r11 = r1.L$3;
        r11 = (kotlinx.coroutines.channels.ReceiveChannel) r11;
        r12 = r1.L$2;
        r12 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$map$1) r12;
        r13 = r1.L$1;
        r13 = (kotlinx.coroutines.channels.ReceiveChannel) r13;
        r14 = r1.L$0;
        r14 = (kotlinx.coroutines.channels.ProducerScope) r14;
        kotlin.ResultKt.throwOnFailure(r18);	 Catch:{ all -> 0x007a }
        r4 = r0;
        r15 = r6;
        r0 = r9;
        r6 = r1;
        r9 = r8;
        r8 = r11;
        r11 = r14;
        r14 = r18;
        r16 = r13;
        r13 = r7;
        r7 = r10;
        r10 = r16;
        goto L_0x010a;
    L_0x007a:
        r0 = move-exception;
        r2 = r0;
        r8 = r11;
        goto L_0x0137;
    L_0x007f:
        r2 = r1.L$6;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r6 = r1.L$5;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$4;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$3;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$2;
        r9 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$map$1) r9;
        r10 = r1.L$1;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$0;
        r11 = (kotlinx.coroutines.channels.ProducerScope) r11;
        kotlin.ResultKt.throwOnFailure(r18);	 Catch:{ all -> 0x0135 }
        r13 = r18;
        r12 = r9;
        r9 = r0;
        r0 = r6;
        r6 = r1;
        goto L_0x00db;
    L_0x00a5:
        kotlin.ResultKt.throwOnFailure(r18);
        r2 = r1.p$;
        r8 = r1.$this_map;
        r6 = 0;
        r7 = r8.iterator();	 Catch:{ all -> 0x0135 }
        r12 = r0;	 Catch:{ all -> 0x0135 }
        r0 = r1;	 Catch:{ all -> 0x0135 }
        r9 = r6;	 Catch:{ all -> 0x0135 }
        r10 = r8;	 Catch:{ all -> 0x0135 }
        r11 = r10;	 Catch:{ all -> 0x0135 }
        r6 = r0;	 Catch:{ all -> 0x0135 }
        r16 = r7;	 Catch:{ all -> 0x0135 }
        r7 = r2;	 Catch:{ all -> 0x0135 }
        r2 = r16;	 Catch:{ all -> 0x0135 }
    L_0x00bc:
        r6.L$0 = r7;	 Catch:{ all -> 0x0135 }
        r6.L$1 = r10;	 Catch:{ all -> 0x0135 }
        r6.L$2 = r0;	 Catch:{ all -> 0x0135 }
        r6.L$3 = r8;	 Catch:{ all -> 0x0135 }
        r6.L$4 = r9;	 Catch:{ all -> 0x0135 }
        r6.L$5 = r11;	 Catch:{ all -> 0x0135 }
        r6.L$6 = r2;	 Catch:{ all -> 0x0135 }
        r6.label = r5;	 Catch:{ all -> 0x0135 }
        r13 = r2.hasNext(r0);	 Catch:{ all -> 0x0135 }
        if (r13 != r12) goto L_0x00d3;	 Catch:{ all -> 0x0135 }
    L_0x00d2:
        return r12;	 Catch:{ all -> 0x0135 }
    L_0x00d3:
        r16 = r12;	 Catch:{ all -> 0x0135 }
        r12 = r0;	 Catch:{ all -> 0x0135 }
        r0 = r11;	 Catch:{ all -> 0x0135 }
        r11 = r7;	 Catch:{ all -> 0x0135 }
        r7 = r9;	 Catch:{ all -> 0x0135 }
        r9 = r16;	 Catch:{ all -> 0x0135 }
    L_0x00db:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0135 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0135 }
        if (r13 == 0) goto L_0x012d;	 Catch:{ all -> 0x0135 }
    L_0x00e3:
        r13 = r2.next();	 Catch:{ all -> 0x0135 }
        r14 = r6.$transform;	 Catch:{ all -> 0x0135 }
        r6.L$0 = r11;	 Catch:{ all -> 0x0135 }
        r6.L$1 = r10;	 Catch:{ all -> 0x0135 }
        r6.L$2 = r12;	 Catch:{ all -> 0x0135 }
        r6.L$3 = r8;	 Catch:{ all -> 0x0135 }
        r6.L$4 = r7;	 Catch:{ all -> 0x0135 }
        r6.L$5 = r0;	 Catch:{ all -> 0x0135 }
        r6.L$6 = r2;	 Catch:{ all -> 0x0135 }
        r6.L$7 = r13;	 Catch:{ all -> 0x0135 }
        r6.L$8 = r13;	 Catch:{ all -> 0x0135 }
        r6.L$9 = r11;	 Catch:{ all -> 0x0135 }
        r6.label = r4;	 Catch:{ all -> 0x0135 }
        r14 = r14.invoke(r13, r6);	 Catch:{ all -> 0x0135 }
        if (r14 != r9) goto L_0x0106;	 Catch:{ all -> 0x0135 }
    L_0x0105:
        return r9;	 Catch:{ all -> 0x0135 }
    L_0x0106:
        r4 = r9;	 Catch:{ all -> 0x0135 }
        r15 = r13;	 Catch:{ all -> 0x0135 }
        r9 = r2;	 Catch:{ all -> 0x0135 }
        r2 = r11;	 Catch:{ all -> 0x0135 }
    L_0x010a:
        r6.L$0 = r11;	 Catch:{ all -> 0x0135 }
        r6.L$1 = r10;	 Catch:{ all -> 0x0135 }
        r6.L$2 = r12;	 Catch:{ all -> 0x0135 }
        r6.L$3 = r8;	 Catch:{ all -> 0x0135 }
        r6.L$4 = r7;	 Catch:{ all -> 0x0135 }
        r6.L$5 = r0;	 Catch:{ all -> 0x0135 }
        r6.L$6 = r9;	 Catch:{ all -> 0x0135 }
        r6.L$7 = r13;	 Catch:{ all -> 0x0135 }
        r6.L$8 = r15;	 Catch:{ all -> 0x0135 }
        r6.label = r3;	 Catch:{ all -> 0x0135 }
        r2 = r2.send(r14, r6);	 Catch:{ all -> 0x0135 }
        if (r2 != r4) goto L_0x0125;	 Catch:{ all -> 0x0135 }
    L_0x0124:
        return r4;	 Catch:{ all -> 0x0135 }
    L_0x0125:
        r2 = r9;	 Catch:{ all -> 0x0135 }
        r9 = r7;	 Catch:{ all -> 0x0135 }
        r7 = r11;	 Catch:{ all -> 0x0135 }
        r11 = r0;	 Catch:{ all -> 0x0135 }
        r0 = r12;	 Catch:{ all -> 0x0135 }
        r12 = r4;	 Catch:{ all -> 0x0135 }
    L_0x012b:
        r4 = 2;	 Catch:{ all -> 0x0135 }
        goto L_0x00bc;	 Catch:{ all -> 0x0135 }
    L_0x012d:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0135 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r7);
        r0 = kotlin.Unit.INSTANCE;
        return r0;
    L_0x0135:
        r0 = move-exception;
        r2 = r0;
    L_0x0137:
        throw r2;	 Catch:{ all -> 0x0138 }
    L_0x0138:
        r0 = move-exception;
        r3 = r0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r2);
        goto L_0x013f;
    L_0x013e:
        throw r3;
    L_0x013f:
        goto L_0x013e;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$map$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
