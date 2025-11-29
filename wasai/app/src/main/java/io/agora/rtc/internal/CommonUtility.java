package io.agora.rtc.internal;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.tencent.imsdk.TIMImageElem;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import io.agora.rtc.internal.RtcEngineMessage;
import io.agora.rtc.utils.CameraUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class CommonUtility {
    private static final String PREFIX_URI = "content://";
    private static final String TAG = "CommonUtility";
    private static final int VIDEO_SOURCE_TYPE_CUSTOMIZED = 2;
    private static final int VIDEO_SOURCE_TYPE_DEFAULT = 1;
    private static final int VIDEO_SOURCE_TYPE_EXTERNAL_DEPRECATED = 3;
    private static final int VIDEO_SOURCE_TYPE_NULL = 0;
    private static WeakReference<Application> mApplication;
    private volatile boolean mAccessible;
    private long mBridgeHandle;
    private WeakReference<Context> mContext;
    private AgoraPhoneStateListener mPhoneStateListener;
    private ConnectionChangeBroadcastReceiver mConnectionBroadcastReceiver = null;
    private BroadcastReceiver mOrientationObserver = null;
    private PowerConnectionReceiver mPowerConnectionReceiver = null;
    private int mMobileType = -1;
    private int batteryPercentage = TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN;
    private int mOrientation = -1;
    private boolean mLocalVideoEnabled = false;
    private int mVideoSourceType = 1;
    private OrientationEventListener mOrientationListener = null;

    /* loaded from: classes2.dex */
    public static class MobileType {
        public static final int Cdma = 1;
        public static final int Gsm = 0;
        public static final int Lte = 3;
        public static final int Unknown = -1;
        public static final int Wcdma = 2;
    }

    private static String getAndroidID(Context context) {
        return "";
    }

    private native void nativeAudioRoutingPhoneChanged(long j, boolean z, int i, int i2);

    private native int nativeNotifyGravityOriChange(long j, int i);

    private native int nativeNotifyNetworkChange(long j, byte[] bArr);

    private native int nativeNotifyOrientationChange(long j, int i);

    public CommonUtility(Context context, long j) {
        this.mAccessible = false;
        this.mPhoneStateListener = null;
        this.mBridgeHandle = 0L;
        this.mContext = new WeakReference<>(context);
        this.mBridgeHandle = j;
        try {
            this.mPhoneStateListener = new AgoraPhoneStateListener();
            ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 288);
        } catch (Exception e) {
            Logging.m114e(TAG, "Unable to create PhoneStateListener, ", e);
        }
        monitorConnectionEvent(true);
        monitorPowerChange(true);
        monitorOrientationChange(context, true);
        this.mAccessible = true;
        Logging.m112i(TAG, "[init] done!");
    }

    public void destroy() {
        this.mAccessible = false;
        Context context = this.mContext.get();
        if (!(this.mPhoneStateListener == null || context == null)) {
            ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 0);
            this.mPhoneStateListener = null;
        }
        monitorConnectionEvent(false);
        monitorPowerChange(false);
        monitorOrientationChange(context, false);
        this.mContext.clear();
        Logging.m112i(TAG, "[destroy] done!");
    }

    public int getNetworkType() {
        Context context = this.mContext.get();
        if (context == null || !this.mAccessible || !checkAccessNetworkState(context)) {
            return -1;
        }
        return Connectivity.getNetworkType(context);
    }

    public byte[] getNetworkInfo() {
        RtcEngineMessage.MediaNetworkInfo doGetNetworkInfo;
        Context context = this.mContext.get();
        if (context == null || !this.mAccessible || (doGetNetworkInfo = doGetNetworkInfo(context)) == null) {
            return null;
        }
        return doGetNetworkInfo.marshall();
    }

    public int getBatteryLifePercent() {
        return (this.mContext.get() == null || !this.mAccessible) ? TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN : this.batteryPercentage;
    }

    public void onPhoneStateChanged(boolean z, int i, int i2) {
        if (this.mBridgeHandle != 0 && this.mAccessible) {
            nativeAudioRoutingPhoneChanged(this.mBridgeHandle, z, i, i2);
        }
    }

    public void monitorConnectionEvent(boolean z) {
        if (!z) {
            try {
                Context context = this.mContext.get();
                if (!(context == null || this.mConnectionBroadcastReceiver == null)) {
                    context.unregisterReceiver(this.mConnectionBroadcastReceiver);
                }
            } catch (IllegalArgumentException unused) {
            }
            this.mConnectionBroadcastReceiver = null;
        } else if (this.mConnectionBroadcastReceiver == null) {
            try {
                this.mConnectionBroadcastReceiver = new ConnectionChangeBroadcastReceiver(this);
                Context context2 = this.mContext.get();
                if (context2 != null && this.mConnectionBroadcastReceiver != null) {
                    context2.registerReceiver(this.mConnectionBroadcastReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            } catch (Exception e) {
                Logging.m114e(TAG, "Unable to create ConnectionChangeBroadcastReceiver, ", e);
            }
        }
    }

    public void monitorPowerChange(boolean z) {
        if (!z) {
            try {
                Context context = this.mContext.get();
                if (!(context == null || this.mPowerConnectionReceiver == null)) {
                    context.unregisterReceiver(this.mPowerConnectionReceiver);
                }
            } catch (IllegalArgumentException unused) {
            }
            this.mPowerConnectionReceiver = null;
        } else if (this.mPowerConnectionReceiver == null) {
            try {
                this.mPowerConnectionReceiver = new PowerConnectionReceiver(this);
                Context context2 = this.mContext.get();
                if (context2 != null && this.mPowerConnectionReceiver != null) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                    context2.registerReceiver(this.mPowerConnectionReceiver, intentFilter);
                }
            } catch (Exception e) {
                Logging.m114e(TAG, "Unable to create PowerConnectionReceiver, ", e);
            }
        }
    }

    public void notifyNetworkChange() {
        byte[] networkInfo;
        if (this.mContext.get() != null && this.mAccessible && (networkInfo = getNetworkInfo()) != null && this.mAccessible) {
            nativeNotifyNetworkChange(this.mBridgeHandle, networkInfo);
        }
    }

    public void onPowerChange(int i) {
        if (this.mContext.get() != null && this.mAccessible) {
            this.batteryPercentage = i;
        }
    }

    public int getFrontCameraIndex(Context context) {
        return DeviceUtils.selectFrontCamera(context);
    }

    public int getNumberOfCameras(Context context) {
        return DeviceUtils.getNumberOfCameras(context);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:2|47|3|(1:5)(2:6|(1:8))|9|(2:11|(12:51|13|14|49|19|(1:21)|22|24|(1:26)|27|(2:29|(1:39))(2:40|(1:45))|46))|16|49|19|(0)|22|24|(0)|27|(0)(0)|46|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
        io.agora.rtc.internal.Logging.m115e(io.agora.rtc.internal.CommonUtility.TAG, "get manufacturer info fail.");
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063 A[Catch: Exception -> 0x007c, TryCatch #1 {Exception -> 0x007c, blocks: (B:19:0x0055, B:21:0x0063, B:22:0x0065), top: B:49:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int isSimulator() {
        /*
            r9 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = ""
            r2 = 28
            r3 = 0
            r4 = 1
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x004d
            r6 = 26
            if (r5 >= r6) goto L_0x0011
            java.lang.String r0 = android.os.Build.SERIAL     // Catch: Exception -> 0x004d
            goto L_0x0019
        L_0x0011:
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x004d
            if (r5 > r2) goto L_0x0019
            java.lang.String r0 = android.os.Build.getSerial()     // Catch: Exception -> 0x004d
        L_0x0019:
            java.lang.String r5 = r0.toLowerCase()     // Catch: Exception -> 0x004d
            java.lang.String r7 = "unknown"
            boolean r5 = r5.equals(r7)     // Catch: Exception -> 0x004d
            if (r5 == 0) goto L_0x004b
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: Exception -> 0x004d
            if (r5 >= r6) goto L_0x004b
            java.lang.String r5 = io.agora.rtc.internal.CommonUtility.TAG     // Catch: Exception -> 0x0049
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x0049
            r6.<init>()     // Catch: Exception -> 0x0049
            java.lang.String r7 = "serial = "
            r6.append(r7)     // Catch: Exception -> 0x0049
            r6.append(r0)     // Catch: Exception -> 0x0049
            java.lang.String r7 = ", suspectCount = "
            r6.append(r7)     // Catch: Exception -> 0x0049
            r6.append(r4)     // Catch: Exception -> 0x0049
            java.lang.String r6 = r6.toString()     // Catch: Exception -> 0x0049
            io.agora.rtc.internal.Logging.m112i(r5, r6)     // Catch: Exception -> 0x0049
            r5 = 1
            goto L_0x0055
        L_0x0049:
            r5 = 1
            goto L_0x004e
        L_0x004b:
            r5 = 0
            goto L_0x0055
        L_0x004d:
            r5 = 0
        L_0x004e:
            java.lang.String r6 = io.agora.rtc.internal.CommonUtility.TAG
            java.lang.String r7 = "get serial info fail."
            io.agora.rtc.internal.Logging.m115e(r6, r7)
        L_0x0055:
            java.lang.String r1 = android.os.Build.MANUFACTURER     // Catch: Exception -> 0x007c
            java.lang.String r6 = r1.toLowerCase()     // Catch: Exception -> 0x007c
            java.lang.String r7 = "netease"
            boolean r6 = r6.contains(r7)     // Catch: Exception -> 0x007c
            if (r6 == 0) goto L_0x0065
            int r5 = r5 + 1
        L_0x0065:
            java.lang.String r6 = io.agora.rtc.internal.CommonUtility.TAG     // Catch: Exception -> 0x007c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: Exception -> 0x007c
            r7.<init>()     // Catch: Exception -> 0x007c
            java.lang.String r8 = "manufacturer = "
            r7.append(r8)     // Catch: Exception -> 0x007c
            r7.append(r1)     // Catch: Exception -> 0x007c
            java.lang.String r7 = r7.toString()     // Catch: Exception -> 0x007c
            io.agora.rtc.internal.Logging.m112i(r6, r7)     // Catch: Exception -> 0x007c
            goto L_0x0083
        L_0x007c:
            java.lang.String r6 = io.agora.rtc.internal.CommonUtility.TAG
            java.lang.String r7 = "get manufacturer info fail."
            io.agora.rtc.internal.Logging.m115e(r6, r7)
        L_0x0083:
            boolean r6 = r9.isSimulatorProperty()
            if (r6 == 0) goto L_0x008b
            int r5 = r5 + 1
        L_0x008b:
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 <= r2) goto L_0x00bb
            java.lang.String r0 = "nokia"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L_0x00ac
            java.lang.String r0 = "Nokia_N1"
            java.lang.String r2 = android.os.Build.DEVICE
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 != 0) goto L_0x00ab
            java.lang.String r0 = "N1"
            java.lang.String r2 = android.os.Build.MODEL
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x00ac
        L_0x00ab:
            return r3
        L_0x00ac:
            if (r5 <= 0) goto L_0x00d6
            java.lang.String r0 = r1.toLowerCase()
            java.lang.String r1 = "welldo"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L_0x00d6
            return r4
        L_0x00bb:
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r2 = "unknown"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00c9
            if (r5 <= 0) goto L_0x00d6
        L_0x00c9:
            java.lang.String r0 = r1.toLowerCase()
            java.lang.String r1 = "welldo"
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L_0x00d6
            return r4
        L_0x00d6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.isSimulator():int");
    }

    public int getAndroidVersion() {
        return Build.VERSION.SDK_INT;
    }

    public int isSpeakerphoneEnabled(Context context) {
        if (context == null) {
            return 0;
        }
        return getAudioManager(context).isSpeakerphoneOn() ? 1 : 0;
    }

    public static boolean canGetDefaultContext() {
        return Looper.myLooper() == Looper.getMainLooper() || Build.VERSION.SDK_INT >= 18;
    }

    public static String getAppPrivateStorageDir(Context context) {
        File externalFilesDir;
        if (!"mounted".equals(Environment.getExternalStorageState()) || (externalFilesDir = context.getExternalFilesDir(null)) == null) {
            return context.getFilesDir().getAbsolutePath();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static byte[] getContextInfo(Context context) {
        if (context == null) {
            return null;
        }
        RtcEngineMessage.PAndroidContextInfo pAndroidContextInfo = new RtcEngineMessage.PAndroidContextInfo();
        pAndroidContextInfo.device = DeviceUtils.buildDeviceId();
        pAndroidContextInfo.deviceInfo = DeviceUtils.getDeviceInfo();
        pAndroidContextInfo.systemInfo = DeviceUtils.getSystemInfo();
        pAndroidContextInfo.configDir = getAppPrivateStorageDir(context);
        pAndroidContextInfo.dataDir = context.getCacheDir().getAbsolutePath();
        pAndroidContextInfo.pluginDir = context.getApplicationInfo().nativeLibraryDir;
        pAndroidContextInfo.androidID = "";
        if (TextUtils.isEmpty(pAndroidContextInfo.device)) {
            pAndroidContextInfo.device = "";
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.deviceInfo)) {
            pAndroidContextInfo.deviceInfo = "";
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.systemInfo)) {
            pAndroidContextInfo.systemInfo = "";
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.configDir)) {
            pAndroidContextInfo.configDir = "";
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.dataDir)) {
            pAndroidContextInfo.dataDir = "";
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.pluginDir)) {
            pAndroidContextInfo.pluginDir = "";
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.androidID)) {
            pAndroidContextInfo.androidID = "";
        }
        return pAndroidContextInfo.marshall();
    }

    public static String[] getLocalHostList() {
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            ArrayList<String> arrayList = new ArrayList();
            for (NetworkInterface networkInterface : list) {
                if (!networkInterface.getName().startsWith("usb")) {
                    for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                        String inetAddressToIpAddress = inetAddressToIpAddress(inetAddress);
                        if (inetAddressToIpAddress != null) {
                            arrayList.add(inetAddressToIpAddress);
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            String[] strArr = new String[arrayList.size()];
            int i = 0;
            for (String str : arrayList) {
                strArr[i] = str;
                i++;
            }
            return strArr;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getLocalHost() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (!networkInterface.getName().startsWith("usb")) {
                    for (InetAddress inetAddress : Collections.list(networkInterface.getInetAddresses())) {
                        String inetAddressToIpAddress = inetAddressToIpAddress(inetAddress);
                        if (!(inetAddressToIpAddress == null || inetAddressToIpAddress.isEmpty())) {
                            return inetAddressToIpAddress;
                        }
                    }
                    continue;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getRandomUUID() {
        return UUID.randomUUID().toString().replace("-", "").toUpperCase();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:2|51|3|(2:5|(8:7|10|57|11|(1:17)|19|(11:21|(1:23)(2:24|(1:26))|53|27|(1:33)|55|35|(1:39)|49|41|(1:45))|(1:48)(1:59)))|8|10|57|11|(2:13|15)|17|19|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0086, code lost:
        io.agora.rtc.internal.Logging.m115e(io.agora.rtc.internal.CommonUtility.TAG, "get property arch fail.");
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0169 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean isSimulatorProperty() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.isSimulatorProperty():boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewOrientation() {
        if (this.mContext.get() == null || !this.mAccessible) {
            Logging.m115e(TAG, "[updateViewOrientation] mContext is null or mAccessible is false!");
            return;
        }
        Display defaultDisplay = ((WindowManager) this.mContext.get().getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            Logging.m115e(TAG, "[updateViewOrientation] display is null!");
            return;
        }
        int rotation = defaultDisplay.getRotation();
        if (rotation != this.mOrientation) {
            switch (rotation) {
                case 0:
                    this.mOrientation = 0;
                    nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
                    return;
                case 1:
                    this.mOrientation = 1;
                    nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
                    return;
                case 2:
                    this.mOrientation = 2;
                    nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
                    return;
                case 3:
                    this.mOrientation = 3;
                    nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkOrientation(int i) {
        if (i != -1 && this.mAccessible) {
            if (i > 340 || i < 20 || ((i > 70 && i < 110) || ((i > 160 && i < 200) || (i > 250 && i < 290)))) {
                updateViewOrientation();
            }
            if (i > 340 || i < 20) {
                nativeNotifyGravityOriChange(this.mBridgeHandle, im_common.WPA_QZONE);
            } else if (i > 70 && i < 110) {
                nativeNotifyGravityOriChange(this.mBridgeHandle, 180);
            } else if (i > 160 && i < 200) {
                nativeNotifyGravityOriChange(this.mBridgeHandle, 90);
            } else if (i > 250 && i < 290) {
                nativeNotifyGravityOriChange(this.mBridgeHandle, 0);
            }
        }
    }

    private void monitorOrientationChange(Context context, boolean z) {
        if (z) {
            enableOrientationListener(context);
            regiseterBroadcaster(context);
            return;
        }
        disableOrientationListener();
        unregisterBroadcaster(context);
    }

    private void enableOrientationListener(Context context) {
        try {
            if (this.mOrientationListener == null) {
                this.mOrientationListener = new OrientationEventListener(context, 2) { // from class: io.agora.rtc.internal.CommonUtility.1
                    @Override // android.view.OrientationEventListener
                    public void onOrientationChanged(int i) {
                        if (i != -1) {
                            CommonUtility.this.checkOrientation(i);
                        }
                    }
                };
            }
            this.mOrientationListener.enable();
            Logging.m112i(TAG, "[enableOrientationListener] done!");
        } catch (Exception e) {
            Logging.m114e(TAG, "Unable to create OrientationEventListener, ", e);
        }
    }

    private void disableOrientationListener() {
        OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.mOrientationListener = null;
            Logging.m112i(TAG, "[disableOrientationListener] done!");
            return;
        }
        Logging.m115e(TAG, "[disableOrientationListener] mOrientationListener is null!");
    }

    private void regiseterBroadcaster(Context context) {
        if (context != null) {
            this.mOrientationObserver = new BroadcastReceiver() { // from class: io.agora.rtc.internal.CommonUtility.2
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.CONFIGURATION_CHANGED") && CommonUtility.this.mAccessible) {
                        CommonUtility.this.updateViewOrientation();
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            context.registerReceiver(this.mOrientationObserver, intentFilter);
            Logging.m112i(TAG, "[regiseterBroadcaster] done!");
        }
    }

    private void unregisterBroadcaster(Context context) {
        BroadcastReceiver broadcastReceiver;
        if (context != null && (broadcastReceiver = this.mOrientationObserver) != null) {
            context.unregisterReceiver(broadcastReceiver);
            Logging.m112i(TAG, "[unregisterBroadcaster] done!");
        }
    }

    private AudioManager getAudioManager(Context context) {
        if (context == null) {
            return null;
        }
        return (AudioManager) context.getSystemService(ImCustomMessage.Call_Type_Audio);
    }

    private static String getSystemProperty(String str) throws Exception {
        Class<?> cls = Class.forName("android.os.SystemProperties");
        return (String) cls.getMethod("get", String.class).invoke(cls, str);
    }

    private static boolean checkAccessNetworkState(Context context) {
        return context != null && context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    private RtcEngineMessage.MediaNetworkInfo doGetNetworkInfo(Context context) {
        InetAddress intToInetAddress;
        if (context == null || !this.mAccessible) {
            return null;
        }
        RtcEngineMessage.MediaNetworkInfo mediaNetworkInfo = new RtcEngineMessage.MediaNetworkInfo();
        if (!checkAccessNetworkState(context)) {
            mediaNetworkInfo.ssid = "";
            mediaNetworkInfo.bssid = "";
            mediaNetworkInfo.rssi = 0;
            mediaNetworkInfo.signalLevel = 0;
            mediaNetworkInfo.frequency = 0;
            mediaNetworkInfo.linkspeed = 0;
            return mediaNetworkInfo;
        }
        String localHost = getLocalHost();
        if (localHost != null) {
            mediaNetworkInfo.localIp4 = localHost;
        }
        NetworkInfo networkInfo = Connectivity.getNetworkInfo(context);
        mediaNetworkInfo.networkType = Connectivity.getNetworkType(networkInfo);
        if (networkInfo != null) {
            mediaNetworkInfo.networkSubtype = networkInfo.getSubtype();
        }
        mediaNetworkInfo.dnsList = Connectivity.getDnsList();
        if (mediaNetworkInfo.networkType != 2) {
            AgoraPhoneStateListener agoraPhoneStateListener = this.mPhoneStateListener;
            if (agoraPhoneStateListener != null) {
                try {
                    mediaNetworkInfo.rssi = agoraPhoneStateListener.getRssi();
                    mediaNetworkInfo.signalLevel = this.mPhoneStateListener.getLevel();
                    mediaNetworkInfo.asu = this.mPhoneStateListener.getAsuLevel();
                } catch (Exception unused) {
                }
            }
        } else if (!checkAccessWifiState(context)) {
            mediaNetworkInfo.ssid = "";
            mediaNetworkInfo.bssid = "";
            mediaNetworkInfo.rssi = 0;
            mediaNetworkInfo.signalLevel = 0;
            mediaNetworkInfo.frequency = 0;
            mediaNetworkInfo.linkspeed = 0;
            return mediaNetworkInfo;
        } else {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
            if (!(dhcpInfo == null || (intToInetAddress = intToInetAddress(dhcpInfo.gateway)) == null)) {
                mediaNetworkInfo.gatewayIp4 = intToInetAddress.getHostAddress();
            }
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo != null) {
                mediaNetworkInfo.ssid = "";
                mediaNetworkInfo.bssid = "";
                mediaNetworkInfo.rssi = connectionInfo.getRssi();
                mediaNetworkInfo.signalLevel = WifiManager.calculateSignalLevel(mediaNetworkInfo.rssi, 5);
                mediaNetworkInfo.linkspeed = connectionInfo.getLinkSpeed();
                if (Build.VERSION.SDK_INT >= 21) {
                    int frequency = connectionInfo.getFrequency();
                    mediaNetworkInfo.frequency = frequency;
                    if (frequency >= 5000) {
                        mediaNetworkInfo.networkSubtype = 101;
                    } else if (frequency >= 2400) {
                        mediaNetworkInfo.networkSubtype = 100;
                    }
                }
            }
        }
        return mediaNetworkInfo;
    }

    private static String inetAddressToIpAddress(InetAddress inetAddress) {
        if (inetAddress.isLoopbackAddress()) {
            return null;
        }
        if (inetAddress instanceof Inet4Address) {
            return ((Inet4Address) inetAddress).getHostAddress();
        }
        boolean z = inetAddress instanceof Inet6Address;
        return null;
    }

    private static boolean checkAccessWifiState(Context context) {
        return context != null && context.checkPermission("android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == 0;
    }

    private static InetAddress intToInetAddress(int i) {
        try {
            return InetAddress.getByAddress(new byte[]{(byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN), (byte) ((i >> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN)});
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AgoraPhoneStateListener extends PhoneStateListener {
        private SignalStrength mSignalStrenth;
        private boolean phoneStatusNeedResume = false;

        public AgoraPhoneStateListener() {
        }

        public int getRssi() {
            if (Build.VERSION.SDK_INT <= 28) {
                return invokeMethod("getDbm");
            }
            return 0;
        }

        public int getLevel() {
            return invokeMethod("getLevel");
        }

        public int getAsuLevel() {
            if (Build.VERSION.SDK_INT <= 28) {
                return invokeMethod("getAsuLevel");
            }
            return 0;
        }

        private int invokeMethod(String str) {
            Method declaredMethod;
            try {
                if (!(this.mSignalStrenth == null || (declaredMethod = this.mSignalStrenth.getClass().getDeclaredMethod(str, new Class[0])) == null)) {
                    return ((Integer) declaredMethod.invoke(this.mSignalStrenth, new Object[0])).intValue();
                }
            } catch (Exception unused) {
            }
            return 0;
        }

        @Override // android.telephony.PhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (((Context) CommonUtility.this.mContext.get()) != null && CommonUtility.this.mAccessible) {
                super.onSignalStrengthsChanged(signalStrength);
                this.mSignalStrenth = signalStrength;
            }
        }

        @Override // android.telephony.PhoneStateListener
        public void onCallStateChanged(int i, String str) {
            if (((Context) CommonUtility.this.mContext.get()) != null && CommonUtility.this.mAccessible) {
                super.onCallStateChanged(i, str);
                switch (i) {
                    case 0:
                        if (this.phoneStatusNeedResume) {
                            this.phoneStatusNeedResume = false;
                            Logging.m112i(CommonUtility.TAG, "system phone call end delay 1000ms");
                            new Handler().postDelayed(new Runnable() { // from class: io.agora.rtc.internal.CommonUtility.AgoraPhoneStateListener.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        CommonUtility.this.onPhoneStateChanged(true, 22, 0);
                                    } catch (Exception e) {
                                        Logging.m114e(CommonUtility.TAG, "fail to resume ", e);
                                    }
                                }
                            }, 1000L);
                            return;
                        }
                        return;
                    case 1:
                        Logging.m112i(CommonUtility.TAG, "system phone call ring");
                        this.phoneStatusNeedResume = true;
                        CommonUtility.this.onPhoneStateChanged(false, 22, 1);
                        return;
                    case 2:
                        Logging.m112i(CommonUtility.TAG, "system phone call start");
                        this.phoneStatusNeedResume = true;
                        CommonUtility.this.onPhoneStateChanged(false, 22, 2);
                        return;
                    default:
                        return;
                }
            }
        }
    }

    private void checkVoipPermissions(Context context, String str) throws SecurityException {
        if (context == null || context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
            throw new SecurityException(str + " is not granted");
        }
    }

    private void checkVoipPermissions(Context context) throws SecurityException {
        checkVoipPermissions(context, "android.permission.INTERNET");
        checkVoipPermissions(context, "android.permission.RECORD_AUDIO");
        checkVoipPermissions(context, "android.permission.MODIFY_AUDIO_SETTINGS");
        if (this.mVideoSourceType == 1 && this.mLocalVideoEnabled) {
            CameraUtils.checkCameraPermission(context);
        }
    }

    private int checkVoipPermissions(Context context, int i) {
        switch (i) {
            case 1:
                try {
                    checkVoipPermissions(context);
                    return 0;
                } catch (SecurityException e) {
                    Logging.m114e(TAG, "Do not have enough permission! ", e);
                    return -9;
                }
            case 2:
                try {
                    checkVoipPermissions(context, "android.permission.INTERNET");
                    return 0;
                } catch (SecurityException unused) {
                    Logging.m115e(TAG, "Do not have Internet permission!");
                    return -9;
                }
            default:
                return -2;
        }
    }

    private String getAssetsCacheFile(Context context, String str) {
        InputStream inputStream;
        String str2 = TAG;
        Logging.m112i(str2, "getAssetsCacheFile filePath: " + str);
        boolean startsWith = str.startsWith(PREFIX_URI);
        try {
            File file = new File(context.getCacheDir(), "wm_image_cache");
            if (file.exists()) {
                file.delete();
            }
            if (startsWith) {
                inputStream = new FileInputStream(context.getContentResolver().openFileDescriptor(Uri.parse(str), "r").getFileDescriptor());
            } else {
                inputStream = context.getAssets().open(str);
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read > 0) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.close();
                    inputStream.close();
                    return file.getAbsolutePath();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateLocalVideoEnableState(boolean z) {
        String str = TAG;
        Logging.m117d(str, "updateLocalVideoEnableState: " + z);
        this.mLocalVideoEnabled = z;
    }

    public void updateVideoSourceType(int i) {
        String str = TAG;
        Logging.m117d(str, "updateVideoSourceType: " + i);
        this.mVideoSourceType = i;
    }
}
