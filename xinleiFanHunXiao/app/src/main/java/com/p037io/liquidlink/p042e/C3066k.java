package com.p037io.liquidlink.p042e;

import android.net.Uri;
import android.text.TextUtils;
import com.p037io.liquidlink.p045h.AbstractC3087a;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.model.Error;
import com.p054pm.liquidlink.p055a.C3579b;
import com.p054pm.liquidlink.p056b.C3584b;
import com.p054pm.liquidlink.p056b.EnumC3585c;
import com.p054pm.liquidlink.p057c.C3590c;
import org.json.JSONException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.k */
/* loaded from: classes7.dex */
public class C3066k implements AbstractC3087a {

    /* renamed from: a */
    final /* synthetic */ AppWakeUpListener f1304a;

    /* renamed from: b */
    final /* synthetic */ Uri f1305b;

    /* renamed from: c */
    final /* synthetic */ HandlerC3056a f1306c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3066k(HandlerC3056a aVar, AppWakeUpListener appWakeUpListener, Uri uri) {
        this.f1306c = aVar;
        this.f1304a = appWakeUpListener;
        this.f1305b = uri;
    }

    @Override // com.p037io.liquidlink.p045h.AbstractC3087a
    /* renamed from: a */
    public void mo1461a(C3584b bVar) {
        if (bVar.m1404a() == EnumC3585c.SUCCESS) {
            if (C3590c.f1496a) {
                C3590c.m1390b("decodeWakeUp success : %s", bVar.m1396d());
            }
            if (!TextUtils.isEmpty(bVar.m1398c()) && C3590c.f1496a) {
                C3590c.m1389c("decodeWakeUp warning : %s", bVar.m1398c());
            }
            try {
                AppData appData = new AppData();
                if (bVar.m1400b() == 1) {
                    appData = this.f1306c.m1552f(bVar.m1396d());
                } else {
                    C3579b d = C3579b.m1411d(bVar.m1396d());
                    appData.setChannel(d.m1416a());
                    appData.setData(d.m1414b());
                }
                if (this.f1304a != null) {
                    this.f1304a.onWakeUpFinish(appData, null);
                }
                if (appData != null && !appData.isEmpty()) {
                    this.f1306c.m1545a(this.f1305b);
                }
            } catch (JSONException e) {
                if (C3590c.f1496a) {
                    C3590c.m1388d("decodeWakeUp error : %s", e.toString());
                }
                AppWakeUpListener appWakeUpListener = this.f1304a;
                if (appWakeUpListener != null) {
                    appWakeUpListener.onWakeUpFinish(null, null);
                }
            }
        } else {
            if (C3590c.f1496a) {
                C3590c.m1388d("decodeWakeUp fail : %s", bVar.m1398c());
            }
            AppWakeUpListener appWakeUpListener2 = this.f1304a;
            if (appWakeUpListener2 != null) {
                appWakeUpListener2.onWakeUpFinish(null, new Error(bVar.m1400b(), bVar.m1398c()));
            }
        }
    }
}
