package com.pm.liquidlink.listener;

import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;

/* renamed from: com.pm.liquidlink.listener.AppWakeUpListener */
public interface AppWakeUpListener {
    void onWakeUpFinish(AppData appData, Error error);
}
