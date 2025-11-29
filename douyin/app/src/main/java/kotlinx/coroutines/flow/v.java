package kotlinx.coroutines.flow;

import kotlinx.coroutines.flow.FlowKt__TransformKt;

/* compiled from: Collect.kt */
/* loaded from: classes2.dex */
public final class v implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f10146a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ FlowKt__TransformKt.b f10147b;

    public v(f fVar, FlowKt__TransformKt.b bVar) {
        this.f10146a = fVar;
        this.f10147b = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2 A[PHI: r11 
      PHI: (r11v2 java.lang.Object) = (r11v3 java.lang.Object), (r11v1 java.lang.Object) binds: [B:21:0x009f, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlinx.coroutines.flow.f
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.lang.Object r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0064
            if (r2 == r4) goto L_0x004a
            if (r2 != r3) goto L_0x0042
            java.lang.Object r10 = r0.L$6
            kotlinx.coroutines.flow.f r10 = (kotlinx.coroutines.flow.f) r10
            java.lang.Object r10 = r0.L$5
            java.lang.Object r10 = r0.L$4
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            java.lang.Object r10 = r0.L$3
            java.lang.Object r10 = r0.L$2
            kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r10 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) r10
            java.lang.Object r10 = r0.L$1
            java.lang.Object r10 = r0.L$0
            kotlinx.coroutines.flow.v r10 = (kotlinx.coroutines.flow.v) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x00a2
        L_0x0042:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x004a:
            java.lang.Object r10 = r0.L$6
            kotlinx.coroutines.flow.f r10 = (kotlinx.coroutines.flow.f) r10
            java.lang.Object r2 = r0.L$5
            java.lang.Object r4 = r0.L$4
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            java.lang.Object r5 = r0.L$3
            java.lang.Object r6 = r0.L$2
            kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1 r6 = (kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2$1) r6
            java.lang.Object r7 = r0.L$1
            java.lang.Object r8 = r0.L$0
            kotlinx.coroutines.flow.v r8 = (kotlinx.coroutines.flow.v) r8
            kotlin.ResultKt.throwOnFailure(r11)
            goto L_0x008b
        L_0x0064:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.flow.f r11 = r9.f10146a
            kotlinx.coroutines.flow.FlowKt__TransformKt$b r2 = r9.f10147b
            kotlin.jvm.functions.Function2 r2 = r2.f10034b
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r0
            r0.L$3 = r10
            r0.L$4 = r0
            r0.L$5 = r10
            r0.L$6 = r11
            r0.label = r4
            java.lang.Object r2 = r2.invoke(r10, r0)
            if (r2 != r1) goto L_0x0084
            return r1
        L_0x0084:
            r8 = r9
            r2 = r10
            r5 = r2
            r7 = r5
            r10 = r11
            r4 = r0
            r6 = r4
        L_0x008b:
            r0.L$0 = r8
            r0.L$1 = r7
            r0.L$2 = r6
            r0.L$3 = r5
            r0.L$4 = r4
            r0.L$5 = r2
            r0.L$6 = r10
            r0.label = r3
            java.lang.Object r11 = r10.a(r2, r0)
            if (r11 != r1) goto L_0x00a2
            return r1
        L_0x00a2:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.v.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
