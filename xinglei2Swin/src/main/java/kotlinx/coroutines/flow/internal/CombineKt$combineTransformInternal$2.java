package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\u00020\u0005H@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2", f = "Combine.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {143}, m = "invokeSuspend", n = {"$this$coroutineScope", "firstChannel", "secondChannel", "firstValue", "secondValue", "firstIsClosed", "secondIsClosed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
final class CombineKt$combineTransformInternal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Flow $first;
    final /* synthetic */ Flow $second;
    final /* synthetic */ FlowCollector $this_combineTransformInternal;
    final /* synthetic */ Function4 $transform;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    private CoroutineScope p$;

    CombineKt$combineTransformInternal$2(FlowCollector flowCollector, Flow flow, Flow flow2, Function4 function4, Continuation continuation) {
        this.$this_combineTransformInternal = flowCollector;
        this.$first = flow;
        this.$second = flow2;
        this.$transform = function4;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        Continuation combineKt$combineTransformInternal$2 = new CombineKt$combineTransformInternal$2(this.$this_combineTransformInternal, this.$first, this.$second, this.$transform, continuation);
        combineKt$combineTransformInternal$2.p$ = (CoroutineScope) obj;
        return combineKt$combineTransformInternal$2;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((CombineKt$combineTransformInternal$2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r26) {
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
        r25 = this;
        r1 = r25;
        r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r1.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0044;
    L_0x000b:
        if (r2 != r3) goto L_0x003c;
    L_0x000d:
        r2 = r1.L$7;
        r2 = (kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2) r2;
        r2 = r1.L$6;
        r2 = (kotlin.jvm.internal.Ref.BooleanRef) r2;
        r4 = r1.L$5;
        r4 = (kotlin.jvm.internal.Ref.BooleanRef) r4;
        r5 = r1.L$4;
        r5 = (kotlin.jvm.internal.Ref.ObjectRef) r5;
        r6 = r1.L$3;
        r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6;
        r7 = r1.L$2;
        r7 = (kotlinx.coroutines.channels.ReceiveChannel) r7;
        r8 = r1.L$1;
        r8 = (kotlinx.coroutines.channels.ReceiveChannel) r8;
        r9 = r1.L$0;
        r9 = (kotlinx.coroutines.CoroutineScope) r9;
        kotlin.ResultKt.throwOnFailure(r26);
        r15 = r0;
        r10 = r2;
        r2 = r1;
        r24 = r7;
        r7 = r4;
        r4 = r8;
        r8 = r5;
        r5 = r24;
        goto L_0x0129;
    L_0x003c:
        r0 = new java.lang.IllegalStateException;
        r2 = "call to 'resume' before 'invoke' with coroutine";
        r0.<init>(r2);
        throw r0;
    L_0x0044:
        kotlin.ResultKt.throwOnFailure(r26);
        r2 = r1.p$;
        r4 = r1.$first;
        r4 = kotlinx.coroutines.flow.internal.CombineKt.access$asFairChannel(r2, r4);
        r5 = r1.$second;
        r5 = kotlinx.coroutines.flow.internal.CombineKt.access$asFairChannel(r2, r5);
        r6 = new kotlin.jvm.internal.Ref$ObjectRef;
        r6.<init>();
        r7 = 0;
        r6.element = r7;
        r8 = new kotlin.jvm.internal.Ref$ObjectRef;
        r8.<init>();
        r8.element = r7;
        r7 = new kotlin.jvm.internal.Ref$BooleanRef;
        r7.<init>();
        r9 = 0;
        r7.element = r9;
        r10 = new kotlin.jvm.internal.Ref$BooleanRef;
        r10.<init>();
        r10.element = r9;
        r15 = r0;
        r9 = r2;
        r2 = r1;
    L_0x0076:
        r0 = r7.element;
        if (r0 == 0) goto L_0x0082;
    L_0x007a:
        r0 = r10.element;
        if (r0 != 0) goto L_0x007f;
    L_0x007e:
        goto L_0x0082;
    L_0x007f:
        r0 = kotlin.Unit.INSTANCE;
        return r0;
    L_0x0082:
        r2.L$0 = r9;
        r2.L$1 = r4;
        r2.L$2 = r5;
        r2.L$3 = r6;
        r2.L$4 = r8;
        r2.L$5 = r7;
        r2.L$6 = r10;
        r2.L$7 = r2;
        r2.label = r3;
        r14 = new kotlinx.coroutines.selects.SelectBuilderImpl;
        r14.<init>(r2);
        r0 = r7.element;	 Catch:{ all -> 0x010f }
        r20 = new kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$1;	 Catch:{ all -> 0x010f }
        r12 = 0;
        r11 = r20;
        r13 = r2;
        r3 = r14;
        r14 = r7;
        r21 = r15;
        r15 = r4;
        r16 = r6;
        r17 = r8;
        r18 = r10;
        r19 = r5;
        r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19);	 Catch:{ all -> 0x010d }
        if (r0 == 0) goto L_0x00b4;	 Catch:{ all -> 0x010d }
    L_0x00b3:
        goto L_0x00d4;	 Catch:{ all -> 0x010d }
    L_0x00b4:
        r0 = r4.getOnReceiveOrNull();	 Catch:{ all -> 0x010d }
        r15 = new kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$2;	 Catch:{ all -> 0x010d }
        r13 = 0;	 Catch:{ all -> 0x010d }
        r11 = r15;	 Catch:{ all -> 0x010d }
        r12 = r20;	 Catch:{ all -> 0x010d }
        r14 = r2;	 Catch:{ all -> 0x010d }
        r22 = r15;	 Catch:{ all -> 0x010d }
        r15 = r7;	 Catch:{ all -> 0x010d }
        r16 = r4;	 Catch:{ all -> 0x010d }
        r17 = r6;	 Catch:{ all -> 0x010d }
        r18 = r8;	 Catch:{ all -> 0x010d }
        r19 = r10;	 Catch:{ all -> 0x010d }
        r20 = r5;	 Catch:{ all -> 0x010d }
        r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20);	 Catch:{ all -> 0x010d }
        r11 = r22;	 Catch:{ all -> 0x010d }
        r3.invoke(r0, r11);	 Catch:{ all -> 0x010d }
    L_0x00d4:
        r0 = r10.element;	 Catch:{ all -> 0x010d }
        r20 = new kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$3;	 Catch:{ all -> 0x010d }
        r12 = 0;	 Catch:{ all -> 0x010d }
        r11 = r20;	 Catch:{ all -> 0x010d }
        r13 = r2;	 Catch:{ all -> 0x010d }
        r14 = r7;	 Catch:{ all -> 0x010d }
        r15 = r4;	 Catch:{ all -> 0x010d }
        r16 = r6;	 Catch:{ all -> 0x010d }
        r17 = r8;	 Catch:{ all -> 0x010d }
        r18 = r10;	 Catch:{ all -> 0x010d }
        r19 = r5;	 Catch:{ all -> 0x010d }
        r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19);	 Catch:{ all -> 0x010d }
        if (r0 == 0) goto L_0x00ec;	 Catch:{ all -> 0x010d }
    L_0x00eb:
        goto L_0x0116;	 Catch:{ all -> 0x010d }
    L_0x00ec:
        r0 = r5.getOnReceiveOrNull();	 Catch:{ all -> 0x010d }
        r15 = new kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2$invokeSuspend$$inlined$select$lambda$4;	 Catch:{ all -> 0x010d }
        r13 = 0;	 Catch:{ all -> 0x010d }
        r11 = r15;	 Catch:{ all -> 0x010d }
        r12 = r20;	 Catch:{ all -> 0x010d }
        r14 = r2;	 Catch:{ all -> 0x010d }
        r23 = r15;	 Catch:{ all -> 0x010d }
        r15 = r7;	 Catch:{ all -> 0x010d }
        r16 = r4;	 Catch:{ all -> 0x010d }
        r17 = r6;	 Catch:{ all -> 0x010d }
        r18 = r8;	 Catch:{ all -> 0x010d }
        r19 = r10;	 Catch:{ all -> 0x010d }
        r20 = r5;	 Catch:{ all -> 0x010d }
        r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20);	 Catch:{ all -> 0x010d }
        r11 = r23;	 Catch:{ all -> 0x010d }
        r3.invoke(r0, r11);	 Catch:{ all -> 0x010d }
        goto L_0x0116;
    L_0x010d:
        r0 = move-exception;
        goto L_0x0113;
    L_0x010f:
        r0 = move-exception;
        r3 = r14;
        r21 = r15;
    L_0x0113:
        r3.handleBuilderException(r0);
    L_0x0116:
        r0 = r3.getResult();
        r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (r0 != r3) goto L_0x0123;
    L_0x0120:
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r2);
    L_0x0123:
        r3 = r21;
        if (r0 != r3) goto L_0x0128;
    L_0x0127:
        return r3;
    L_0x0128:
        r15 = r3;
    L_0x0129:
        r3 = 1;
        goto L_0x0076;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineTransformInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
