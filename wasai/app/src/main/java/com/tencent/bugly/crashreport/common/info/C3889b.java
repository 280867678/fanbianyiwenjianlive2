package com.tencent.bugly.crashreport.common.info;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.common.info.b */
/* loaded from: classes.dex */
public class C3889b {

    /* renamed from: a */
    private static final String[] f18125a = {"/su", "/su/bin/su", "/sbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/data/local/su", "/system/xbin/su", "/system/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/system/bin/cufsdosck", "/system/xbin/cufsdosck", "/system/bin/cufsmgr", "/system/xbin/cufsmgr", "/system/bin/cufaevdd", "/system/xbin/cufaevdd", "/system/bin/conbb", "/system/xbin/conbb"};

    /* renamed from: b */
    private static final String[] f18126b = {"com.ami.duosupdater.ui", "com.ami.launchmetro", "com.ami.syncduosservices", "com.bluestacks.home", "com.bluestacks.windowsfilemanager", "com.bluestacks.settings", "com.bluestacks.bluestackslocationprovider", "com.bluestacks.appsettings", "com.bluestacks.bstfolder", "com.bluestacks.BstCommandProcessor", "com.bluestacks.s2p", "com.bluestacks.setup", "com.kaopu001.tiantianserver", "com.kpzs.helpercenter", "com.kaopu001.tiantianime", "com.android.development_settings", "com.android.development", "com.android.customlocale2", "com.genymotion.superuser", "com.genymotion.clipboardproxy", "com.uc.xxzs.keyboard", "com.uc.xxzs", "com.blue.huang17.agent", "com.blue.huang17.launcher", "com.blue.huang17.ime", "com.microvirt.guide", "com.microvirt.market", "com.microvirt.memuime", "cn.itools.vm.launcher", "cn.itools.vm.proxy", "cn.itools.vm.softkeyboard", "cn.itools.avdmarket", "com.syd.IME", "com.bignox.app.store.hd", "com.bignox.launcher", "com.bignox.app.phone", "com.bignox.app.noxservice", "com.android.noxpush", "com.haimawan.push", "me.haima.helpcenter", "com.windroy.launcher", "com.windroy.superuser", "com.windroy.launcher", "com.windroy.ime", "com.android.flysilkworm", "com.android.emu.inputservice", "com.tiantian.ime", "com.microvirt.launcher", "me.le8.androidassist", "com.vphone.helper", "com.vphone.launcher", "com.duoyi.giftcenter.giftcenter"};

    /* renamed from: c */
    private static final String[] f18127c = {"/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/qemud", "/dev/qemu_pipe", "/dev/socket/baseband_genyd", "/dev/socket/genyd"};

    /* renamed from: j */
    public static String m6204j() {
        return "";
    }

    /* renamed from: a */
    public static String m6222a() {
        try {
            return Build.MODEL;
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    /* renamed from: b */
    public static String m6219b() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    /* renamed from: c */
    public static int m6217c() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return -1;
            }
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: a */
    public static String m6221a(Context context) {
        String str = "fail";
        if (context == null) {
            return str;
        }
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return str == null ? "null" : str.toLowerCase();
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                C3971x.m5871a("Failed to get Android ID.", new Object[0]);
            }
            return str;
        }
    }

    /* renamed from: n */
    private static boolean m6200n() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
        r0 = java.lang.System.getProperty("os.arch");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m6220a(android.content.Context r3, boolean r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L_0x004d
            java.lang.String r4 = "ro.product.cpu.abilist"
            java.lang.String r4 = com.tencent.bugly.proguard.C3975z.m5841a(r3, r4)     // Catch: Throwable -> 0x004b
            boolean r1 = com.tencent.bugly.proguard.C3975z.m5828a(r4)     // Catch: Throwable -> 0x004b
            if (r1 != 0) goto L_0x0017
            java.lang.String r1 = "fail"
            boolean r1 = r4.equals(r1)     // Catch: Throwable -> 0x004b
            if (r1 == 0) goto L_0x001d
        L_0x0017:
            java.lang.String r4 = "ro.product.cpu.abi"
            java.lang.String r4 = com.tencent.bugly.proguard.C3975z.m5841a(r3, r4)     // Catch: Throwable -> 0x004b
        L_0x001d:
            boolean r3 = com.tencent.bugly.proguard.C3975z.m5828a(r4)     // Catch: Throwable -> 0x004b
            if (r3 != 0) goto L_0x004d
            java.lang.String r3 = "fail"
            boolean r3 = r4.equals(r3)     // Catch: Throwable -> 0x004b
            if (r3 == 0) goto L_0x002c
            goto L_0x004d
        L_0x002c:
            java.lang.Class<com.tencent.bugly.crashreport.common.info.b> r3 = com.tencent.bugly.crashreport.common.info.C3889b.class
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: Throwable -> 0x004b
            java.lang.String r1 = "ABI list: "
            r0.<init>(r1)     // Catch: Throwable -> 0x004b
            r0.append(r4)     // Catch: Throwable -> 0x004b
            java.lang.String r0 = r0.toString()     // Catch: Throwable -> 0x004b
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: Throwable -> 0x004b
            com.tencent.bugly.proguard.C3971x.m5869b(r3, r0, r2)     // Catch: Throwable -> 0x004b
            java.lang.String r3 = ","
            java.lang.String[] r3 = r4.split(r3)     // Catch: Throwable -> 0x004b
            r0 = r3[r1]     // Catch: Throwable -> 0x004b
            goto L_0x004d
        L_0x004b:
            r3 = move-exception
            goto L_0x0062
        L_0x004d:
            if (r0 != 0) goto L_0x0055
            java.lang.String r3 = "os.arch"
            java.lang.String r0 = java.lang.System.getProperty(r3)     // Catch: Throwable -> 0x004b
        L_0x0055:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: Throwable -> 0x004b
            r3.<init>()     // Catch: Throwable -> 0x004b
            r3.append(r0)     // Catch: Throwable -> 0x004b
            java.lang.String r3 = r3.toString()     // Catch: Throwable -> 0x004b
            return r3
        L_0x0062:
            boolean r4 = com.tencent.bugly.proguard.C3971x.m5870a(r3)
            if (r4 != 0) goto L_0x006b
            r3.printStackTrace()
        L_0x006b:
            java.lang.String r3 = "fail"
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C3889b.m6220a(android.content.Context, boolean):java.lang.String");
    }

    /* renamed from: d */
    public static long m6215d() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return -1L;
        }
    }

    /* renamed from: e */
    public static long m6213e() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return -1L;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:33:0x0074
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: f */
    public static long m6211f() {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C3889b.m6211f():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:59:0x00fc
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: g */
    public static long m6209g() {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C3889b.m6209g():long");
    }

    /* renamed from: h */
    public static long m6207h() {
        if (!m6200n()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return -2L;
            }
            th.printStackTrace();
            return -2L;
        }
    }

    /* renamed from: i */
    public static long m6205i() {
        if (!m6200n()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return -2L;
            }
            th.printStackTrace();
            return -2L;
        }
    }

    /* renamed from: k */
    public static String m6203k() {
        try {
            return Build.BRAND;
        } catch (Throwable th) {
            if (C3971x.m5870a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    /* renamed from: b */
    public static String m6218b(Context context) {
        TelephonyManager telephonyManager;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return null;
            }
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            if (activeNetworkInfo.getType() != 0 || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
                return "unknown";
            }
            int networkType = telephonyManager.getNetworkType();
            switch (networkType) {
                case 1:
                    return "GPRS";
                case 2:
                    return "EDGE";
                case 3:
                    return "UMTS";
                case 4:
                    return "CDMA";
                case 5:
                    return "EVDO_0";
                case 6:
                    return "EVDO_A";
                case 7:
                    return "1xRTT";
                case 8:
                    return "HSDPA";
                case 9:
                    return "HSUPA";
                case 10:
                    return "HSPA";
                case 11:
                    return "iDen";
                case 12:
                    return "EVDO_B";
                case 13:
                    return "LTE";
                case 14:
                    return "eHRPD";
                case 15:
                    return "HSPA+";
                default:
                    return "MOBILE(" + networkType + ")";
            }
        } catch (Exception e) {
            if (C3971x.m5870a(e)) {
                return "unknown";
            }
            e.printStackTrace();
            return "unknown";
        }
    }

    /* renamed from: c */
    public static String m6216c(Context context) {
        String a = C3975z.m5841a(context, "ro.miui.ui.version.name");
        if (C3975z.m5828a(a) || a.equals("fail")) {
            String a2 = C3975z.m5841a(context, "ro.build.version.emui");
            if (C3975z.m5828a(a2) || a2.equals("fail")) {
                String a3 = C3975z.m5841a(context, "ro.lenovo.series");
                if (C3975z.m5828a(a3) || a3.equals("fail")) {
                    String a4 = C3975z.m5841a(context, "ro.build.nubia.rom.name");
                    if (C3975z.m5828a(a4) || a4.equals("fail")) {
                        String a5 = C3975z.m5841a(context, "ro.meizu.product.model");
                        if (C3975z.m5828a(a5) || a5.equals("fail")) {
                            String a6 = C3975z.m5841a(context, "ro.build.version.opporom");
                            if (C3975z.m5828a(a6) || a6.equals("fail")) {
                                String a7 = C3975z.m5841a(context, "ro.vivo.os.build.display.id");
                                if (C3975z.m5828a(a7) || a7.equals("fail")) {
                                    String a8 = C3975z.m5841a(context, "ro.aa.romver");
                                    if (C3975z.m5828a(a8) || a8.equals("fail")) {
                                        String a9 = C3975z.m5841a(context, "ro.lewa.version");
                                        if (C3975z.m5828a(a9) || a9.equals("fail")) {
                                            String a10 = C3975z.m5841a(context, "ro.gn.gnromvernumber");
                                            if (C3975z.m5828a(a10) || a10.equals("fail")) {
                                                String a11 = C3975z.m5841a(context, "ro.build.tyd.kbstyle_version");
                                                if (C3975z.m5828a(a11) || a11.equals("fail")) {
                                                    return C3975z.m5841a(context, "ro.build.fingerprint") + "/" + C3975z.m5841a(context, "ro.build.rom.id");
                                                }
                                                return "dido/" + a11;
                                            }
                                            return "amigo/" + a10 + "/" + C3975z.m5841a(context, "ro.build.display.id");
                                        }
                                        return "tcl/" + a9 + "/" + C3975z.m5841a(context, "ro.build.display.id");
                                    }
                                    return "htc/" + a8 + "/" + C3975z.m5841a(context, "ro.build.description");
                                }
                                return "vivo/FUNTOUCH/" + a7;
                            }
                            return "Oppo/COLOROS/" + a6;
                        }
                        return "Meizu/FLYME/" + C3975z.m5841a(context, "ro.build.display.id");
                    }
                    return "Zte/NUBIA/" + a4 + "_" + C3975z.m5841a(context, "ro.build.nubia.rom.code");
                }
                String a12 = C3975z.m5841a(context, "ro.build.version.incremental");
                return "Lenovo/VIBE/" + a12;
            }
            return "HuaWei/EMOTION/" + a2;
        }
        return "XiaoMi/MIUI/" + a;
    }

    /* renamed from: d */
    public static String m6214d(Context context) {
        return C3975z.m5841a(context, "ro.board.platform");
    }

    /* renamed from: l */
    public static boolean m6202l() {
        boolean z;
        String[] strArr = f18125a;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else if (new File(strArr[i]).exists()) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        return (Build.TAGS != null && Build.TAGS.contains("test-keys")) || z;
    }

    /* renamed from: e */
    public static boolean m6212e(Context context) {
        if (m6208g(context) != null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String[] strArr = f18127c;
            if (i >= strArr.length) {
                break;
            } else if (i == 0) {
                if (new File(strArr[i]).exists()) {
                    i++;
                }
                arrayList.add(Integer.valueOf(i));
                i++;
            } else {
                if (!new File(strArr[i]).exists()) {
                    i++;
                }
                arrayList.add(Integer.valueOf(i));
                i++;
            }
        }
        return (arrayList.isEmpty() ? null : arrayList.toString()) != null;
    }

    /* renamed from: g */
    private static String m6208g(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String[] strArr = f18126b;
            if (i >= strArr.length) {
                break;
            }
            try {
                packageManager.getPackageInfo(strArr[i], 1);
                arrayList.add(Integer.valueOf(i));
            } catch (PackageManager.NameNotFoundException unused) {
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.toString();
    }

    /* renamed from: f */
    public static boolean m6210f(Context context) {
        return (((m6206h(context) | m6198p()) | m6197q()) | m6199o()) > 0;
    }

    /* renamed from: o */
    private static int m6199o() {
        try {
            Method method = Class.forName("android.app.ActivityManagerNative").getMethod("getDefault", new Class[0]);
            method.setAccessible(true);
            return method.invoke(null, new Object[0]).getClass().getName().startsWith("$Proxy") ? 256 : 0;
        } catch (Exception unused) {
            return 256;
        }
    }

    /* renamed from: h */
    private static int m6206h(Context context) {
        int i;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageManager.getInstallerPackageName("de.robv.android.xposed.installer");
            i = 1;
        } catch (Exception unused) {
            i = 0;
        }
        try {
            packageManager.getInstallerPackageName("com.saurik.substrate");
            return i | 2;
        } catch (Exception unused2) {
            return i;
        }
    }

    /* renamed from: p */
    private static int m6198p() {
        StackTraceElement[] stackTrace;
        try {
            throw new Exception("detect hook");
        } catch (Exception e) {
            int i = 0;
            int i2 = 0;
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("main")) {
                    i |= 4;
                }
                if (stackTraceElement.getClassName().equals("de.robv.android.xposed.XposedBridge") && stackTraceElement.getMethodName().equals("handleHookedMethod")) {
                    i |= 8;
                }
                if (stackTraceElement.getClassName().equals("com.saurik.substrate.MS$2") && stackTraceElement.getMethodName().equals("invoked")) {
                    i |= 16;
                }
                if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit") && (i2 = i2 + 1) == 2) {
                    i |= 32;
                }
            }
            return i;
        }
    }

    /* renamed from: q */
    private static int m6197q() {
        BufferedReader bufferedReader;
        UnsupportedEncodingException e;
        FileNotFoundException e2;
        IOException e3;
        int i = 0;
        BufferedReader bufferedReader2 = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                HashSet hashSet = new HashSet();
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/maps"), "utf-8"));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        } else if (readLine.endsWith(".so") || readLine.endsWith(".jar")) {
                            hashSet.add(readLine.substring(readLine.lastIndexOf(" ") + 1));
                        }
                    } catch (FileNotFoundException e4) {
                        e2 = e4;
                        e2.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return i;
                    } catch (UnsupportedEncodingException e5) {
                        e = e5;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return i;
                    } catch (IOException e6) {
                        e3 = e6;
                        e3.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return i;
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).toLowerCase().contains("xposed")) {
                        i |= 64;
                    }
                    if (((String) next).contains("com.saurik.substrate")) {
                        i |= 128;
                    }
                }
                bufferedReader.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
        } catch (FileNotFoundException e8) {
            e2 = e8;
            bufferedReader = null;
        } catch (UnsupportedEncodingException e9) {
            e = e9;
            bufferedReader = null;
        } catch (IOException e10) {
            e3 = e10;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                try {
                    bufferedReader2.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            throw th;
        }
        return i;
    }

    /* renamed from: m */
    public static boolean m6201m() {
        float maxMemory = (float) (Runtime.getRuntime().maxMemory() / 1048576.0d);
        float f = (float) (Runtime.getRuntime().totalMemory() / 1048576.0d);
        float f2 = maxMemory - f;
        C3971x.m5866c("maxMemory : %f", Float.valueOf(maxMemory));
        C3971x.m5866c("totalMemory : %f", Float.valueOf(f));
        C3971x.m5866c("freeMemory : %f", Float.valueOf(f2));
        return f2 < 10.0f;
    }
}
