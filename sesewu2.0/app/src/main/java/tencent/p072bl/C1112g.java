package tencent.p072bl;

import android.net.Uri;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1528f0;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;
import tencent.p788yk.RiYeApi;

/* compiled from: lambda */
/* renamed from: tencent.bl.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C1112g implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C1112g f6100a = new C1112g();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        Uri uri = (Uri) obj;
        int i = RiYeLaunchFragment.f6105g0;
        C5964j.m2153e(uri, "it");
        String i2 = uri.getPort() >= 80 ? C5964j.m2149i(":", Integer.valueOf(uri.getPort())) : "";
        C1528f0.f7576h = ((Object) uri.getScheme()) + "://" + ((Object) uri.getHost()) + i2;
        RiYeApi.C7046a aVar = RiYeApi.f26581a;
        String str = C1528f0.f7576h;
        C5964j.m2154d(str, "fetchAvailableAPI()");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = RiYeApi.C7046a.f26584c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        RiYeApi.C7046a.f26583b = (RiYeApi) bVar.m9604b().m9610b(RiYeApi.class);
        return Unit.f15028a;
    }
}
