package com.nesp.android.cling.entity;

import com.nesp.android.cling.util.Utils;
import java.util.ArrayList;
import java.util.Collection;
import org.fourthline.cling.model.meta.Device;

/* loaded from: classes6.dex */
public class ClingDeviceList {
    private static ClingDeviceList INSTANCE;
    private Collection<ClingDevice> mClingDeviceList = new ArrayList();

    private ClingDeviceList() {
    }

    public static ClingDeviceList getInstance() {
        if (Utils.isNull(INSTANCE)) {
            INSTANCE = new ClingDeviceList();
        }
        return INSTANCE;
    }

    public void removeDevice(ClingDevice clingDevice) {
        if (this.mClingDeviceList == null) {
            this.mClingDeviceList = new ArrayList();
        }
        this.mClingDeviceList.remove(clingDevice);
    }

    public void addDevice(ClingDevice clingDevice) {
        if (this.mClingDeviceList == null) {
            this.mClingDeviceList = new ArrayList();
        }
        this.mClingDeviceList.add(clingDevice);
    }

    public ClingDevice getClingDevice(Device device) {
        if (this.mClingDeviceList == null) {
            this.mClingDeviceList = new ArrayList();
        }
        for (ClingDevice clingDevice : this.mClingDeviceList) {
            Device device2 = clingDevice.getDevice();
            if (device2 != null && device2.equals(device)) {
                return clingDevice;
            }
        }
        return null;
    }

    public boolean contain(Device device) {
        for (ClingDevice clingDevice : this.mClingDeviceList) {
            Device device2 = clingDevice.getDevice();
            if (device2 != null && device2.equals(device)) {
                return true;
            }
        }
        return false;
    }

    public Collection<ClingDevice> getClingDeviceList() {
        return this.mClingDeviceList;
    }

    public void setClingDeviceList(Collection<ClingDevice> collection) {
        this.mClingDeviceList = collection;
    }

    public void destroy() {
        this.mClingDeviceList = null;
        INSTANCE = null;
    }
}
