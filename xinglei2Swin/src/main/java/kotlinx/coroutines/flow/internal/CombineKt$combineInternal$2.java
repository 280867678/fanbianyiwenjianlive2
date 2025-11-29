package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {143}, m = "invokeSuspend", n = {"$this$coroutineScope", "size", "channels", "latestValues", "isClosed", "nonClosed", "remainingNulls"}, s = {"L$0", "I$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
final class CombineKt$combineInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0 $arrayFactory;
    final /* synthetic */ Flow[] $flows;
    final /* synthetic */ FlowCollector $this_combineInternal;
    final /* synthetic */ Function3 $transform;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    private CoroutineScope p$;

    CombineKt$combineInternal$2(FlowCollector flowCollector, Flow[] flowArr, Function0 function0, Function3 function3, Continuation continuation) {
        this.$this_combineInternal = flowCollector;
        this.$flows = flowArr;
        this.$arrayFactory = function0;
        this.$transform = function3;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation combineKt$combineInternal$2 = new CombineKt$combineInternal$2(this.$this_combineInternal, this.$flows, this.$arrayFactory, this.$transform, continuation);
        combineKt$combineInternal$2.p$ = (CoroutineScope) obj;
        return combineKt$combineInternal$2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((CombineKt$combineInternal$2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r30) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r29 = this;
        r1 = r29;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r1.label;
        r3 = 0;
        r4 = 1;
        if (r2 == 0) goto L_0x0046;
    L_0x000c:
        if (r2 != r4) goto L_0x003e;
    L_0x000e:
        r2 = r1.L$6;
        r2 = (kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2) r2;
        r2 = r1.L$5;
        r2 = (kotlin.jvm.internal.Ref.IntRef) r2;
        r5 = r1.L$4;
        r5 = (kotlin.jvm.internal.Ref.IntRef) r5;
        r6 = r1.L$3;
        r6 = (java.lang.Boolean[]) r6;
        r7 = r1.L$2;
        r7 = (java.lang.Object[]) r7;
        r8 = r1.L$1;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel[]) r8;
        r9 = r1.I$0;
        r10 = r1.L$0;
        r10 = (kotlinx.coroutines.CoroutineScope) r10;
        kotlin.ResultKt.throwOnFailure(r30);
        r14 = r0;
        r15 = r2;
        r2 = r1;
        r27 = r9;
        r9 = r5;
        r5 = r27;
        r28 = r8;
        r8 = r6;
        r6 = r28;
        goto L_0x0127;
    L_0x003e:
        r0 = new java.lang.IllegalStateException;
        r2 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r2);
        throw r0;
    L_0x0046:
        kotlin.ResultKt.throwOnFailure(r30);
        r2 = r1.p$;
        r5 = r1.$flows;
        r5 = r5.length;
        r6 = new kotlinx.coroutines.channels.ReceiveChannel[r5];
        r7 = 0;
    L_0x0051:
        if (r7 >= r5) goto L_0x0068;
    L_0x0053:
        r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7);
        r8 = r8.intValue();
        r9 = r1.$flows;
        r8 = r9[r8];
        r8 = kotlinx.coroutines.flow.internal.CombineKt.access$asFairChannel(r2, r8);
        r6[r7] = r8;
        r7 = r7 + 1;
        goto L_0x0051;
    L_0x0068:
        r7 = new java.lang.Object[r5];
        r8 = new java.lang.Boolean[r5];
        r9 = 0;
    L_0x006d:
        if (r9 >= r5) goto L_0x007f;
    L_0x006f:
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9);
        r10.intValue();
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3);
        r8[r9] = r10;
        r9 = r9 + 1;
        goto L_0x006d;
    L_0x007f:
        r9 = new kotlin.jvm.internal.Ref$IntRef;
        r9.<init>();
        r9.element = r5;
        r10 = new kotlin.jvm.internal.Ref$IntRef;
        r10.<init>();
        r10.element = r5;
        r14 = r0;
        r15 = r10;
        r10 = r2;
        r2 = r1;
    L_0x0091:
        r0 = r9.element;
        if (r0 == 0) goto L_0x012b;
    L_0x0095:
        r2.L$0 = r10;
        r2.I$0 = r5;
        r2.L$1 = r6;
        r2.L$2 = r7;
        r2.L$3 = r8;
        r2.L$4 = r9;
        r2.L$5 = r15;
        r2.L$6 = r2;
        r2.label = r4;
        r13 = new kotlinx.coroutines.selects.SelectBuilderImpl;
        r13.<init>(r2);
        r0 = 0;
    L_0x00ad:
        if (r0 >= r5) goto L_0x0110;
    L_0x00af:
        r11 = r8[r0];	 Catch:{ all -> 0x0107 }
        r21 = r11.booleanValue();	 Catch:{ all -> 0x0107 }
        r22 = r6[r0];	 Catch:{ all -> 0x0107 }
        r23 = new kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$1;	 Catch:{ all -> 0x0107 }
        r16 = 0;
        r11 = r23;
        r12 = r0;
        r3 = r13;
        r13 = r16;
        r4 = r14;
        r14 = r2;
        r24 = r15;
        r15 = r5;
        r16 = r8;
        r17 = r6;
        r18 = r7;
        r19 = r24;
        r20 = r9;
        r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20);	 Catch:{ all -> 0x0105 }
        if (r21 == 0) goto L_0x00d6;	 Catch:{ all -> 0x0105 }
    L_0x00d5:
        goto L_0x00fc;	 Catch:{ all -> 0x0105 }
    L_0x00d6:
        r15 = r22.getOnReceiveOrNull();	 Catch:{ all -> 0x0105 }
        r14 = new kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$invokeSuspend$$inlined$select$lambda$2;	 Catch:{ all -> 0x0105 }
        r13 = 0;	 Catch:{ all -> 0x0105 }
        r11 = r14;	 Catch:{ all -> 0x0105 }
        r12 = r23;	 Catch:{ all -> 0x0105 }
        r25 = r14;	 Catch:{ all -> 0x0105 }
        r14 = r0;	 Catch:{ all -> 0x0105 }
        r26 = r15;	 Catch:{ all -> 0x0105 }
        r15 = r2;	 Catch:{ all -> 0x0105 }
        r16 = r5;	 Catch:{ all -> 0x0105 }
        r17 = r8;	 Catch:{ all -> 0x0105 }
        r18 = r6;	 Catch:{ all -> 0x0105 }
        r19 = r7;	 Catch:{ all -> 0x0105 }
        r20 = r24;	 Catch:{ all -> 0x0105 }
        r21 = r9;	 Catch:{ all -> 0x0105 }
        r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);	 Catch:{ all -> 0x0105 }
        r12 = r25;	 Catch:{ all -> 0x0105 }
        r11 = r26;	 Catch:{ all -> 0x0105 }
        r3.invoke(r11, r12);	 Catch:{ all -> 0x0105 }
    L_0x00fc:
        r0 = r0 + 1;
        r13 = r3;
        r14 = r4;
        r15 = r24;
        r3 = 0;
        r4 = 1;
        goto L_0x00ad;
    L_0x0105:
        r0 = move-exception;
        goto L_0x010c;
    L_0x0107:
        r0 = move-exception;
        r3 = r13;
        r4 = r14;
        r24 = r15;
    L_0x010c:
        r3.handleBuilderException(r0);
        goto L_0x0114;
    L_0x0110:
        r3 = r13;
        r4 = r14;
        r24 = r15;
    L_0x0114:
        r0 = r3.getResult();
        r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (r0 != r3) goto L_0x0121;
    L_0x011e:
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r2);
    L_0x0121:
        if (r0 != r4) goto L_0x0124;
    L_0x0123:
        return r4;
    L_0x0124:
        r14 = r4;
        r15 = r24;
    L_0x0127:
        r3 = 0;
        r4 = 1;
        goto L_0x0091;
    L_0x012b:
        r0 = kotlin.Unit.INSTANCE;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
