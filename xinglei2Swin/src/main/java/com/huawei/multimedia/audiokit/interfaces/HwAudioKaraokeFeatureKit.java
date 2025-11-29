package com.huawei.multimedia.audiokit.interfaces;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.RemoteException;
import com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature;
import com.huawei.multimedia.audiokit.utils.LogUtils;
import java.io.Serializable;

public class HwAudioKaraokeFeatureKit extends AudioFeaturesKit {
    private static final String ENGINE_CLASS_NAME = "com.huawei.multimedia.audioengine.HwAudioKaraokeFeatureService";
    private static final String TAG = "HwAudioKit.HwAudioKaraokeFeatureKit";
    private ServiceConnection mConnection;
    private Context mContext;
    private DeathRecipient mDeathRecipient;
    private FeatureKitManager mFeatureKitManager;
    private IHwAudioKaraokeFeature mIHwAudioKaraokeFeatureAidl;
    private boolean mIsServiceConnected;
    private IBinder mService;

    protected HwAudioKaraokeFeatureKit(Context context) {
        this.mFeatureKitManager = null;
        this.mIsServiceConnected = false;
        this.mService = null;
        this.mConnection = new HwAudioKaraokeFeatureKit$1(this);
        this.mDeathRecipient = new HwAudioKaraokeFeatureKit$2(this);
        this.mFeatureKitManager = FeatureKitManager.getInstance();
        this.mContext = context;
    }

    private void serviceLinkToDeath(android.os.IBinder r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r2.mService = r3;
        if (r3 == 0) goto L_0x0019;
    L_0x0004:
        r0 = r2.mDeathRecipient;	 Catch:{ RemoteException -> 0x000b }
        r1 = 0;	 Catch:{ RemoteException -> 0x000b }
        r3.linkToDeath(r0, r1);	 Catch:{ RemoteException -> 0x000b }
        goto L_0x0019;
    L_0x000b:
        r3 = r2.mFeatureKitManager;
        r0 = 1002; // 0x3ea float:1.404E-42 double:4.95E-321;
        r3.onCallBack(r0);
        r3 = "HwAudioKit.HwAudioKaraokeFeatureKit";
        r0 = "serviceLinkToDeath, RemoteException";
        com.huawei.multimedia.audiokit.utils.LogUtils.error(r3, r0);
    L_0x0019:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit.serviceLinkToDeath(android.os.IBinder):void");
    }

    protected void initialize(Context context) {
        String str = TAG;
        LogUtils.info(str, "initialize");
        if (context == null) {
            LogUtils.info(str, "initialize, context is null");
        } else if (this.mFeatureKitManager.isMediaKitSupport(context)) {
            bindService(context);
        } else {
            this.mFeatureKitManager.onCallBack(2);
            LogUtils.info(str, "initialize, not install AudioEngine");
        }
    }

    private void bindService(Context context) {
        LogUtils.info(TAG, "bindService");
        FeatureKitManager featureKitManager = this.mFeatureKitManager;
        if (featureKitManager != null && !this.mIsServiceConnected) {
            featureKitManager.bindService(context, this.mConnection, ENGINE_CLASS_NAME);
        }
    }

    public void destroy() {
        LogUtils.info(TAG, "destroy, mIsServiceConnected = {}", new Boolean[]{Boolean.valueOf(this.mIsServiceConnected)});
        if (this.mIsServiceConnected) {
            this.mIsServiceConnected = false;
            this.mFeatureKitManager.unbindService(this.mContext, this.mConnection);
        }
    }

    public boolean isKaraokeFeatureSupport() {
        String str = TAG;
        LogUtils.info(str, "isKaraokeFeatureSupport");
        try {
            if (this.mIHwAudioKaraokeFeatureAidl != null && this.mIsServiceConnected) {
                return this.mIHwAudioKaraokeFeatureAidl.isKaraokeFeatureSupport();
            }
        } catch (RemoteException e) {
            LogUtils.error(str, "isFeatureSupported,RemoteException ex : {}", new String[]{e.getMessage()});
        }
        return false;
    }

    public int enableKaraokeFeature(boolean z) {
        Boolean[] boolArr = new Boolean[]{Boolean.valueOf(z)};
        String str = TAG;
        LogUtils.info(str, "enableKaraokeFeature, enable = {}", boolArr);
        try {
            if (this.mIHwAudioKaraokeFeatureAidl != null && this.mIsServiceConnected) {
                return this.mIHwAudioKaraokeFeatureAidl.enableKaraokeFeature(z);
            }
        } catch (boolean z2) {
            LogUtils.error(str, "enableKaraokeFeature,RemoteException ex : {}", new String[]{z2.getMessage()});
        }
        return true;
    }

    public int getKaraokeLatency() {
        String str = TAG;
        LogUtils.info(str, "getKaraokeLatency");
        try {
            if (this.mIHwAudioKaraokeFeatureAidl != null && this.mIsServiceConnected) {
                return this.mIHwAudioKaraokeFeatureAidl.getKaraokeLatency();
            }
        } catch (RemoteException e) {
            LogUtils.error(str, "getKaraokeLatency,RemoteException ex : {}", new String[]{e.getMessage()});
        }
        return -1;
    }

    public int setParameter(HwAudioKaraokeFeatureKit$ParameName hwAudioKaraokeFeatureKit$ParameName, int i) {
        String str = TAG;
        try {
            LogUtils.info(str, "parame.getParameName() = {}, parameValue = {}", new Serializable[]{hwAudioKaraokeFeatureKit$ParameName.getParameName(), Integer.valueOf(i)});
            if (this.mIHwAudioKaraokeFeatureAidl != null && this.mIsServiceConnected) {
                return this.mIHwAudioKaraokeFeatureAidl.setParameter(hwAudioKaraokeFeatureKit$ParameName.getParameName(), i);
            }
        } catch (HwAudioKaraokeFeatureKit$ParameName hwAudioKaraokeFeatureKit$ParameName2) {
            LogUtils.error(str, "setParameter,RemoteException ex : {}", new String[]{hwAudioKaraokeFeatureKit$ParameName2.getMessage()});
        }
        return -2;
    }

    private void serviceInit(String str) {
        try {
            if (this.mIHwAudioKaraokeFeatureAidl != null && this.mIsServiceConnected) {
                this.mIHwAudioKaraokeFeatureAidl.init(str);
            }
        } catch (String str2) {
            LogUtils.error(TAG, "isFeatureSupported,RemoteException ex : {}", new String[]{str2.getMessage()});
        }
    }
}
