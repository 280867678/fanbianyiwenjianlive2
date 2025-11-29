package com.pm.liquidlink.listener;

import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;

public interface AppWakeUpListener {
    void onWakeUpFinish(AppData appData, Error error);
}
