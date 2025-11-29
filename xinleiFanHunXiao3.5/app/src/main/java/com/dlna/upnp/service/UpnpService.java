package com.dlna.upnp.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.dlna.upnp.IDeviceListener;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.listener.BrowseRegistryListener;
import com.dlna.upnp.listener.DeviceListChangedListener;
import com.dlna.upnp.service.ClingUpnpService;
import com.dlna.upnp.service.manager.ClingManager;
import com.dlna.upnp.service.manager.DeviceManager;

/* loaded from: classes7.dex */
public class UpnpService {
    private IDeviceListener deviceListener;
    private Context mContext;
    private BrowseRegistryListener mBrowseRegistryListener = new BrowseRegistryListener();
    private boolean mIsBound = false;
    private ServiceConnection mUpnpServiceConnection = new ServiceConnection() { // from class: com.dlna.upnp.service.UpnpService.2
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ClingUpnpService service = ((ClingUpnpService.LocalBinder) iBinder).getService();
            ClingManager instance = ClingManager.getInstance();
            instance.setUpnpService(service);
            instance.setDeviceManager(new DeviceManager());
            instance.getRegistry().addListener(UpnpService.this.mBrowseRegistryListener);
            instance.searchDevices();
            UpnpService.this.mIsBound = true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ClingManager.getInstance().setUpnpService(null);
            UpnpService.this.mIsBound = false;
        }
    };

    public UpnpService(Context context) {
        this.mContext = context;
    }

    public void startSearchService() {
        this.mBrowseRegistryListener.setOnDeviceListChangedListener(new DeviceListChangedListener() { // from class: com.dlna.upnp.service.UpnpService.1
            @Override // com.dlna.upnp.listener.DeviceListChangedListener
            public void onDeviceAdded(IDevice iDevice) {
                if (UpnpService.this.deviceListener != null) {
                    UpnpService.this.deviceListener.addDevice((ClingDevice) iDevice);
                }
            }

            @Override // com.dlna.upnp.listener.DeviceListChangedListener
            public void onDeviceRemoved(IDevice iDevice) {
                if (UpnpService.this.deviceListener != null) {
                    UpnpService.this.deviceListener.removeDevice((ClingDevice) iDevice);
                }
            }
        });
        bindService();
    }

    private void bindService() {
        this.mIsBound = this.mContext.bindService(new Intent(this.mContext, ClingUpnpService.class), this.mUpnpServiceConnection, 1);
    }

    public void unbindService() {
        if (this.mIsBound) {
            this.mContext.unbindService(this.mUpnpServiceConnection);
        }
    }

    public void setDeviceListener(IDeviceListener iDeviceListener) {
        this.deviceListener = iDeviceListener;
    }
}
