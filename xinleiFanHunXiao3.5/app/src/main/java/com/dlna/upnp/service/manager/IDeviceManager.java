package com.dlna.upnp.service.manager;

import android.content.Context;
import com.dlna.upnp.entity.IDevice;

/* loaded from: classes7.dex */
public interface IDeviceManager {
    void cleanSelectedDevice();

    void destroy();

    IDevice getSelectedDevice();

    void registerAVTransport(Context context);

    void registerRenderingControl(Context context);

    void setSelectedDevice(IDevice iDevice);
}
