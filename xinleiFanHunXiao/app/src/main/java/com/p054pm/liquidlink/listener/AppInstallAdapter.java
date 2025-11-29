package com.p054pm.liquidlink.listener;

import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.model.Error;

/* renamed from: com.pm.liquidlink.listener.AppInstallAdapter */
/* loaded from: classes8.dex */
public abstract class AppInstallAdapter implements AppInstallListener {
    public abstract void onInstall(AppData appData);

    @Override // com.p054pm.liquidlink.listener.AppInstallListener
    public void onInstallFinish(AppData appData, Error error) {
        if (appData == null) {
            appData = new AppData();
        }
        onInstall(appData);
    }
}
