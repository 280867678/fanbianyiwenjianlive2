package com.nesp.android.cling.entity;

import org.fourthline.cling.model.meta.Device;

/* loaded from: classes6.dex */
public class ClingDevice implements IDevice<Device> {
    private boolean isSelected;
    private Device mDevice;

    public ClingDevice(Device device) {
        this.mDevice = device;
    }

    @Override // com.nesp.android.cling.entity.IDevice
    public Device getDevice() {
        return this.mDevice;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }
}
