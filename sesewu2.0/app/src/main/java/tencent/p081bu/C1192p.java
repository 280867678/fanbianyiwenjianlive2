package tencent.p081bu;

import com.umeng.commonsdk.proguard.UMCommonContent;
import kotlinx.coroutines.CancellableContinuation;
import tencent.p331js.RxJavaPlugins;
import tencent.p703vs.C5964j;

/* compiled from: KotlinExtensions.kt */
/* renamed from: tencent.bu.p */
/* loaded from: classes.dex */
public final class C1192p implements Callback<T> {

    /* renamed from: a */
    public final /* synthetic */ CancellableContinuation f6293a;

    public C1192p(CancellableContinuation cancellableContinuation) {
        this.f6293a = cancellableContinuation;
    }

    @Override // tencent.p081bu.Callback
    /* renamed from: a */
    public void mo9582a(Call<T> dVar, Response<T> a0Var) {
        C5964j.m2152f(dVar, "call");
        C5964j.m2152f(a0Var, "response");
        this.f6293a.mo3703a(a0Var);
    }

    @Override // tencent.p081bu.Callback
    /* renamed from: b */
    public void mo9581b(Call<T> dVar, Throwable th) {
        C5964j.m2152f(dVar, "call");
        C5964j.m2152f(th, UMCommonContent.f4355ar);
        this.f6293a.mo3703a(RxJavaPlugins.m7688c(th));
    }
}
