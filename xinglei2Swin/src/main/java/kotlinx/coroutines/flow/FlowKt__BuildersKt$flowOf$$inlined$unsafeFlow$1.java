package kotlinx.coroutines.flow;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
public final class FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 implements Flow<T> {
    final /* synthetic */ Object[] $elements$inlined;

    public FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1(Object[] objArr) {
        this.$elements$inlined = objArr;
    }

    @org.jetbrains.annotations.Nullable
    public java.lang.Object collect(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.FlowCollector r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) {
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
        r9 = this;
        r0 = r11 instanceof kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.AnonymousClass1;
        if (r0 == 0) goto L_0x0013;
    L_0x0004:
        r0 = r11;
        r0 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.AnonymousClass1) r0;
        r1 = r0.label;
        r2 = -2147483648; // 0xffffffff80000000 float:-0.0 double:NaN;
        r3 = r1 & r2;
        if (r3 == 0) goto L_0x0013;
    L_0x000f:
        r1 = r1 - r2;
        r0.label = r1;
        goto L_0x0018;
    L_0x0013:
        r0 = new kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1$1;
        r0.<init>(r9, r11);
    L_0x0018:
        r11 = r0.result;
        r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = r0.label;
        r3 = 1;
        if (r2 == 0) goto L_0x004f;
    L_0x0023:
        if (r2 != r3) goto L_0x0047;
    L_0x0025:
        r10 = r0.L$5;
        r10 = r0.I$1;
        r2 = r0.I$0;
        r4 = r0.L$4;
        r4 = (java.lang.Object[]) r4;
        r5 = r0.L$3;
        r5 = (kotlinx.coroutines.flow.FlowCollector) r5;
        r6 = r0.L$2;
        r6 = (kotlin.coroutines.Continuation) r6;
        r7 = r0.L$1;
        r7 = (kotlinx.coroutines.flow.FlowCollector) r7;
        r8 = r0.L$0;
        r8 = (kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1) r8;
        kotlin.ResultKt.throwOnFailure(r11);
        r11 = r5;
        r5 = r7;
        r7 = r1;
        r1 = r8;
        goto L_0x007a;
    L_0x0047:
        r10 = new java.lang.IllegalStateException;
        r11 = "call to 'resume' before 'invoke' with coroutine";
        r10.<init>(r11);
        throw r10;
    L_0x004f:
        kotlin.ResultKt.throwOnFailure(r11);
        r11 = r9.$elements$inlined;
        r2 = r11.length;
        r4 = 0;
        r5 = r10;
        r4 = r11;
        r6 = r0;
        r7 = r1;
        r1 = r9;
        r11 = r5;
        r10 = 0;
    L_0x005d:
        if (r10 >= r2) goto L_0x007c;
    L_0x005f:
        r8 = r4[r10];
        r0.L$0 = r1;
        r0.L$1 = r5;
        r0.L$2 = r6;
        r0.L$3 = r11;
        r0.L$4 = r4;
        r0.I$0 = r2;
        r0.I$1 = r10;
        r0.L$5 = r8;
        r0.label = r3;
        r8 = r11.emit(r8, r0);
        if (r8 != r7) goto L_0x007a;
    L_0x0079:
        return r7;
    L_0x007a:
        r10 = r10 + r3;
        goto L_0x005d;
    L_0x007c:
        r10 = kotlin.Unit.INSTANCE;
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
