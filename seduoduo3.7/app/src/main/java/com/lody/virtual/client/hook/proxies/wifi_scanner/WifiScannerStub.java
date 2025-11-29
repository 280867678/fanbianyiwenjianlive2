package com.lody.virtual.client.hook.proxies.wifi_scanner;

import com.lody.virtual.client.hook.base.BinderInvocationProxy;

/* loaded from: classes2.dex */
public class WifiScannerStub extends BinderInvocationProxy {
    public WifiScannerStub() {
        super(new GhostWifiScannerImpl(), "wifiscanner");
    }
}
