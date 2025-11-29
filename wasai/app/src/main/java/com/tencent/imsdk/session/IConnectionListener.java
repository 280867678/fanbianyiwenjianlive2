package com.tencent.imsdk.session;

/* loaded from: classes.dex */
public interface IConnectionListener {
    void onConnectFailed(int i, String str);

    void onConnected();

    void onConnecting();

    void onDisconnected(int i, String str);

    void onWifiNeedAuth(String str);
}
