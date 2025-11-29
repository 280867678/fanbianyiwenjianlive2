package com.dlna.upnp.service;

import org.fourthline.cling.UpnpService;
import org.fourthline.cling.UpnpServiceConfiguration;
import org.fourthline.cling.android.AndroidUpnpServiceImpl.Binder;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.registry.Registry;

public class ClingUpnpService$LocalBinder extends Binder {
    final /* synthetic */ ClingUpnpService this$0;

    public ClingUpnpService$LocalBinder(ClingUpnpService clingUpnpService) {
        this.this$0 = clingUpnpService;
        super(clingUpnpService);
    }

    public /* bridge */ /* synthetic */ UpnpService get() {
        return super.get();
    }

    public /* bridge */ /* synthetic */ UpnpServiceConfiguration getConfiguration() {
        return super.getConfiguration();
    }

    public /* bridge */ /* synthetic */ ControlPoint getControlPoint() {
        return super.getControlPoint();
    }

    public /* bridge */ /* synthetic */ Registry getRegistry() {
        return super.getRegistry();
    }

    public ClingUpnpService getService() {
        return this.this$0;
    }
}
