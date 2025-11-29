package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build.VERSION;
import com.tencent.smtt.export.external.interfaces.IX5CoreServiceWorkerController;
import com.tencent.smtt.export.external.interfaces.ServiceWorkerClient;
import com.tencent.smtt.export.external.interfaces.ServiceWorkerWebSettings;

public abstract class ServiceWorkerController {
    public static ServiceWorkerController getInstance(Context context) {
        w a = w.a();
        a.a(context);
        boolean b = a.b();
        ServiceWorkerController serviceWorkerController = null;
        if (!b) {
            return VERSION.SDK_INT >= 24 ? new k() : null;
        } else {
            final IX5CoreServiceWorkerController q = w.a().c().q();
            if (q != null) {
                serviceWorkerController = new ServiceWorkerController() {
                    public ServiceWorkerWebSettings getServiceWorkerWebSettings() {
                        return q.getServiceWorkerWebSettings();
                    }

                    public void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient) {
                        q.setServiceWorkerClient(serviceWorkerClient);
                    }
                };
            }
            return serviceWorkerController;
        }
    }

    public abstract ServiceWorkerWebSettings getServiceWorkerWebSettings();

    public abstract void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient);
}
