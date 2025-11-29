package io.agora.rtc.gdp;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.ActivityManager.RunningTaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.opengl.GLES20;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.List;

public class GDPAndroid {
    private static final FileFilter CPU_FILTER = new FileFilter() {
        public boolean accept(File file) {
            file = file.getName();
            if (!file.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < file.length(); i++) {
                if (!Character.isDigit(file.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };
    private static final List<String> CPU_TEMP_FILE_PATHS = Arrays.asList(new String[]{"/sys/devices/system/cpu/cpu0/cpufreq/cpu_temp", "/sys/devices/system/cpu/cpu0/cpufreq/FakeShmoo_cpu_temp", "/sys/class/thermal/thermal_zone0/temp", "/sys/class/i2c-adapter/i2c-4/4-004c/temperature", "/sys/devices/platform/tegra-i2c.3/i2c-4/4-004c/temperature", "/sys/devices/platform/omap/omap_temp_sensor.0/temperature", "/sys/devices/platform/tegra_tmon/temp1_input", "/sys/kernel/debug/tegra_thermal/temp_tj", "/sys/devices/platform/s5p-tmu/temperature", "/sys/class/thermal/thermal_zone1/temp", "/sys/class/hwmon/hwmon0/device/temp1_input", "/sys/devices/virtual/thermal/thermal_zone1/temp", "/sys/devices/virtual/thermal/thermal_zone0/temp", "/sys/class/thermal/thermal_zone3/temp", "/sys/class/thermal/thermal_zone4/temp", "/sys/class/hwmon/hwmonX/temp1_input", "/sys/devices/platform/s5p-tmu/curr_temp"});
    private static final int DEVICEINFO_UNKNOWN = -1;
    private static String TAG = "GDPAndroid";
    private Context mAppContext = null;
    private String mGpuRenderer;
    private String mGpuVendor;

    private static int getCoresFromFileInfo(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: io.agora.rtc.gdp.GDPAndroid.getCoresFromFileInfo(java.lang.String):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        r0 = 0;
        r1 = new java.io.FileInputStream;
        r1.<init>(r2);
        r2 = new java.io.BufferedReader;
        r0 = new java.io.InputStreamReader;
        r0.<init>(r1);
        r2.<init>(r0);
        r0 = r2.readLine();
        r2.close();
        r2 = getCoresFromFileString(r0);
        r1.close();
        return r2;
        r2 = move-exception;
        goto L_0x0025;
        goto L_0x002c;
    L_0x0023:
        r2 = move-exception;
        r1 = r0;
        if (r1 == 0) goto L_0x002a;
        r1.close();
        throw r2;
    L_0x002b:
        r1 = r0;
        r2 = -1;
        if (r1 == 0) goto L_0x0032;
        r1.close();
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gdp.GDPAndroid.getCoresFromFileInfo(java.lang.String):int");
    }

    private boolean isTemperatureValid(double d) {
        return d >= -30.0d && d <= 250.0d;
    }

    public GDPAndroid() {
        String str = "unkown";
        this.mGpuVendor = str;
        this.mGpuRenderer = str;
    }

    public boolean initGDP(Context context) {
        this.mAppContext = context;
        if (isEGL14SupportedHere() != null) {
            gatherGlInfo();
        }
        return true;
    }

    public int getCpuCores() {
        return getNumberOfCPUCores();
    }

    public int getCpuClock() {
        return getCPUMaxFreqKHz();
    }

    public String getCpuVendor() {
        return Build.HARDWARE;
    }

    public int getRam() {
        return (int) (getTotalMemory(this.mAppContext) / 1024);
    }

    public String getGpuVendor() {
        return this.mGpuVendor;
    }

    public String getGpuRenderer() {
        return this.mGpuRenderer;
    }

    public int getOsVersion() {
        return VERSION.SDK_INT;
    }

    public String getDeviceName() {
        return Build.MODEL;
    }

    public int getBattery() {
        return getBatteryLevel();
    }

    private boolean isEGL14SupportedHere() {
        return VERSION.SDK_INT >= 21;
    }

    private void gatherGlInfo() {
        EglCore eglCore = new EglCore(null, 2);
        EglSurfaceBase offscreenSurface = new OffscreenSurface(eglCore, 1, 1);
        offscreenSurface.makeCurrent();
        this.mGpuVendor = GLES20.glGetString(7936);
        this.mGpuRenderer = GLES20.glGetString(7937);
        offscreenSurface.release();
        eglCore.release();
    }

    private int getBatteryLevel() {
        if (VERSION.SDK_INT >= 21) {
            return ((BatteryManager) this.mAppContext.getSystemService("batterymanager")).getIntProperty(4);
        }
        Intent registerReceiver = new ContextWrapper(this.mAppContext).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return (registerReceiver.getIntExtra("level", -1) * 100) / registerReceiver.getIntExtra("scale", -1);
    }

    private static int getNumberOfCPUCores() {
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
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 10;
        if (r0 > r1) goto L_0x0008;
    L_0x0006:
        r0 = 1;
        return r0;
    L_0x0008:
        r0 = -1;
        r1 = "/sys/devices/system/cpu/possible";	 Catch:{ SecurityException -> 0x001f, SecurityException -> 0x001f }
        r1 = getCoresFromFileInfo(r1);	 Catch:{ SecurityException -> 0x001f, SecurityException -> 0x001f }
        if (r1 != r0) goto L_0x0017;	 Catch:{ SecurityException -> 0x001f, SecurityException -> 0x001f }
    L_0x0011:
        r1 = "/sys/devices/system/cpu/present";	 Catch:{ SecurityException -> 0x001f, SecurityException -> 0x001f }
        r1 = getCoresFromFileInfo(r1);	 Catch:{ SecurityException -> 0x001f, SecurityException -> 0x001f }
    L_0x0017:
        if (r1 != r0) goto L_0x001e;	 Catch:{ SecurityException -> 0x001f, SecurityException -> 0x001f }
    L_0x0019:
        r0 = getCoresFromCPUFileList();	 Catch:{ SecurityException -> 0x001f, SecurityException -> 0x001f }
        goto L_0x001f;
    L_0x001e:
        r0 = r1;
    L_0x001f:
        r1 = TAG;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "cores:";
        r2.append(r3);
        r2.append(r0);
        r2 = r2.toString();
        android.util.Log.i(r1, r2);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gdp.GDPAndroid.getNumberOfCPUCores():int");
    }

    private static int getCoresFromFileString(String str) {
        if (str != null) {
            if (str.matches("0-[\\d]+$")) {
                return Integer.valueOf(str.substring(2)).intValue() + 1;
            }
        }
        return -1;
    }

    private static int getCoresFromCPUFileList() {
        return new File("/sys/devices/system/cpu/").listFiles(CPU_FILTER).length;
    }

    private static int getCPUMaxFreqKHz() {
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
        r0 = 0;
        r1 = -1;
        r2 = 0;
        r3 = -1;
    L_0x0004:
        r4 = getNumberOfCPUCores();	 Catch:{ IOException -> 0x008f }
        if (r2 >= r4) goto L_0x006f;	 Catch:{ IOException -> 0x008f }
    L_0x000a:
        r4 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x008f }
        r4.<init>();	 Catch:{ IOException -> 0x008f }
        r5 = "/sys/devices/system/cpu/cpu";	 Catch:{ IOException -> 0x008f }
        r4.append(r5);	 Catch:{ IOException -> 0x008f }
        r4.append(r2);	 Catch:{ IOException -> 0x008f }
        r5 = "/cpufreq/cpuinfo_max_freq";	 Catch:{ IOException -> 0x008f }
        r4.append(r5);	 Catch:{ IOException -> 0x008f }
        r4 = r4.toString();	 Catch:{ IOException -> 0x008f }
        r5 = new java.io.File;	 Catch:{ IOException -> 0x008f }
        r5.<init>(r4);	 Catch:{ IOException -> 0x008f }
        r4 = r5.exists();	 Catch:{ IOException -> 0x008f }
        if (r4 == 0) goto L_0x006c;	 Catch:{ IOException -> 0x008f }
    L_0x002b:
        r4 = r5.canRead();	 Catch:{ IOException -> 0x008f }
        if (r4 == 0) goto L_0x006c;	 Catch:{ IOException -> 0x008f }
    L_0x0031:
        r4 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ IOException -> 0x008f }
        r4 = new byte[r4];	 Catch:{ IOException -> 0x008f }
        r6 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x008f }
        r6.<init>(r5);	 Catch:{ IOException -> 0x008f }
        r6.read(r4);	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        r5 = 0;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
    L_0x003e:
        r7 = r4[r5];	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        r7 = java.lang.Character.isDigit(r7);	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        if (r7 == 0) goto L_0x004c;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
    L_0x0046:
        r7 = r4.length;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        if (r5 >= r7) goto L_0x004c;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
    L_0x0049:
        r5 = r5 + 1;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        goto L_0x003e;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
    L_0x004c:
        r7 = new java.lang.String;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        r7.<init>(r4, r0, r5);	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        r4 = java.lang.Integer.parseInt(r7);	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        r5 = r4.intValue();	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
        if (r5 <= r3) goto L_0x0063;	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
    L_0x005f:
        r3 = r4.intValue();	 Catch:{ NumberFormatException -> 0x0063, all -> 0x0067 }
    L_0x0063:
        r6.close();	 Catch:{ IOException -> 0x008f }
        goto L_0x006c;	 Catch:{ IOException -> 0x008f }
    L_0x0067:
        r0 = move-exception;	 Catch:{ IOException -> 0x008f }
        r6.close();	 Catch:{ IOException -> 0x008f }
        throw r0;	 Catch:{ IOException -> 0x008f }
    L_0x006c:
        r2 = r2 + 1;	 Catch:{ IOException -> 0x008f }
        goto L_0x0004;	 Catch:{ IOException -> 0x008f }
    L_0x006f:
        if (r3 != r1) goto L_0x008e;	 Catch:{ IOException -> 0x008f }
    L_0x0071:
        r0 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x008f }
        r2 = "/proc/cpuinfo";	 Catch:{ IOException -> 0x008f }
        r0.<init>(r2);	 Catch:{ IOException -> 0x008f }
        r2 = "cpu MHz";	 Catch:{ all -> 0x0089 }
        r2 = parseFileForValue(r2, r0);	 Catch:{ all -> 0x0089 }
        r2 = r2 * 1000;
        if (r2 <= r3) goto L_0x0083;
    L_0x0082:
        goto L_0x0084;
    L_0x0083:
        r2 = r3;
    L_0x0084:
        r0.close();	 Catch:{ IOException -> 0x008f }
        r1 = r2;	 Catch:{ IOException -> 0x008f }
        goto L_0x008f;	 Catch:{ IOException -> 0x008f }
    L_0x0089:
        r2 = move-exception;	 Catch:{ IOException -> 0x008f }
        r0.close();	 Catch:{ IOException -> 0x008f }
        throw r2;	 Catch:{ IOException -> 0x008f }
    L_0x008e:
        r1 = r3;
    L_0x008f:
        r0 = TAG;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "max freq:";
        r2.append(r3);
        r2.append(r1);
        r2 = r2.toString();
        android.util.Log.i(r0, r2);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gdp.GDPAndroid.getCPUMaxFreqKHz():int");
    }

    private static long getTotalMemory(android.content.Context r6) {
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
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = "total mem:";
        r2 = 16;
        if (r0 < r2) goto L_0x0031;
    L_0x0008:
        r0 = new android.app.ActivityManager$MemoryInfo;
        r0.<init>();
        r2 = "activity";
        r6 = r6.getSystemService(r2);
        r6 = (android.app.ActivityManager) r6;
        r6.getMemoryInfo(r0);
        r6 = TAG;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r1);
        r3 = r0.totalMem;
        r2.append(r3);
        r1 = r2.toString();
        android.util.Log.i(r6, r1);
        r0 = r0.totalMem;
        return r0;
    L_0x0031:
        r2 = -1;
        r6 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x004e }
        r0 = "/proc/meminfo";	 Catch:{ IOException -> 0x004e }
        r6.<init>(r0);	 Catch:{ IOException -> 0x004e }
        r0 = "MemTotal";	 Catch:{ all -> 0x0049 }
        r0 = parseFileForValue(r0, r6);	 Catch:{ all -> 0x0049 }
        r2 = (long) r0;
        r4 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r2 = r2 * r4;
        r6.close();	 Catch:{ IOException -> 0x004e }
        goto L_0x004e;	 Catch:{ IOException -> 0x004e }
    L_0x0049:
        r0 = move-exception;	 Catch:{ IOException -> 0x004e }
        r6.close();	 Catch:{ IOException -> 0x004e }
        throw r0;	 Catch:{ IOException -> 0x004e }
    L_0x004e:
        r6 = TAG;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r1);
        r0.append(r2);
        r0 = r0.toString();
        android.util.Log.i(r6, r0);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gdp.GDPAndroid.getTotalMemory(android.content.Context):long");
    }

    private static int parseFileForValue(java.lang.String r6, java.io.FileInputStream r7) {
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
        r0 = 1024; // 0x400 float:1.435E-42 double:5.06E-321;
        r0 = new byte[r0];
        r7 = r7.read(r0);	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        r1 = 0;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x0009:
        if (r1 >= r7) goto L_0x003a;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x000b:
        r2 = r0[r1];	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        r3 = 10;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        if (r2 == r3) goto L_0x0013;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x0011:
        if (r1 != 0) goto L_0x0037;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x0013:
        r2 = r0[r1];	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        if (r2 != r3) goto L_0x0019;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x0017:
        r1 = r1 + 1;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x0019:
        r2 = r1;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x001a:
        if (r2 >= r7) goto L_0x0037;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x001c:
        r3 = r2 - r1;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        r4 = r0[r2];	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        r5 = r6.charAt(r3);	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        if (r4 == r5) goto L_0x0027;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x0026:
        goto L_0x0037;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x0027:
        r4 = r6.length();	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        r4 = r4 + -1;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        if (r3 != r4) goto L_0x0034;	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
    L_0x002f:
        r6 = extractValue(r0, r2);	 Catch:{ IOException -> 0x003a, IOException -> 0x003a }
        return r6;
    L_0x0034:
        r2 = r2 + 1;
        goto L_0x001a;
    L_0x0037:
        r1 = r1 + 1;
        goto L_0x0009;
    L_0x003a:
        r6 = -1;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gdp.GDPAndroid.parseFileForValue(java.lang.String, java.io.FileInputStream):int");
    }

    private static int extractValue(byte[] bArr, int i) {
        while (i < bArr.length && bArr[i] != (byte) 10) {
            if (Character.isDigit(bArr[i])) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    public boolean checkBackground() {
        ActivityManager activityManager = (ActivityManager) this.mAppContext.getSystemService("activity");
        if (VERSION.SDK_INT > 21) {
            List<RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
            if (!runningAppProcesses.isEmpty()) {
                for (RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.importance == 100) {
                        return false;
                    }
                }
            }
        }
        String packageName = this.mAppContext.getPackageName();
        List runningTasks = activityManager.getRunningTasks(1);
        if (!runningTasks.isEmpty()) {
            ComponentName componentName = ((RunningTaskInfo) runningTasks.get(0)).topActivity;
            if (componentName != null) {
                return packageName.equals(componentName.getPackageName()) ^ true;
            }
        }
        return true;
    }

    public int getCpuTemperature() {
        double doubleValue;
        int i = 0;
        while (i < CPU_TEMP_FILE_PATHS.size()) {
            String str = (String) CPU_TEMP_FILE_PATHS.get(i);
            Double valueOf = Double.valueOf(readOneLine(new File(str)));
            String str2 = "getCpuTemperature valid path:";
            String str3;
            StringBuilder stringBuilder;
            if (isTemperatureValid(valueOf.doubleValue())) {
                doubleValue = valueOf.doubleValue();
                str3 = TAG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                Log.i(str3, stringBuilder.toString());
                break;
            } else if (isTemperatureValid(valueOf.doubleValue() / 1000.0d)) {
                doubleValue = valueOf.doubleValue() / 1000.0d;
                str3 = TAG;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                Log.i(str3, stringBuilder.toString());
                break;
            } else {
                i++;
            }
        }
        doubleValue = 0.0d;
        return (int) (doubleValue * 1000.0d);
    }

    private double readOneLine(java.io.File r6) {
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
        r5 = this;
        r0 = "";
        r1 = r6.exists();
        r2 = -4541763675970600960; // 0xc0f86a0000000000 float:0.0 double:-100000.0;
        if (r1 != 0) goto L_0x000e;
    L_0x000d:
        return r2;
    L_0x000e:
        r1 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x002b }
        r1.<init>(r6);	 Catch:{ IOException -> 0x002b }
        r6 = new java.io.InputStreamReader;	 Catch:{ IOException -> 0x002b }
        r6.<init>(r1);	 Catch:{ IOException -> 0x002b }
        r4 = new java.io.BufferedReader;	 Catch:{ IOException -> 0x002b }
        r4.<init>(r6);	 Catch:{ IOException -> 0x002b }
        r0 = r4.readLine();	 Catch:{ IOException -> 0x002b }
        r1.close();	 Catch:{ IOException -> 0x002b }
        r6.close();	 Catch:{ IOException -> 0x002b }
        r4.close();	 Catch:{ IOException -> 0x002b }
        goto L_0x002f;
    L_0x002b:
        r6 = move-exception;
        r6.printStackTrace();
    L_0x002f:
        r2 = java.lang.Double.parseDouble(r0);	 Catch:{ NumberFormatException -> 0x0033 }
    L_0x0033:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gdp.GDPAndroid.readOneLine(java.io.File):double");
    }
}
