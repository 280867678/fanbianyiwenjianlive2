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
@DebugMetadata(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$1", f = "Broadcast.kt", i = {0, 1, 1}, l = {50, 51}, m = "invokeSuspend", n = {"$this$broadcast", "$this$broadcast", "e"}, s = {"L$0", "L$0", "L$1"})
final class BroadcastKt$broadcast$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $this_broadcast;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    private ProducerScope p$;

    BroadcastKt$broadcast$1(ReceiveChannel receiveChannel, Continuation continuation) {
        this.$this_broadcast = receiveChannel;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation broadcastKt$broadcast$1 = new BroadcastKt$broadcast$1(this.$this_broadcast, continuation);
        broadcastKt$broadcast$1.p$ = (ProducerScope) obj;
        return broadcastKt$broadcast$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((BroadcastKt$broadcast$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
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
        r7 = this;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r1 = r7.label;
        r2 = 2;
        r3 = 1;
        if (r1 == 0) goto L_0x0034;
    L_0x000a:
        if (r1 == r3) goto L_0x0026;
    L_0x000c:
        if (r1 != r2) goto L_0x001e;
    L_0x000e:
        r1 = r7.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r7.L$0;
        r4 = (kotlinx.coroutines.channels.ProducerScope) r4;
        kotlin.ResultKt.throwOnFailure(r8);
        r8 = r7;
        r6 = r4;
        r4 = r0;
        r0 = r6;
        goto L_0x0042;
    L_0x001e:
        r8 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r8.<init>(r0);
        throw r8;
    L_0x0026:
        r1 = r7.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r7.L$0;
        r4 = (kotlinx.coroutines.channels.ProducerScope) r4;
        kotlin.ResultKt.throwOnFailure(r8);
        r5 = r0;
        r0 = r7;
        goto L_0x0054;
    L_0x0034:
        kotlin.ResultKt.throwOnFailure(r8);
        r8 = r7.p$;
        r1 = r7.$this_broadcast;
        r1 = r1.iterator();
        r4 = r0;
        r0 = r8;
        r8 = r7;
    L_0x0042:
        r8.L$0 = r0;
        r8.L$1 = r1;
        r8.label = r3;
        r5 = r1.hasNext(r8);
        if (r5 != r4) goto L_0x004f;
    L_0x004e:
        return r4;
    L_0x004f:
        r6 = r0;
        r0 = r8;
        r8 = r5;
        r5 = r4;
        r4 = r6;
    L_0x0054:
        r8 = (java.lang.Boolean) r8;
        r8 = r8.booleanValue();
        if (r8 == 0) goto L_0x0073;
    L_0x005c:
        r8 = r1.next();
        r0.L$0 = r4;
        r0.L$1 = r8;
        r0.L$2 = r1;
        r0.label = r2;
        r8 = r4.send(r8, r0);
        if (r8 != r5) goto L_0x006f;
    L_0x006e:
        return r5;
    L_0x006f:
        r8 = r0;
        r0 = r4;
        r4 = r5;
        goto L_0x0042;
    L_0x0073:
        r8 = kotlin.Unit.INSTANCE;
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BroadcastKt$broadcast$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
