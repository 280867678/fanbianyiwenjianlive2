package tencent.p350kg;

import android.net.Uri;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1543n;
import tencent.p226gg.KSApi;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.kg.h */
/* loaded from: classes.dex */
public final /* synthetic */ class C2918h implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2918h f12837a = new C2918h();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        Uri uri = (Uri) obj;
        int i = KSLaunchFragment.f12842h0;
        C5964j.m2153e(uri, "it");
        String i2 = uri.getPort() >= 80 ? C5964j.m2149i(":", Integer.valueOf(uri.getPort())) : "";
        C1543n.f7660j = ((Object) uri.getScheme()) + "://" + ((Object) uri.getHost()) + i2;
        KSApi.C2158a aVar = KSApi.f9886a;
        String str = C1543n.f7660j;
        C5964j.m2154d(str, "fetchAvailableAPI()");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = KSApi.C2158a.f9889c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        KSApi.C2158a.f9888b = (KSApi) bVar.m9604b().m9610b(KSApi.class);
        return Unit.f15028a;
    }
}
