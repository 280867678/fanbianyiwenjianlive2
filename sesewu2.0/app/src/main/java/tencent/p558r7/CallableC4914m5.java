package tencent.p558r7;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.m5 */
/* loaded from: classes.dex */
public final class CallableC4914m5 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f19100a;

    /* renamed from: b */
    public final /* synthetic */ String f19101b;

    /* renamed from: c */
    public final /* synthetic */ String f19102c;

    /* renamed from: d */
    public final /* synthetic */ BinderC4783b6 f19103d;

    public CallableC4914m5(BinderC4783b6 b6Var, String str, String str2, String str3) {
        this.f19103d = b6Var;
        this.f19100a = str;
        this.f19101b = str2;
        this.f19102c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f19103d.f18720a.m4211b();
        C4908m mVar = this.f19103d.f18720a.f18906c;
        C4859ha.m4221I(mVar);
        return mVar.m4076N(this.f19100a, this.f19101b, this.f19102c);
    }
}
