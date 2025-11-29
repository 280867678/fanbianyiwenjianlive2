package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "downstream", "Lkotlinx/coroutines/flow/FlowCollector;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2", f = "Delay.kt", i = {0, 0, 0, 0, 0}, l = {185}, m = "invokeSuspend", n = {"$this$scopedFlow", "downstream", "values", "lastValue", "ticker"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
final class FlowKt__DelayKt$sample$2 extends SuspendLambda implements Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ Flow $this_sample;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    private CoroutineScope p$;
    private FlowCollector p$0;

    FlowKt__DelayKt$sample$2(Flow flow, long j, Continuation continuation) {
        this.$this_sample = flow;
        this.$periodMillis = j;
        super(3, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull CoroutineScope coroutineScope, @NotNull FlowCollector<? super T> flowCollector, @NotNull Continuation<? super Unit> continuation) {
        Continuation flowKt__DelayKt$sample$2 = new FlowKt__DelayKt$sample$2(this.$this_sample, this.$periodMillis, continuation);
        flowKt__DelayKt$sample$2.p$ = coroutineScope;
        flowKt__DelayKt$sample$2.p$0 = flowCollector;
        return flowKt__DelayKt$sample$2;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((FlowKt__DelayKt$sample$2) create((CoroutineScope) obj, (FlowCollector) obj2, (Continuation) obj3)).invokeSuspend(Unit.INSTANCE);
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
        r3 = 1;
        if (r2 == 0) goto L_0x0039;
    L_0x000b:
        if (r2 != r3) goto L_0x0031;
    L_0x000d:
        r2 = r1.L$5;
        r2 = (kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2) r2;
        r2 = r1.L$4;
        r2 = (kotlinx.coroutines.channels.ReceiveChannel) r2;
        r4 = r1.L$3;
        r4 = (kotlin.jvm.internal.Ref.ObjectRef) r4;
        r5 = r1.L$2;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r6 = r1.L$1;
        r6 = (kotlinx.coroutines.flow.FlowCollector) r6;
        r7 = r1.L$0;
        r7 = (kotlinx.coroutines.CoroutineScope) r7;
        kotlin.ResultKt.throwOnFailure(r17);
        r15 = r0;
        r14 = r2;
        r13 = r4;
        r12 = r5;
        r11 = r6;
        r4 = r7;
        r2 = r1;
        goto L_0x00ba;
    L_0x0031:
        r0 = new java.lang.IllegalStateException;
        r2 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r2);
        throw r0;
    L_0x0039:
        kotlin.ResultKt.throwOnFailure(r17);
        r2 = r1.p$;
        r11 = r1.p$0;
        r5 = 0;
        r6 = -1;
        r7 = new kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$values$1;
        r10 = 0;
        r7.<init>(r1, r10);
        r8 = 1;
        r9 = 0;
        r4 = r2;
        r12 = kotlinx.coroutines.channels.ProduceKt.produce$default(r4, r5, r6, r7, r8, r9);
        r13 = new kotlin.jvm.internal.Ref$ObjectRef;
        r13.<init>();
        r13.element = r10;
        r5 = r1.$periodMillis;
        r7 = 0;
        r9 = 2;
        r4 = kotlinx.coroutines.flow.FlowKt.fixedPeriodTicker$default(r4, r5, r7, r9, r10);
        r15 = r0;
        r14 = r4;
        r4 = r2;
        r2 = r1;
    L_0x0063:
        r0 = r13.element;
        r5 = kotlinx.coroutines.flow.internal.NullSurrogateKt.DONE;
        if (r0 == r5) goto L_0x00be;
    L_0x0069:
        r2.L$0 = r4;
        r2.L$1 = r11;
        r2.L$2 = r12;
        r2.L$3 = r13;
        r2.L$4 = r14;
        r2.L$5 = r2;
        r2.label = r3;
        r10 = new kotlinx.coroutines.selects.SelectBuilderImpl;
        r10.<init>(r2);
        r0 = r12.getOnReceiveOrNull();	 Catch:{ all -> 0x00a5 }
        r9 = new kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$invokeSuspend$$inlined$select$lambda$1;	 Catch:{ all -> 0x00a5 }
        r6 = 0;
        r5 = r9;
        r7 = r12;
        r8 = r14;
        r3 = r9;
        r9 = r13;
        r1 = r10;
        r10 = r11;
        r5.<init>(r6, r7, r8, r9, r10);	 Catch:{ all -> 0x00a3 }
        r1.invoke(r0, r3);	 Catch:{ all -> 0x00a3 }
        r0 = r14.getOnReceive();	 Catch:{ all -> 0x00a3 }
        r3 = new kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$invokeSuspend$$inlined$select$lambda$2;	 Catch:{ all -> 0x00a3 }
        r6 = 0;	 Catch:{ all -> 0x00a3 }
        r5 = r3;	 Catch:{ all -> 0x00a3 }
        r7 = r12;	 Catch:{ all -> 0x00a3 }
        r8 = r14;	 Catch:{ all -> 0x00a3 }
        r9 = r13;	 Catch:{ all -> 0x00a3 }
        r10 = r11;	 Catch:{ all -> 0x00a3 }
        r5.<init>(r6, r7, r8, r9, r10);	 Catch:{ all -> 0x00a3 }
        r1.invoke(r0, r3);	 Catch:{ all -> 0x00a3 }
        goto L_0x00aa;
    L_0x00a3:
        r0 = move-exception;
        goto L_0x00a7;
    L_0x00a5:
        r0 = move-exception;
        r1 = r10;
    L_0x00a7:
        r1.handleBuilderException(r0);
    L_0x00aa:
        r0 = r1.getResult();
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (r0 != r1) goto L_0x00b7;
    L_0x00b4:
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r2);
    L_0x00b7:
        if (r0 != r15) goto L_0x00ba;
    L_0x00b9:
        return r15;
    L_0x00ba:
        r1 = r16;
        r3 = 1;
        goto L_0x0063;
    L_0x00be:
        r0 = kotlin.Unit.INSTANCE;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
