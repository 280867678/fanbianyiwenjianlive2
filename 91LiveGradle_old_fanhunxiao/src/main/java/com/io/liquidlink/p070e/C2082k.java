package com.io.liquidlink.p070e;

import android.net.Uri;
import android.text.TextUtils;
import com.io.liquidlink.p073h.AbstractC2103a;
import com.pm.liquidlink.listener.AppWakeUpListener;
import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;
import com.pm.liquidlink.p087a.C2707b;
import com.pm.liquidlink.p088b.C2712b;
import com.pm.liquidlink.p088b.EnumC2713c;
import com.pm.liquidlink.p089c.C2718c;
import org.json.JSONException;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e.k */
public class C2082k implements AbstractC2103a {

    /* renamed from: a */
    final /* synthetic */ AppWakeUpListener f1468a;

    /* renamed from: b */
    final /* synthetic */ Uri f1469b;

    /* renamed from: c */
    final /* synthetic */ HandlerC2072a f1470c;

    C2082k(HandlerC2072a aVar, AppWakeUpListener appWakeUpListener, Uri uri) {
        this.f1470c = aVar;
        this.f1468a = appWakeUpListener;
        this.f1469b = uri;
    }

    @Override // com.p065io.liquidlink.p073h.AbstractC2103a
    /* renamed from: a */
    public void mo33430a(C2712b bVar) {
        if (bVar.mo39766a() == EnumC2713c.SUCCESS) {
            if (C2718c.f1804a) {
                C2718c.m2092b("decodeWakeUp success : %s", bVar.mo39773d());
            }
            if (!TextUtils.isEmpty(bVar.mo39771c()) && C2718c.f1804a) {
                C2718c.m2093c("decodeWakeUp warning : %s", bVar.mo39771c());
            }
            try {
                AppData appData = new AppData();
                if (bVar.mo39769b() == 1) {
                    appData = this.f1470c.m1812f(bVar.mo39773d());
                } else {
                    C2707b d = C2707b.m2066d(bVar.mo39773d());
                    appData.setChannel(d.mo39745a());
                    appData.setData(d.mo39747b());
                }
                if (this.f1468a != null) {
                    this.f1468a.onWakeUpFinish(appData, null);
                }
                if (appData != null && !appData.isEmpty()) {
                    this.f1470c.mo33434a(this.f1469b);
                }
            } catch (JSONException e) {
                if (C2718c.f1804a) {
                    C2718c.m2094d("decodeWakeUp error : %s", e.toString());
                }
                AppWakeUpListener appWakeUpListener = this.f1468a;
                if (appWakeUpListener != null) {
                    appWakeUpListener.onWakeUpFinish(null, null);
                }
            }
        } else {
            if (C2718c.f1804a) {
                C2718c.m2094d("decodeWakeUp fail : %s", bVar.mo39771c());
            }
            AppWakeUpListener appWakeUpListener2 = this.f1468a;
            if (appWakeUpListener2 != null) {
                appWakeUpListener2.onWakeUpFinish(null, new Error(bVar.mo39769b(), bVar.mo39771c()));
            }
        }
    }
}
