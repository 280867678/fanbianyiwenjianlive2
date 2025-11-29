package com.p037io.liquidlink.p042e;

import android.text.TextUtils;
import com.p037io.liquidlink.p045h.AbstractC3085a;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.model.Error;
import com.p054pm.liquidlink.p055a.C3567b;
import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import com.p054pm.liquidlink.p057c.C3578c;
import org.json.JSONException;

/* renamed from: com.io.liquidlink.e.m */
/* loaded from: classes7.dex */
class C3066m implements AbstractC3085a {

    /* renamed from: a */
    final /* synthetic */ AppInstallListener f1309a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3054a f1310b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3066m(HandlerC3054a aVar, AppInstallListener appInstallListener) {
        this.f1310b = aVar;
        this.f1309a = appInstallListener;
    }

    @Override // com.p037io.liquidlink.p045h.AbstractC3085a
    /* renamed from: a */
    public void mo1334a(C3572b bVar) {
        C3578c.m1264a("LLink", "init result: " + bVar.toString());
        if (bVar.m1277a() == EnumC3573c.SUCCESS) {
            if (C3578c.f1495a) {
                C3578c.m1263b("decodeInstall success : %s", bVar.m1269d());
            }
            if (!TextUtils.isEmpty(bVar.m1271c()) && C3578c.f1495a) {
                C3578c.m1262c("decodeInstall warning : %s", bVar.m1271c());
            }
            try {
                C3567b d = C3567b.m1284d(bVar.m1269d());
                AppData appData = new AppData();
                appData.setChannel(d.m1289a());
                appData.setData(d.m1287b());
                if (this.f1309a != null) {
                    this.f1309a.onInstallFinish(appData, null);
                }
            } catch (JSONException e) {
                if (C3578c.f1495a) {
                    C3578c.m1261d("decodeInstall error : %s", e.toString());
                }
                AppInstallListener appInstallListener = this.f1309a;
                if (appInstallListener != null) {
                    appInstallListener.onInstallFinish(this.f1310b.m1427c(), null);
                }
            }
        } else {
            if (C3578c.f1495a) {
                C3578c.m1261d("decodeInstall fail : %s", bVar.m1271c());
            }
            AppInstallListener appInstallListener2 = this.f1309a;
            if (appInstallListener2 != null) {
                appInstallListener2.onInstallFinish(this.f1310b.m1427c(), new Error(bVar.m1273b(), bVar.m1271c()));
            }
        }
    }
}
