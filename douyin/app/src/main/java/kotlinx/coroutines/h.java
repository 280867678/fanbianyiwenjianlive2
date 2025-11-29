package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: Builders.kt */
/* loaded from: classes2.dex */
public final /* synthetic */ class h {
    public static /* synthetic */ Object a(CoroutineContext coroutineContext, Function2 function2, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return g.a(coroutineContext, function2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
        if (r1 != null) goto L_0x0044;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> T a(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super kotlinx.coroutines.p0, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5) throws java.lang.InterruptedException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            kotlin.coroutines.ContinuationInterceptor$Key r1 = kotlin.coroutines.ContinuationInterceptor.Key
            kotlin.coroutines.CoroutineContext$Element r1 = r4.get(r1)
            kotlin.coroutines.ContinuationInterceptor r1 = (kotlin.coroutines.ContinuationInterceptor) r1
            if (r1 != 0) goto L_0x0029
            kotlinx.coroutines.k3 r1 = kotlinx.coroutines.k3.f10217b
            kotlinx.coroutines.m1 r1 = r1.b()
            kotlinx.coroutines.w1 r2 = kotlinx.coroutines.w1.o0
            kotlin.coroutines.CoroutineContext r4 = r4.plus(r1)
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.j0.a(r2, r4)
            goto L_0x004a
        L_0x0029:
            boolean r2 = r1 instanceof kotlinx.coroutines.m1
            r3 = 0
            if (r2 != 0) goto L_0x002f
            r1 = r3
        L_0x002f:
            kotlinx.coroutines.m1 r1 = (kotlinx.coroutines.m1) r1
            if (r1 == 0) goto L_0x003e
            boolean r2 = r1.h0()
            if (r2 == 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r1 = r3
        L_0x003b:
            if (r1 == 0) goto L_0x003e
            goto L_0x0044
        L_0x003e:
            kotlinx.coroutines.k3 r1 = kotlinx.coroutines.k3.f10217b
            kotlinx.coroutines.m1 r1 = r1.a()
        L_0x0044:
            kotlinx.coroutines.w1 r2 = kotlinx.coroutines.w1.o0
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.j0.a(r2, r4)
        L_0x004a:
            kotlinx.coroutines.e r2 = new kotlinx.coroutines.e
            java.lang.String r3 = "currentThread"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3)
            r2.<init>(r4, r0, r1)
            kotlinx.coroutines.CoroutineStart r4 = kotlinx.coroutines.CoroutineStart.DEFAULT
            r2.a(r4, r2, r5)
            java.lang.Object r4 = r2.A()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.h.a(kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2):java.lang.Object");
    }
}
