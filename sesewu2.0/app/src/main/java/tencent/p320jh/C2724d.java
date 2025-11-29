package tencent.p320jh;

import android.net.Uri;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p127dc.C1547p;
import tencent.p258hh.LSJApi;
import tencent.p455ns.Unit;
import tencent.p702vr.AbstractC5961d;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.jh.d */
/* loaded from: classes.dex */
public final /* synthetic */ class C2724d implements AbstractC5961d {

    /* renamed from: a */
    public static final /* synthetic */ C2724d f11906a = new C2724d();

    @Override // tencent.p702vr.AbstractC5961d
    public final Object apply(Object obj) {
        Uri uri = (Uri) obj;
        int i = LSJLaunchFragment.f11912i0;
        C5964j.m2153e(uri, "it");
        C1547p.f7682i = ((Object) uri.getScheme()) + "://" + ((Object) uri.getHost());
        LSJApi.C2298a aVar = LSJApi.f10317a;
        String str = C1547p.f7682i;
        C5964j.m2154d(str, "fetchAvailableAPI()");
        Objects.requireNonNull(aVar);
        C5964j.m2153e(str, "baseUrl");
        Retrofit.C1167b value = LSJApi.C2298a.f10320c.getValue();
        C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
        Retrofit.C1167b bVar = value;
        bVar.m9605a(str);
        LSJApi.C2298a.f10319b = (LSJApi) bVar.m9604b().m9610b(LSJApi.class);
        return Unit.f15028a;
    }
}
