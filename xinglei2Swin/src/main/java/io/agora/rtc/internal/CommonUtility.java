package io.agora.rtc.internal;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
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
import com.slzhibo.library.analytics.AopConstants;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.yanzhenjie.permission.Permission;
import io.agora.rtc.internal.RtcEngineMessage.MediaNetworkInfo;
import io.agora.rtc.internal.RtcEngineMessage.PAndroidContextInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.UUID;
import org.apache.commons.cli.HelpFormatter;

class CommonUtility {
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

    private class AgoraPhoneStateListener extends PhoneStateListener {
        private SignalStrength mSignalStrenth;
        private boolean phoneStatusNeedResume = null;

        public int getRssi() {
            return VERSION.SDK_INT <= 28 ? invokeMethod("getDbm") : 0;
        }

        public int getLevel() {
            return invokeMethod("getLevel");
        }

        public int getAsuLevel() {
            return VERSION.SDK_INT <= 28 ? invokeMethod("getAsuLevel") : 0;
        }

        private int invokeMethod(java.lang.String r4) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r3 = this;
            r0 = 0;
            r1 = r3.mSignalStrenth;	 Catch:{ Exception -> 0x0022 }
            if (r1 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x0022 }
        L_0x0005:
            r1 = r3.mSignalStrenth;	 Catch:{ Exception -> 0x0022 }
            r1 = r1.getClass();	 Catch:{ Exception -> 0x0022 }
            r2 = new java.lang.Class[r0];	 Catch:{ Exception -> 0x0022 }
            r4 = r1.getDeclaredMethod(r4, r2);	 Catch:{ Exception -> 0x0022 }
            if (r4 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x0022 }
        L_0x0013:
            r1 = r3.mSignalStrenth;	 Catch:{ Exception -> 0x0022 }
            r2 = new java.lang.Object[r0];	 Catch:{ Exception -> 0x0022 }
            r4 = r4.invoke(r1, r2);	 Catch:{ Exception -> 0x0022 }
            r4 = (java.lang.Integer) r4;	 Catch:{ Exception -> 0x0022 }
            r4 = r4.intValue();	 Catch:{ Exception -> 0x0022 }
            return r4;
        L_0x0022:
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.AgoraPhoneStateListener.invokeMethod(java.lang.String):int");
        }

        public void onSignalStrengthsChanged(SignalStrength signalStrength) {
            if (((Context) CommonUtility.this.mContext.get()) == null) {
                return;
            }
            if (CommonUtility.this.mAccessible) {
                super.onSignalStrengthsChanged(signalStrength);
                this.mSignalStrenth = signalStrength;
            }
        }

        public void onCallStateChanged(int i, String str) {
            if (((Context) CommonUtility.this.mContext.get()) == null) {
                return;
            }
            if (CommonUtility.this.mAccessible) {
                super.onCallStateChanged(i, str);
                if (i != 0) {
                    if (i == 1) {
                        Logging.i(CommonUtility.TAG, "system phone call ring");
                        this.phoneStatusNeedResume = true;
                        CommonUtility.this.onPhoneStateChanged(false, 22, 1);
                    } else if (i == 2) {
                        Logging.i(CommonUtility.TAG, "system phone call start");
                        this.phoneStatusNeedResume = true;
                        CommonUtility.this.onPhoneStateChanged(false, 22, 2);
                    }
                } else if (this.phoneStatusNeedResume != 0) {
                    this.phoneStatusNeedResume = false;
                    Logging.i(CommonUtility.TAG, "system phone call end delay 1000ms");
                    new Handler().postDelayed(new Runnable() {
                        public void run() {
                            try {
                                CommonUtility.this.onPhoneStateChanged(true, 22, 0);
                            } catch (Throwable e) {
                                Logging.e(CommonUtility.TAG, "fail to resume ", e);
                            }
                        }
                    }, 1000);
                }
            }
        }
    }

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
        this.mContext = new WeakReference(context);
        this.mBridgeHandle = j;
        try {
            this.mPhoneStateListener = new AgoraPhoneStateListener();
            ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 288);
        } catch (long j2) {
            Logging.e(TAG, "Unable to create PhoneStateListener, ", j2);
        }
        monitorConnectionEvent(true);
        monitorPowerChange(true);
        monitorOrientationChange(context, true);
        this.mAccessible = true;
        Logging.i(TAG, "[init] done!");
    }

    public void destroy() {
        this.mAccessible = false;
        Context context = (Context) this.mContext.get();
        if (!(this.mPhoneStateListener == null || context == null)) {
            ((TelephonyManager) context.getSystemService("phone")).listen(this.mPhoneStateListener, 0);
            this.mPhoneStateListener = null;
        }
        monitorConnectionEvent(false);
        monitorPowerChange(false);
        monitorOrientationChange(context, false);
        this.mContext.clear();
        Logging.i(TAG, "[destroy] done!");
    }

    public int getNetworkType() {
        Context context = (Context) this.mContext.get();
        if (context != null) {
            if (this.mAccessible) {
                if (checkAccessNetworkState(context)) {
                    return Connectivity.getNetworkType(context);
                }
            }
        }
        return -1;
    }

    public byte[] getNetworkInfo() {
        Context context = (Context) this.mContext.get();
        if (context != null) {
            if (this.mAccessible) {
                MediaNetworkInfo doGetNetworkInfo = doGetNetworkInfo(context);
                if (doGetNetworkInfo != null) {
                    return doGetNetworkInfo.marshall();
                }
            }
        }
        return null;
    }

    public int getBatteryLifePercent() {
        return (((Context) this.mContext.get()) == null || !this.mAccessible) ? 255 : this.batteryPercentage;
    }

    public void onPhoneStateChanged(boolean z, int i, int i2) {
        if (this.mBridgeHandle == 0) {
            return;
        }
        if (this.mAccessible) {
            nativeAudioRoutingPhoneChanged(this.mBridgeHandle, z, i, i2);
        }
    }

    public void monitorConnectionEvent(boolean r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        if (r4 == 0) goto L_0x0031;
    L_0x0002:
        r4 = r3.mConnectionBroadcastReceiver;
        if (r4 != 0) goto L_0x0047;
    L_0x0006:
        r4 = new io.agora.rtc.internal.ConnectionChangeBroadcastReceiver;	 Catch:{ Exception -> 0x0028 }
        r4.<init>(r3);	 Catch:{ Exception -> 0x0028 }
        r3.mConnectionBroadcastReceiver = r4;	 Catch:{ Exception -> 0x0028 }
        r4 = r3.mContext;	 Catch:{ Exception -> 0x0028 }
        r4 = r4.get();	 Catch:{ Exception -> 0x0028 }
        r4 = (android.content.Context) r4;	 Catch:{ Exception -> 0x0028 }
        if (r4 == 0) goto L_0x0047;	 Catch:{ Exception -> 0x0028 }
    L_0x0017:
        r0 = r3.mConnectionBroadcastReceiver;	 Catch:{ Exception -> 0x0028 }
        if (r0 == 0) goto L_0x0047;	 Catch:{ Exception -> 0x0028 }
    L_0x001b:
        r0 = r3.mConnectionBroadcastReceiver;	 Catch:{ Exception -> 0x0028 }
        r1 = new android.content.IntentFilter;	 Catch:{ Exception -> 0x0028 }
        r2 = "android.net.conn.CONNECTIVITY_CHANGE";	 Catch:{ Exception -> 0x0028 }
        r1.<init>(r2);	 Catch:{ Exception -> 0x0028 }
        r4.registerReceiver(r0, r1);	 Catch:{ Exception -> 0x0028 }
        goto L_0x0047;
    L_0x0028:
        r4 = move-exception;
        r0 = TAG;
        r1 = "Unable to create ConnectionChangeBroadcastReceiver, ";
        io.agora.rtc.internal.Logging.e(r0, r1, r4);
        goto L_0x0047;
    L_0x0031:
        r4 = r3.mContext;	 Catch:{ IllegalArgumentException -> 0x0044 }
        r4 = r4.get();	 Catch:{ IllegalArgumentException -> 0x0044 }
        r4 = (android.content.Context) r4;	 Catch:{ IllegalArgumentException -> 0x0044 }
        if (r4 == 0) goto L_0x0044;	 Catch:{ IllegalArgumentException -> 0x0044 }
    L_0x003b:
        r0 = r3.mConnectionBroadcastReceiver;	 Catch:{ IllegalArgumentException -> 0x0044 }
        if (r0 == 0) goto L_0x0044;	 Catch:{ IllegalArgumentException -> 0x0044 }
    L_0x003f:
        r0 = r3.mConnectionBroadcastReceiver;	 Catch:{ IllegalArgumentException -> 0x0044 }
        r4.unregisterReceiver(r0);	 Catch:{ IllegalArgumentException -> 0x0044 }
    L_0x0044:
        r4 = 0;
        r3.mConnectionBroadcastReceiver = r4;
    L_0x0047:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.monitorConnectionEvent(boolean):void");
    }

    public void monitorPowerChange(boolean r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        if (r3 == 0) goto L_0x0034;
    L_0x0002:
        r3 = r2.mPowerConnectionReceiver;
        if (r3 != 0) goto L_0x004a;
    L_0x0006:
        r3 = new io.agora.rtc.internal.PowerConnectionReceiver;	 Catch:{ Exception -> 0x002b }
        r3.<init>(r2);	 Catch:{ Exception -> 0x002b }
        r2.mPowerConnectionReceiver = r3;	 Catch:{ Exception -> 0x002b }
        r3 = r2.mContext;	 Catch:{ Exception -> 0x002b }
        r3 = r3.get();	 Catch:{ Exception -> 0x002b }
        r3 = (android.content.Context) r3;	 Catch:{ Exception -> 0x002b }
        if (r3 == 0) goto L_0x004a;	 Catch:{ Exception -> 0x002b }
    L_0x0017:
        r0 = r2.mPowerConnectionReceiver;	 Catch:{ Exception -> 0x002b }
        if (r0 == 0) goto L_0x004a;	 Catch:{ Exception -> 0x002b }
    L_0x001b:
        r0 = new android.content.IntentFilter;	 Catch:{ Exception -> 0x002b }
        r0.<init>();	 Catch:{ Exception -> 0x002b }
        r1 = "android.intent.action.BATTERY_CHANGED";	 Catch:{ Exception -> 0x002b }
        r0.addAction(r1);	 Catch:{ Exception -> 0x002b }
        r1 = r2.mPowerConnectionReceiver;	 Catch:{ Exception -> 0x002b }
        r3.registerReceiver(r1, r0);	 Catch:{ Exception -> 0x002b }
        goto L_0x004a;
    L_0x002b:
        r3 = move-exception;
        r0 = TAG;
        r1 = "Unable to create PowerConnectionReceiver, ";
        io.agora.rtc.internal.Logging.e(r0, r1, r3);
        goto L_0x004a;
    L_0x0034:
        r3 = r2.mContext;	 Catch:{ IllegalArgumentException -> 0x0047 }
        r3 = r3.get();	 Catch:{ IllegalArgumentException -> 0x0047 }
        r3 = (android.content.Context) r3;	 Catch:{ IllegalArgumentException -> 0x0047 }
        if (r3 == 0) goto L_0x0047;	 Catch:{ IllegalArgumentException -> 0x0047 }
    L_0x003e:
        r0 = r2.mPowerConnectionReceiver;	 Catch:{ IllegalArgumentException -> 0x0047 }
        if (r0 == 0) goto L_0x0047;	 Catch:{ IllegalArgumentException -> 0x0047 }
    L_0x0042:
        r0 = r2.mPowerConnectionReceiver;	 Catch:{ IllegalArgumentException -> 0x0047 }
        r3.unregisterReceiver(r0);	 Catch:{ IllegalArgumentException -> 0x0047 }
    L_0x0047:
        r3 = 0;
        r2.mPowerConnectionReceiver = r3;
    L_0x004a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.monitorPowerChange(boolean):void");
    }

    public void notifyNetworkChange() {
        if (((Context) this.mContext.get()) == null) {
            return;
        }
        if (this.mAccessible) {
            byte[] networkInfo = getNetworkInfo();
            if (networkInfo == null) {
                return;
            }
            if (this.mAccessible) {
                nativeNotifyNetworkChange(this.mBridgeHandle, networkInfo);
            }
        }
    }

    public void onPowerChange(int i) {
        if (((Context) this.mContext.get()) == null) {
            return;
        }
        if (this.mAccessible) {
            this.batteryPercentage = i;
        }
    }

    public int getFrontCameraIndex() {
        return DeviceUtils.selectFrontCamera();
    }

    public int getNumberOfCameras() {
        return DeviceUtils.getNumberOfCameras();
    }

    public int isSimulator() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r10 = this;
        r0 = "unknown";
        r1 = "";
        r2 = 28;
        r3 = 0;
        r4 = 1;
        r5 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0049 }
        r6 = 26;	 Catch:{ Exception -> 0x0049 }
        if (r5 >= r6) goto L_0x0011;	 Catch:{ Exception -> 0x0049 }
    L_0x000e:
        r5 = android.os.Build.SERIAL;	 Catch:{ Exception -> 0x0049 }
        goto L_0x001b;	 Catch:{ Exception -> 0x0049 }
    L_0x0011:
        r5 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0049 }
        if (r5 > r2) goto L_0x001a;	 Catch:{ Exception -> 0x0049 }
    L_0x0015:
        r5 = android.os.Build.getSerial();	 Catch:{ Exception -> 0x0049 }
        goto L_0x001b;
    L_0x001a:
        r5 = r1;
    L_0x001b:
        r6 = r5.toLowerCase();	 Catch:{ Exception -> 0x004a }
        r6 = r6.equals(r0);	 Catch:{ Exception -> 0x004a }
        if (r6 == 0) goto L_0x0047;
    L_0x0025:
        r6 = TAG;	 Catch:{ Exception -> 0x0045 }
        r7 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0045 }
        r7.<init>();	 Catch:{ Exception -> 0x0045 }
        r8 = "serial = ";	 Catch:{ Exception -> 0x0045 }
        r7.append(r8);	 Catch:{ Exception -> 0x0045 }
        r7.append(r5);	 Catch:{ Exception -> 0x0045 }
        r8 = ", suspectCount = ";	 Catch:{ Exception -> 0x0045 }
        r7.append(r8);	 Catch:{ Exception -> 0x0045 }
        r7.append(r4);	 Catch:{ Exception -> 0x0045 }
        r7 = r7.toString();	 Catch:{ Exception -> 0x0045 }
        io.agora.rtc.internal.Logging.i(r6, r7);	 Catch:{ Exception -> 0x0045 }
        r6 = 1;
        goto L_0x0052;
    L_0x0045:
        r6 = 1;
        goto L_0x004b;
    L_0x0047:
        r6 = 0;
        goto L_0x0052;
    L_0x0049:
        r5 = r1;
    L_0x004a:
        r6 = 0;
    L_0x004b:
        r7 = TAG;
        r8 = "get serial info fail.";
        io.agora.rtc.internal.Logging.e(r7, r8);
    L_0x0052:
        r1 = android.os.Build.MANUFACTURER;	 Catch:{ Exception -> 0x0079 }
        r7 = r1.toLowerCase();	 Catch:{ Exception -> 0x0079 }
        r8 = "netease";	 Catch:{ Exception -> 0x0079 }
        r7 = r7.contains(r8);	 Catch:{ Exception -> 0x0079 }
        if (r7 == 0) goto L_0x0062;	 Catch:{ Exception -> 0x0079 }
    L_0x0060:
        r6 = r6 + 1;	 Catch:{ Exception -> 0x0079 }
    L_0x0062:
        r7 = TAG;	 Catch:{ Exception -> 0x0079 }
        r8 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0079 }
        r8.<init>();	 Catch:{ Exception -> 0x0079 }
        r9 = "manufacturer = ";	 Catch:{ Exception -> 0x0079 }
        r8.append(r9);	 Catch:{ Exception -> 0x0079 }
        r8.append(r1);	 Catch:{ Exception -> 0x0079 }
        r8 = r8.toString();	 Catch:{ Exception -> 0x0079 }
        io.agora.rtc.internal.Logging.i(r7, r8);	 Catch:{ Exception -> 0x0079 }
        goto L_0x0080;
    L_0x0079:
        r7 = TAG;
        r8 = "get manufacturer info fail.";
        io.agora.rtc.internal.Logging.e(r7, r8);
    L_0x0080:
        r7 = r10.isSimulatorProperty();
        if (r7 == 0) goto L_0x0088;
    L_0x0086:
        r6 = r6 + 1;
    L_0x0088:
        r7 = android.os.Build.VERSION.SDK_INT;
        r8 = "welldo";
        if (r7 <= r2) goto L_0x00b8;
    L_0x008e:
        r0 = "nokia";
        r0 = r0.equalsIgnoreCase(r1);
        if (r0 == 0) goto L_0x00ab;
    L_0x0096:
        r0 = android.os.Build.DEVICE;
        r2 = "Nokia_N1";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 != 0) goto L_0x00aa;
    L_0x00a0:
        r0 = android.os.Build.MODEL;
        r2 = "N1";
        r0 = r2.equalsIgnoreCase(r0);
        if (r0 == 0) goto L_0x00ab;
    L_0x00aa:
        return r3;
    L_0x00ab:
        if (r6 <= 0) goto L_0x00cf;
    L_0x00ad:
        r0 = r1.toLowerCase();
        r0 = r0.contains(r8);
        if (r0 != 0) goto L_0x00cf;
    L_0x00b7:
        return r4;
    L_0x00b8:
        r2 = r5.toLowerCase();
        r0 = r2.equals(r0);
        if (r0 != 0) goto L_0x00c4;
    L_0x00c2:
        if (r6 <= 0) goto L_0x00cf;
    L_0x00c4:
        r0 = r1.toLowerCase();
        r0 = r0.contains(r8);
        if (r0 != 0) goto L_0x00cf;
    L_0x00ce:
        return r4;
    L_0x00cf:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.isSimulator():int");
    }

    public int getAndroidVersion() {
        return VERSION.SDK_INT;
    }

    public int isSpeakerphoneEnabled(Context context) {
        if (context == null) {
            return null;
        }
        return getAudioManager(context).isSpeakerphoneOn();
    }

    public static boolean canGetDefaultContext() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (VERSION.SDK_INT < 18) {
                return false;
            }
        }
        return true;
    }

    private static String getAppPrivateStorageDir(Context context) {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            File externalFilesDir = context.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                return externalFilesDir.getAbsolutePath();
            }
        }
        return context.getFilesDir().getAbsolutePath();
    }

    public static byte[] getContextInfo(Context context) {
        if (context == null) {
            return null;
        }
        PAndroidContextInfo pAndroidContextInfo = new PAndroidContextInfo();
        pAndroidContextInfo.device = DeviceUtils.getDeviceId();
        pAndroidContextInfo.deviceInfo = DeviceUtils.getDeviceInfo();
        pAndroidContextInfo.systemInfo = DeviceUtils.getSystemInfo();
        pAndroidContextInfo.configDir = getAppPrivateStorageDir(context);
        pAndroidContextInfo.dataDir = context.getCacheDir().getAbsolutePath();
        pAndroidContextInfo.pluginDir = context.getApplicationInfo().nativeLibraryDir;
        context = "";
        pAndroidContextInfo.androidID = context;
        if (TextUtils.isEmpty(pAndroidContextInfo.device)) {
            pAndroidContextInfo.device = context;
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.deviceInfo)) {
            pAndroidContextInfo.deviceInfo = context;
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.systemInfo)) {
            pAndroidContextInfo.systemInfo = context;
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.configDir)) {
            pAndroidContextInfo.configDir = context;
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.dataDir)) {
            pAndroidContextInfo.dataDir = context;
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.pluginDir)) {
            pAndroidContextInfo.pluginDir = context;
        }
        if (TextUtils.isEmpty(pAndroidContextInfo.androidID)) {
            pAndroidContextInfo.androidID = context;
        }
        return pAndroidContextInfo.marshall();
    }

    public static java.lang.String[] getLocalHostList() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = java.net.NetworkInterface.getNetworkInterfaces();	 Catch:{ Exception -> 0x006f }
        r0 = java.util.Collections.list(r0);	 Catch:{ Exception -> 0x006f }
        r1 = new java.util.ArrayList;	 Catch:{ Exception -> 0x006f }
        r1.<init>();	 Catch:{ Exception -> 0x006f }
        r0 = r0.iterator();	 Catch:{ Exception -> 0x006f }
    L_0x0011:
        r2 = r0.hasNext();	 Catch:{ Exception -> 0x006f }
        if (r2 == 0) goto L_0x004c;	 Catch:{ Exception -> 0x006f }
    L_0x0017:
        r2 = r0.next();	 Catch:{ Exception -> 0x006f }
        r2 = (java.net.NetworkInterface) r2;	 Catch:{ Exception -> 0x006f }
        r3 = r2.getName();	 Catch:{ Exception -> 0x006f }
        r4 = "usb";	 Catch:{ Exception -> 0x006f }
        r3 = r3.startsWith(r4);	 Catch:{ Exception -> 0x006f }
        if (r3 == 0) goto L_0x002a;	 Catch:{ Exception -> 0x006f }
    L_0x0029:
        goto L_0x0011;	 Catch:{ Exception -> 0x006f }
    L_0x002a:
        r2 = r2.getInetAddresses();	 Catch:{ Exception -> 0x006f }
        r2 = java.util.Collections.list(r2);	 Catch:{ Exception -> 0x006f }
        r2 = r2.iterator();	 Catch:{ Exception -> 0x006f }
    L_0x0036:
        r3 = r2.hasNext();	 Catch:{ Exception -> 0x006f }
        if (r3 == 0) goto L_0x0011;	 Catch:{ Exception -> 0x006f }
    L_0x003c:
        r3 = r2.next();	 Catch:{ Exception -> 0x006f }
        r3 = (java.net.InetAddress) r3;	 Catch:{ Exception -> 0x006f }
        r3 = inetAddressToIpAddress(r3);	 Catch:{ Exception -> 0x006f }
        if (r3 == 0) goto L_0x0036;	 Catch:{ Exception -> 0x006f }
    L_0x0048:
        r1.add(r3);	 Catch:{ Exception -> 0x006f }
        goto L_0x0036;	 Catch:{ Exception -> 0x006f }
    L_0x004c:
        r0 = r1.isEmpty();	 Catch:{ Exception -> 0x006f }
        if (r0 != 0) goto L_0x006f;	 Catch:{ Exception -> 0x006f }
    L_0x0052:
        r0 = r1.size();	 Catch:{ Exception -> 0x006f }
        r0 = new java.lang.String[r0];	 Catch:{ Exception -> 0x006f }
        r2 = 0;	 Catch:{ Exception -> 0x006f }
        r1 = r1.iterator();	 Catch:{ Exception -> 0x006f }
    L_0x005d:
        r3 = r1.hasNext();	 Catch:{ Exception -> 0x006f }
        if (r3 == 0) goto L_0x006e;	 Catch:{ Exception -> 0x006f }
    L_0x0063:
        r3 = r1.next();	 Catch:{ Exception -> 0x006f }
        r3 = (java.lang.String) r3;	 Catch:{ Exception -> 0x006f }
        r0[r2] = r3;	 Catch:{ Exception -> 0x006f }
        r2 = r2 + 1;
        goto L_0x005d;
    L_0x006e:
        return r0;
    L_0x006f:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.getLocalHostList():java.lang.String[]");
    }

    public static java.lang.String getLocalHost() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = java.net.NetworkInterface.getNetworkInterfaces();	 Catch:{ Exception -> 0x004a }
        r0 = java.util.Collections.list(r0);	 Catch:{ Exception -> 0x004a }
        r0 = r0.iterator();	 Catch:{ Exception -> 0x004a }
    L_0x000c:
        r1 = r0.hasNext();	 Catch:{ Exception -> 0x004a }
        if (r1 == 0) goto L_0x004a;	 Catch:{ Exception -> 0x004a }
    L_0x0012:
        r1 = r0.next();	 Catch:{ Exception -> 0x004a }
        r1 = (java.net.NetworkInterface) r1;	 Catch:{ Exception -> 0x004a }
        r2 = r1.getName();	 Catch:{ Exception -> 0x004a }
        r3 = "usb";	 Catch:{ Exception -> 0x004a }
        r2 = r2.startsWith(r3);	 Catch:{ Exception -> 0x004a }
        if (r2 == 0) goto L_0x0025;	 Catch:{ Exception -> 0x004a }
    L_0x0024:
        goto L_0x000c;	 Catch:{ Exception -> 0x004a }
    L_0x0025:
        r1 = r1.getInetAddresses();	 Catch:{ Exception -> 0x004a }
        r1 = java.util.Collections.list(r1);	 Catch:{ Exception -> 0x004a }
        r1 = r1.iterator();	 Catch:{ Exception -> 0x004a }
    L_0x0031:
        r2 = r1.hasNext();	 Catch:{ Exception -> 0x004a }
        if (r2 == 0) goto L_0x000c;	 Catch:{ Exception -> 0x004a }
    L_0x0037:
        r2 = r1.next();	 Catch:{ Exception -> 0x004a }
        r2 = (java.net.InetAddress) r2;	 Catch:{ Exception -> 0x004a }
        r2 = inetAddressToIpAddress(r2);	 Catch:{ Exception -> 0x004a }
        if (r2 == 0) goto L_0x0031;	 Catch:{ Exception -> 0x004a }
    L_0x0043:
        r3 = r2.isEmpty();	 Catch:{ Exception -> 0x004a }
        if (r3 != 0) goto L_0x0031;
    L_0x0049:
        return r2;
    L_0x004a:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.getLocalHost():java.lang.String");
    }

    public static String getRandomUUID() {
        return UUID.randomUUID().toString().replace(HelpFormatter.DEFAULT_OPT_PREFIX, "").toUpperCase();
    }

    private boolean isSimulatorProperty() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r10 = this;
        r0 = "android";
        r1 = "";
        r2 = android.os.Build.MANUFACTURER;
        r3 = 0;
        r4 = 1;
        r5 = "ro.hardware";	 Catch:{ Exception -> 0x001e }
        r1 = getSystemProperty(r5);	 Catch:{ Exception -> 0x001e }
        if (r1 == 0) goto L_0x001c;	 Catch:{ Exception -> 0x001e }
    L_0x0010:
        r5 = r1.toLowerCase();	 Catch:{ Exception -> 0x001e }
        r6 = "intel";	 Catch:{ Exception -> 0x001e }
        r5 = r5.equals(r6);	 Catch:{ Exception -> 0x001e }
        if (r5 == 0) goto L_0x0025;
    L_0x001c:
        r5 = 1;
        goto L_0x0026;
    L_0x001e:
        r5 = TAG;
        r6 = "get property hardware fail.";
        io.agora.rtc.internal.Logging.e(r5, r6);
    L_0x0025:
        r5 = 0;
    L_0x0026:
        r6 = TAG;
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "hardware = ";
        r7.append(r8);
        r7.append(r1);
        r8 = ", suspectCount = ";
        r7.append(r8);
        r7.append(r5);
        r7 = r7.toString();
        io.agora.rtc.internal.Logging.i(r6, r7);
        r6 = "os.arch";	 Catch:{ Exception -> 0x0083 }
        r6 = java.lang.System.getProperty(r6);	 Catch:{ Exception -> 0x0083 }
        if (r6 == 0) goto L_0x0064;	 Catch:{ Exception -> 0x0083 }
    L_0x004c:
        r7 = r6.toLowerCase();	 Catch:{ Exception -> 0x0083 }
        r9 = "i686";	 Catch:{ Exception -> 0x0083 }
        r7 = r7.equals(r9);	 Catch:{ Exception -> 0x0083 }
        if (r7 == 0) goto L_0x008a;	 Catch:{ Exception -> 0x0083 }
    L_0x0058:
        r2 = r2.toLowerCase();	 Catch:{ Exception -> 0x0083 }
        r7 = "asus";	 Catch:{ Exception -> 0x0083 }
        r2 = r2.contains(r7);	 Catch:{ Exception -> 0x0083 }
        if (r2 != 0) goto L_0x008a;	 Catch:{ Exception -> 0x0083 }
    L_0x0064:
        r5 = r5 + 1;	 Catch:{ Exception -> 0x0083 }
        r2 = TAG;	 Catch:{ Exception -> 0x0083 }
        r7 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0083 }
        r7.<init>();	 Catch:{ Exception -> 0x0083 }
        r9 = "arch = ";	 Catch:{ Exception -> 0x0083 }
        r7.append(r9);	 Catch:{ Exception -> 0x0083 }
        r7.append(r6);	 Catch:{ Exception -> 0x0083 }
        r7.append(r8);	 Catch:{ Exception -> 0x0083 }
        r7.append(r5);	 Catch:{ Exception -> 0x0083 }
        r6 = r7.toString();	 Catch:{ Exception -> 0x0083 }
        io.agora.rtc.internal.Logging.i(r2, r6);	 Catch:{ Exception -> 0x0083 }
        goto L_0x008a;
    L_0x0083:
        r2 = TAG;
        r6 = "get property arch fail.";
        io.agora.rtc.internal.Logging.e(r2, r6);
    L_0x008a:
        r2 = android.os.Build.VERSION.SDK_INT;
        r6 = 28;
        if (r2 <= r6) goto L_0x0159;
    L_0x0090:
        r2 = r1.toLowerCase();
        r6 = "ttvm";
        r2 = r2.contains(r6);
        if (r2 == 0) goto L_0x009f;
    L_0x009c:
        r5 = r5 + 10;
        goto L_0x00ac;
    L_0x009f:
        r1 = r1.toLowerCase();
        r2 = "nox";
        r1 = r1.contains(r2);
        if (r1 == 0) goto L_0x00ac;
    L_0x00ab:
        goto L_0x009c;
    L_0x00ac:
        r1 = "ro.build.flavor";	 Catch:{ Exception -> 0x00e3 }
        r1 = getSystemProperty(r1);	 Catch:{ Exception -> 0x00e3 }
        if (r1 == 0) goto L_0x00c4;	 Catch:{ Exception -> 0x00e3 }
    L_0x00b4:
        r2 = "vbox";	 Catch:{ Exception -> 0x00e3 }
        r2 = r1.contains(r2);	 Catch:{ Exception -> 0x00e3 }
        if (r2 != 0) goto L_0x00c4;	 Catch:{ Exception -> 0x00e3 }
    L_0x00bc:
        r2 = "sdk_gphone";	 Catch:{ Exception -> 0x00e3 }
        r2 = r1.contains(r2);	 Catch:{ Exception -> 0x00e3 }
        if (r2 == 0) goto L_0x00ea;	 Catch:{ Exception -> 0x00e3 }
    L_0x00c4:
        r5 = r5 + 1;	 Catch:{ Exception -> 0x00e3 }
        r2 = TAG;	 Catch:{ Exception -> 0x00e3 }
        r6 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00e3 }
        r6.<init>();	 Catch:{ Exception -> 0x00e3 }
        r7 = "buildFlavor = ";	 Catch:{ Exception -> 0x00e3 }
        r6.append(r7);	 Catch:{ Exception -> 0x00e3 }
        r6.append(r1);	 Catch:{ Exception -> 0x00e3 }
        r6.append(r8);	 Catch:{ Exception -> 0x00e3 }
        r6.append(r5);	 Catch:{ Exception -> 0x00e3 }
        r1 = r6.toString();	 Catch:{ Exception -> 0x00e3 }
        io.agora.rtc.internal.Logging.i(r2, r1);	 Catch:{ Exception -> 0x00e3 }
        goto L_0x00ea;
    L_0x00e3:
        r1 = TAG;
        r2 = "get property buildFlavor fail.";
        io.agora.rtc.internal.Logging.e(r1, r2);
    L_0x00ea:
        r1 = "ro.product.board";	 Catch:{ Exception -> 0x011e }
        r1 = getSystemProperty(r1);	 Catch:{ Exception -> 0x011e }
        if (r1 == 0) goto L_0x00ff;	 Catch:{ Exception -> 0x011e }
    L_0x00f2:
        r2 = r1.contains(r0);	 Catch:{ Exception -> 0x011e }
        r6 = "goldfish";	 Catch:{ Exception -> 0x011e }
        r6 = r1.contains(r6);	 Catch:{ Exception -> 0x011e }
        r2 = r2 | r6;	 Catch:{ Exception -> 0x011e }
        if (r2 == 0) goto L_0x0125;	 Catch:{ Exception -> 0x011e }
    L_0x00ff:
        r5 = r5 + 1;	 Catch:{ Exception -> 0x011e }
        r2 = TAG;	 Catch:{ Exception -> 0x011e }
        r6 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x011e }
        r6.<init>();	 Catch:{ Exception -> 0x011e }
        r7 = "productBoard = ";	 Catch:{ Exception -> 0x011e }
        r6.append(r7);	 Catch:{ Exception -> 0x011e }
        r6.append(r1);	 Catch:{ Exception -> 0x011e }
        r6.append(r8);	 Catch:{ Exception -> 0x011e }
        r6.append(r5);	 Catch:{ Exception -> 0x011e }
        r1 = r6.toString();	 Catch:{ Exception -> 0x011e }
        io.agora.rtc.internal.Logging.i(r2, r1);	 Catch:{ Exception -> 0x011e }
        goto L_0x0125;
    L_0x011e:
        r1 = TAG;
        r2 = "get property productBoard fail.";
        io.agora.rtc.internal.Logging.e(r1, r2);
    L_0x0125:
        r1 = "ro.board.platform";	 Catch:{ Exception -> 0x0152 }
        r1 = getSystemProperty(r1);	 Catch:{ Exception -> 0x0152 }
        if (r1 == 0) goto L_0x0133;	 Catch:{ Exception -> 0x0152 }
    L_0x012d:
        r0 = r1.contains(r0);	 Catch:{ Exception -> 0x0152 }
        if (r0 == 0) goto L_0x0159;	 Catch:{ Exception -> 0x0152 }
    L_0x0133:
        r5 = r5 + 1;	 Catch:{ Exception -> 0x0152 }
        r0 = TAG;	 Catch:{ Exception -> 0x0152 }
        r2 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0152 }
        r2.<init>();	 Catch:{ Exception -> 0x0152 }
        r6 = "boardPlatform = ";	 Catch:{ Exception -> 0x0152 }
        r2.append(r6);	 Catch:{ Exception -> 0x0152 }
        r2.append(r1);	 Catch:{ Exception -> 0x0152 }
        r2.append(r8);	 Catch:{ Exception -> 0x0152 }
        r2.append(r5);	 Catch:{ Exception -> 0x0152 }
        r1 = r2.toString();	 Catch:{ Exception -> 0x0152 }
        io.agora.rtc.internal.Logging.i(r0, r1);	 Catch:{ Exception -> 0x0152 }
        goto L_0x0159;
    L_0x0152:
        r0 = TAG;
        r1 = "get property boardPlatform fail.";
        io.agora.rtc.internal.Logging.e(r0, r1);
    L_0x0159:
        if (r5 <= 0) goto L_0x015c;
    L_0x015b:
        r3 = 1;
    L_0x015c:
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.isSimulatorProperty():boolean");
    }

    private void updateViewOrientation() {
        if (this.mContext.get() != null) {
            if (this.mAccessible) {
                Display defaultDisplay = ((WindowManager) ((Context) this.mContext.get()).getSystemService("window")).getDefaultDisplay();
                if (defaultDisplay == null) {
                    Logging.e(TAG, "[updateViewOrientation] display is null!");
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
                    return;
                }
                return;
            }
        }
        Logging.e(TAG, "[updateViewOrientation] mContext is null or mAccessible is false!");
    }

    private void checkOrientation(int i) {
        if (i == -1) {
            return;
        }
        if (!this.mAccessible) {
            return;
        }
        if (i > 340 || i < 20 || ((i > 70 && i < 110) || ((i > ErrorCode.STARTDOWNLOAD_1 && i < 200) || (i > 250 && i < ConstantUtils.MSG_TYPE_ADDRESS)))) {
            updateViewOrientation();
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
                    public void onOrientationChanged(int i) {
                        if (i != -1) {
                            CommonUtility.this.checkOrientation(i);
                        }
                    }
                };
            }
            this.mOrientationListener.enable();
            Logging.i(TAG, "[enableOrientationListener] done!");
        } catch (Context context2) {
            Logging.e(TAG, "Unable to create OrientationEventListener, ", context2);
        }
    }

    private void disableOrientationListener() {
        OrientationEventListener orientationEventListener = this.mOrientationListener;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
            this.mOrientationListener = null;
            Logging.i(TAG, "[disableOrientationListener] done!");
            return;
        }
        Logging.e(TAG, "[disableOrientationListener] mOrientationListener is null!");
    }

    private void regiseterBroadcaster(Context context) {
        if (context != null) {
            this.mOrientationObserver = new BroadcastReceiver() {
                public void onReceive(Context context, Intent intent) {
                    if (intent.getAction().equals("android.intent.action.CONFIGURATION_CHANGED") != null && CommonUtility.this.mAccessible != null) {
                        CommonUtility.this.updateViewOrientation();
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            context.registerReceiver(this.mOrientationObserver, intentFilter);
            Logging.i(TAG, "[regiseterBroadcaster] done!");
        }
    }

    private void unregisterBroadcaster(Context context) {
        if (context != null) {
            BroadcastReceiver broadcastReceiver = this.mOrientationObserver;
            if (broadcastReceiver != null) {
                context.unregisterReceiver(broadcastReceiver);
                Logging.i(TAG, "[unregisterBroadcaster] done!");
            }
        }
    }

    private AudioManager getAudioManager(Context context) {
        return context == null ? null : (AudioManager) context.getSystemService("audio");
    }

    private static String getSystemProperty(String str) throws Exception {
        Class cls = Class.forName("android.os.SystemProperties");
        return (String) cls.getMethod("get", new Class[]{String.class}).invoke(cls, new Object[]{str});
    }

    private static boolean checkAccessNetworkState(Context context) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        if (context.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == null) {
            z = true;
        }
        return z;
    }

    private MediaNetworkInfo doGetNetworkInfo(Context context) {
        if (context != null) {
            if (this.mAccessible) {
                MediaNetworkInfo mediaNetworkInfo = new MediaNetworkInfo();
                String str = "";
                if (checkAccessNetworkState(context)) {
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
                        } else {
                            if (context.checkPermission(Permission.ACCESS_COARSE_LOCATION, Process.myPid(), Process.myUid()) == 0) {
                                getSignalStrength(context, mediaNetworkInfo);
                            }
                        }
                    } else if (checkAccessWifiState(context)) {
                        WifiManager wifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
                        DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
                        if (dhcpInfo != null) {
                            InetAddress intToInetAddress = intToInetAddress(dhcpInfo.gateway);
                            if (intToInetAddress != null) {
                                mediaNetworkInfo.gatewayIp4 = intToInetAddress.getHostAddress();
                            }
                        }
                        context = wifiManager.getConnectionInfo();
                        if (context != null) {
                            mediaNetworkInfo.ssid = str;
                            mediaNetworkInfo.bssid = str;
                            mediaNetworkInfo.rssi = context.getRssi();
                            mediaNetworkInfo.signalLevel = WifiManager.calculateSignalLevel(mediaNetworkInfo.rssi, 5);
                            mediaNetworkInfo.linkspeed = context.getLinkSpeed();
                            if (VERSION.SDK_INT >= 21) {
                                context = context.getFrequency();
                                mediaNetworkInfo.frequency = context;
                                if (context >= 5000) {
                                    mediaNetworkInfo.networkSubtype = 101;
                                } else if (context >= 2400) {
                                    mediaNetworkInfo.networkSubtype = 100;
                                }
                            }
                        }
                    } else {
                        mediaNetworkInfo.ssid = str;
                        mediaNetworkInfo.bssid = str;
                        mediaNetworkInfo.rssi = 0;
                        mediaNetworkInfo.signalLevel = 0;
                        mediaNetworkInfo.frequency = 0;
                        mediaNetworkInfo.linkspeed = 0;
                        return mediaNetworkInfo;
                    }
                    return mediaNetworkInfo;
                }
                mediaNetworkInfo.ssid = str;
                mediaNetworkInfo.bssid = str;
                mediaNetworkInfo.rssi = 0;
                mediaNetworkInfo.signalLevel = 0;
                mediaNetworkInfo.frequency = 0;
                mediaNetworkInfo.linkspeed = 0;
                return mediaNetworkInfo;
            }
        }
        return null;
    }

    private static String inetAddressToIpAddress(InetAddress inetAddress) {
        if (!inetAddress.isLoopbackAddress()) {
            if (inetAddress instanceof Inet4Address) {
                return ((Inet4Address) inetAddress).getHostAddress();
            }
            inetAddress = inetAddress instanceof Inet6Address;
        }
        return null;
    }

    private static boolean checkAccessWifiState(Context context) {
        boolean z = false;
        if (context == null) {
            return false;
        }
        if (context.checkPermission("android.permission.ACCESS_WIFI_STATE", Process.myPid(), Process.myUid()) == null) {
            z = true;
        }
        return z;
    }

    private static java.net.InetAddress intToInetAddress(int r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 4;
        r0 = new byte[r0];
        r1 = r3 & 255;
        r1 = (byte) r1;
        r2 = 0;
        r0[r2] = r1;
        r1 = r3 >> 8;
        r1 = r1 & 255;
        r1 = (byte) r1;
        r2 = 1;
        r0[r2] = r1;
        r1 = r3 >> 16;
        r1 = r1 & 255;
        r1 = (byte) r1;
        r2 = 2;
        r0[r2] = r1;
        r3 = r3 >> 24;
        r3 = r3 & 255;
        r3 = (byte) r3;
        r1 = 3;
        r0[r1] = r3;
        r3 = java.net.InetAddress.getByAddress(r0);	 Catch:{ UnknownHostException -> 0x0026 }
        return r3;
    L_0x0026:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.intToInetAddress(int):java.net.InetAddress");
    }

    @android.annotation.TargetApi(17)
    private boolean getSignalStrength(android.content.Context r7, io.agora.rtc.internal.RtcEngineMessage.MediaNetworkInfo r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r6 = this;
        r0 = 0;
        r1 = -1;
        if (r7 == 0) goto L_0x00d5;
    L_0x0004:
        r2 = android.os.Build.VERSION.SDK_INT;
        r3 = 17;
        if (r2 >= r3) goto L_0x000c;
    L_0x000a:
        goto L_0x00d5;
    L_0x000c:
        r2 = "phone";
        r7 = r7.getSystemService(r2);
        r7 = (android.telephony.TelephonyManager) r7;
        r7 = r7.getAllCellInfo();
        if (r7 == 0) goto L_0x00d4;
    L_0x001a:
        r2 = r7.isEmpty();
        if (r2 == 0) goto L_0x0022;
    L_0x0020:
        goto L_0x00d4;
    L_0x0022:
        r7 = r7.get(r0);
        r7 = (android.telephony.CellInfo) r7;
        if (r7 != 0) goto L_0x002b;
    L_0x002a:
        return r0;
    L_0x002b:
        r2 = 1;
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x0052 }
        if (r3 == r1) goto L_0x0034;	 Catch:{ Exception -> 0x0052 }
    L_0x0030:
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x0052 }
        if (r3 != 0) goto L_0x0054;	 Catch:{ Exception -> 0x0052 }
    L_0x0034:
        r3 = r7;	 Catch:{ Exception -> 0x0052 }
        r3 = (android.telephony.CellInfoGsm) r3;	 Catch:{ Exception -> 0x0052 }
        r3 = r3.getCellSignalStrength();	 Catch:{ Exception -> 0x0052 }
        if (r3 == 0) goto L_0x0054;	 Catch:{ Exception -> 0x0052 }
    L_0x003d:
        r6.mMobileType = r0;	 Catch:{ Exception -> 0x0052 }
        r4 = r3.getDbm();	 Catch:{ Exception -> 0x0052 }
        r8.rssi = r4;	 Catch:{ Exception -> 0x0052 }
        r4 = r3.getLevel();	 Catch:{ Exception -> 0x0052 }
        r8.signalLevel = r4;	 Catch:{ Exception -> 0x0052 }
        r3 = r3.getAsuLevel();	 Catch:{ Exception -> 0x0052 }
        r8.asu = r3;	 Catch:{ Exception -> 0x0052 }
        return r2;
    L_0x0052:
        r6.mMobileType = r1;
    L_0x0054:
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x007a }
        if (r3 == r1) goto L_0x005c;	 Catch:{ Exception -> 0x007a }
    L_0x0058:
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x007a }
        if (r3 != r2) goto L_0x007c;	 Catch:{ Exception -> 0x007a }
    L_0x005c:
        r3 = r7;	 Catch:{ Exception -> 0x007a }
        r3 = (android.telephony.CellInfoCdma) r3;	 Catch:{ Exception -> 0x007a }
        r3 = r3.getCellSignalStrength();	 Catch:{ Exception -> 0x007a }
        if (r3 == 0) goto L_0x007c;	 Catch:{ Exception -> 0x007a }
    L_0x0065:
        r6.mMobileType = r2;	 Catch:{ Exception -> 0x007a }
        r4 = r3.getDbm();	 Catch:{ Exception -> 0x007a }
        r8.rssi = r4;	 Catch:{ Exception -> 0x007a }
        r4 = r3.getLevel();	 Catch:{ Exception -> 0x007a }
        r8.signalLevel = r4;	 Catch:{ Exception -> 0x007a }
        r3 = r3.getAsuLevel();	 Catch:{ Exception -> 0x007a }
        r8.asu = r3;	 Catch:{ Exception -> 0x007a }
        return r2;
    L_0x007a:
        r6.mMobileType = r1;
    L_0x007c:
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x00aa }
        r4 = 2;	 Catch:{ Exception -> 0x00aa }
        if (r3 == r1) goto L_0x0085;	 Catch:{ Exception -> 0x00aa }
    L_0x0081:
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x00aa }
        if (r3 != r4) goto L_0x00ac;	 Catch:{ Exception -> 0x00aa }
    L_0x0085:
        r3 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x00aa }
        r5 = 18;	 Catch:{ Exception -> 0x00aa }
        if (r3 >= r5) goto L_0x008c;	 Catch:{ Exception -> 0x00aa }
    L_0x008b:
        return r0;	 Catch:{ Exception -> 0x00aa }
    L_0x008c:
        r3 = r7;	 Catch:{ Exception -> 0x00aa }
        r3 = (android.telephony.CellInfoWcdma) r3;	 Catch:{ Exception -> 0x00aa }
        r3 = r3.getCellSignalStrength();	 Catch:{ Exception -> 0x00aa }
        if (r3 == 0) goto L_0x00ac;	 Catch:{ Exception -> 0x00aa }
    L_0x0095:
        r6.mMobileType = r4;	 Catch:{ Exception -> 0x00aa }
        r4 = r3.getDbm();	 Catch:{ Exception -> 0x00aa }
        r8.rssi = r4;	 Catch:{ Exception -> 0x00aa }
        r4 = r3.getLevel();	 Catch:{ Exception -> 0x00aa }
        r8.signalLevel = r4;	 Catch:{ Exception -> 0x00aa }
        r3 = r3.getAsuLevel();	 Catch:{ Exception -> 0x00aa }
        r8.asu = r3;	 Catch:{ Exception -> 0x00aa }
        return r2;
    L_0x00aa:
        r6.mMobileType = r1;
    L_0x00ac:
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x00d2 }
        r4 = 3;	 Catch:{ Exception -> 0x00d2 }
        if (r3 == r1) goto L_0x00b5;	 Catch:{ Exception -> 0x00d2 }
    L_0x00b1:
        r3 = r6.mMobileType;	 Catch:{ Exception -> 0x00d2 }
        if (r3 != r4) goto L_0x00d4;	 Catch:{ Exception -> 0x00d2 }
    L_0x00b5:
        r7 = (android.telephony.CellInfoLte) r7;	 Catch:{ Exception -> 0x00d2 }
        r7 = r7.getCellSignalStrength();	 Catch:{ Exception -> 0x00d2 }
        if (r7 == 0) goto L_0x00d4;	 Catch:{ Exception -> 0x00d2 }
    L_0x00bd:
        r6.mMobileType = r4;	 Catch:{ Exception -> 0x00d2 }
        r3 = r7.getDbm();	 Catch:{ Exception -> 0x00d2 }
        r8.rssi = r3;	 Catch:{ Exception -> 0x00d2 }
        r3 = r7.getLevel();	 Catch:{ Exception -> 0x00d2 }
        r8.signalLevel = r3;	 Catch:{ Exception -> 0x00d2 }
        r7 = r7.getAsuLevel();	 Catch:{ Exception -> 0x00d2 }
        r8.asu = r7;	 Catch:{ Exception -> 0x00d2 }
        return r2;
    L_0x00d2:
        r6.mMobileType = r1;
    L_0x00d4:
        return r0;
    L_0x00d5:
        r6.mMobileType = r1;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.getSignalStrength(android.content.Context, io.agora.rtc.internal.RtcEngineMessage$MediaNetworkInfo):boolean");
    }

    private static String getAppStorageDir(Context context) {
        if (context != null) {
            if (context.checkPermission(Permission.READ_EXTERNAL_STORAGE, Process.myPid(), Process.myUid()) == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("/sdcard/");
                stringBuilder.append(context.getApplicationInfo().packageName);
                return stringBuilder.toString();
            }
            Logging.w(TAG, "read external storage is not granted");
        }
        return null;
    }

    private void checkVoipPermissions(Context context, String str) throws SecurityException {
        if (context == null || context.checkPermission(str, Process.myPid(), Process.myUid()) != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(" is not granted");
            throw new SecurityException(stringBuilder.toString());
        }
    }

    private void checkVoipPermissions(Context context) throws SecurityException {
        checkVoipPermissions(context, "android.permission.INTERNET");
        checkVoipPermissions(context, Permission.RECORD_AUDIO);
        checkVoipPermissions(context, "android.permission.MODIFY_AUDIO_SETTINGS");
        if (this.mVideoSourceType == 1 && this.mLocalVideoEnabled) {
            checkVoipPermissions(context, Permission.CAMERA);
        }
    }

    private int checkVoipPermissions(android.content.Context r3, int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = 1;
        r1 = -9;
        if (r4 == r0) goto L_0x0018;
    L_0x0005:
        r0 = 2;
        if (r4 == r0) goto L_0x000a;
    L_0x0008:
        r3 = -2;
        return r3;
    L_0x000a:
        r4 = "android.permission.INTERNET";	 Catch:{ SecurityException -> 0x0010 }
        r2.checkVoipPermissions(r3, r4);	 Catch:{ SecurityException -> 0x0010 }
        goto L_0x001b;
    L_0x0010:
        r3 = TAG;
        r4 = "Do not have Internet permission!";
        io.agora.rtc.internal.Logging.e(r3, r4);
        return r1;
    L_0x0018:
        r2.checkVoipPermissions(r3);	 Catch:{ SecurityException -> 0x001d }
    L_0x001b:
        r3 = 0;
        return r3;
    L_0x001d:
        r3 = move-exception;
        r4 = TAG;
        r0 = "Do not have enough permission! ";
        io.agora.rtc.internal.Logging.e(r4, r0, r3);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.CommonUtility.checkVoipPermissions(android.content.Context, int):int");
    }

    private String getAssetsCacheFile(Context context, String str) {
        String str2 = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getAssetsCacheFile filePath: ");
        stringBuilder.append(str);
        Logging.i(str2, stringBuilder.toString());
        try {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("wm_");
            stringBuilder2.append(str.replace(File.separator, "_"));
            File file = new File(context.getCacheDir(), stringBuilder2.toString());
            if (file.exists()) {
                file.delete();
            }
            context = context.getAssets().open(str);
            try {
                str = new FileOutputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = context.read(bArr);
                    if (read > 0) {
                        str.write(bArr, 0, read);
                    } else {
                        str.close();
                        context.close();
                        return file.getAbsolutePath();
                    }
                }
            } catch (Throwable th) {
                context.close();
            }
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    public void updateLocalVideoEnableState(boolean z) {
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateLocalVideoEnableState: ");
        stringBuilder.append(z);
        Logging.d(str, stringBuilder.toString());
        this.mLocalVideoEnabled = z;
    }

    public void updateVideoSourceType(int i) {
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateVideoSourceType: ");
        stringBuilder.append(i);
        Logging.d(str, stringBuilder.toString());
        this.mVideoSourceType = i;
    }
}
