package com.dlna.upnp.service.manager;

import com.dlna.upnp.entity.IControlPoint;
import com.dlna.upnp.entity.IDevice;
import java.util.Collection;

/* loaded from: classes7.dex */
public interface IUpnpServiceManager {
    void destroy();

    IControlPoint getControlPoint();

    Collection<? extends IDevice> getDmrDevices();

    IDevice getSelectedDevice();

    void searchDevices();

    void setSelectedDevice(IDevice iDevice);
}
