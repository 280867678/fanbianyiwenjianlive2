package com.aliyun.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.widget.ActivityChooserModel;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.cicada.player.utils.NativeUsed;
import com.gyf.immersionbar.NotchUtils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.json.JSONObject;

@NativeUsed
/* loaded from: classes3.dex */
public class DeviceInfoUtils {
    public static File ALIVC_DATA_FILE = null;
    public static final String DATA_DIRECTORY = "AlivcData";
    public static final int MAX_WRITE_COUNT = 10;
    public static final String UUID_FILE = "alivc_data.txt";
    public static final String UUID_PROP = "UUID";
    public static CpuProcessTracker mCpuTracker;
    public static Context sAppContext;
    public static String sCpuProcessorInfo;
    public static String sDeviceUUID;
    public static String sSessionId;
    public static int sWriteUUIDCount;

    static {
        NativeLoader.loadPlayer();
    }

    public static /* synthetic */ int access$008() {
        int i = sWriteUUIDCount;
        sWriteUUIDCount = i + 1;
        return i;
    }

    public static String generateNewSessionId() {
        String replace = UUID.randomUUID().toString().replace("-", "");
        sSessionId = replace;
        return replace;
    }

    public static String getApplicationName() {
        PackageManager packageManager;
        ApplicationInfo applicationInfo = null;
        try {
            packageManager = getSDKContext().getPackageManager();
            try {
                applicationInfo = packageManager.getApplicationInfo(getSDKContext().getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            packageManager = null;
        }
        return (String) packageManager.getApplicationLabel(applicationInfo);
    }

    public static String getCPUInfo() {
        String str;
        try {
            str = (String) Class.forName(NotchUtils.SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class).invoke(null, "ro.board.platform", "");
        } catch (Exception e) {
            e.printStackTrace();
            str = "";
        }
        return str.equals("") ? Build.HARDWARE : str;
    }

    public static String getCPUProcessorInfo() {
        if (!TextUtils.isEmpty(sCpuProcessorInfo)) {
            return sCpuProcessorInfo;
        }
        requestCPUInfo();
        return sCpuProcessorInfo;
    }

    public static String getCPUUsageRatio() {
        if (mCpuTracker == null) {
            mCpuTracker = new CpuProcessTracker();
        }
        mCpuTracker.updateCpuUsages(getSDKContext());
        return String.valueOf(mCpuTracker.getMyPicCpuPercent());
    }

    @SuppressLint({"SimpleDateFormat"})
    public static String getCurrentTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
    }

    public static String getDeviceBrand() {
        return Build.BRAND;
    }

    public static String getDeviceFeature() {
        JSONObject jSONObject = new JSONObject();
        if (sAppContext != null) {
            try {
                jSONObject.put("UIModeType", getUIModeType());
            } catch (Exception unused) {
            }
            putFeature(jSONObject, "android.hardware.audio.low_latency");
            putFeature(jSONObject, "android.hardware.bluetooth");
            putFeature(jSONObject, "android.hardware.bluetooth_le");
            putFeature(jSONObject, "android.hardware.screen.landscape");
            putFeature(jSONObject, "android.hardware.screen.portrait");
            if (Build.VERSION.SDK_INT >= 20) {
                putFeature(jSONObject, "android.hardware.type.watch");
            }
            if (Build.VERSION.SDK_INT >= 21) {
                putFeature(jSONObject, "android.hardware.audio.output");
                putFeature(jSONObject, "android.software.live_tv");
                putFeature(jSONObject, "android.hardware.opengles.aep");
            }
            if (Build.VERSION.SDK_INT >= 23) {
                putFeature(jSONObject, "android.hardware.audio.pro");
                putFeature(jSONObject, "android.hardware.type.automotive");
                putFeature(jSONObject, "android.hardware.sensor.hifi_sensors");
                putFeature(jSONObject, "android.software.midi");
            }
            if (Build.VERSION.SDK_INT >= 24) {
                putFeature(jSONObject, "android.software.picture_in_picture");
                putFeature(jSONObject, "android.hardware.vr.high_performance");
                putFeature(jSONObject, "android.hardware.vulkan.level");
                putFeature(jSONObject, "android.hardware.vulkan.version");
            }
            if (Build.VERSION.SDK_INT >= 27) {
                putFeature(jSONObject, "android.hardware.ram.low");
                putFeature(jSONObject, "android.hardware.ram.normal");
            }
            if (Build.VERSION.SDK_INT >= 26) {
                putFeature(jSONObject, "android.software.activities_on_secondary_displays");
                putFeature(jSONObject, "android.hardware.type.embedded");
                putFeature(jSONObject, "android.hardware.vr.headtracking");
                putFeature(jSONObject, "android.hardware.vulkan.compute");
            }
            putFeature(jSONObject, "android.hardware.touchscreen");
            putFeature(jSONObject, "android.hardware.faketouch");
            putFeature(jSONObject, "android.hardware.telephony");
            putFeature(jSONObject, "android.hardware.camera");
            putFeature(jSONObject, "android.hardware.nfc");
            putFeature(jSONObject, "android.hardware.location.gps");
            putFeature(jSONObject, "android.hardware.microphone");
            putFeature(jSONObject, "android.hardware.sensor.compass");
        }
        return jSONObject.toString();
    }

    public static String getDeviceManufacturer() {
        return Build.MANUFACTURER;
    }

    public static String getDeviceModel() {
        return Build.MODEL;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {all -> 0x005c, blocks: (B:14:0x002e, B:16:0x0036, B:22:0x0044), top: B:32:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[Catch: all -> 0x007f, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:9:0x000f, B:11:0x0013, B:12:0x0024, B:23:0x005c, B:25:0x0064, B:26:0x007b), top: B:34:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized java.lang.String getDeviceUUID() {
        /*
            java.lang.Class<com.aliyun.utils.DeviceInfoUtils> r0 = com.aliyun.utils.DeviceInfoUtils.class
            monitor-enter(r0)
            java.lang.String r1 = com.aliyun.utils.DeviceInfoUtils.sDeviceUUID     // Catch: java.lang.Throwable -> L7f
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L7f
            if (r1 != 0) goto Lf
            java.lang.String r1 = com.aliyun.utils.DeviceInfoUtils.sDeviceUUID     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r0)
            return r1
        Lf:
            java.io.File r1 = com.aliyun.utils.DeviceInfoUtils.ALIVC_DATA_FILE     // Catch: java.lang.Throwable -> L7f
            if (r1 != 0) goto L24
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L7f
            android.content.Context r2 = getSDKContext()     // Catch: java.lang.Throwable -> L7f
            java.io.File r2 = r2.getCacheDir()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = "AlivcData"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L7f
            com.aliyun.utils.DeviceInfoUtils.ALIVC_DATA_FILE = r1     // Catch: java.lang.Throwable -> L7f
        L24:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L7f
            java.io.File r2 = com.aliyun.utils.DeviceInfoUtils.ALIVC_DATA_FILE     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = "alivc_data.txt"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L7f
            r2 = 0
            java.io.File r3 = com.aliyun.utils.DeviceInfoUtils.ALIVC_DATA_FILE     // Catch: java.lang.Throwable -> L5c
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> L5c
            if (r3 != 0) goto L41
            java.io.File r3 = com.aliyun.utils.DeviceInfoUtils.ALIVC_DATA_FILE     // Catch: java.lang.Throwable -> L5c
            boolean r3 = r3.mkdir()     // Catch: java.lang.Throwable -> L5c
            if (r3 == 0) goto L3f
            goto L41
        L3f:
            r3 = 0
            goto L42
        L41:
            r3 = 1
        L42:
            if (r3 == 0) goto L5c
            java.util.Properties r3 = new java.util.Properties     // Catch: java.lang.Throwable -> L5c
            r3.<init>()     // Catch: java.lang.Throwable -> L5c
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L5c
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L5c
            r3.load(r4)     // Catch: java.lang.Throwable -> L5c
            r4.close()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r4 = "UUID"
            java.lang.String r3 = r3.getProperty(r4)     // Catch: java.lang.Throwable -> L5c
            com.aliyun.utils.DeviceInfoUtils.sDeviceUUID = r3     // Catch: java.lang.Throwable -> L5c
        L5c:
            java.lang.String r3 = com.aliyun.utils.DeviceInfoUtils.sDeviceUUID     // Catch: java.lang.Throwable -> L7f
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L7f
            if (r3 == 0) goto L7b
            com.aliyun.utils.DeviceInfoUtils.sWriteUUIDCount = r2     // Catch: java.lang.Throwable -> L7f
            java.util.UUID r2 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r3 = "-"
            java.lang.String r4 = ""
            java.lang.String r2 = r2.replace(r3, r4)     // Catch: java.lang.Throwable -> L7f
            com.aliyun.utils.DeviceInfoUtils.sDeviceUUID = r2     // Catch: java.lang.Throwable -> L7f
            writeUUIDToFile(r1, r2)     // Catch: java.lang.Throwable -> L7f
        L7b:
            java.lang.String r1 = com.aliyun.utils.DeviceInfoUtils.sDeviceUUID     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r0)
            return r1
        L7f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.DeviceInfoUtils.getDeviceUUID():java.lang.String");
    }

    public static String getElectricUsageRatio() {
        if (sAppContext == null) {
            return "0";
        }
        try {
            Intent registerReceiver = sAppContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i = -1;
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
            if (registerReceiver != null) {
                i = registerReceiver.getIntExtra("scale", -1);
            }
            return String.valueOf((int) ((intExtra / i) * 100.0f));
        } catch (Throwable unused) {
            return "0";
        }
    }

    public static String getGPUInfo() {
        return "";
    }

    public static String getMemoryUsageRatio() {
        Context context = sAppContext;
        if (context == null) {
            return "0";
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
            if (activityManager == null) {
                return "0";
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return (Build.VERSION.SDK_INT < 16 || memoryInfo.totalMem <= 0) ? "0" : String.valueOf((int) ((1.0f - ((((float) memoryInfo.availMem) * 1.0f) / ((float) memoryInfo.totalMem))) * 100.0f));
        } catch (Throwable unused) {
            return "0";
        }
    }

    public static String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getOpenGLVersion() {
        ConfigurationInfo deviceConfigurationInfo;
        Context context = sAppContext;
        if (context == null) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityChooserModel.ATTRIBUTE_ACTIVITY);
            if (activityManager == null || (deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo()) == null) {
                return null;
            }
            return Integer.toHexString(Integer.parseInt(deviceConfigurationInfo.reqGlEsVersion + ""));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Context getSDKContext() {
        return sAppContext;
    }

    public static String getSDKVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    public static String getTerminalType() {
        try {
            if (sAppContext == null || sAppContext.getResources() == null || sAppContext.getResources().getConfiguration() == null) {
                return "phone";
            }
            return (sAppContext.getResources().getConfiguration().screenLayout & 15) >= 3 ? "pad" : "phone";
        } catch (Throwable unused) {
            return "phone";
        }
    }

    public static String getUIModeType() throws Exception {
        int currentModeType = ((UiModeManager) sAppContext.getSystemService("uimode")).getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 2 ? currentModeType != 3 ? currentModeType != 4 ? currentModeType != 6 ? currentModeType != 7 ? currentModeType != 15 ? "UNDEFINED" : "MASK" : "VR_HEADSET" : "WATCH" : "TELEVISION" : "CAR" : "DESK" : "NORMAL";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @NativeUsed
    public static String native_getDeviceInfo(String str) {
        char c;
        switch (str.hashCode()) {
            case -2133529830:
                if (str.equals("device_manufacturer")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -1628011446:
                if (str.equals("cpu_usage")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1453464803:
                if (str.equals("terminal_type")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1287148950:
                if (str.equals("application_id")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1182845946:
                if (str.equals("os_name")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1117382559:
                if (str.equals("gpu_info")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -1010275000:
                if (str.equals("opengl_version")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -902394881:
                if (str.equals("electric_usage")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -601148322:
                if (str.equals("device_brand")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -591076352:
                if (str.equals("device_model")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 589850:
                if (str.equals("application_name")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 3601339:
                if (str.equals("uuid")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 216651451:
                if (str.equals("cpu_processor")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 501310693:
                if (str.equals("cpu_info")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 672836989:
                if (str.equals("os_version")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1000114701:
                if (str.equals("device_feature")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1271141047:
                if (str.equals("mem_usage")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return getTerminalType();
            case 1:
                return getDeviceModel();
            case 2:
                return ResourceDrawableDecoder.ANDROID_PACKAGE_NAME;
            case 3:
                return getOSVersion();
            case 4:
                return getDeviceUUID();
            case 5:
                return getSDKContext().getPackageName();
            case 6:
                return getApplicationName();
            case 7:
                return getCPUProcessorInfo();
            case '\b':
                return getCPUInfo();
            case '\t':
                return getGPUInfo();
            case '\n':
                return getOpenGLVersion();
            case 11:
                return getDeviceBrand();
            case '\f':
                return getDeviceManufacturer();
            case '\r':
                return getDeviceFeature();
            case 14:
                return getCPUUsageRatio();
            case 15:
                return getMemoryUsageRatio();
            case 16:
                return getElectricUsageRatio();
            default:
                return "";
        }
    }

    public static void putFeature(JSONObject jSONObject, String str) {
        try {
            jSONObject.put(str, sAppContext.getPackageManager().hasSystemFeature(str) ? "1" : "0");
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void requestCPUInfo() {
        /*
            r0 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L67
            java.lang.String r2 = "/proc/cpuinfo"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L56 java.lang.Exception -> L67
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L53
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L53
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            r3 = 0
            r4 = 0
        L13:
            r5 = 1
            int r4 = r4 + r5
            r6 = 30
            if (r4 < r6) goto L1a
            goto L3a
        L1a:
            java.lang.String r6 = ":\\s+"
            r7 = 2
            java.lang.String[] r0 = r0.split(r6, r7)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            int r6 = r0.length     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            if (r6 <= r5) goto L32
            r6 = r0[r3]     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            java.lang.String r7 = "Processor"
            boolean r6 = r6.contains(r7)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            if (r6 == 0) goto L32
            r0 = r0[r5]     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            com.aliyun.utils.DeviceInfoUtils.sCpuProcessorInfo = r0     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
        L32:
            java.lang.String r0 = com.aliyun.utils.DeviceInfoUtils.sCpuProcessorInfo     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            if (r0 != 0) goto L47
        L3a:
            r1.close()     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L4c java.lang.Exception -> L54
        L3d:
            r2.close()     // Catch: java.io.IOException -> L40 java.lang.Throwable -> L4c java.lang.Exception -> L54
        L40:
            r1.close()     // Catch: java.io.IOException -> L43
        L43:
            r2.close()     // Catch: java.io.IOException -> L72
            goto L72
        L47:
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L54
            goto L13
        L4c:
            r0 = move-exception
            goto L5a
        L4e:
            r2 = move-exception
            r8 = r2
            r2 = r0
            r0 = r8
            goto L5a
        L53:
            r2 = r0
        L54:
            r0 = r1
            goto L68
        L56:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
        L5a:
            if (r1 == 0) goto L61
            r1.close()     // Catch: java.io.IOException -> L60
            goto L61
        L60:
        L61:
            if (r2 == 0) goto L66
            r2.close()     // Catch: java.io.IOException -> L66
        L66:
            throw r0
        L67:
            r2 = r0
        L68:
            if (r0 == 0) goto L6f
            r0.close()     // Catch: java.io.IOException -> L6e
            goto L6f
        L6e:
        L6f:
            if (r2 == 0) goto L72
            goto L43
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.DeviceInfoUtils.requestCPUInfo():void");
    }

    public static void setSDKContext(Context context) {
        sAppContext = context != null ? context.getApplicationContext() : context;
        if (mCpuTracker == null) {
            mCpuTracker = new CpuProcessTracker();
        }
        mCpuTracker.updateCpuUsages(context);
    }

    public static void writeUUIDToFile(final File file, final String str) {
        if (file != null && !TextUtils.isEmpty(str)) {
            new Timer().schedule(new TimerTask() { // from class: com.aliyun.utils.DeviceInfoUtils.1
                /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:3:0x0001, B:5:0x000a, B:10:0x0016, B:12:0x0024), top: B:21:0x0001 }] */
                @Override // java.util.TimerTask, java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r6 = this;
                        r0 = 0
                        java.io.File r1 = r1     // Catch: java.lang.Throwable -> L34
                        boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L34
                        r2 = 1
                        if (r1 != 0) goto L15
                        java.io.File r1 = r1     // Catch: java.lang.Throwable -> L34
                        boolean r1 = r1.createNewFile()     // Catch: java.lang.Throwable -> L34
                        if (r1 == 0) goto L13
                        goto L15
                    L13:
                        r1 = 0
                        goto L16
                    L15:
                        r1 = 1
                    L16:
                        java.util.Properties r3 = new java.util.Properties     // Catch: java.lang.Throwable -> L34
                        r3.<init>()     // Catch: java.lang.Throwable -> L34
                        java.lang.String r4 = "UUID"
                        java.lang.String r5 = r2     // Catch: java.lang.Throwable -> L34
                        r3.setProperty(r4, r5)     // Catch: java.lang.Throwable -> L34
                        if (r1 == 0) goto L35
                        java.io.FileWriter r1 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L34
                        java.io.File r4 = r1     // Catch: java.lang.Throwable -> L34
                        r1.<init>(r4)     // Catch: java.lang.Throwable -> L34
                        r4 = 0
                        r3.store(r1, r4)     // Catch: java.lang.Throwable -> L34
                        r1.close()     // Catch: java.lang.Throwable -> L34
                        r0 = 1
                        goto L35
                    L34:
                    L35:
                        com.aliyun.utils.DeviceInfoUtils.access$008()
                        if (r0 != 0) goto L49
                        int r0 = com.aliyun.utils.DeviceInfoUtils.access$000()
                        r1 = 10
                        if (r0 >= r1) goto L49
                        java.io.File r0 = r1
                        java.lang.String r1 = r2
                        com.aliyun.utils.DeviceInfoUtils.access$100(r0, r1)
                    L49:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.aliyun.utils.DeviceInfoUtils.C08871.run():void");
                }
            }, 3000L);
        }
    }
}
