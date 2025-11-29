package com.nesp.android.cling.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.nesp.android.cling.Intents;
import com.nesp.android.cling.entity.ClingDevice;
import com.nesp.android.cling.entity.IDevice;
import com.nesp.android.cling.service.callback.AVTransportSubscriptionCallback;
import com.nesp.android.cling.service.manager.ClingManager;
import org.fourthline.cling.controlpoint.ControlPoint;

/* loaded from: classes6.dex */
public class SystemService extends Service {
    private static final String TAG = "SystemService";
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
        if (iDevice == this.mSelectedDevice) {
            return;
        }
        Log.i(TAG, "Change selected device.");
        this.mSelectedDevice = (ClingDevice) iDevice;
        AVTransportSubscriptionCallback aVTransportSubscriptionCallback = this.mAVTransportSubscriptionCallback;
        if (aVTransportSubscriptionCallback != null) {
            aVTransportSubscriptionCallback.end();
        }
        AVTransportSubscriptionCallback aVTransportSubscriptionCallback2 = new AVTransportSubscriptionCallback(this.mSelectedDevice.getDevice().findService(ClingManager.AV_TRANSPORT_SERVICE), this);
        this.mAVTransportSubscriptionCallback = aVTransportSubscriptionCallback2;
        controlPoint.execute(aVTransportSubscriptionCallback2);
        sendBroadcast(new Intent(Intents.ACTION_CHANGE_DEVICE));
    }

    public int getDeviceVolume() {
        return this.mDeviceVolume;
    }

    public void setDeviceVolume(int i) {
        this.mDeviceVolume = i;
    }
}
