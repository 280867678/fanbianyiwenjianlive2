package com.dlna.upnp.listener;

import android.util.Log;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.ClingDeviceList;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.service.manager.ClingManager;
import com.dlna.upnp.util.Utils;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.registry.DefaultRegistryListener;
import org.fourthline.cling.registry.Registry;

public class BrowseRegistryListener extends DefaultRegistryListener {
    private static final String TAG = "BrowseRegistryListener";
    private DeviceListChangedListener mOnDeviceListChangedListener;

    public void localDeviceAdded(Registry registry, LocalDevice localDevice) {
    }

    public void remoteDeviceDiscoveryStarted(Registry registry, RemoteDevice remoteDevice) {
        registry = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DiscoveryStarted:");
        stringBuilder.append(remoteDevice.getDisplayString());
        Log.i(registry, stringBuilder.toString());
    }

    public void remoteDeviceDiscoveryFailed(Registry registry, RemoteDevice remoteDevice, Exception exception) {
        registry = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("remoteDeviceDiscoveryFailed device: ");
        stringBuilder.append(remoteDevice.getDisplayString());
        Log.e(registry, stringBuilder.toString());
        exception.printStackTrace();
    }

    public void remoteDeviceAdded(Registry registry, RemoteDevice remoteDevice) {
        deviceAdded(remoteDevice);
    }

    public void remoteDeviceRemoved(Registry registry, RemoteDevice remoteDevice) {
        deviceRemoved(remoteDevice);
    }

    public void localDeviceRemoved(Registry registry, LocalDevice localDevice) {
        deviceRemoved(localDevice);
    }

    private void deviceAdded(Device device) {
        Log.e(TAG, "deviceAdded");
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("deviceAdded, ");
        stringBuilder.append(device.getType());
        stringBuilder.append(" ClingManager:");
        stringBuilder.append(ClingManager.DMR_DEVICE_TYPE);
        Log.e(str, stringBuilder.toString());
        IDevice clingDevice = new ClingDevice(device);
        if (device.getType().equals(ClingManager.DMR_DEVICE_TYPE) == null) {
            Log.e(TAG, "deviceAdded called, but not match");
            clingDevice.setProtocolSupport(null);
        } else {
            clingDevice.setProtocolSupport(true);
        }
        if (Utils.isNotNull(this.mOnDeviceListChangedListener) != null) {
            ClingDeviceList.getInstance().addDevice(clingDevice);
            this.mOnDeviceListChangedListener.onDeviceAdded(clingDevice);
            return;
        }
        Log.e(TAG, "deviceAdded Listener is nulll");
    }

    public void deviceRemoved(Device device) {
        Log.e(TAG, "deviceRemoved");
        if (Utils.isNotNull(this.mOnDeviceListChangedListener)) {
            device = ClingDeviceList.getInstance().getClingDevice(device);
            if (device != null) {
                ClingDeviceList.getInstance().removeDevice(device);
                this.mOnDeviceListChangedListener.onDeviceRemoved(device);
                return;
            }
            Log.e(TAG, "deviceRemoved des is nulll");
            return;
        }
        Log.e(TAG, "deviceRemoved Listener is nulll");
    }

    public void setOnDeviceListChangedListener(DeviceListChangedListener deviceListChangedListener) {
        this.mOnDeviceListChangedListener = deviceListChangedListener;
    }
}
