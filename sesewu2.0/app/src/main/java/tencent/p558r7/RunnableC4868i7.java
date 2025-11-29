package tencent.p558r7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.i7 */
/* loaded from: classes.dex */
public final class RunnableC4868i7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f18975a;

    /* renamed from: b */
    public final /* synthetic */ C4904l7 f18976b;

    public RunnableC4868i7(C4904l7 l7Var, boolean z) {
        this.f18976b = l7Var;
        this.f18975a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean g = this.f18976b.f18755a.m4171g();
        boolean b = this.f18976b.f18755a.m4176b();
        this.f18976b.f18755a.f18942A = Boolean.valueOf(this.f18975a);
        if (b == this.f18975a) {
            this.f18976b.f18755a.mo4174d().f19586n.m3908b("Default data collection state already set to", Boolean.valueOf(this.f18975a));
        }
        if (this.f18976b.f18755a.m4171g() == g || this.f18976b.f18755a.m4171g() != this.f18976b.f18755a.m4176b()) {
            this.f18976b.f18755a.mo4174d().f19583k.m3907c("Default data collection is different than actual status", Boolean.valueOf(this.f18975a), Boolean.valueOf(g));
        }
        this.f18976b.m4110F();
    }
}
