package p114io.agora.rtc.internal;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.eclipsesource.p057v8.Platform;
import java.io.File;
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
import java.util.List;
import java.util.UUID;
import p114io.agora.rtc.internal.RtcEngineMessage;

/* access modifiers changed from: package-private */
/* renamed from: io.agora.rtc.internal.CommonUtility */
public class CommonUtility {
    private static final String TAG = "CommonUtility";
    private static final int VIDEO_SOURCE_TYPE_CUSTOMIZED = 2;
    private static final int VIDEO_SOURCE_TYPE_DEFAULT = 1;
    private static final int VIDEO_SOURCE_TYPE_EXTERNAL_DEPRECATED = 3;
    private static final int VIDEO_SOURCE_TYPE_NULL = 0;
    private static WeakReference<Application> mApplication;
    private int batteryPercentage = 255;
    private volatile boolean mAccessible = false;
    private long mBridgeHandle = 0;
    private ConnectionChangeBroadcastReceiver mConnectionBroadcastReceiver = null;
    private WeakReference<Context> mContext;
    private boolean mLocalVideoEnabled = false;
    private int mMobileType = -1;
    private int mOrientation = -1;
    private OrientationEventListener mOrientationListener = null;
    private BroadcastReceiver mOrientationObserver = null;
    private AgoraPhoneStateListener mPhoneStateListener = null;
    private PowerConnectionReceiver mPowerConnectionReceiver = null;
    private int mVideoSourceType = 1;

    /* renamed from: io.agora.rtc.internal.CommonUtility$MobileType */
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

    private native int nativeNotifyNetworkChange(long j, byte[] bArr);

    private native int nativeNotifyOrientationChange(long j, int i);

    public CommonUtility(Context context, long j) {
        this.mContext = new WeakReference<>(context);
        this.mBridgeHandle = j;
        try {
            this.mPhoneStateListener = new AgoraPhoneStateListener();
            ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 288);
        } catch (Exception e) {
            Logging.m3301e(TAG, "Unable to create PhoneStateListener, ", e);
        }
        monitorConnectionEvent(true);
        monitorPowerChange(true);
        monitorOrientationChange(context, true);
        this.mAccessible = true;
        Logging.m3303i(TAG, "[init] done!");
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
        Logging.m3303i(TAG, "[destroy] done!");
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
        if (this.mContext.get() == null || !this.mAccessible) {
            return 255;
        }
        return this.batteryPercentage;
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
                Logging.m3301e(TAG, "Unable to create ConnectionChangeBroadcastReceiver, ", e);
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
                Logging.m3301e(TAG, "Unable to create PowerConnectionReceiver, ", e);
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

    public int getFrontCameraIndex() {
        return DeviceUtils.selectFrontCamera();
    }

    public int getNumberOfCameras() {
        return DeviceUtils.getNumberOfCameras();
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0060 A[Catch:{ Exception -> 0x0079 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b8  */
    public int isSimulator() {
        int i;
        String str;
        String str2 = "";
        try {
            if (Build.VERSION.SDK_INT < 26) {
                str = Build.SERIAL;
            } else {
                str = Build.VERSION.SDK_INT <= 28 ? Build.getSerial() : str2;
            }
            try {
                if (str.toLowerCase().equals("unknown")) {
                    try {
                        String str3 = TAG;
                        Logging.m3303i(str3, "serial = " + str + ", suspectCount = " + 1);
                        i = 1;
                    } catch (Exception unused) {
                        i = 1;
                        Logging.m3300e(TAG, "get serial info fail.");
                        str2 = Build.MANUFACTURER;
                        if (str2.toLowerCase().contains("netease")) {
                        }
                        String str4 = TAG;
                        Logging.m3303i(str4, "manufacturer = " + str2);
                        if (isSimulatorProperty()) {
                        }
                        if (Build.VERSION.SDK_INT <= 28) {
                        }
                        return 0;
                    }
                } else {
                    i = 0;
                }
            } catch (Exception unused2) {
                i = 0;
                Logging.m3300e(TAG, "get serial info fail.");
                str2 = Build.MANUFACTURER;
                if (str2.toLowerCase().contains("netease")) {
                }
                String str42 = TAG;
                Logging.m3303i(str42, "manufacturer = " + str2);
                if (isSimulatorProperty()) {
                }
                if (Build.VERSION.SDK_INT <= 28) {
                }
                return 0;
            }
        } catch (Exception unused3) {
            str = str2;
            i = 0;
            Logging.m3300e(TAG, "get serial info fail.");
            str2 = Build.MANUFACTURER;
            if (str2.toLowerCase().contains("netease")) {
            }
            String str422 = TAG;
            Logging.m3303i(str422, "manufacturer = " + str2);
            if (isSimulatorProperty()) {
            }
            if (Build.VERSION.SDK_INT <= 28) {
            }
            return 0;
        }
        try {
            str2 = Build.MANUFACTURER;
            if (str2.toLowerCase().contains("netease")) {
                i++;
            }
            String str4222 = TAG;
            Logging.m3303i(str4222, "manufacturer = " + str2);
        } catch (Exception unused4) {
            Logging.m3300e(TAG, "get manufacturer info fail.");
        }
        if (isSimulatorProperty()) {
            i++;
        }
        if (Build.VERSION.SDK_INT <= 28) {
            if ((!"nokia".equalsIgnoreCase(str2) || (!"Nokia_N1".equalsIgnoreCase(Build.DEVICE) && !"N1".equalsIgnoreCase(Build.MODEL))) && i > 0 && !str2.toLowerCase().contains("welldo")) {
                return 1;
            }
        } else if ((str.toLowerCase().equals("unknown") || i > 0) && !str2.toLowerCase().contains("welldo")) {
            return 1;
        }
        return 0;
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

    private static String getAppPrivateStorageDir(Context context) {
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
        pAndroidContextInfo.device = DeviceUtils.getDeviceId();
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

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x015b A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    private boolean isSimulatorProperty() {
        int i;
        String property;
        String str = "";
        String str2 = Build.MANUFACTURER;
        try {
            str = getSystemProperty("ro.hardware");
            if (str == null || str.toLowerCase().equals("intel")) {
                i = 1;
                String str3 = TAG;
                Logging.m3303i(str3, "hardware = " + str + ", suspectCount = " + i);
                property = System.getProperty("os.arch");
                if (property == null || (property.toLowerCase().equals("i686") && !str2.toLowerCase().contains("asus"))) {
                    i++;
                    String str4 = TAG;
                    Logging.m3303i(str4, "arch = " + property + ", suspectCount = " + i);
                }
                if (Build.VERSION.SDK_INT > 28) {
                    if (str.toLowerCase().contains("ttvm") || str.toLowerCase().contains("nox")) {
                        i += 10;
                    }
                    try {
                        String systemProperty = getSystemProperty("ro.build.flavor");
                        if (systemProperty == null || systemProperty.contains("vbox") || systemProperty.contains("sdk_gphone")) {
                            i++;
                            String str5 = TAG;
                            Logging.m3303i(str5, "buildFlavor = " + systemProperty + ", suspectCount = " + i);
                        }
                    } catch (Exception unused) {
                        Logging.m3300e(TAG, "get property buildFlavor fail.");
                    }
                    try {
                        String systemProperty2 = getSystemProperty("ro.product.board");
                        if (systemProperty2 == null || (systemProperty2.contains(Platform.ANDROID) || systemProperty2.contains("goldfish"))) {
                            i++;
                            String str6 = TAG;
                            Logging.m3303i(str6, "productBoard = " + systemProperty2 + ", suspectCount = " + i);
                        }
                    } catch (Exception unused2) {
                        Logging.m3300e(TAG, "get property productBoard fail.");
                    }
                    try {
                        String systemProperty3 = getSystemProperty("ro.board.platform");
                        if (systemProperty3 == null || systemProperty3.contains(Platform.ANDROID)) {
                            i++;
                            String str7 = TAG;
                            Logging.m3303i(str7, "boardPlatform = " + systemProperty3 + ", suspectCount = " + i);
                        }
                    } catch (Exception unused3) {
                        Logging.m3300e(TAG, "get property boardPlatform fail.");
                    }
                }
                if (i <= 0) {
                    return true;
                }
                return false;
            }
        } catch (Exception unused4) {
            Logging.m3300e(TAG, "get property hardware fail.");
        }
        i = 0;
        String str32 = TAG;
        Logging.m3303i(str32, "hardware = " + str + ", suspectCount = " + i);
        try {
            property = System.getProperty("os.arch");
            i++;
            String str42 = TAG;
            Logging.m3303i(str42, "arch = " + property + ", suspectCount = " + i);
        } catch (Exception unused5) {
            Logging.m3300e(TAG, "get property arch fail.");
        }
        if (Build.VERSION.SDK_INT > 28) {
        }
        if (i <= 0) {
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateViewOrientation() {
        if (this.mContext.get() == null || !this.mAccessible) {
            Logging.m3300e(TAG, "[updateViewOrientation] mContext is null or mAccessible is false!");
            return;
        }
        Display defaultDisplay = ((WindowManager) this.mContext.get().getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay == null) {
            Logging.m3300e(TAG, "[updateViewOrientation] display is null!");
            return;
        }
        int rotation = defaultDisplay.getRotation();
        if (rotation != this.mOrientation) {
            if (rotation == 0) {
                this.mOrientation = 0;
                nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
            } else if (rotation == 1) {
                this.mOrientation = 1;
                nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
            } else if (rotation == 2) {
                this.mOrientation = 2;
                nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
            } else if (rotation == 3) {
                this.mOrientation = 3;
                nativeNotifyOrientationChange(this.mBridgeHandle, this.mOrientation);
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void checkOrientation(int i) {
        if (i != -1 && this.mAccessible) {
            if (i > 340 || i < 20 || ((i > 70 && i < 110) || ((i > 160 && i < 200) || (i > 250 && i < 290)))) {
                updateViewOrientation();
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
                this.mOrientationListener = new OrientationEventListener(context, 2) {
                    /* class p114io.agora.rtc.internal.CommonUtility.C48991 */

                    public void onOrientationChanged(int i) {
                        if (i != -1) {
                            CommonUtility.this.checkOrientation(i);
                        }
                    }
                };
            }
            this.mOrientationListener.enable();
            Logging.m3303i(TAG, "[enableOrientationListener] done!");
        } catch (Exception e) {
            Logging.m3301e(TAG, "Unable to create OrientationEventListener, ", e);
        }
    }

    private void disableOrientationListener() {
        OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.mOrientationListener = null;
            Logging.m3303i(TAG, "[disableOrientationListener] done!");
            return;
        }
        Logging.m3300e(TAG, "[disableOrientationListener] mOrientationListener is null!");
    }

    private void regiseterBroadcaster(Context context) {
        if (context != null) {
            this.mOrientationObserver = new BroadcastReceiver() {
                /* class p114io.agora.rtc.internal.CommonUtility.C49002 */

                public void onReceive(Context context, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.CONFIGURATION_CHANGED") && CommonUtility.this.mAccessible) {
                        CommonUtility.this.updateViewOrientation();
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            context.registerReceiver(this.mOrientationObserver, intentFilter);
            Logging.m3303i(TAG, "[regiseterBroadcaster] done!");
        }
    }

    private void unregisterBroadcaster(Context context) {
        BroadcastReceiver broadcastReceiver;
        if (context != null && (broadcastReceiver = this.mOrientationObserver) != null) {
            context.unregisterReceiver(broadcastReceiver);
            Logging.m3303i(TAG, "[unregisterBroadcaster] done!");
        }
    }

    private AudioManager getAudioManager(Context context) {
        if (context == null) {
            return null;
        }
        return (AudioManager) context.getSystemService("audio");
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
                mediaNetworkInfo.rssi = agoraPhoneStateListener.getRssi();
                mediaNetworkInfo.signalLevel = this.mPhoneStateListener.getLevel();
                mediaNetworkInfo.asu = this.mPhoneStateListener.getAsuLevel();
            } else if (context.checkPermission("android.permission.ACCESS_COARSE_LOCATION", Process.myPid(), Process.myUid()) == 0) {
                getSignalStrength(context, mediaNetworkInfo);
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
            return InetAddress.getByAddress(new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)});
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    @TargetApi(17)
    private boolean getSignalStrength(Context context, RtcEngineMessage.MediaNetworkInfo mediaNetworkInfo) {
        CellInfo cellInfo;
        CellSignalStrengthLte cellSignalStrength;
        CellSignalStrengthCdma cellSignalStrength2;
        CellSignalStrengthGsm cellSignalStrength3;
        if (context == null || Build.VERSION.SDK_INT < 17) {
            this.mMobileType = -1;
            return false;
        }
        List<CellInfo> allCellInfo = ((TelephonyManager) context.getSystemService("phone")).getAllCellInfo();
        if (allCellInfo == null || allCellInfo.isEmpty() || (cellInfo = allCellInfo.get(0)) == null) {
            return false;
        }
        try {
            if ((this.mMobileType == -1 || this.mMobileType == 0) && (cellSignalStrength3 = ((CellInfoGsm) cellInfo).getCellSignalStrength()) != null) {
                this.mMobileType = 0;
                mediaNetworkInfo.rssi = cellSignalStrength3.getDbm();
                mediaNetworkInfo.signalLevel = cellSignalStrength3.getLevel();
                mediaNetworkInfo.asu = cellSignalStrength3.getAsuLevel();
                return true;
            }
        } catch (Exception unused) {
            this.mMobileType = -1;
        }
        try {
            if ((this.mMobileType == -1 || this.mMobileType == 1) && (cellSignalStrength2 = ((CellInfoCdma) cellInfo).getCellSignalStrength()) != null) {
                this.mMobileType = 1;
                mediaNetworkInfo.rssi = cellSignalStrength2.getDbm();
                mediaNetworkInfo.signalLevel = cellSignalStrength2.getLevel();
                mediaNetworkInfo.asu = cellSignalStrength2.getAsuLevel();
                return true;
            }
        } catch (Exception unused2) {
            this.mMobileType = -1;
        }
        try {
            if (this.mMobileType == -1 || this.mMobileType == 2) {
                if (Build.VERSION.SDK_INT < 18) {
                    return false;
                }
                CellSignalStrengthWcdma cellSignalStrength4 = ((CellInfoWcdma) cellInfo).getCellSignalStrength();
                if (cellSignalStrength4 != null) {
                    this.mMobileType = 2;
                    mediaNetworkInfo.rssi = cellSignalStrength4.getDbm();
                    mediaNetworkInfo.signalLevel = cellSignalStrength4.getLevel();
                    mediaNetworkInfo.asu = cellSignalStrength4.getAsuLevel();
                    return true;
                }
            }
        } catch (Exception unused3) {
            this.mMobileType = -1;
        }
        try {
            if ((this.mMobileType == -1 || this.mMobileType == 3) && (cellSignalStrength = ((CellInfoLte) cellInfo).getCellSignalStrength()) != null) {
                this.mMobileType = 3;
                mediaNetworkInfo.rssi = cellSignalStrength.getDbm();
                mediaNetworkInfo.signalLevel = cellSignalStrength.getLevel();
                mediaNetworkInfo.asu = cellSignalStrength.getAsuLevel();
                return true;
            }
        } catch (Exception unused4) {
            this.mMobileType = -1;
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* renamed from: io.agora.rtc.internal.CommonUtility$AgoraPhoneStateListener */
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

        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (((Context) CommonUtility.this.mContext.get()) != null && CommonUtility.this.mAccessible) {
                super.onSignalStrengthsChanged(signalStrength);
                this.mSignalStrenth = signalStrength;
            }
        }

        public void onCallStateChanged(int i, String str) {
            if (((Context) CommonUtility.this.mContext.get()) != null && CommonUtility.this.mAccessible) {
                super.onCallStateChanged(i, str);
                if (i != 0) {
                    if (i == 1) {
                        Logging.m3303i(CommonUtility.TAG, "system phone call ring");
                        this.phoneStatusNeedResume = true;
                        CommonUtility.this.onPhoneStateChanged(false, 22, 1);
                    } else if (i == 2) {
                        Logging.m3303i(CommonUtility.TAG, "system phone call start");
                        this.phoneStatusNeedResume = true;
                        CommonUtility.this.onPhoneStateChanged(false, 22, 2);
                    }
                } else if (this.phoneStatusNeedResume) {
                    this.phoneStatusNeedResume = false;
                    Logging.m3303i(CommonUtility.TAG, "system phone call end delay 1000ms");
                    new Handler().postDelayed(new Runnable() {
                        /* class p114io.agora.rtc.internal.CommonUtility.AgoraPhoneStateListener.RunnableC49011 */

                        public void run() {
                            try {
                                CommonUtility.this.onPhoneStateChanged(true, 22, 0);
                            } catch (Exception e) {
                                Logging.m3301e(CommonUtility.TAG, "fail to resume ", e);
                            }
                        }
                    }, 1000);
                }
            }
        }
    }

    private static String getAppStorageDir(Context context) {
        if (context == null) {
            return null;
        }
        if (context.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == 0) {
            return "/sdcard/" + context.getApplicationInfo().packageName;
        }
        Logging.m3305w(TAG, "read external storage is not granted");
        return null;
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
            checkVoipPermissions(context, "android.permission.CAMERA");
        }
    }

    private int checkVoipPermissions(Context context, int i) {
        if (i == 1) {
            try {
                checkVoipPermissions(context);
                return 0;
            } catch (SecurityException e) {
                Logging.m3301e(TAG, "Do not have enough permission! ", e);
                return -9;
            }
        } else if (i != 2) {
            return -2;
        } else {
            try {
                checkVoipPermissions(context, "android.permission.INTERNET");
                return 0;
            } catch (SecurityException unused) {
                Logging.m3300e(TAG, "Do not have Internet permission!");
                return -9;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    private String getAssetsCacheFile(Context context, String str) {
        String str2 = TAG;
        Logging.m3303i(str2, "getAssetsCacheFile filePath: " + str);
        try {
            File file = new File(context.getCacheDir(), "wm_" + str.replace(File.separator, "_"));
            if (file.exists()) {
                file.delete();
            }
            InputStream open = context.getAssets().open(str);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = open.read(bArr);
                        if (read > 0) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            fileOutputStream.close();
                            open.close();
                            return file.getAbsolutePath();
                        }
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Throwable th2) {
                open.close();
                throw th2;
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void updateLocalVideoEnableState(boolean z) {
        String str = TAG;
        Logging.m3298d(str, "updateLocalVideoEnableState: " + z);
        this.mLocalVideoEnabled = z;
    }

    public void updateVideoSourceType(int i) {
        String str = TAG;
        Logging.m3298d(str, "updateVideoSourceType: " + i);
        this.mVideoSourceType = i;
    }
}
