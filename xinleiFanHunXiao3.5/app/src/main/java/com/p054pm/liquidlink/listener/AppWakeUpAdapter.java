package com.p054pm.liquidlink.listener;

import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.model.Error;

/* renamed from: com.pm.liquidlink.listener.AppWakeUpAdapter */
/* loaded from: classes8.dex */
public abstract class AppWakeUpAdapter implements AppWakeUpListener {
    public abstract void onWakeUp(AppData appData);

    @Override // com.p054pm.liquidlink.listener.AppWakeUpListener
    public void onWakeUpFinish(AppData appData, Error error) {
        if (error == null && appData != null && !appData.isEmpty()) {
            onWakeUp(appData);
        }
    }
}
