package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$3", f = "Delay.kt", i = {0, 1, 2}, l = {157, 159, 160}, m = "invokeSuspend", n = {"$this$produce", "$this$produce", "$this$produce"}, s = {"L$0", "L$0", "L$0"})
final class FlowKt__DelayKt$fixedPeriodTicker$3 extends SuspendLambda implements Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayMillis;
    final /* synthetic */ long $initialDelayMillis;
    Object L$0;
    int label;
    private ProducerScope p$;

    FlowKt__DelayKt$fixedPeriodTicker$3(long j, long j2, Continuation continuation) {
        this.$initialDelayMillis = j;
        this.$delayMillis = j2;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation flowKt__DelayKt$fixedPeriodTicker$3 = new FlowKt__DelayKt$fixedPeriodTicker$3(this.$initialDelayMillis, this.$delayMillis, continuation);
        flowKt__DelayKt$fixedPeriodTicker$3.p$ = (ProducerScope) obj;
        return flowKt__DelayKt$fixedPeriodTicker$3;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((FlowKt__DelayKt$fixedPeriodTicker$3) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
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
        r2 = 3;
        r3 = 2;
        r4 = 1;
        if (r1 == 0) goto L_0x002a;
    L_0x000b:
        if (r1 == r4) goto L_0x0011;
    L_0x000d:
        if (r1 == r3) goto L_0x0021;
    L_0x000f:
        if (r1 != r2) goto L_0x0019;
    L_0x0011:
        r1 = r7.L$0;
        r1 = (kotlinx.coroutines.channels.ProducerScope) r1;
        kotlin.ResultKt.throwOnFailure(r8);
        goto L_0x003c;
    L_0x0019:
        r8 = new java.lang.IllegalStateException;
        r0 = "call to 'resume' before 'invoke' with coroutine";
        r8.<init>(r0);
        throw r8;
    L_0x0021:
        r1 = r7.L$0;
        r1 = (kotlinx.coroutines.channels.ProducerScope) r1;
        kotlin.ResultKt.throwOnFailure(r8);
        r8 = r7;
        goto L_0x004e;
    L_0x002a:
        kotlin.ResultKt.throwOnFailure(r8);
        r1 = r7.p$;
        r5 = r7.$initialDelayMillis;
        r7.L$0 = r1;
        r7.label = r4;
        r8 = kotlinx.coroutines.DelayKt.delay(r5, r7);
        if (r8 != r0) goto L_0x003c;
    L_0x003b:
        return r0;
    L_0x003c:
        r8 = r7;
    L_0x003d:
        r4 = r1.getChannel();
        r5 = kotlin.Unit.INSTANCE;
        r8.L$0 = r1;
        r8.label = r3;
        r4 = r4.send(r5, r8);
        if (r4 != r0) goto L_0x004e;
    L_0x004d:
        return r0;
    L_0x004e:
        r4 = r8.$delayMillis;
        r8.L$0 = r1;
        r8.label = r2;
        r4 = kotlinx.coroutines.DelayKt.delay(r4, r8);
        if (r4 != r0) goto L_0x003d;
    L_0x005a:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$fixedPeriodTicker$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
