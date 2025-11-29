package tencent.p558r7;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.x5 */
/* loaded from: classes.dex */
public final class CallableC5046x5 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f19532a;

    /* renamed from: b */
    public final /* synthetic */ BinderC4783b6 f19533b;

    public CallableC5046x5(BinderC4783b6 b6Var, String str) {
        this.f19533b = b6Var;
        this.f19532a = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f19533b.f18720a.m4211b();
        C4908m mVar = this.f19533b.f18720a.f18906c;
        C4859ha.m4221I(mVar);
        return mVar.m4077M(this.f19532a);
    }
}
