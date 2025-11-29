package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "E", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/collections/IndexedValue;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$withIndex$1", f = "Channels.common.kt", i = {0, 0, 1, 1, 1}, l = {1658, 1659}, m = "invokeSuspend", n = {"$this$produce", "index", "$this$produce", "index", "e"}, s = {"L$0", "I$0", "L$0", "I$0", "L$1"})
final class ChannelsKt__Channels_commonKt$withIndex$1 extends SuspendLambda implements Function2<ProducerScope<? super IndexedValue<? extends E>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReceiveChannel $this_withIndex;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    private ProducerScope p$;

    ChannelsKt__Channels_commonKt$withIndex$1(ReceiveChannel receiveChannel, Continuation continuation) {
        this.$this_withIndex = receiveChannel;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation channelsKt__Channels_commonKt$withIndex$1 = new ChannelsKt__Channels_commonKt$withIndex$1(this.$this_withIndex, continuation);
        channelsKt__Channels_commonKt$withIndex$1.p$ = (ProducerScope) obj;
        return channelsKt__Channels_commonKt$withIndex$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((ChannelsKt__Channels_commonKt$withIndex$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        r2 = 2;
        r3 = 1;
        if (r1 == 0) goto L_0x003b;
    L_0x000a:
        if (r1 == r3) goto L_0x002b;
    L_0x000c:
        if (r1 != r2) goto L_0x0023;
    L_0x000e:
        r1 = r11.L$2;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r11.I$0;
        r5 = r11.L$0;
        r5 = (kotlinx.coroutines.channels.ProducerScope) r5;
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r11;
        r9 = r5;
        r5 = r0;
        r0 = r9;
        r10 = r4;
        r4 = r1;
        r1 = r10;
        goto L_0x004a;
    L_0x0023:
        r12 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r12.<init>(r0);
        throw r12;
    L_0x002b:
        r1 = r11.L$1;
        r1 = (kotlinx.coroutines.channels.ChannelIterator) r1;
        r4 = r11.I$0;
        r5 = r11.L$0;
        r5 = (kotlinx.coroutines.channels.ProducerScope) r5;
        kotlin.ResultKt.throwOnFailure(r12);
        r6 = r0;
        r0 = r11;
        goto L_0x0061;
    L_0x003b:
        kotlin.ResultKt.throwOnFailure(r12);
        r12 = r11.p$;
        r1 = 0;
        r4 = r11.$this_withIndex;
        r4 = r4.iterator();
        r5 = r0;
        r0 = r12;
        r12 = r11;
    L_0x004a:
        r12.L$0 = r0;
        r12.I$0 = r1;
        r12.L$1 = r4;
        r12.label = r3;
        r6 = r4.hasNext(r12);
        if (r6 != r5) goto L_0x0059;
    L_0x0058:
        return r5;
    L_0x0059:
        r9 = r0;
        r0 = r12;
        r12 = r6;
        r6 = r5;
        r5 = r9;
        r10 = r4;
        r4 = r1;
        r1 = r10;
    L_0x0061:
        r12 = (java.lang.Boolean) r12;
        r12 = r12.booleanValue();
        if (r12 == 0) goto L_0x008b;
    L_0x0069:
        r12 = r1.next();
        r7 = new kotlin.collections.IndexedValue;
        r8 = r4 + 1;
        r7.<init>(r4, r12);
        r0.L$0 = r5;
        r0.I$0 = r8;
        r0.L$1 = r12;
        r0.L$2 = r1;
        r0.label = r2;
        r12 = r5.send(r7, r0);
        if (r12 != r6) goto L_0x0085;
    L_0x0084:
        return r6;
    L_0x0085:
        r12 = r0;
        r4 = r1;
        r0 = r5;
        r5 = r6;
        r1 = r8;
        goto L_0x004a;
    L_0x008b:
        r12 = kotlin.Unit.INSTANCE;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt$withIndex$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
