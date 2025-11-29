package tencent.p558r7;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.n5 */
/* loaded from: classes.dex */
public final class CallableC4926n5 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f19232a;

    /* renamed from: b */
    public final /* synthetic */ String f19233b;

    /* renamed from: c */
    public final /* synthetic */ String f19234c;

    /* renamed from: d */
    public final /* synthetic */ BinderC4783b6 f19235d;

    public CallableC4926n5(BinderC4783b6 b6Var, String str, String str2, String str3) {
        this.f19235d = b6Var;
        this.f19232a = str;
        this.f19233b = str2;
        this.f19234c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f19235d.f18720a.m4211b();
        C4908m mVar = this.f19235d.f18720a.f18906c;
        C4859ha.m4221I(mVar);
        return mVar.m4076N(this.f19232a, this.f19233b, this.f19234c);
    }
}
