package com.io.liquidlink.e;

import android.text.TextUtils;
import com.io.liquidlink.h.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;
import org.json.JSONException;

class m implements a {
    final /* synthetic */ AppInstallListener a;
    final /* synthetic */ a b;

    m(a aVar, AppInstallListener appInstallListener) {
        this.b = aVar;
        this.a = appInstallListener;
    }

    public void a(b bVar) {
        Object[] objArr = new Object[1];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("init result: ");
        stringBuilder.append(bVar.toString());
        objArr[0] = stringBuilder.toString();
        c.a("LLink", objArr);
        if (bVar.a() == com.pm.liquidlink.b.c.a) {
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
                    return;
                }
                return;
            } catch (JSONException e) {
                if (c.a) {
                    c.d("decodeInstall error : %s", e.toString());
                }
                AppInstallListener appInstallListener = this.a;
                if (appInstallListener != null) {
                    appInstallListener.onInstallFinish(this.b.c(), null);
                    return;
                }
                return;
            }
        }
        if (c.a) {
            c.d("decodeInstall fail : %s", bVar.c());
        }
        AppInstallListener appInstallListener2 = this.a;
        if (appInstallListener2 != null) {
            appInstallListener2.onInstallFinish(this.b.c(), new Error(bVar.b(), bVar.c()));
        }
    }
}
