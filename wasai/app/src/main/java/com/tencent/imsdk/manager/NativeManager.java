package com.tencent.imsdk.manager;

import android.os.Build;
import com.tencent.imsdk.TIMBackgroundParam;
import com.tencent.imsdk.TIMLogListener;
import com.tencent.imsdk.TIMUserConfig;
import com.tencent.imsdk.common.ICallback;
import com.tencent.imsdk.log.QLog;
import com.tencent.imsdk.session.IConnectionListener;
import com.tencent.imsdk.session.IUserStatusListener;
import com.tencent.imsdk.session.NetConnectInfoCenter;
import com.tencent.imsdk.session.SessionWrapper;

/* loaded from: classes.dex */
public class NativeManager {
    private static final String TAG = "NativeManager";

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeDoBackground(TIMBackgroundParam tIMBackgroundParam, ICallback iCallback);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeDoForeground(ICallback iCallback);

    private static native void nativeEnableConsole(boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long nativeGetClockTickInHz();

    /* JADX INFO: Access modifiers changed from: protected */
    public static native String nativeGetIdentifier();

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeGetOfflinePushConfig(ICallback iCallback);

    public static native long nativeGetServerTimeDiff();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native long nativeGetTimeTick();

    /* JADX INFO: Access modifiers changed from: protected */
    public static native long nativeGetTinyid();

    /* JADX INFO: Access modifiers changed from: protected */
    public static native String nativeGetVersion();

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeInitSdk(long j, String str, String str2, String str3, String str4, String str5, int i, boolean z);

    public static native int nativeInitStorage(String str, ICallback iCallback);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeLogin(String str, String str2, ICallback iCallback);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeLogout(ICallback iCallback);

    public static native void nativeOnNetworkChanged(boolean z);

    public static native void nativeReduceUnreadNumberWhenRemoveMessage();

    private static native void nativeSetCallbackLogLevel(int i);

    public static native void nativeSetCustomVersion(String str);

    private static native void nativeSetLogLevel(int i);

    private static native void nativeSetLogListener(TIMLogListener tIMLogListener);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeSetOfflinePushConfig(int i, String str, String str2, String str3, ICallback iCallback);

    public static native void nativeSetOnlyDNSSource();

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeSetToken(int i, int i2, String str, ICallback iCallback);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeSetUserConfig(TIMUserConfig tIMUserConfig);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nativeUnInitSdk();

    public static void onNetworkStatusChanged(int i, int i2, String str) {
        String str2 = TAG;
        QLog.m5692i(str2, "onNetworkStatusChanged Enter; type:" + i + " code:" + i2 + " errMsg:" + str);
        IConnectionListener connectionListener = SessionWrapper.getInstance().getConnectionListener();
        if (connectionListener == null) {
            QLog.m5690w(TAG, "onNetworkStatusChanged IConnectionListener == null");
            return;
        }
        switch (i) {
            case 1:
                connectionListener.onConnected();
                return;
            case 2:
                connectionListener.onConnecting();
                return;
            case 3:
                connectionListener.onDisconnected(i2, str);
                return;
            case 4:
                connectionListener.onConnectFailed(i2, str);
                return;
            default:
                String str3 = TAG;
                QLog.m5693e(str3, "onNetworkStatusChanged, unknown type: " + i);
                return;
        }
    }

    public static void onForceOffline() {
        QLog.m5692i(TAG, "onForceOffline Enter");
        BaseManager.getInstance().setLoginStatus(3);
        IUserStatusListener userStatusListener = SessionWrapper.getInstance().getUserStatusListener();
        if (userStatusListener == null) {
            QLog.m5690w(TAG, "onForceOffline IUserStatusListener == null");
        } else {
            userStatusListener.onForceOffline();
        }
    }

    public static void onUserSigExpired() {
        QLog.m5692i(TAG, "onUserSigExpired Enter");
        BaseManager.getInstance().setLoginStatus(3);
        IUserStatusListener userStatusListener = SessionWrapper.getInstance().getUserStatusListener();
        if (userStatusListener == null) {
            QLog.m5690w(TAG, "onUserSigExpired IUserStatusListener == null");
        } else {
            userStatusListener.onUserSigExpired();
        }
    }

    public static int getNetType() {
        return NetConnectInfoCenter.getInstance().getNetworkType();
    }

    public static String getNetID() {
        return NetConnectInfoCenter.getInstance().getNetID();
    }

    private static String getDevType() {
        return Build.BRAND + "(" + Build.MODEL + ")";
    }

    private static String getDevSysVersion() {
        return Build.VERSION.RELEASE;
    }

    private static float getAppMemoryUsage() {
        return IMSystemUtil.getAppMemory();
    }

    private static float getSysCpuUsage() {
        return IMSystemUtil.getSysCpuUsage();
    }

    private static float getAppCpuUsage() {
        return IMSystemUtil.getAppCpuUsage();
    }

    public static void initNativeLog(int i, int i2, boolean z, TIMLogListener tIMLogListener) {
        nativeSetLogLevel(i);
        nativeSetCallbackLogLevel(i2);
        nativeEnableConsole(z);
        if (tIMLogListener != null) {
            nativeSetLogListener(tIMLogListener);
        }
    }
}
