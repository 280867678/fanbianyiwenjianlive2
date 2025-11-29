package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.jvm.functions.Function4;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ Function4 $predicate$inlined;
    final /* synthetic */ Flow $this_retryWhen$inlined;

    public FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1(Flow flow, Function4 function4) {
        this.$this_retryWhen$inlined = flow;
        this.$predicate$inlined = function4;
    }

    @org.jetbrains.annotations.Nullable
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r14) {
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
        r12 = this;
        r0 = r14 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1.AnonymousClass1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1.AnonymousClass1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1;
        r0.<init>(r12, r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 2;
        r4 = 1;
        if (r2 == 0) goto L_0x0066;
    L_0x0024:
        if (r2 == r4) goto L_0x004e;
    L_0x0026:
        if (r2 != r3) goto L_0x0046;
    L_0x0028:
        r13 = r0.L$4;
        r13 = (java.lang.Throwable) r13;
        r5 = r0.J$0;
        r2 = r0.L$3;
        r2 = (kotlinx.coroutines.flow.FlowCollector) r2;
        r7 = r0.L$2;
        r7 = (kotlin.coroutines.Continuation) r7;
        r8 = r0.L$1;
        r8 = (kotlinx.coroutines.flow.FlowCollector) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1) r9;
        kotlin.ResultKt.throwOnFailure(r14);
        r11 = r14;
        r14 = r13;
        r13 = r11;
        goto L_0x00ae;
    L_0x0046:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x004e:
        r13 = r0.I$0;
        r5 = r0.J$0;
        r2 = r0.L$3;
        r2 = (kotlinx.coroutines.flow.FlowCollector) r2;
        r7 = r0.L$2;
        r7 = (kotlin.coroutines.Continuation) r7;
        r8 = r0.L$1;
        r8 = (kotlinx.coroutines.flow.FlowCollector) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1) r9;
        kotlin.ResultKt.throwOnFailure(r14);
        goto L_0x008f;
    L_0x0066:
        kotlin.ResultKt.throwOnFailure(r14);
        r5 = 0;
        r14 = r13;
        r2 = r0;
        r7 = r1;
        r13 = r12;
        r1 = r14;
    L_0x0070:
        r8 = 0;
        r9 = r13.$this_retryWhen$inlined;
        r0.L$0 = r13;
        r0.L$1 = r1;
        r0.L$2 = r2;
        r0.L$3 = r14;
        r0.J$0 = r5;
        r0.I$0 = r8;
        r0.label = r4;
        r9 = kotlinx.coroutines.flow.FlowKt.catchImpl(r9, r14, r0);
        if (r9 != r7) goto L_0x0088;
    L_0x0087:
        return r7;
    L_0x0088:
        r8 = r1;
        r1 = r7;
        r7 = r2;
        r2 = r14;
        r14 = r9;
        r9 = r13;
        r13 = 0;
    L_0x008f:
        r14 = (java.lang.Throwable) r14;
        if (r14 == 0) goto L_0x00be;
    L_0x0093:
        r13 = r9.$predicate$inlined;
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5);
        r0.L$0 = r9;
        r0.L$1 = r8;
        r0.L$2 = r7;
        r0.L$3 = r2;
        r0.J$0 = r5;
        r0.L$4 = r14;
        r0.label = r3;
        r13 = r13.invoke(r2, r14, r10, r0);
        if (r13 != r1) goto L_0x00ae;
    L_0x00ad:
        return r1;
    L_0x00ae:
        r13 = (java.lang.Boolean) r13;
        r13 = r13.booleanValue();
        if (r13 == 0) goto L_0x00bd;
    L_0x00b6:
        r13 = 1;
        r5 = r5 + r13;
        r14 = r2;
        r2 = r7;
        r13 = 1;
        goto L_0x00c0;
    L_0x00bd:
        throw r14;
    L_0x00be:
        r14 = r2;
        r2 = r7;
    L_0x00c0:
        r7 = r1;
        r1 = r8;
        if (r13 != 0) goto L_0x00c7;
    L_0x00c4:
        r13 = kotlin.Unit.INSTANCE;
        return r13;
    L_0x00c7:
        r13 = r9;
        goto L_0x0070;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
