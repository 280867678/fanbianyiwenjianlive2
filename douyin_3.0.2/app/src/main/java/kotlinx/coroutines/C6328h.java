package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: Builders.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032'\u0010\u0004\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m3936d2 = {"runBlocking", ExifInterface.f4753er, "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3935k = 5, m3934mv = {1, 1, 15}, m3931xs = "kotlinx/coroutines/BuildersKt")
/* renamed from: kotlinx.coroutines.h */
/* loaded from: classes2.dex */
public final /* synthetic */ class C6328h {
    /* renamed from: a */
    public static /* synthetic */ Object m2471a(CoroutineContext coroutineContext, Function2 function2, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return C6327g.m2481a(coroutineContext, function2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        if (r1 != null) goto L_0x004b;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> T m2472a(@org.jetbrains.annotations.NotNull kotlin.coroutines.CoroutineContext r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5) throws java.lang.InterruptedException {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            kotlin.coroutines.ContinuationInterceptor$Key r1 = kotlin.coroutines.ContinuationInterceptor.Key
            kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
            kotlin.coroutines.CoroutineContext$Element r1 = r4.get(r1)
            kotlin.coroutines.ContinuationInterceptor r1 = (kotlin.coroutines.ContinuationInterceptor) r1
            if (r1 != 0) goto L_0x0030
            kotlinx.coroutines.dk r1 = kotlinx.coroutines.ThreadLocalEventLoop.f32153a
            kotlinx.coroutines.bm r1 = r1.m2946a()
            kotlinx.coroutines.bw r2 = kotlinx.coroutines.GlobalScope.f31979a
            kotlinx.coroutines.ap r2 = (kotlinx.coroutines.CoroutineScope) r2
            r3 = r1
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            kotlin.coroutines.CoroutineContext r4 = r4.plus(r3)
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.CoroutineContext.m3881a(r2, r4)
            goto L_0x0053
        L_0x0030:
            boolean r2 = r1 instanceof kotlinx.coroutines.EventLoop
            r3 = 0
            if (r2 != 0) goto L_0x0036
            r1 = r3
        L_0x0036:
            kotlinx.coroutines.bm r1 = (kotlinx.coroutines.EventLoop) r1
            if (r1 == 0) goto L_0x0045
            boolean r2 = r1.mo3738g()
            if (r2 == 0) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r1 = r3
        L_0x0042:
            if (r1 == 0) goto L_0x0045
            goto L_0x004b
        L_0x0045:
            kotlinx.coroutines.dk r1 = kotlinx.coroutines.ThreadLocalEventLoop.f32153a
            kotlinx.coroutines.bm r1 = r1.m2944b()
        L_0x004b:
            kotlinx.coroutines.bw r2 = kotlinx.coroutines.GlobalScope.f31979a
            kotlinx.coroutines.ap r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.CoroutineContext.m3881a(r2, r4)
        L_0x0053:
            kotlinx.coroutines.e r2 = new kotlinx.coroutines.e
            java.lang.String r3 = "currentThread"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3)
            r2.<init>(r4, r0, r1)
            kotlinx.coroutines.CoroutineStart r4 = kotlinx.coroutines.CoroutineStart.DEFAULT
            r2.m3910a(r4, r2, r5)
            java.lang.Object r4 = r2.m2908j()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.C6328h.m2472a(kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function2):java.lang.Object");
    }
}
