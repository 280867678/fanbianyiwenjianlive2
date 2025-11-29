package com.p054pm.liquidlink.listener;

import com.p054pm.liquidlink.model.AppData;
import com.p054pm.liquidlink.model.Error;

/* renamed from: com.pm.liquidlink.listener.AppInstallListener */
/* loaded from: classes8.dex */
public interface AppInstallListener {
    void onInstallFinish(AppData appData, Error error);
}
