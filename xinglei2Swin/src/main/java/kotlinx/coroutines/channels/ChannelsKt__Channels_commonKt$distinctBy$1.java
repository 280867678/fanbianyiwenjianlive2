package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "E", "K", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$distinctBy$1", f = "Channels.common.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {1700, 1701, 1703}, m = "invokeSuspend", n = {"$this$produce", "keys", "$this$produce", "keys", "e", "$this$produce", "keys", "e", "k"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4"})
final class ChannelsKt__Channels_commonKt$distinctBy$1 extends SuspendLambda implements Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2 $selector;
    final /* synthetic */ ReceiveChannel $this_distinctBy;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    private ProducerScope p$;

    ChannelsKt__Channels_commonKt$distinctBy$1(ReceiveChannel receiveChannel, Function2 function2, Continuation continuation) {
        this.$this_distinctBy = receiveChannel;
        this.$selector = function2;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$distinctBy$1 = new ChannelsKt__Channels_commonKt$distinctBy$1(this.$this_distinctBy, this.$selector, continuation);
        channelsKt__Channels_commonKt$distinctBy$1.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$distinctBy$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$distinctBy$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        if (r1 == r3) goto L_0x002e;
    L_0x000f:
        if (r1 != r2) goto L_0x0026;
    L_0x0011:
        r1 = r11.L$4;
        r5 = r11.L$3;
        r5 = (kotlinx.coroutines.channels.ChannelIterator) r5;
        r6 = r11.L$1;
        r6 = (java.util.HashSet) r6;
        r7 = r11.L$0;
        r7 = (kotlinx.coroutines.channels.ProducerScope) r7;
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r0;
        r0 = r11;
        goto L_0x00bf;
    L_0x0026:
        r12 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r0);
        throw r12;
    L_0x002e:
        r1 = r11.L$3;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r11.L$2;
        r6 = r11.L$1;
        r6 = (java.util.HashSet) r6;
        r7 = r11.L$0;
        r7 = (kotlinx.coroutines.channels.ProducerScope) r7;
        kotlin.ResultKt.throwOnFailure(r12);
        r8 = r5;
        r5 = r1;
        r1 = r12;
        r12 = r0;
        r0 = r11;
        goto L_0x00a6;
    L_0x0046:
        r1 = r11.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r5 = r11.L$1;
        r5 = (java.util.HashSet) r5;
        r6 = r11.L$0;
        r6 = (kotlinx.coroutines.channels.ProducerScope) r6;
        kotlin.ResultKt.throwOnFailure(r12);
        r7 = r0;
        r0 = r11;
        goto L_0x0080;
    L_0x0058:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r11.p$;
        r1 = new java.util.HashSet;
        r1.<init>();
        r5 = r11.$this_distinctBy;
        r5 = r5.iterator();
        r6 = r12;
        r12 = r11;
        r10 = r5;
        r5 = r1;
        r1 = r10;
    L_0x006d:
        r12.L$0 = r6;
        r12.L$1 = r5;
        r12.L$2 = r1;
        r12.label = r4;
        r7 = r1.hasNext(r12);
        if (r7 != r0) goto L_0x007c;
    L_0x007b:
        return r0;
    L_0x007c:
        r10 = r0;
        r0 = r12;
        r12 = r7;
        r7 = r10;
    L_0x0080:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x00c9;
    L_0x0088:
        r12 = r1.next();
        r8 = r0.$selector;
        r0.L$0 = r6;
        r0.L$1 = r5;
        r0.L$2 = r12;
        r0.L$3 = r1;
        r0.label = r3;
        r8 = r8.invoke(r12, r0);
        if (r8 != r7) goto L_0x009f;
    L_0x009e:
        return r7;
    L_0x009f:
        r10 = r8;
        r8 = r12;
        r12 = r7;
        r7 = r6;
        r6 = r5;
        r5 = r1;
        r1 = r10;
    L_0x00a6:
        r9 = r6.contains(r1);
        if (r9 != 0) goto L_0x00c2;
    L_0x00ac:
        r0.L$0 = r7;
        r0.L$1 = r6;
        r0.L$2 = r8;
        r0.L$3 = r5;
        r0.L$4 = r1;
        r0.label = r2;
        r8 = r7.send(r8, r0);
        if (r8 != r12) goto L_0x00bf;
    L_0x00be:
        return r12;
    L_0x00bf:
        r6.add(r1);
    L_0x00c2:
        r1 = r5;
        r5 = r6;
        r6 = r7;
        r10 = r0;
        r0 = r12;
        r12 = r10;
        goto L_0x006d;
    L_0x00c9:
        r12 = kotlin.Unit.INSTANCE;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$distinctBy$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
