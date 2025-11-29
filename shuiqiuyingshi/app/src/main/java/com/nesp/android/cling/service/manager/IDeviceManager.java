package com.nesp.android.cling.service.manager;

import android.content.Context;
import com.nesp.android.cling.entity.IDevice;

/* loaded from: classes6.dex */
public interface IDeviceManager {
    void cleanSelectedDevice();

    void destroy();

    IDevice getSelectedDevice();

    void registerAVTransport(Context context);

    void registerRenderingControl(Context context);

    void setSelectedDevice(IDevice iDevice);
}
