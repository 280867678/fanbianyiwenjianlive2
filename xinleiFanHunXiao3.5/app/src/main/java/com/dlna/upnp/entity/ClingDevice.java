package com.dlna.upnp.entity;

import org.fourthline.cling.model.meta.Device;

/* loaded from: classes7.dex */
public class ClingDevice implements IDevice<Device> {
    private boolean isProtocolSupport;
    private boolean isSelected;
    private Device mDevice;

    public ClingDevice(Device device) {
        this.mDevice = device;
    }

    @Override // com.dlna.upnp.entity.IDevice
    public Device getDevice() {
        return this.mDevice;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public boolean isProtocolSupport() {
        return this.isProtocolSupport;
    }

    public void setProtocolSupport(boolean z) {
        this.isProtocolSupport = z;
    }
}
