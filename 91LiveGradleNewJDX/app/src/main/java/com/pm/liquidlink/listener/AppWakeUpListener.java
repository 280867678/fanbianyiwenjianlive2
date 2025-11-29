package com.pm.liquidlink.listener;

import com.pm.liquidlink.model.AppData;
import com.pm.liquidlink.model.Error;

/* loaded from: classes3.dex */
public interface AppWakeUpListener {
    void onWakeUpFinish(AppData appData, Error error);
}
