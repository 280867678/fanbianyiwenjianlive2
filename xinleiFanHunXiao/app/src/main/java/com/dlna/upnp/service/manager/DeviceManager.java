package com.dlna.upnp.service.manager;

import android.content.Context;
import android.util.Log;
import com.dlna.upnp.Config;
import com.dlna.upnp.control.SubscriptionControl;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.ClingDeviceList;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.util.Utils;
import java.util.Collection;

/* loaded from: classes6.dex */
public class DeviceManager implements IDeviceManager {
    private static final String TAG = "DeviceManager";
    private ClingDevice mSelectedDevice;
    private SubscriptionControl mSubscriptionControl = new SubscriptionControl();

    @Override // com.dlna.upnp.service.manager.IDeviceManager
    public IDevice getSelectedDevice() {
        return this.mSelectedDevice;
    }

    @Override // com.dlna.upnp.service.manager.IDeviceManager
    public void setSelectedDevice(IDevice iDevice) {
        Log.i(TAG, "Change selected device.");
        this.mSelectedDevice = (ClingDevice) iDevice;
        Collection<ClingDevice> clingDeviceList = ClingDeviceList.getInstance().getClingDeviceList();
        if (Utils.isNotNull(clingDeviceList)) {
            for (ClingDevice clingDevice : clingDeviceList) {
                ClingDevice clingDevice2 = this.mSelectedDevice;
                if (!(clingDevice2 == null || clingDevice2.getDevice() == null || this.mSelectedDevice.getDevice().getDetails() == null || this.mSelectedDevice.getDevice().getDetails().getBaseURL() == null || clingDevice == null || clingDevice.getDevice() == null || clingDevice.getDevice().getDetails() == null || clingDevice.getDevice().getDetails().getBaseURL() == null)) {
                    if (this.mSelectedDevice.getDevice().getDetails().getBaseURL().equals(clingDevice.getDevice().getDetails().getBaseURL())) {
                        clingDevice.setSelected(true);
                    } else {
                        clingDevice.setSelected(false);
                    }
                }
            }
        }
        this.mSelectedDevice.setSelected(true);
        Config.getInstance().setHasRelTimePosCallback(false);
    }

    @Override // com.dlna.upnp.service.manager.IDeviceManager
    public void cleanSelectedDevice() {
        if (!Utils.isNull(this.mSelectedDevice)) {
            Collection<ClingDevice> clingDeviceList = ClingDeviceList.getInstance().getClingDeviceList();
            if (Utils.isNotNull(clingDeviceList)) {
                for (ClingDevice clingDevice : clingDeviceList) {
                    clingDevice.setSelected(false);
                }
            }
            this.mSelectedDevice.setSelected(false);
        }
    }

    @Override // com.dlna.upnp.service.manager.IDeviceManager
    public void registerAVTransport(Context context) {
        if (!Utils.isNull(this.mSelectedDevice)) {
            this.mSubscriptionControl.registerAVTransport(this.mSelectedDevice, context);
        }
    }

    @Override // com.dlna.upnp.service.manager.IDeviceManager
    public void registerRenderingControl(Context context) {
        if (!Utils.isNull(this.mSelectedDevice)) {
            this.mSubscriptionControl.registerRenderingControl(this.mSelectedDevice, context);
        }
    }

    @Override // com.dlna.upnp.service.manager.IDeviceManager
    public void destroy() {
        if (Utils.isNotNull(this.mSubscriptionControl)) {
            this.mSubscriptionControl.destroy();
        }
    }
}
