package com.dlna.upnp.listener;

import com.dlna.upnp.entity.IDevice;

/* loaded from: classes7.dex */
public interface DeviceListChangedListener {
    void onDeviceAdded(IDevice iDevice);

    void onDeviceRemoved(IDevice iDevice);
}
