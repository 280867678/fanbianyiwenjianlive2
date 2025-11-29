package tencent.p626td;

import android.net.Uri;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.AppConst;
import tencent.p455ns.Unit;
import tencent.p564rd.AVFApi;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.td.i */
/* loaded from: classes.dex */
public final /* synthetic */ class C5453i implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C5453i f20620a = new C5453i();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        Uri uri = (Uri) obj;
        int i = AVFLaunchFragment.f20626i0;
        C5964j.m2153e(uri, "it");
        AppConst.f7510j = ((Object) uri.getScheme()) + "://" + ((Object) uri.getHost());
        AVFApi.C5149a aVar = AVFApi.f19867a;
        String str = AppConst.f7510j;
        C5964j.m2154d(str, "fetchAvailableAPI()");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = AVFApi.C5149a.f19870c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        AVFApi.C5149a.f19869b = (AVFApi) bVar.m9604b().m9610b(AVFApi.class);
        return Unit.f15028a;
    }
}
