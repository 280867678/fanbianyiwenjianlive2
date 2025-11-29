package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.d0 */
/* loaded from: classes.dex */
public final class C3712d0 implements AbstractC3742f0 {

    /* renamed from: a */
    public final C3806j4 f15593a;

    /* renamed from: b */
    public final String f15594b;

    public C3712d0(C3806j4 j4Var, String str) {
        this.f15593a = j4Var;
        this.f15594b = str;
    }

    @Override // tencent.p465o7.AbstractC3742f0
    /* renamed from: a */
    public final C3806j4 mo6184a(AbstractC3891p pVar) {
        C3806j4 a = this.f15593a.m6108a();
        String str = this.f15594b;
        a.m6104e(str, pVar);
        a.f15735d.put(str, Boolean.TRUE);
        return a;
    }
}
