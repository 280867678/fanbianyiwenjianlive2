package com.dlna.upnp.service.manager;

import com.dlna.upnp.service.ClingUpnpService;
import org.fourthline.cling.registry.Registry;

/* loaded from: classes7.dex */
public interface IClingManager extends IDLNAManager {
    Registry getRegistry();

    void setDeviceManager(IDeviceManager iDeviceManager);

    void setUpnpService(ClingUpnpService clingUpnpService);
}
