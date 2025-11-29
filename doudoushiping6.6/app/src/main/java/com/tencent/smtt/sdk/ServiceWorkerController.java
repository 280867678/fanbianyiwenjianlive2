package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import com.tencent.smtt.export.external.interfaces.IX5CoreServiceWorkerController;
import com.tencent.smtt.export.external.interfaces.ServiceWorkerClient;
import com.tencent.smtt.export.external.interfaces.ServiceWorkerWebSettings;

/* loaded from: classes5.dex */
public abstract class ServiceWorkerController {
    public static ServiceWorkerController getInstance(Context context) {
        C13253w a = C13253w.m26727a();
        a.m26726a(context);
        if (a.m26724b()) {
            final IX5CoreServiceWorkerController q = C13253w.m26727a().m26722c().m26662q();
            if (q != null) {
                return new ServiceWorkerController() { // from class: com.tencent.smtt.sdk.ServiceWorkerController.1
                    @Override // com.tencent.smtt.sdk.ServiceWorkerController
                    public ServiceWorkerWebSettings getServiceWorkerWebSettings() {
                        return IX5CoreServiceWorkerController.this.getServiceWorkerWebSettings();
                    }

                    @Override // com.tencent.smtt.sdk.ServiceWorkerController
                    public void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient) {
                        IX5CoreServiceWorkerController.this.setServiceWorkerClient(serviceWorkerClient);
                    }
                };
            }
            return null;
        } else if (Build.VERSION.SDK_INT >= 24) {
            return new C13210k();
        } else {
            return null;
        }
    }

    public abstract ServiceWorkerWebSettings getServiceWorkerWebSettings();

    public abstract void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient);
}
