package kotlinx.coroutines.flow;

import kotlinx.coroutines.flow.FlowKt__MergeKt;

/* compiled from: Collect.kt */
/* loaded from: classes2.dex */
public final class s implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f10140a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ FlowKt__MergeKt.a f10141b;

    public s(f fVar, FlowKt__MergeKt.a aVar) {
        this.f10140a = fVar;
        this.f10141b = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab A[PHI: r12 
      PHI: (r12v2 java.lang.Object) = (r12v4 java.lang.Object), (r12v1 java.lang.Object) binds: [B:21:0x00a8, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlinx.coroutines.flow.f
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.lang.Object r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1
            r0.<init>(r10, r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0069
            if (r2 == r4) goto L_0x004b
            if (r2 != r3) goto L_0x0043
            java.lang.Object r11 = r0.L$6
            kotlinx.coroutines.flow.f r11 = (kotlinx.coroutines.flow.f) r11
            java.lang.Object r11 = r0.L$5
            java.lang.Object r11 = r0.L$4
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r11 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1) r11
            java.lang.Object r11 = r0.L$3
            java.lang.Object r11 = r0.L$2
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r11 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1) r11
            java.lang.Object r11 = r0.L$1
            java.lang.Object r11 = r0.L$0
            kotlinx.coroutines.flow.s r11 = (kotlinx.coroutines.flow.s) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x00ab
        L_0x0043:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x004b:
            java.lang.Object r11 = r0.L$7
            kotlinx.coroutines.flow.f r11 = (kotlinx.coroutines.flow.f) r11
            java.lang.Object r2 = r0.L$6
            kotlinx.coroutines.flow.f r2 = (kotlinx.coroutines.flow.f) r2
            java.lang.Object r4 = r0.L$5
            java.lang.Object r5 = r0.L$4
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r5 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1) r5
            java.lang.Object r6 = r0.L$3
            java.lang.Object r7 = r0.L$2
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r7 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1) r7
            java.lang.Object r8 = r0.L$1
            java.lang.Object r9 = r0.L$0
            kotlinx.coroutines.flow.s r9 = (kotlinx.coroutines.flow.s) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L_0x0094
        L_0x0069:
            kotlin.ResultKt.throwOnFailure(r12)
            kotlinx.coroutines.flow.f r12 = r10.f10140a
            kotlinx.coroutines.flow.FlowKt__MergeKt$a r2 = r10.f10141b
            kotlin.jvm.functions.Function2 r2 = r2.f9940b
            r0.L$0 = r10
            r0.L$1 = r11
            r0.L$2 = r0
            r0.L$3 = r11
            r0.L$4 = r0
            r0.L$5 = r11
            r0.L$6 = r12
            r0.L$7 = r12
            r0.label = r4
            java.lang.Object r2 = r2.invoke(r11, r0)
            if (r2 != r1) goto L_0x008b
            return r1
        L_0x008b:
            r9 = r10
            r4 = r11
            r6 = r4
            r8 = r6
            r11 = r12
            r5 = r0
            r7 = r5
            r12 = r2
            r2 = r11
        L_0x0094:
            r0.L$0 = r9
            r0.L$1 = r8
            r0.L$2 = r7
            r0.L$3 = r6
            r0.L$4 = r5
            r0.L$5 = r4
            r0.L$6 = r2
            r0.label = r3
            java.lang.Object r12 = r11.a(r12, r0)
            if (r12 != r1) goto L_0x00ab
            return r1
        L_0x00ab:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.s.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
