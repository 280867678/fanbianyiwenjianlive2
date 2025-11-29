package com.p037io.liquidlink.p042e;

import android.text.TextUtils;
import com.p037io.liquidlink.p045h.AbstractC3087a;
import com.p054pm.liquidlink.listener.AppInstallListener;
import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.model.Error;
import com.p054pm.liquidlink.p055a.C3579b;
import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import com.p054pm.liquidlink.p057c.C3590c;
import org.json.JSONException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.m */
/* loaded from: classes7.dex */
public class C3068m implements AbstractC3087a {

    /* renamed from: a */
    final /* synthetic */ AppInstallListener f1309a;

    /* renamed from: b */
    final /* synthetic */ HandlerC3056a f1310b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3068m(HandlerC3056a aVar, AppInstallListener appInstallListener) {
        this.f1310b = aVar;
        this.f1309a = appInstallListener;
    }

    @Override // com.p037io.liquidlink.p045h.AbstractC3087a
    /* renamed from: a */
    public void mo1461a(C3584b bVar) {
        C3590c.m1391a("LLink", "init result: " + bVar.toString());
        if (bVar.m1404a() == EnumC3585c.SUCCESS) {
            if (C3590c.f1496a) {
                C3590c.m1390b("decodeInstall success : %s", bVar.m1396d());
            }
            if (!TextUtils.isEmpty(bVar.m1398c()) && C3590c.f1496a) {
                C3590c.m1389c("decodeInstall warning : %s", bVar.m1398c());
            }
            try {
                C3579b d = C3579b.m1411d(bVar.m1396d());
                AppData appData = new AppData();
                appData.setChannel(d.m1416a());
                appData.setData(d.m1414b());
                if (this.f1309a != null) {
                    this.f1309a.onInstallFinish(appData, null);
                }
            } catch (JSONException e) {
                if (C3590c.f1496a) {
                    C3590c.m1388d("decodeInstall error : %s", e.toString());
                }
                AppInstallListener appInstallListener = this.f1309a;
                if (appInstallListener != null) {
                    appInstallListener.onInstallFinish(this.f1310b.m1554c(), null);
                }
            }
        } else {
            if (C3590c.f1496a) {
                C3590c.m1388d("decodeInstall fail : %s", bVar.m1398c());
            }
            AppInstallListener appInstallListener2 = this.f1309a;
            if (appInstallListener2 != null) {
                appInstallListener2.onInstallFinish(this.f1310b.m1554c(), new Error(bVar.m1400b(), bVar.m1398c()));
            }
        }
    }
}
