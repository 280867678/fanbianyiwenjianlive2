package com.io.liquidlink.e;

import android.text.TextUtils;
import com.io.liquidlink.h.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.c.c;
import com.pm.liquidlink.listener.AppInstallListener;
import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;
import org.json.JSONException;

/* loaded from: classes3.dex */
class m implements a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ AppInstallListener f512a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a f513b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(a aVar, AppInstallListener appInstallListener) {
        this.f513b = aVar;
        this.f512a = appInstallListener;
    }

    @Override // com.io.liquidlink.h.a
    public void a(b bVar) {
        c.a("LLink", "init result: " + bVar.toString());
        if (bVar.a() == com.pm.liquidlink.b.c.SUCCESS) {
            if (c.f599a) {
                c.b("decodeInstall success : %s", bVar.d());
            }
            if (!TextUtils.isEmpty(bVar.c()) && c.f599a) {
                c.c("decodeInstall warning : %s", bVar.c());
            }
            try {
                com.pm.liquidlink.a.b d = com.pm.liquidlink.a.b.d(bVar.d());
                AppData appData = new AppData();
                appData.setChannel(d.a());
                appData.setData(d.b());
                if (this.f512a != null) {
                    this.f512a.onInstallFinish(appData, null);
                }
            } catch (JSONException e) {
                if (c.f599a) {
                    c.d("decodeInstall error : %s", e.toString());
                }
                AppInstallListener appInstallListener = this.f512a;
                if (appInstallListener != null) {
                    appInstallListener.onInstallFinish(this.f513b.c(), null);
                }
            }
        } else {
            if (c.f599a) {
                c.d("decodeInstall fail : %s", bVar.c());
            }
            AppInstallListener appInstallListener2 = this.f512a;
            if (appInstallListener2 != null) {
                appInstallListener2.onInstallFinish(this.f513b.c(), new Error(bVar.b(), bVar.c()));
            }
        }
    }
}
