package com.dlna.upnp.entity;

import androidx.annotation.Nullable;
import com.dlna.upnp.util.Utils;
import java.util.ArrayList;
import java.util.Collection;
import org.fourthline.cling.model.meta.Device;

/* loaded from: classes7.dex */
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
        this.mClingDeviceList.remove(clingDevice);
    }

    public void addDevice(ClingDevice clingDevice) {
        this.mClingDeviceList.add(clingDevice);
    }

    @Nullable
    public ClingDevice getClingDevice(Device device) {
        try {
            for (ClingDevice clingDevice : this.mClingDeviceList) {
                Device device2 = clingDevice.getDevice();
                if (device2 != null && device2.equals(device)) {
                    return clingDevice;
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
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

    @Nullable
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
