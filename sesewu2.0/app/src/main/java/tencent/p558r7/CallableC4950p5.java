package tencent.p558r7;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.p5 */
/* loaded from: classes.dex */
public final class CallableC4950p5 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f19291a;

    /* renamed from: b */
    public final /* synthetic */ String f19292b;

    /* renamed from: c */
    public final /* synthetic */ String f19293c;

    /* renamed from: d */
    public final /* synthetic */ BinderC4783b6 f19294d;

    public CallableC4950p5(BinderC4783b6 b6Var, String str, String str2, String str3) {
        this.f19294d = b6Var;
        this.f19291a = str;
        this.f19292b = str2;
        this.f19293c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f19294d.f18720a.m4211b();
        C4908m mVar = this.f19294d.f18720a.f18906c;
        C4859ha.m4221I(mVar);
        return mVar.m4079K(this.f19291a, this.f19292b, this.f19293c);
    }
}
