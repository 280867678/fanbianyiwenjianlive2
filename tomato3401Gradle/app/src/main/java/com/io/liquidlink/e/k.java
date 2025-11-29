package com.io.liquidlink.e;

import android.net.Uri;
import android.text.TextUtils;
import com.io.liquidlink.h.a;
import com.pm.liquidlink.b.b;
import com.pm.liquidlink.b.c;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;
import org.json.JSONException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class k implements a {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ AppWakeUpListener f537a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Uri f538b;
    final /* synthetic */ a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(a aVar, AppWakeUpListener appWakeUpListener, Uri uri) {
        this.c = aVar;
        this.f537a = appWakeUpListener;
        this.f538b = uri;
    }

    @Override // com.io.liquidlink.h.a
    public void a(b bVar) {
        if (bVar.a() == c.SUCCESS) {
            if (com.pm.liquidlink.c.c.f643a) {
                com.pm.liquidlink.c.c.b("decodeWakeUp success : %s", bVar.d());
            }
            if (!TextUtils.isEmpty(bVar.c()) && com.pm.liquidlink.c.c.f643a) {
                com.pm.liquidlink.c.c.c("decodeWakeUp warning : %s", bVar.c());
            }
            try {
                AppData appData = new AppData();
                if (bVar.b() == 1) {
                    appData = this.c.f(bVar.d());
                } else {
                    com.pm.liquidlink.a.b d = com.pm.liquidlink.a.b.d(bVar.d());
                    appData.setChannel(d.a());
                    appData.setData(d.b());
                }
                if (this.f537a != null) {
                    this.f537a.onWakeUpFinish(appData, null);
                }
                if (appData != null && !appData.isEmpty()) {
                    this.c.a(this.f538b);
                }
            } catch (JSONException e) {
                if (com.pm.liquidlink.c.c.f643a) {
                    com.pm.liquidlink.c.c.d("decodeWakeUp error : %s", e.toString());
                }
                AppWakeUpListener appWakeUpListener = this.f537a;
                if (appWakeUpListener != null) {
                    appWakeUpListener.onWakeUpFinish(null, null);
                }
            }
        } else {
            if (com.pm.liquidlink.c.c.f643a) {
                com.pm.liquidlink.c.c.d("decodeWakeUp fail : %s", bVar.c());
            }
            AppWakeUpListener appWakeUpListener2 = this.f537a;
            if (appWakeUpListener2 != null) {
                appWakeUpListener2.onWakeUpFinish(null, new Error(bVar.b(), bVar.c()));
            }
        }
    }
}
