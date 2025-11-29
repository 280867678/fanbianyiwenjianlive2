package com.tencent.imsdk;

/* loaded from: classes.dex */
public interface TIMConnListener {
    void onConnected();

    void onDisconnected(int i, String str);

    void onWifiNeedAuth(String str);
}
