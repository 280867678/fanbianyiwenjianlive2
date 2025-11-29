package com.dlna.upnp.service.manager;

import android.content.Context;
import com.dlna.upnp.entity.IControlPoint;
import com.dlna.upnp.entity.IDevice;
import java.util.Collection;

/* loaded from: classes7.dex */
public interface IDLNAManager {
    void cleanSelectedDevice();

    void destroy();

    IControlPoint getControlPoint();

    Collection<? extends IDevice> getDmrDevices();

    IDevice getSelectedDevice();

    void registerAVTransport(Context context);

    void registerRenderingControl(Context context);

    void searchDevices();

    void setSelectedDevice(IDevice iDevice);
}
