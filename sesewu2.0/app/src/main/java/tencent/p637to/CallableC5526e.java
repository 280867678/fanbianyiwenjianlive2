package tencent.p637to;

import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1560v0;
import tencent.p358ko.XiongMaoApi;
import tencent.p455ns.Unit;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.to.e */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC5526e implements Callable {

    /* renamed from: a */
    public static final /* synthetic */ CallableC5526e f20856a = new CallableC5526e();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = XiongMaoLaunchFragment.f20858h0;
        XiongMaoApi.C2979a aVar = XiongMaoApi.f12943a;
        String str = C1560v0.f7751c;
        C5964j.m2154d(str, "API_URL");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = XiongMaoApi.C2979a.f12946c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        XiongMaoApi.C2979a.f12945b = (XiongMaoApi) bVar.m9604b().m9610b(XiongMaoApi.class);
        return Unit.f15028a;
    }
}
