package com.p037io.liquidlink.p042e;

import android.net.Uri;
import android.text.TextUtils;
import com.p037io.liquidlink.p045h.AbstractC3085a;
import com.p054pm.liquidlink.listener.AppWakeUpListener;
import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.model.Error;
import com.p054pm.liquidlink.p055a.C3567b;
import com.p054pm.liquidlink.p056b.C3572b;
import com.p054pm.liquidlink.p056b.EnumC3573c;
import com.p054pm.liquidlink.p057c.C3578c;
import org.json.JSONException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.k */
/* loaded from: classes7.dex */
public class C3064k implements AbstractC3085a {

    /* renamed from: a */
    final /* synthetic */ AppWakeUpListener f1304a;

    /* renamed from: b */
    final /* synthetic */ Uri f1305b;

    /* renamed from: c */
    final /* synthetic */ HandlerC3054a f1306c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3064k(HandlerC3054a aVar, AppWakeUpListener appWakeUpListener, Uri uri) {
        this.f1306c = aVar;
        this.f1304a = appWakeUpListener;
        this.f1305b = uri;
    }

    @Override // com.p037io.liquidlink.p045h.AbstractC3085a
    /* renamed from: a */
    public void mo1334a(C3572b bVar) {
        if (bVar.m1277a() == EnumC3573c.SUCCESS) {
            if (C3578c.f1495a) {
                C3578c.m1263b("decodeWakeUp success : %s", bVar.m1269d());
            }
            if (!TextUtils.isEmpty(bVar.m1271c()) && C3578c.f1495a) {
                C3578c.m1262c("decodeWakeUp warning : %s", bVar.m1271c());
            }
            try {
                AppData appData = new AppData();
                if (bVar.m1273b() == 1) {
                    appData = this.f1306c.m1425f(bVar.m1269d());
                } else {
                    C3567b d = C3567b.m1284d(bVar.m1269d());
                    appData.setChannel(d.m1289a());
                    appData.setData(d.m1287b());
                }
                if (this.f1304a != null) {
                    this.f1304a.onWakeUpFinish(appData, null);
                }
                if (appData != null && !appData.isEmpty()) {
                    this.f1306c.m1418a(this.f1305b);
                }
            } catch (JSONException e) {
                if (C3578c.f1495a) {
                    C3578c.m1261d("decodeWakeUp error : %s", e.toString());
                }
                AppWakeUpListener appWakeUpListener = this.f1304a;
                if (appWakeUpListener != null) {
                    appWakeUpListener.onWakeUpFinish(null, null);
                }
            }
        } else {
            if (C3578c.f1495a) {
                C3578c.m1261d("decodeWakeUp fail : %s", bVar.m1271c());
            }
            AppWakeUpListener appWakeUpListener2 = this.f1304a;
            if (appWakeUpListener2 != null) {
                appWakeUpListener2.onWakeUpFinish(null, new Error(bVar.m1273b(), bVar.m1271c()));
            }
        }
    }
}
