package com.io.liquidlink.e;

import android.text.TextUtils;
import com.io.liquidlink.h.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;
import org.json.JSONException;

/* loaded from: classes7.dex */
class m implements a {
    final /* synthetic */ AppInstallListener a;
    final /* synthetic */ a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(a aVar, AppInstallListener appInstallListener) {
        this.b = aVar;
        this.a = appInstallListener;
    }

    @Override // com.io.liquidlink.h.a
    public void a(b bVar) {
        c.a("LLink", "init result: " + bVar.toString());
        if (bVar.a() == com.pm.liquidlink.b.c.SUCCESS) {
            if (c.a) {
                c.b("decodeInstall success : %s", bVar.d());
            }
            if (!TextUtils.isEmpty(bVar.c()) && c.a) {
                c.c("decodeInstall warning : %s", bVar.c());
            }
            try {
                com.pm.liquidlink.a.b d = com.pm.liquidlink.a.b.d(bVar.d());
                AppData appData = new AppData();
                appData.setChannel(d.a());
                appData.setData(d.b());
                if (this.a != null) {
                    this.a.onInstallFinish(appData, null);
                }
            } catch (JSONException e) {
                if (c.a) {
                    c.d("decodeInstall error : %s", e.toString());
                }
                AppInstallListener appInstallListener = this.a;
                if (appInstallListener != null) {
                    appInstallListener.onInstallFinish(this.b.c(), null);
                }
            }
        } else {
            if (c.a) {
                c.d("decodeInstall fail : %s", bVar.c());
            }
            AppInstallListener appInstallListener2 = this.a;
            if (appInstallListener2 != null) {
                appInstallListener2.onInstallFinish(this.b.c(), new Error(bVar.b(), bVar.c()));
            }
        }
    }
}
