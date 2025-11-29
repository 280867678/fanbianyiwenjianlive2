package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "E", "R", "V", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$zip$2", f = "Channels.common.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {2201, 2191, 2193}, m = "invokeSuspend", n = {"$this$produce", "otherIterator", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "$this$produce", "otherIterator", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "element1", "$this$produce", "otherIterator", "$this$consumeEach$iv", "$this$consume$iv$iv", "cause$iv$iv", "$this$consume$iv", "e$iv", "element1", "element2"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$8", "L$9", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10"})
final class ChannelsKt__Channels_commonKt$zip$2 extends SuspendLambda implements Function2<ProducerScope<? super V>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $other;
    final /* synthetic */ ReceiveChannel $this_zip;
    final /* synthetic */ Function2 $transform;
    Object L$0;
    Object L$1;
    Object L$10;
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

    ChannelsKt__Channels_commonKt$zip$2(ReceiveChannel receiveChannel, ReceiveChannel receiveChannel2, Function2 function2, Continuation continuation) {
        this.$this_zip = receiveChannel;
        this.$other = receiveChannel2;
        this.$transform = function2;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$zip$2 = new ChannelsKt__Channels_commonKt$zip$2(this.$this_zip, this.$other, this.$transform, continuation);
        channelsKt__Channels_commonKt$zip$2.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$zip$2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$zip$2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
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
        r16 = this;
        r1 = r16;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r1.label;
        r3 = 3;
        r4 = 2;
        r5 = 1;
        if (r2 == 0) goto L_0x00a6;
    L_0x000d:
        if (r2 == r5) goto L_0x007e;
    L_0x000f:
        if (r2 == r4) goto L_0x0042;
    L_0x0011:
        if (r2 != r3) goto L_0x003a;
    L_0x0013:
        r2 = r1.L$7;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r6 = r1.L$6;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$5;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$3;
        r9 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$zip$2) r9;
        r10 = r1.L$2;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$1;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r1.L$0;
        r12 = (kotlinx.coroutines.channels.ProducerScope) r12;
        kotlin.ResultKt.throwOnFailure(r17);	 Catch:{ all -> 0x0141 }
        r13 = r0;
        r0 = r1;
        goto L_0x0136;
    L_0x003a:
        r0 = new java.lang.IllegalStateException;
        r2 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r2);
        throw r0;
    L_0x0042:
        r2 = r1.L$9;
        r6 = r1.L$8;
        r7 = r1.L$7;
        r7 = (kotlinx.coroutines.channels.ChannelIterator) r7;
        r8 = r1.L$6;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$5;
        r9 = (java.lang.Throwable) r9;
        r10 = r1.L$4;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$3;
        r11 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$zip$2) r11;
        r12 = r1.L$2;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r1.L$1;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r1.L$0;
        r14 = (kotlinx.coroutines.channels.ProducerScope) r14;
        kotlin.ResultKt.throwOnFailure(r17);	 Catch:{ all -> 0x0079 }
        r15 = r17;
        r4 = r6;
        r6 = r8;
        r8 = r10;
        r10 = r12;
        r12 = r14;
        r14 = r2;
        r2 = r7;
        r7 = r9;
        r9 = r11;
        r11 = r13;
        r13 = r0;
        r0 = r1;
        goto L_0x0103;
    L_0x0079:
        r0 = move-exception;
        r2 = r0;
        r8 = r10;
        goto L_0x0143;
    L_0x007e:
        r2 = r1.L$7;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r6 = r1.L$6;
        r6 = (kotlinx.coroutines.channels.ReceiveChannel) r6;
        r7 = r1.L$5;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$4;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$3;
        r9 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$zip$2) r9;
        r10 = r1.L$2;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$1;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r1.L$0;
        r12 = (kotlinx.coroutines.channels.ProducerScope) r12;
        kotlin.ResultKt.throwOnFailure(r17);	 Catch:{ all -> 0x0141 }
        r14 = r17;
        r13 = r0;
        r0 = r1;
        goto L_0x00d9;
    L_0x00a6:
        kotlin.ResultKt.throwOnFailure(r17);
        r2 = r1.p$;
        r6 = r1.$other;
        r6 = r6.iterator();
        r8 = r1.$this_zip;
        r7 = 0;
        r9 = r8.iterator();	 Catch:{ all -> 0x0141 }
        r13 = r0;	 Catch:{ all -> 0x0141 }
        r0 = r1;	 Catch:{ all -> 0x0141 }
        r12 = r2;	 Catch:{ all -> 0x0141 }
        r11 = r6;	 Catch:{ all -> 0x0141 }
        r6 = r8;	 Catch:{ all -> 0x0141 }
        r10 = r6;	 Catch:{ all -> 0x0141 }
        r2 = r9;	 Catch:{ all -> 0x0141 }
        r9 = r0;	 Catch:{ all -> 0x0141 }
    L_0x00c0:
        r0.L$0 = r12;	 Catch:{ all -> 0x0141 }
        r0.L$1 = r11;	 Catch:{ all -> 0x0141 }
        r0.L$2 = r10;	 Catch:{ all -> 0x0141 }
        r0.L$3 = r9;	 Catch:{ all -> 0x0141 }
        r0.L$4 = r8;	 Catch:{ all -> 0x0141 }
        r0.L$5 = r7;	 Catch:{ all -> 0x0141 }
        r0.L$6 = r6;	 Catch:{ all -> 0x0141 }
        r0.L$7 = r2;	 Catch:{ all -> 0x0141 }
        r0.label = r5;	 Catch:{ all -> 0x0141 }
        r14 = r2.hasNext(r9);	 Catch:{ all -> 0x0141 }
        if (r14 != r13) goto L_0x00d9;	 Catch:{ all -> 0x0141 }
    L_0x00d8:
        return r13;	 Catch:{ all -> 0x0141 }
    L_0x00d9:
        r14 = (java.lang.Boolean) r14;	 Catch:{ all -> 0x0141 }
        r14 = r14.booleanValue();	 Catch:{ all -> 0x0141 }
        if (r14 == 0) goto L_0x0139;	 Catch:{ all -> 0x0141 }
    L_0x00e1:
        r14 = r2.next();	 Catch:{ all -> 0x0141 }
        r0.L$0 = r12;	 Catch:{ all -> 0x0141 }
        r0.L$1 = r11;	 Catch:{ all -> 0x0141 }
        r0.L$2 = r10;	 Catch:{ all -> 0x0141 }
        r0.L$3 = r9;	 Catch:{ all -> 0x0141 }
        r0.L$4 = r8;	 Catch:{ all -> 0x0141 }
        r0.L$5 = r7;	 Catch:{ all -> 0x0141 }
        r0.L$6 = r6;	 Catch:{ all -> 0x0141 }
        r0.L$7 = r2;	 Catch:{ all -> 0x0141 }
        r0.L$8 = r14;	 Catch:{ all -> 0x0141 }
        r0.L$9 = r14;	 Catch:{ all -> 0x0141 }
        r0.label = r4;	 Catch:{ all -> 0x0141 }
        r15 = r11.hasNext(r0);	 Catch:{ all -> 0x0141 }
        if (r15 != r13) goto L_0x0102;	 Catch:{ all -> 0x0141 }
    L_0x0101:
        return r13;	 Catch:{ all -> 0x0141 }
    L_0x0102:
        r4 = r14;	 Catch:{ all -> 0x0141 }
    L_0x0103:
        r15 = (java.lang.Boolean) r15;	 Catch:{ all -> 0x0141 }
        r15 = r15.booleanValue();	 Catch:{ all -> 0x0141 }
        if (r15 != 0) goto L_0x010d;	 Catch:{ all -> 0x0141 }
    L_0x010b:
        r4 = 2;	 Catch:{ all -> 0x0141 }
        goto L_0x00c0;	 Catch:{ all -> 0x0141 }
    L_0x010d:
        r15 = r11.next();	 Catch:{ all -> 0x0141 }
        r5 = r0.$transform;	 Catch:{ all -> 0x0141 }
        r5 = r5.invoke(r14, r15);	 Catch:{ all -> 0x0141 }
        r0.L$0 = r12;	 Catch:{ all -> 0x0141 }
        r0.L$1 = r11;	 Catch:{ all -> 0x0141 }
        r0.L$2 = r10;	 Catch:{ all -> 0x0141 }
        r0.L$3 = r9;	 Catch:{ all -> 0x0141 }
        r0.L$4 = r8;	 Catch:{ all -> 0x0141 }
        r0.L$5 = r7;	 Catch:{ all -> 0x0141 }
        r0.L$6 = r6;	 Catch:{ all -> 0x0141 }
        r0.L$7 = r2;	 Catch:{ all -> 0x0141 }
        r0.L$8 = r4;	 Catch:{ all -> 0x0141 }
        r0.L$9 = r14;	 Catch:{ all -> 0x0141 }
        r0.L$10 = r15;	 Catch:{ all -> 0x0141 }
        r0.label = r3;	 Catch:{ all -> 0x0141 }
        r4 = r12.send(r5, r0);	 Catch:{ all -> 0x0141 }
        if (r4 != r13) goto L_0x0136;	 Catch:{ all -> 0x0141 }
    L_0x0135:
        return r13;	 Catch:{ all -> 0x0141 }
    L_0x0136:
        r4 = 2;	 Catch:{ all -> 0x0141 }
        r5 = 1;	 Catch:{ all -> 0x0141 }
        goto L_0x00c0;	 Catch:{ all -> 0x0141 }
    L_0x0139:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0141 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r7);
        r0 = kotlin.Unit.INSTANCE;
        return r0;
    L_0x0141:
        r0 = move-exception;
        r2 = r0;
    L_0x0143:
        throw r2;	 Catch:{ all -> 0x0144 }
    L_0x0144:
        r0 = move-exception;
        r3 = r0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r8, r2);
        goto L_0x014b;
    L_0x014a:
        throw r3;
    L_0x014b:
        goto L_0x014a;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$zip$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
