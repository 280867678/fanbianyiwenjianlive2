package kotlinx.coroutines.flow;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8 implements Flow<Long> {
    final /* synthetic */ long[] $this_asFlow$inlined;

    public FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8(long[] jArr) {
        this.$this_asFlow$inlined = jArr;
    }

    @org.jetbrains.annotations.Nullable
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r17, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r18) {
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
        r0 = r16;
        r1 = r18;
        r2 = r1 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8.AnonymousClass1;
        if (r2 == 0) goto L_0x0017;
    L_0x0008:
        r2 = r1;
        r2 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8.AnonymousClass1) r2;
        r3 = r2.label;
        r4 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r5 = r3 & r4;
        if (r5 == 0) goto L_0x0017;
    L_0x0013:
        r3 = r3 - r4;
        r2.label = r3;
        goto L_0x001c;
    L_0x0017:
        r2 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8$1;
        r2.<init>(r0, r1);
    L_0x001c:
        r1 = r2.result;
        r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r4 = r2.label;
        r5 = 1;
        if (r4 == 0) goto L_0x005c;
    L_0x0027:
        if (r4 != r5) goto L_0x0054;
    L_0x0029:
        r6 = r2.J$1;
        r6 = r2.J$0;
        r4 = r2.I$1;
        r6 = r2.I$0;
        r7 = r2.L$5;
        r7 = (long[]) r7;
        r8 = r2.L$4;
        r8 = (long[]) r8;
        r9 = r2.L$3;
        r9 = (kotlinx.coroutines.flow.FlowCollector) r9;
        r10 = r2.L$2;
        r10 = (kotlin.coroutines.Continuation) r10;
        r11 = r2.L$1;
        r11 = (kotlinx.coroutines.flow.FlowCollector) r11;
        r12 = r2.L$0;
        r12 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8) r12;
        kotlin.ResultKt.throwOnFailure(r1);
        r1 = r9;
        r9 = r10;
        r10 = r8;
        r8 = r11;
        r11 = r3;
        r3 = r12;
        r12 = 1;
        goto L_0x009b;
    L_0x0054:
        r1 = new java.lang.IllegalStateException;
        r2 = "call to 'resume' before 'invoke' with coroutine";
        r1.<init>(r2);
        throw r1;
    L_0x005c:
        kotlin.ResultKt.throwOnFailure(r1);
        r1 = r0.$this_asFlow$inlined;
        r4 = r1.length;
        r6 = 0;
        r8 = r17;
        r7 = r1;
        r10 = r7;
        r9 = r2;
        r11 = r3;
        r6 = r4;
        r4 = 0;
        r1 = r8;
        r3 = r0;
    L_0x006d:
        if (r4 >= r6) goto L_0x009e;
    L_0x006f:
        r12 = r7[r4];
        r14 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r12);
        r14 = r14.longValue();
        r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r14);
        r2.L$0 = r3;
        r2.L$1 = r8;
        r2.L$2 = r9;
        r2.L$3 = r1;
        r2.L$4 = r10;
        r2.L$5 = r7;
        r2.I$0 = r6;
        r2.I$1 = r4;
        r2.J$0 = r12;
        r2.J$1 = r14;
        r12 = 1;
        r2.label = r12;
        r5 = r1.emit(r5, r2);
        if (r5 != r11) goto L_0x009b;
    L_0x009a:
        return r11;
    L_0x009b:
        r4 = r4 + r12;
        r5 = 1;
        goto L_0x006d;
    L_0x009e:
        r1 = kotlin.Unit.INSTANCE;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$8.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
