package com.io.liquidlink.p070e;

import android.text.TextUtils;
import com.io.liquidlink.p073h.AbstractC2103a;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;
import com.pm.liquidlink.p087a.C2707b;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import com.pm.liquidlink.p089c.C2718c;
import org.json.JSONException;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.m */
public class C2084m implements AbstractC2103a {

    /* renamed from: a */
    final /* synthetic */ AppInstallListener f1473a;

    /* renamed from: b */
    final /* synthetic */ HandlerC2072a f1474b;

    C2084m(HandlerC2072a aVar, AppInstallListener appInstallListener) {
        this.f1474b = aVar;
        this.f1473a = appInstallListener;
    }

    @Override // com.p065io.liquidlink.p073h.AbstractC2103a
    /* renamed from: a */
    public void mo33430a(C2712b bVar) {
        C2718c.m2091a("LLink", "init result: " + bVar.toString());
        if (bVar.mo39766a() == EnumC2713c.SUCCESS) {
            if (C2718c.f1804a) {
                C2718c.m2092b("decodeInstall success : %s", bVar.mo39773d());
            }
            if (!TextUtils.isEmpty(bVar.mo39771c()) && C2718c.f1804a) {
                C2718c.m2093c("decodeInstall warning : %s", bVar.mo39771c());
            }
            try {
                C2707b d = C2707b.m2066d(bVar.mo39773d());
                AppData appData = new AppData();
                appData.setChannel(d.mo39745a());
                appData.setData(d.mo39747b());
                if (this.f1473a != null) {
                    this.f1473a.onInstallFinish(appData, null);
                }
            } catch (JSONException e) {
                if (C2718c.f1804a) {
                    C2718c.m2094d("decodeInstall error : %s", e.toString());
                }
                AppInstallListener appInstallListener = this.f1473a;
                if (appInstallListener != null) {
                    appInstallListener.onInstallFinish(this.f1474b.mo33417c(), null);
                }
            }
        } else {
            if (C2718c.f1804a) {
                C2718c.m2094d("decodeInstall fail : %s", bVar.mo39771c());
            }
            AppInstallListener appInstallListener2 = this.f1473a;
            if (appInstallListener2 != null) {
                appInstallListener2.onInstallFinish(this.f1474b.mo33417c(), new Error(bVar.mo39769b(), bVar.mo39771c()));
            }
        }
    }
}
