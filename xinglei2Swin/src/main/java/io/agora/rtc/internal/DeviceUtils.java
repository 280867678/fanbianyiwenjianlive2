package io.agora.rtc.internal;

import android.hardware.Camera;
import android.os.Build;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DeviceUtils {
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
    public static final int DEVICE_INFO_UNKNOWN = -1;
    private static final String[] H264_HW_BLACKLIST = new String[]{"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String TAG = "DeviceUtils";

    private static int getCoresFromFileInfo(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: io.agora.rtc.internal.DeviceUtils.getCoresFromFileInfo(java.lang.String):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 7 more
*/
        /*
        r0 = "close file stream";
        r1 = "DeviceUtils";
        r2 = 0;
        r3 = new java.io.FileInputStream;
        r3.<init>(r4);
        r4 = new java.io.BufferedReader;
        r2 = new java.io.InputStreamReader;
        r2.<init>(r3);
        r4.<init>(r2);
        r4 = r4.readLine();
        r3.close();
        r4 = getCoresFromFileString(r4);
        r3.close();
        goto L_0x0027;
        r2 = move-exception;
        io.agora.rtc.internal.Logging.e(r1, r0, r2);
        return r4;
        r4 = move-exception;
        goto L_0x002e;
        goto L_0x003a;
    L_0x002c:
        r4 = move-exception;
        r3 = r2;
        if (r3 == 0) goto L_0x0038;
        r3.close();
        goto L_0x0038;
        r2 = move-exception;
        io.agora.rtc.internal.Logging.e(r1, r0, r2);
        throw r4;
    L_0x0039:
        r3 = r2;
        r4 = -1;
        if (r3 == 0) goto L_0x0045;
        r3.close();
        goto L_0x0045;
        r2 = move-exception;
        io.agora.rtc.internal.Logging.e(r1, r0, r2);
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.DeviceUtils.getCoresFromFileInfo(java.lang.String):int");
    }

    public static String getDeviceId() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.MANUFACTURER);
        String str = "/";
        stringBuilder.append(str);
        stringBuilder.append(Build.MODEL);
        stringBuilder.append(str);
        stringBuilder.append(Build.PRODUCT);
        stringBuilder.append(str);
        stringBuilder.append(Build.DEVICE);
        stringBuilder.append(str);
        stringBuilder.append(VERSION.SDK_INT);
        stringBuilder.append(str);
        String str2 = "os.version";
        stringBuilder.append(System.getProperty(str2));
        String stringBuilder2 = stringBuilder.toString();
        if (stringBuilder2 != null) {
            stringBuilder2 = stringBuilder2.toLowerCase();
        }
        Matcher matcher = Pattern.compile(".*[A-Z][A-M][0-9]$").matcher(Build.ID);
        if (!Build.BRAND.toLowerCase().equals("samsung") || !Build.DEVICE.toLowerCase().startsWith("cs02") || matcher.find() || VERSION.SDK_INT != 19) {
            return stringBuilder2;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("yeshen/simulator/");
        stringBuilder.append(Build.MODEL);
        stringBuilder.append(str);
        stringBuilder.append(Build.PRODUCT);
        stringBuilder.append(str);
        stringBuilder.append(Build.DEVICE);
        stringBuilder.append(str);
        stringBuilder.append(VERSION.SDK_INT);
        stringBuilder.append(str);
        stringBuilder.append(System.getProperty(str2));
        return stringBuilder.toString();
    }

    public static String getDeviceInfo() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Build.MANUFACTURER);
        String str = "/";
        stringBuilder.append(str);
        stringBuilder.append(Build.MODEL);
        stringBuilder.append(str);
        stringBuilder.append(Build.HARDWARE);
        String stringBuilder2 = stringBuilder.toString();
        return stringBuilder2 != null ? stringBuilder2.toLowerCase() : stringBuilder2;
    }

    public static String getSystemInfo() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Android/");
        stringBuilder.append(VERSION.RELEASE);
        return stringBuilder.toString();
    }

    public static int selectFrontCamera() {
        try {
            return Camera.getNumberOfCameras() > 1 ? 1 : 0;
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return 0;
        }
    }

    public static int getNumberOfCameras() {
        try {
            return Camera.getNumberOfCameras();
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return 0;
        }
    }

    public static int getRecommendedEncoderType() {
        if (Arrays.asList(H264_HW_BLACKLIST).contains(Build.MODEL)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Model: ");
            stringBuilder.append(Build.MODEL);
            stringBuilder.append(" has black listed H.264 encoder.");
            Logging.w(TAG, stringBuilder.toString());
            return 1;
        } else if (VERSION.SDK_INT <= 18) {
            return 1;
        } else {
            return 0;
        }
    }

    public static int getNumberOfCPUCores() {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.DeviceUtils.getNumberOfCPUCores():int");
    }

    public static String getCpuName() {
        FileReader fileReader;
        Throwable e;
        Throwable th;
        String str = "failed to close proc file";
        String str2 = TAG;
        try {
            fileReader = new FileReader("/proc/cpuinfo");
            try {
                String[] split = new BufferedReader(fileReader).readLine().split(":\\s+", 2);
                for (int i = 0; i < split.length; i++) {
                }
                fileReader.close();
                String str3 = split[1];
                try {
                    fileReader.close();
                } catch (Throwable e2) {
                    Logging.e(str2, str, e2);
                }
                return str3;
            } catch (FileNotFoundException e3) {
                e = e3;
                Logging.e(str2, "getCpuName failed, no /proc/cpuinfo found in system", e);
                if (fileReader != null) {
                    fileReader.close();
                }
                return null;
            } catch (IOException e4) {
                e = e4;
                try {
                    Logging.e(str2, "getCpuName failed,", e);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable e22) {
                            Logging.e(str2, str, e22);
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable e222) {
                            Logging.e(str2, str, e222);
                        }
                    }
                    throw th;
                }
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            fileReader = null;
            Logging.e(str2, "getCpuName failed, no /proc/cpuinfo found in system", e);
            if (fileReader != null) {
                fileReader.close();
            }
            return null;
        } catch (IOException e6) {
            e = e6;
            fileReader = null;
            Logging.e(str2, "getCpuName failed,", e);
            if (fileReader != null) {
                fileReader.close();
            }
            return null;
        } catch (Throwable e2222) {
            Throwable th3 = e2222;
            fileReader = null;
            th = th3;
            if (fileReader != null) {
                fileReader.close();
            }
            throw th;
        }
    }

    public static String getCpuABI() {
        return Build.CPU_ABI;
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
        return new File("/sys/devices/system/cpu").listFiles(CPU_FILTER).length;
    }

    public static int getCPUMaxFreqKHz() {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
        r4 = getNumberOfCPUCores();	 Catch:{ IOException -> 0x0089 }
        if (r2 >= r4) goto L_0x0069;	 Catch:{ IOException -> 0x0089 }
    L_0x000a:
        r4 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0089 }
        r4.<init>();	 Catch:{ IOException -> 0x0089 }
        r5 = "/sys/devices/system/cpu/cpu";	 Catch:{ IOException -> 0x0089 }
        r4.append(r5);	 Catch:{ IOException -> 0x0089 }
        r4.append(r2);	 Catch:{ IOException -> 0x0089 }
        r5 = "/cpufreq/cpuinfo_max_freq";	 Catch:{ IOException -> 0x0089 }
        r4.append(r5);	 Catch:{ IOException -> 0x0089 }
        r4 = r4.toString();	 Catch:{ IOException -> 0x0089 }
        r5 = new java.io.File;	 Catch:{ IOException -> 0x0089 }
        r5.<init>(r4);	 Catch:{ IOException -> 0x0089 }
        r4 = r5.exists();	 Catch:{ IOException -> 0x0089 }
        if (r4 == 0) goto L_0x0066;	 Catch:{ IOException -> 0x0089 }
    L_0x002b:
        r4 = 128; // 0x80 float:1.794E-43 double:6.32E-322;	 Catch:{ IOException -> 0x0089 }
        r4 = new byte[r4];	 Catch:{ IOException -> 0x0089 }
        r6 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x0089 }
        r6.<init>(r5);	 Catch:{ IOException -> 0x0089 }
        r6.read(r4);	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        r5 = 0;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
    L_0x0038:
        r7 = r4[r5];	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        r7 = java.lang.Character.isDigit(r7);	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        if (r7 == 0) goto L_0x0046;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
    L_0x0040:
        r7 = r4.length;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        if (r5 >= r7) goto L_0x0046;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
    L_0x0043:
        r5 = r5 + 1;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        goto L_0x0038;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
    L_0x0046:
        r7 = new java.lang.String;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        r7.<init>(r4, r0, r5);	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        r4 = java.lang.Integer.parseInt(r7);	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        r5 = r4.intValue();	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
        if (r5 <= r3) goto L_0x005d;	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
    L_0x0059:
        r3 = r4.intValue();	 Catch:{ NumberFormatException -> 0x005d, all -> 0x0061 }
    L_0x005d:
        r6.close();	 Catch:{ IOException -> 0x0089 }
        goto L_0x0066;	 Catch:{ IOException -> 0x0089 }
    L_0x0061:
        r0 = move-exception;	 Catch:{ IOException -> 0x0089 }
        r6.close();	 Catch:{ IOException -> 0x0089 }
        throw r0;	 Catch:{ IOException -> 0x0089 }
    L_0x0066:
        r2 = r2 + 1;	 Catch:{ IOException -> 0x0089 }
        goto L_0x0004;	 Catch:{ IOException -> 0x0089 }
    L_0x0069:
        if (r3 != r1) goto L_0x0088;	 Catch:{ IOException -> 0x0089 }
    L_0x006b:
        r0 = new java.io.FileInputStream;	 Catch:{ IOException -> 0x0089 }
        r2 = "/proc/cpuinfo";	 Catch:{ IOException -> 0x0089 }
        r0.<init>(r2);	 Catch:{ IOException -> 0x0089 }
        r2 = "cpu MHz";	 Catch:{ all -> 0x0083 }
        r2 = parseFileForValue(r2, r0);	 Catch:{ all -> 0x0083 }
        r2 = r2 * 1000;
        if (r2 <= r3) goto L_0x007d;
    L_0x007c:
        goto L_0x007e;
    L_0x007d:
        r2 = r3;
    L_0x007e:
        r0.close();	 Catch:{ IOException -> 0x0089 }
        r1 = r2;	 Catch:{ IOException -> 0x0089 }
        goto L_0x0089;	 Catch:{ IOException -> 0x0089 }
    L_0x0083:
        r2 = move-exception;	 Catch:{ IOException -> 0x0089 }
        r0.close();	 Catch:{ IOException -> 0x0089 }
        throw r2;	 Catch:{ IOException -> 0x0089 }
    L_0x0088:
        r1 = r3;
    L_0x0089:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.DeviceUtils.getCPUMaxFreqKHz():int");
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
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
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.internal.DeviceUtils.parseFileForValue(java.lang.String, java.io.FileInputStream):int");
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
}
