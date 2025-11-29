package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import com.tencent.smtt.export.external.interfaces.IX5CoreServiceWorkerController;
import com.tencent.smtt.export.external.interfaces.ServiceWorkerClient;
import com.tencent.smtt.export.external.interfaces.ServiceWorkerWebSettings;

/* loaded from: classes9.dex */
public abstract class ServiceWorkerController {
    public static ServiceWorkerController getInstance(Context context) {
        C8615w a = C8615w.m526a();
        a.m525a(context);
        if (a.m523b()) {
            final IX5CoreServiceWorkerController q = C8615w.m526a().m521c().m461q();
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
            return new C8572k();
        } else {
            return null;
        }
    }

    public abstract ServiceWorkerWebSettings getServiceWorkerWebSettings();

    public abstract void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient);
}
