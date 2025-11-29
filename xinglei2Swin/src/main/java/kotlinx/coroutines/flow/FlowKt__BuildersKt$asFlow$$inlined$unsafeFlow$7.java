package kotlinx.coroutines.flow;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7 implements Flow<Integer> {
    final /* synthetic */ int[] $this_asFlow$inlined;

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7(int[] iArr) {
        this.$this_asFlow$inlined = iArr;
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
        r0 = r14 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7.AnonymousClass1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r14;
        r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7.AnonymousClass1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7$1;
        r0.<init>(r12, r14);
    L_0x0018:
        r14 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x0057;
    L_0x0023:
        if (r2 != r3) goto L_0x004f;
    L_0x0025:
        r13 = r0.I$3;
        r13 = r0.I$2;
        r13 = r0.I$1;
        r2 = r0.I$0;
        r4 = r0.L$5;
        r4 = (int[]) r4;
        r5 = r0.L$4;
        r5 = (int[]) r5;
        r6 = r0.L$3;
        r6 = (kotlinx.coroutines.flow.FlowCollector) r6;
        r7 = r0.L$2;
        r7 = (kotlin.coroutines.Continuation) r7;
        r8 = r0.L$1;
        r8 = (kotlinx.coroutines.flow.FlowCollector) r8;
        r9 = r0.L$0;
        r9 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7) r9;
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = r6;
        r6 = r7;
        r7 = r5;
        r5 = r8;
        r8 = r1;
        r1 = r9;
        goto L_0x0093;
    L_0x004f:
        r13 = new java.lang.IllegalStateException;
        r14 = "call to 'resume' before 'invoke' with coroutine";
        r13.<init>(r14);
        throw r13;
    L_0x0057:
        kotlin.ResultKt.throwOnFailure(r14);
        r14 = r12.$this_asFlow$inlined;
        r2 = r14.length;
        r4 = 0;
        r5 = r13;
        r4 = r14;
        r7 = r4;
        r6 = r0;
        r8 = r1;
        r1 = r12;
        r14 = r5;
        r13 = 0;
    L_0x0066:
        if (r13 >= r2) goto L_0x0095;
    L_0x0068:
        r9 = r4[r13];
        r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r9);
        r10 = r10.intValue();
        r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10);
        r0.L$0 = r1;
        r0.L$1 = r5;
        r0.L$2 = r6;
        r0.L$3 = r14;
        r0.L$4 = r7;
        r0.L$5 = r4;
        r0.I$0 = r2;
        r0.I$1 = r13;
        r0.I$2 = r9;
        r0.I$3 = r10;
        r0.label = r3;
        r9 = r14.emit(r11, r0);
        if (r9 != r8) goto L_0x0093;
    L_0x0092:
        return r8;
    L_0x0093:
        r13 = r13 + r3;
        goto L_0x0066;
    L_0x0095:
        r13 = kotlin.Unit.INSTANCE;
        return r13;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$7.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
