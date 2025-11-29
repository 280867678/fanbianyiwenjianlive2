package tencent.p176et;

import android.content.Context;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import tencent.p081bu.C1190n;
import tencent.p081bu.C1191o;
import tencent.p081bu.C1192p;
import tencent.p081bu.Call;
import tencent.p081bu.KotlinExtensions;
import tencent.p081bu.Response;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.HttpUrl;
import tencent.p517ps.Continuation;
import tencent.p548qs.Intrinsics;
import tencent.p703vs.C5964j;

/* renamed from: tencent.et.b */
/* loaded from: classes.dex */
public final class C1795b {
    /* renamed from: a */
    public static final <T> Object m8857a(Call<T> dVar, Continuation<? super T> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(RxJavaPlugins.m7684g(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new KotlinExtensions(dVar));
        dVar.mo9576a0(new C1190n(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == Intrinsics.COROUTINE_SUSPENDED) {
            C5964j.m2153e(aVar, "frame");
        }
        return result;
    }

    /* renamed from: b */
    public static final <T> Object m8856b(Call<T> dVar, Continuation<? super Response<T>> aVar) {
        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(RxJavaPlugins.m7684g(aVar), 1);
        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
        cancellableContinuation.invokeOnCancellation(new C1191o(dVar));
        dVar.mo9576a0(new C1192p(cancellableContinuation));
        Object result = cancellableContinuationImpl.getResult();
        if (result == Intrinsics.COROUTINE_SUSPENDED) {
            C5964j.m2153e(aVar, "frame");
        }
        return result;
    }

    /* renamed from: c */
    public static int m8855c(Context context, double d) {
        return (int) ((d * context.getResources().getDisplayMetrics().density) + 0.5d);
    }

    /* renamed from: d */
    public static int m8854d(float f, int i, int i2) {
        int i3 = (i >> 24) & NeuQuant.maxnetpos;
        int i4 = (i >> 16) & NeuQuant.maxnetpos;
        int i5 = (i >> 8) & NeuQuant.maxnetpos;
        int i6 = i & NeuQuant.maxnetpos;
        int i7 = (i2 >> 24) & NeuQuant.maxnetpos;
        int i8 = (i2 >> 16) & NeuQuant.maxnetpos;
        int i9 = (i2 >> 8) & NeuQuant.maxnetpos;
        return ((i3 + ((int) ((i7 - i3) * f))) << 24) | ((i4 + ((int) ((i8 - i4) * f))) << 16) | ((i5 + ((int) ((i9 - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & NeuQuant.maxnetpos) - i6))));
    }

    /* renamed from: e */
    public static boolean m8853e(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    /* renamed from: f */
    public static boolean m8852f(String str) {
        return !str.equals("GET") && !str.equals("HEAD");
    }

    /* renamed from: g */
    public static String m8851g(HttpUrl wVar) {
        String f = wVar.m7588f();
        String h = wVar.m7586h();
        if (h == null) {
            return f;
        }
        return f + '?' + h;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m8850h(java.lang.Exception r4, tencent.p517ps.Continuation<?> r5) {
        /*
            boolean r0 = r5 instanceof tencent.p081bu.C1194r
            if (r0 == 0) goto L13
            r0 = r5
            tencent.bu.r r0 = (tencent.p081bu.C1194r) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            tencent.bu.r r0 = new tencent.bu.r
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            tencent.qs.a r1 = tencent.p548qs.Intrinsics.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.L$0
            java.lang.Exception r4 = (java.lang.Exception) r4
            boolean r4 = r5 instanceof tencent.p455ns.C3561g
            if (r4 != 0) goto L2e
            tencent.ns.m r4 = tencent.p455ns.Unit.f15028a
            return r4
        L2e:
            tencent.ns.g r5 = (tencent.p455ns.C3561g) r5
            java.lang.Throwable r4 = r5.exception
            throw r4
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            boolean r2 = r5 instanceof tencent.p455ns.C3561g
            if (r2 != 0) goto L59
            r0.L$0 = r4
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getDefault()
            tencent.ps.c r2 = r0.mo3702c()
            tencent.bu.q r3 = new tencent.bu.q
            r3.<init>(r0, r4)
            r5.dispatch(r2, r3)
            java.lang.String r4 = "frame"
            tencent.p703vs.C5964j.m2153e(r0, r4)
            return r1
        L59:
            tencent.ns.g r5 = (tencent.p455ns.C3561g) r5
            java.lang.Throwable r4 = r5.exception
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p176et.C1795b.m8850h(java.lang.Exception, tencent.ps.a):java.lang.Object");
    }
}
