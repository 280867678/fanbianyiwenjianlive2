package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;

/* compiled from: Collect.kt */
/* loaded from: classes2.dex */
public final class o implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f10120a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef f10121b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ FlowKt__DistinctKt.a f10122c;

    public o(f fVar, Ref.ObjectRef objectRef, FlowKt__DistinctKt.a aVar) {
        this.f10120a = fVar;
        this.f10121b = objectRef;
        this.f10122c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    @Override // kotlinx.coroutines.flow.f
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.lang.Object r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r3) goto L_0x0037
            java.lang.Object r5 = r0.L$4
            java.lang.Object r5 = r0.L$3
            java.lang.Object r5 = r0.L$2
            kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1 r5 = (kotlinx.coroutines.flow.FlowKt__DistinctKt$distinctUntilChanged$$inlined$distinctUntilChangedBy$FlowKt__DistinctKt$1$2$1) r5
            java.lang.Object r5 = r0.L$1
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.flow.o r5 = (kotlinx.coroutines.flow.o) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x0073
        L_0x0037:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x003f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f10121b
            T r6 = r6.element
            kotlinx.coroutines.internal.a0 r2 = kotlinx.coroutines.flow.internal.p.f10099a
            if (r6 == r2) goto L_0x005a
            kotlinx.coroutines.flow.FlowKt__DistinctKt$a r2 = r4.f10122c
            kotlin.jvm.functions.Function2 r2 = r2.f9897b
            java.lang.Object r6 = r2.invoke(r6, r5)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L_0x0075
        L_0x005a:
            kotlin.jvm.internal.Ref$ObjectRef r6 = r4.f10121b
            r6.element = r5
            kotlinx.coroutines.flow.f r6 = r4.f10120a
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r0
            r0.L$3 = r5
            r0.L$4 = r5
            r0.label = r3
            java.lang.Object r6 = r6.a(r5, r0)
            if (r6 != r1) goto L_0x0073
            return r1
        L_0x0073:
            kotlin.Unit r6 = (kotlin.Unit) r6
        L_0x0075:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.o.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
