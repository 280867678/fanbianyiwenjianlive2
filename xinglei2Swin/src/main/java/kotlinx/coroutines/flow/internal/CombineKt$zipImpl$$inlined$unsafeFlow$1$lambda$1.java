package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/internal/CombineKt$zipImpl$1$1"}, k = 3, mv = {1, 1, 16})
final class CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FlowCollector $this_unsafeFlow;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    private CoroutineScope p$;
    final /* synthetic */ CombineKt$zipImpl$$inlined$unsafeFlow$1 this$0;

    CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1(FlowCollector flowCollector, Continuation continuation, CombineKt$zipImpl$$inlined$unsafeFlow$1 combineKt$zipImpl$$inlined$unsafeFlow$1) {
        this.$this_unsafeFlow = flowCollector;
        this.this$0 = combineKt$zipImpl$$inlined$unsafeFlow$1;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1 = new CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1(this.$this_unsafeFlow, continuation, this.this$0);
        combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.p$ = (CoroutineScope) obj;
        return combineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r22) {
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
        r21 = this;
        r1 = r21;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r1.label;
        r3 = 4;
        r4 = 3;
        r5 = 2;
        r6 = 1;
        if (r2 == 0) goto L_0x0128;
    L_0x000e:
        if (r2 == r6) goto L_0x00e8;
    L_0x0010:
        if (r2 == r5) goto L_0x00a4;
    L_0x0012:
        if (r2 == r4) goto L_0x0057;
    L_0x0014:
        if (r2 != r3) goto L_0x004f;
    L_0x0016:
        r2 = r1.L$9;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r8 = r1.L$8;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$7;
        r9 = (java.lang.Throwable) r9;
        r10 = r1.L$6;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$5;
        r11 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) r11;
        r12 = r1.L$4;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r1.L$3;
        r13 = (kotlinx.coroutines.channels.ChannelIterator) r13;
        r14 = r1.L$2;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r15 = r1.L$1;
        r15 = (kotlinx.coroutines.channels.ReceiveChannel) r15;
        r7 = r1.L$0;
        r7 = (kotlinx.coroutines.CoroutineScope) r7;
        kotlin.ResultKt.throwOnFailure(r22);	 Catch:{ all -> 0x0123 }
        r4 = r2;
        r5 = r11;
        r2 = r1;
        r11 = r8;
        r8 = r10;
        r10 = r15;
        r19 = r12;
        r12 = r0;
        r0 = r7;
        r7 = r19;
        goto L_0x0246;
    L_0x004f:
        r0 = new java.lang.IllegalStateException;
        r2 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r2);
        throw r0;
    L_0x0057:
        r2 = r1.L$12;
        r2 = (kotlinx.coroutines.flow.FlowCollector) r2;
        r7 = r1.L$11;
        r8 = r1.L$10;
        r9 = r1.L$9;
        r9 = (kotlinx.coroutines.channels.ChannelIterator) r9;
        r10 = r1.L$8;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r11 = r1.L$7;
        r11 = (java.lang.Throwable) r11;
        r12 = r1.L$6;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r1.L$5;
        r13 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) r13;
        r14 = r1.L$4;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r15 = r1.L$3;
        r15 = (kotlinx.coroutines.channels.ChannelIterator) r15;
        r3 = r1.L$2;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r4 = r1.L$1;
        r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4;
        r5 = r1.L$0;
        r5 = (kotlinx.coroutines.CoroutineScope) r5;
        kotlin.ResultKt.throwOnFailure(r22);	 Catch:{ all -> 0x009e }
        r6 = r7;
        r7 = r5;
        r5 = r13;
        r13 = r15;
        r15 = r4;
        r4 = r9;
        r9 = r11;
        r11 = r0;
        r0 = r22;
        r19 = r14;
        r14 = r3;
        r3 = r8;
        r8 = r10;
        r10 = r12;
        r12 = r19;
        goto L_0x021d;
    L_0x009e:
        r0 = move-exception;
        r2 = r1;
        r14 = r3;
        r10 = r12;
        goto L_0x0125;
    L_0x00a4:
        r2 = r1.L$11;
        r3 = r1.L$10;
        r4 = r1.L$9;
        r4 = (kotlinx.coroutines.channels.ChannelIterator) r4;
        r5 = r1.L$8;
        r5 = (kotlinx.coroutines.channels.ReceiveChannel) r5;
        r7 = r1.L$7;
        r7 = (java.lang.Throwable) r7;
        r8 = r1.L$6;
        r10 = r8;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r8 = r1.L$5;
        r8 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) r8;
        r9 = r1.L$4;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r11 = r1.L$3;
        r11 = (kotlinx.coroutines.channels.ChannelIterator) r11;
        r12 = r1.L$2;
        r14 = r12;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r12 = r1.L$1;
        r12 = (kotlinx.coroutines.channels.ReceiveChannel) r12;
        r13 = r1.L$0;
        r13 = (kotlinx.coroutines.CoroutineScope) r13;
        kotlin.ResultKt.throwOnFailure(r22);	 Catch:{ all -> 0x0123 }
        r6 = r22;
        r15 = r3;
        r3 = r11;
        r11 = r5;
        r5 = r8;
        r8 = r10;
        r10 = r12;
        r12 = r0;
        r0 = r13;
        r13 = r2;
        r2 = r1;
        r19 = r9;
        r9 = r7;
        r7 = r19;
        goto L_0x01bc;
    L_0x00e8:
        r2 = r1.L$9;
        r2 = (kotlinx.coroutines.channels.ChannelIterator) r2;
        r3 = r1.L$8;
        r3 = (kotlinx.coroutines.channels.ReceiveChannel) r3;
        r4 = r1.L$7;
        r4 = (java.lang.Throwable) r4;
        r5 = r1.L$6;
        r10 = r5;
        r10 = (kotlinx.coroutines.channels.ReceiveChannel) r10;
        r5 = r1.L$5;
        r5 = (kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1) r5;
        r7 = r1.L$4;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$3;
        r8 = (kotlinx.coroutines.channels.ChannelIterator) r8;
        r9 = r1.L$2;
        r14 = r9;
        r14 = (kotlinx.coroutines.channels.ReceiveChannel) r14;
        r9 = r1.L$1;
        r9 = (kotlinx.coroutines.channels.ReceiveChannel) r9;
        r11 = r1.L$0;
        r11 = (kotlinx.coroutines.CoroutineScope) r11;
        kotlin.ResultKt.throwOnFailure(r22);	 Catch:{ all -> 0x0123 }
        r13 = r22;
        r12 = r9;
        r9 = r4;
        r4 = r2;
        r2 = r1;
        r19 = r8;
        r8 = r0;
        r0 = r11;
        r11 = r19;
        goto L_0x0182;
    L_0x0123:
        r0 = move-exception;
        r2 = r1;
    L_0x0125:
        r1 = r0;
        goto L_0x026e;
    L_0x0128:
        kotlin.ResultKt.throwOnFailure(r22);
        r2 = r1.p$;
        r3 = r1.this$0;
        r3 = r3.$flow$inlined;
        r10 = kotlinx.coroutines.flow.internal.CombineKt.access$asChannel(r2, r3);
        r3 = r1.this$0;
        r3 = r3.$flow2$inlined;
        r14 = kotlinx.coroutines.flow.internal.CombineKt.access$asChannel(r2, r3);
        if (r14 == 0) goto L_0x029e;
    L_0x013f:
        r3 = r14;
        r3 = (kotlinx.coroutines.channels.SendChannel) r3;
        r4 = new kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1$1;
        r4.<init>(r1, r10);
        r3.invokeOnClose(r4);
        r3 = r14.iterator();
        r4 = r10.iterator();	 Catch:{ all -> 0x0269 }
        r12 = r0;
        r5 = r1;
        r0 = r2;
        r7 = r10;
        r8 = r7;
        r11 = r8;
        r9 = 0;
        r2 = r5;
    L_0x015a:
        r2.L$0 = r0;	 Catch:{ all -> 0x024c }
        r2.L$1 = r10;	 Catch:{ all -> 0x024c }
        r2.L$2 = r14;	 Catch:{ all -> 0x024c }
        r2.L$3 = r3;	 Catch:{ all -> 0x024c }
        r2.L$4 = r7;	 Catch:{ all -> 0x024c }
        r2.L$5 = r5;	 Catch:{ all -> 0x024c }
        r2.L$6 = r8;	 Catch:{ all -> 0x024c }
        r2.L$7 = r9;	 Catch:{ all -> 0x024c }
        r2.L$8 = r11;	 Catch:{ all -> 0x024c }
        r2.L$9 = r4;	 Catch:{ all -> 0x024c }
        r2.label = r6;	 Catch:{ all -> 0x024c }
        r13 = r4.hasNext(r5);	 Catch:{ all -> 0x024c }
        if (r13 != r12) goto L_0x0177;
    L_0x0176:
        return r12;
    L_0x0177:
        r19 = r11;
        r11 = r3;
        r3 = r19;
        r20 = r10;
        r10 = r8;
        r8 = r12;
        r12 = r20;
    L_0x0182:
        r13 = (java.lang.Boolean) r13;	 Catch:{ all -> 0x0266 }
        r13 = r13.booleanValue();	 Catch:{ all -> 0x0266 }
        if (r13 == 0) goto L_0x0250;	 Catch:{ all -> 0x0266 }
    L_0x018a:
        r13 = r4.next();	 Catch:{ all -> 0x0266 }
        r2.L$0 = r0;	 Catch:{ all -> 0x0266 }
        r2.L$1 = r12;	 Catch:{ all -> 0x0266 }
        r2.L$2 = r14;	 Catch:{ all -> 0x0266 }
        r2.L$3 = r11;	 Catch:{ all -> 0x0266 }
        r2.L$4 = r7;	 Catch:{ all -> 0x0266 }
        r2.L$5 = r5;	 Catch:{ all -> 0x0266 }
        r2.L$6 = r10;	 Catch:{ all -> 0x0266 }
        r2.L$7 = r9;	 Catch:{ all -> 0x0266 }
        r2.L$8 = r3;	 Catch:{ all -> 0x0266 }
        r2.L$9 = r4;	 Catch:{ all -> 0x0266 }
        r2.L$10 = r13;	 Catch:{ all -> 0x0266 }
        r2.L$11 = r13;	 Catch:{ all -> 0x0266 }
        r15 = 2;	 Catch:{ all -> 0x0266 }
        r2.label = r15;	 Catch:{ all -> 0x0266 }
        r6 = r11.hasNext(r2);	 Catch:{ all -> 0x0266 }
        if (r6 != r8) goto L_0x01b0;
    L_0x01af:
        return r8;
    L_0x01b0:
        r15 = r13;
        r19 = r11;
        r11 = r3;
        r3 = r19;
        r20 = r12;
        r12 = r8;
        r8 = r10;
        r10 = r20;
    L_0x01bc:
        r6 = (java.lang.Boolean) r6;	 Catch:{ all -> 0x024c }
        r6 = r6.booleanValue();	 Catch:{ all -> 0x024c }
        if (r6 != 0) goto L_0x01c6;	 Catch:{ all -> 0x024c }
    L_0x01c4:
        r6 = 1;	 Catch:{ all -> 0x024c }
        goto L_0x015a;	 Catch:{ all -> 0x024c }
    L_0x01c6:
        r6 = r2.$this_unsafeFlow;	 Catch:{ all -> 0x024c }
        r1 = r2.this$0;	 Catch:{ all -> 0x024c }
        r1 = r1.$transform$inlined;	 Catch:{ all -> 0x024c }
        r16 = r12;	 Catch:{ all -> 0x024c }
        r12 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL;	 Catch:{ all -> 0x024c }
        r17 = r1;	 Catch:{ all -> 0x024c }
        if (r13 != r12) goto L_0x01d6;	 Catch:{ all -> 0x024c }
    L_0x01d4:
        r12 = 0;	 Catch:{ all -> 0x024c }
        goto L_0x01d7;	 Catch:{ all -> 0x024c }
    L_0x01d6:
        r12 = r13;	 Catch:{ all -> 0x024c }
    L_0x01d7:
        r1 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL;	 Catch:{ all -> 0x024c }
        r18 = r12;	 Catch:{ all -> 0x024c }
        r12 = r3.next();	 Catch:{ all -> 0x024c }
        if (r12 != r1) goto L_0x01e2;	 Catch:{ all -> 0x024c }
    L_0x01e1:
        r12 = 0;	 Catch:{ all -> 0x024c }
    L_0x01e2:
        r2.L$0 = r0;	 Catch:{ all -> 0x024c }
        r2.L$1 = r10;	 Catch:{ all -> 0x024c }
        r2.L$2 = r14;	 Catch:{ all -> 0x024c }
        r2.L$3 = r3;	 Catch:{ all -> 0x024c }
        r2.L$4 = r7;	 Catch:{ all -> 0x024c }
        r2.L$5 = r5;	 Catch:{ all -> 0x024c }
        r2.L$6 = r8;	 Catch:{ all -> 0x024c }
        r2.L$7 = r9;	 Catch:{ all -> 0x024c }
        r2.L$8 = r11;	 Catch:{ all -> 0x024c }
        r2.L$9 = r4;	 Catch:{ all -> 0x024c }
        r2.L$10 = r15;	 Catch:{ all -> 0x024c }
        r2.L$11 = r13;	 Catch:{ all -> 0x024c }
        r2.L$12 = r6;	 Catch:{ all -> 0x024c }
        r1 = 3;	 Catch:{ all -> 0x024c }
        r2.label = r1;	 Catch:{ all -> 0x024c }
        r1 = r17;	 Catch:{ all -> 0x024c }
        r17 = r0;	 Catch:{ all -> 0x024c }
        r0 = r18;	 Catch:{ all -> 0x024c }
        r0 = r1.invoke(r0, r12, r2);	 Catch:{ all -> 0x024c }
        r1 = r16;
        if (r0 != r1) goto L_0x020e;
    L_0x020d:
        return r1;
    L_0x020e:
        r12 = r7;
        r7 = r17;
        r19 = r11;
        r11 = r1;
        r1 = r2;
        r2 = r6;
        r6 = r13;
        r13 = r3;
        r3 = r15;
        r15 = r10;
        r10 = r8;
        r8 = r19;
    L_0x021d:
        r1.L$0 = r7;	 Catch:{ all -> 0x0123 }
        r1.L$1 = r15;	 Catch:{ all -> 0x0123 }
        r1.L$2 = r14;	 Catch:{ all -> 0x0123 }
        r1.L$3 = r13;	 Catch:{ all -> 0x0123 }
        r1.L$4 = r12;	 Catch:{ all -> 0x0123 }
        r1.L$5 = r5;	 Catch:{ all -> 0x0123 }
        r1.L$6 = r10;	 Catch:{ all -> 0x0123 }
        r1.L$7 = r9;	 Catch:{ all -> 0x0123 }
        r1.L$8 = r8;	 Catch:{ all -> 0x0123 }
        r1.L$9 = r4;	 Catch:{ all -> 0x0123 }
        r1.L$10 = r3;	 Catch:{ all -> 0x0123 }
        r1.L$11 = r6;	 Catch:{ all -> 0x0123 }
        r3 = 4;	 Catch:{ all -> 0x0123 }
        r1.label = r3;	 Catch:{ all -> 0x0123 }
        r0 = r2.emit(r0, r1);	 Catch:{ all -> 0x0123 }
        if (r0 != r11) goto L_0x023f;
    L_0x023e:
        return r11;
    L_0x023f:
        r2 = r1;
        r0 = r7;
        r7 = r12;
        r12 = r11;
        r11 = r8;
        r8 = r10;
        r10 = r15;
    L_0x0246:
        r6 = 1;
        r1 = r21;
        r3 = r13;
        goto L_0x015a;
    L_0x024c:
        r0 = move-exception;
        r1 = r0;
        r10 = r8;
        goto L_0x026e;
    L_0x0250:
        r0 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0266 }
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r9);	 Catch:{ AbortFlowException -> 0x0275 }
        r0 = r14.isClosedForReceive();
        if (r0 != 0) goto L_0x0289;
    L_0x025b:
        r0 = new kotlinx.coroutines.flow.internal.AbortFlowException;
        r1 = r2.$this_unsafeFlow;
        r0.<init>(r1);
    L_0x0262:
        r14.cancel(r0);
        goto L_0x0289;
    L_0x0266:
        r0 = move-exception;
        goto L_0x0125;
    L_0x0269:
        r0 = move-exception;
        r2 = r21;
        goto L_0x0125;
    L_0x026e:
        throw r1;	 Catch:{ all -> 0x026f }
    L_0x026f:
        r0 = move-exception;
        r3 = r0;
        kotlinx.coroutines.channels.ChannelsKt.cancelConsumed(r10, r1);	 Catch:{ AbortFlowException -> 0x0275 }
        throw r3;	 Catch:{ AbortFlowException -> 0x0275 }
    L_0x0275:
        r0 = move-exception;
        r1 = r2.$this_unsafeFlow;	 Catch:{ all -> 0x028c }
        kotlinx.coroutines.flow.internal.FlowExceptions_commonKt.checkOwnership(r0, r1);	 Catch:{ all -> 0x028c }
        r0 = r14.isClosedForReceive();
        if (r0 != 0) goto L_0x0289;
    L_0x0281:
        r0 = new kotlinx.coroutines.flow.internal.AbortFlowException;
        r1 = r2.$this_unsafeFlow;
        r0.<init>(r1);
        goto L_0x0262;
    L_0x0289:
        r0 = kotlin.Unit.INSTANCE;
        return r0;
    L_0x028c:
        r0 = move-exception;
        r1 = r14.isClosedForReceive();
        if (r1 != 0) goto L_0x029d;
    L_0x0293:
        r1 = new kotlinx.coroutines.flow.internal.AbortFlowException;
        r2 = r2.$this_unsafeFlow;
        r1.<init>(r2);
        r14.cancel(r1);
    L_0x029d:
        throw r0;
    L_0x029e:
        r0 = new kotlin.TypeCastException;
        r1 = "null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>";
        r0.<init>(r1);
        goto L_0x02a7;
    L_0x02a6:
        throw r0;
    L_0x02a7:
        goto L_0x02a6;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$$inlined$unsafeFlow$1$lambda$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
