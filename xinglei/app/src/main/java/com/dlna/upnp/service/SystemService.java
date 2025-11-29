package com.dlna.upnp.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.dlna.upnp.Intents;
import com.dlna.upnp.entity.ClingDevice;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.service.callback.AVTransportSubscriptionCallback;
import com.dlna.upnp.service.manager.ClingManager;
import org.fourthline.cling.controlpoint.ControlPoint;

/* loaded from: classes6.dex */
public class SystemService extends Service {
    private static final String TAG = SystemService.class.getSimpleName();
    private Binder binder = new LocalBinder();
    private AVTransportSubscriptionCallback mAVTransportSubscriptionCallback;
    private int mDeviceVolume;
    private ClingDevice mSelectedDevice;

    public void subscribeMediaRender(ControlPoint controlPoint) {
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        AVTransportSubscriptionCallback aVTransportSubscriptionCallback = this.mAVTransportSubscriptionCallback;
        if (aVTransportSubscriptionCallback != null) {
            aVTransportSubscriptionCallback.run();
        }
        this.mAVTransportSubscriptionCallback.end();
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    /* loaded from: classes6.dex */
    public class LocalBinder extends Binder {
        public LocalBinder() {
        }

        public SystemService getService() {
            return SystemService.this;
        }
    }

    public IDevice getSelectedDevice() {
        return this.mSelectedDevice;
    }

    public void setSelectedDevice(IDevice iDevice, ControlPoint controlPoint) {
        if (iDevice != this.mSelectedDevice) {
            Log.i(TAG, "Change selected device.");
            this.mSelectedDevice = (ClingDevice) iDevice;
            AVTransportSubscriptionCallback aVTransportSubscriptionCallback = this.mAVTransportSubscriptionCallback;
            if (aVTransportSubscriptionCallback != null) {
                aVTransportSubscriptionCallback.end();
            }
            this.mAVTransportSubscriptionCallback = new AVTransportSubscriptionCallback(this.mSelectedDevice.getDevice().findService(ClingManager.AV_TRANSPORT_SERVICE), this);
            controlPoint.execute(this.mAVTransportSubscriptionCallback);
            sendBroadcast(new Intent(Intents.ACTION_CHANGE_DEVICE));
        }
    }

    public int getDeviceVolume() {
        return this.mDeviceVolume;
    }

    public void setDeviceVolume(int i) {
        this.mDeviceVolume = i;
    }
}
