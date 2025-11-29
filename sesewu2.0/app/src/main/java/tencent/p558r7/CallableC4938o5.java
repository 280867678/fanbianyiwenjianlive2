package tencent.p558r7;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.o5 */
/* loaded from: classes.dex */
public final class CallableC4938o5 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f19257a;

    /* renamed from: b */
    public final /* synthetic */ String f19258b;

    /* renamed from: c */
    public final /* synthetic */ String f19259c;

    /* renamed from: d */
    public final /* synthetic */ BinderC4783b6 f19260d;

    public CallableC4938o5(BinderC4783b6 b6Var, String str, String str2, String str3) {
        this.f19260d = b6Var;
        this.f19257a = str;
        this.f19258b = str2;
        this.f19259c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f19260d.f18720a.m4211b();
        C4908m mVar = this.f19260d.f18720a.f18906c;
        C4859ha.m4221I(mVar);
        return mVar.m4079K(this.f19257a, this.f19258b, this.f19259c);
    }
}
