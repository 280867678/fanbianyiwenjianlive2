package com.pm.liquidlink.listener;

import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;

public abstract class AppWakeUpAdapter implements AppWakeUpListener {
    public abstract void onWakeUp(AppData appData);

    public void onWakeUpFinish(AppData appData, Error error) {
        if (error == null && appData != null) {
            if (!appData.isEmpty()) {
                onWakeUp(appData);
            }
        }
    }
}
