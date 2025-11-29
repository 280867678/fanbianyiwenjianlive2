package com.nesp.android.cling.listener;

import com.nesp.android.cling.entity.IDevice;

/* loaded from: classes6.dex */
public interface DeviceListChangedListener {
    void onDeviceAdded(IDevice iDevice);

    void onDeviceRemoved(IDevice iDevice);
}
