package com.pm.liquidlink.listener;

import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;

/* renamed from: com.pm.liquidlink.listener.AppInstallListener */
public interface AppInstallListener {
    void onInstallFinish(AppData appData, Error error);
}
