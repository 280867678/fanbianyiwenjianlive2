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
import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.umeng.socialize.net.dplus.C16398a;
import com.umeng.socialize.net.utils.C16443b;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: com.tencent.bugly.crashreport.common.info.b */
/* loaded from: classes5.dex */
public class C12214b {

    /* renamed from: a */
    private static final String[] f41460a = {"/su", "/su/bin/su", "/sbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/data/local/su", "/system/xbin/su", "/system/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/system/bin/cufsdosck", "/system/xbin/cufsdosck", "/system/bin/cufsmgr", "/system/xbin/cufsmgr", "/system/bin/cufaevdd", "/system/xbin/cufaevdd", "/system/bin/conbb", "/system/xbin/conbb"};

    /* renamed from: b */
    private static final String[] f41461b = {"com.ami.duosupdater.ui", "com.ami.launchmetro", "com.ami.syncduosservices", "com.bluestacks.home", "com.bluestacks.windowsfilemanager", "com.bluestacks.settings", "com.bluestacks.bluestackslocationprovider", "com.bluestacks.appsettings", "com.bluestacks.bstfolder", "com.bluestacks.BstCommandProcessor", "com.bluestacks.s2p", "com.bluestacks.setup", "com.kaopu001.tiantianserver", "com.kpzs.helpercenter", "com.kaopu001.tiantianime", "com.android.development_settings", "com.android.development", "com.android.customlocale2", "com.genymotion.superuser", "com.genymotion.clipboardproxy", "com.uc.xxzs.keyboard", "com.uc.xxzs", "com.blue.huang17.agent", "com.blue.huang17.launcher", "com.blue.huang17.ime", "com.microvirt.guide", "com.microvirt.market", "com.microvirt.memuime", "cn.itools.vm.launcher", "cn.itools.vm.proxy", "cn.itools.vm.softkeyboard", "cn.itools.avdmarket", "com.syd.IME", "com.bignox.app.store.hd", "com.bignox.launcher", "com.bignox.app.phone", "com.bignox.app.noxservice", "com.android.noxpush", "com.haimawan.push", "me.haima.helpcenter", "com.windroy.launcher", "com.windroy.superuser", "com.windroy.launcher", "com.windroy.ime", "com.android.flysilkworm", "com.android.emu.inputservice", "com.tiantian.ime", "com.microvirt.launcher", "me.le8.androidassist", "com.vphone.helper", "com.vphone.launcher", "com.duoyi.giftcenter.giftcenter"};

    /* renamed from: c */
    private static final String[] f41462c = {"/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/qemud", "/dev/qemu_pipe", "/dev/socket/baseband_genyd", "/dev/socket/genyd"};

    /* renamed from: d */
    private static String f41463d = null;

    /* renamed from: e */
    private static String f41464e = null;

    /* renamed from: d */
    public static String m30947d() {
        return Constants.f8361n;
    }

    /* renamed from: e */
    public static String m30945e() {
        return Constants.f8361n;
    }

    /* renamed from: f */
    public static String m30943f() {
        return Constants.f8361n;
    }

    /* renamed from: a */
    public static String m30954a() {
        try {
            return Build.MODEL;
        } catch (Throwable th) {
            if (C12296x.m30575a(th)) {
                return C16398a.f51288V;
            }
            th.printStackTrace();
            return C16398a.f51288V;
        }
    }

    /* renamed from: b */
    public static String m30951b() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable th) {
            if (C12296x.m30575a(th)) {
                return C16398a.f51288V;
            }
            th.printStackTrace();
            return C16398a.f51288V;
        }
    }

    /* renamed from: c */
    public static int m30949c() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable th) {
            if (C12296x.m30575a(th)) {
                return -1;
            }
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: a */
    public static String m30953a(Context context) {
        String str = C16398a.f51288V;
        if (context == null) {
            return str;
        }
        try {
            str = Settings.Secure.getString(context.getContentResolver(), C16443b.f51489a);
            return str == null ? Constants.f8361n : str.toLowerCase();
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                C12296x.m30576a("Failed to get Android ID.", new Object[0]);
            }
            return str;
        }
    }

    /* renamed from: b */
    public static String m30950b(Context context) {
        String str = C16398a.f51288V;
        if (context == null) {
            return str;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return str;
            }
            str = telephonyManager.getSimSerialNumber();
            return str == null ? Constants.f8361n : str;
        } catch (Throwable unused) {
            C12296x.m30576a("Failed to get SIM serial number.", new Object[0]);
            return str;
        }
    }

    /* renamed from: g */
    public static String m30941g() {
        try {
            return Build.SERIAL;
        } catch (Throwable unused) {
            C12296x.m30576a("Failed to get hardware serial number.", new Object[0]);
            return C16398a.f51288V;
        }
    }

    /* renamed from: u */
    private static boolean m30921u() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Throwable th) {
            if (C12296x.m30575a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
        r0 = java.lang.System.getProperty("os.arch");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m30952a(android.content.Context r4, boolean r5) {
        /*
            r0 = 0
            java.lang.String r1 = "fail"
            if (r5 == 0) goto L4b
            java.lang.String r5 = "ro.product.cpu.abilist"
            java.lang.String r5 = com.tencent.bugly.proguard.C12300z.m30544a(r4, r5)     // Catch: java.lang.Throwable -> L49
            boolean r2 = com.tencent.bugly.proguard.C12300z.m30532a(r5)     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L17
            boolean r2 = r5.equals(r1)     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L1d
        L17:
            java.lang.String r5 = "ro.product.cpu.abi"
            java.lang.String r5 = com.tencent.bugly.proguard.C12300z.m30544a(r4, r5)     // Catch: java.lang.Throwable -> L49
        L1d:
            boolean r4 = com.tencent.bugly.proguard.C12300z.m30532a(r5)     // Catch: java.lang.Throwable -> L49
            if (r4 != 0) goto L4b
            boolean r4 = r5.equals(r1)     // Catch: java.lang.Throwable -> L49
            if (r4 == 0) goto L2a
            goto L4b
        L2a:
            java.lang.Class<com.tencent.bugly.crashreport.common.info.b> r4 = com.tencent.bugly.crashreport.common.info.C12214b.class
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            java.lang.String r2 = "ABI list: "
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L49
            r0.append(r5)     // Catch: java.lang.Throwable -> L49
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L49
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L49
            com.tencent.bugly.proguard.C12296x.m30574b(r4, r0, r3)     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = ","
            java.lang.String[] r4 = r5.split(r4)     // Catch: java.lang.Throwable -> L49
            r0 = r4[r2]     // Catch: java.lang.Throwable -> L49
            goto L4b
        L49:
            r4 = move-exception
            goto L60
        L4b:
            if (r0 != 0) goto L53
            java.lang.String r4 = "os.arch"
            java.lang.String r0 = java.lang.System.getProperty(r4)     // Catch: java.lang.Throwable -> L49
        L53:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r4.<init>()     // Catch: java.lang.Throwable -> L49
            r4.append(r0)     // Catch: java.lang.Throwable -> L49
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L49
            return r4
        L60:
            boolean r5 = com.tencent.bugly.proguard.C12296x.m30575a(r4)
            if (r5 != 0) goto L69
            r4.printStackTrace()
        L69:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C12214b.m30952a(android.content.Context, boolean):java.lang.String");
    }

    /* renamed from: h */
    public static long m30939h() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return -1L;
        }
    }

    /* renamed from: i */
    public static long m30937i() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return -1L;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:33:0x0074
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: j */
    public static long m30935j() {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C12214b.m30935j():long");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find immediate dominator for block B:59:0x00ee in {1, 8, 12, 17, 18, 22, 26, 31, 32, 35, 39, 44, 45, 48, 52, 57, 58, 61, 62, 64, 67, 69, 73, 75, 79, 81, 85, 89, 91, 95, 96} preds:[]
        	at jadx.core.dex.visitors.blocks.BlockProcessor.calcImmediateDominators(BlockProcessor.java:281)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:233)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:50)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: k */
    public static long m30933k() {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C12214b.m30933k():long");
    }

    /* renamed from: l */
    public static long m30931l() {
        if (!m30921u()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (C12296x.m30575a(th)) {
                return -2L;
            }
            th.printStackTrace();
            return -2L;
        }
    }

    /* renamed from: m */
    public static long m30929m() {
        if (!m30921u()) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable th) {
            if (C12296x.m30575a(th)) {
                return -2L;
            }
            th.printStackTrace();
            return -2L;
        }
    }

    /* renamed from: n */
    public static String m30928n() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return C16398a.f51288V;
        }
    }

    /* renamed from: o */
    public static String m30927o() {
        try {
            return Build.BRAND;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return C16398a.f51288V;
        }
    }

    /* renamed from: c */
    public static String m30948c(Context context) {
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
            if (C12296x.m30575a(e)) {
                return "unknown";
            }
            e.printStackTrace();
            return "unknown";
        }
    }

    /* renamed from: d */
    public static String m30946d(Context context) {
        String a = C12300z.m30544a(context, "ro.miui.ui.version.name");
        if (C12300z.m30532a(a) || a.equals(C16398a.f51288V)) {
            String a2 = C12300z.m30544a(context, "ro.build.version.emui");
            if (C12300z.m30532a(a2) || a2.equals(C16398a.f51288V)) {
                String a3 = C12300z.m30544a(context, "ro.lenovo.series");
                if (C12300z.m30532a(a3) || a3.equals(C16398a.f51288V)) {
                    String a4 = C12300z.m30544a(context, "ro.build.nubia.rom.name");
                    if (C12300z.m30532a(a4) || a4.equals(C16398a.f51288V)) {
                        String a5 = C12300z.m30544a(context, "ro.meizu.product.model");
                        if (C12300z.m30532a(a5) || a5.equals(C16398a.f51288V)) {
                            String a6 = C12300z.m30544a(context, "ro.build.version.opporom");
                            if (C12300z.m30532a(a6) || a6.equals(C16398a.f51288V)) {
                                String a7 = C12300z.m30544a(context, "ro.vivo.os.build.display.id");
                                if (C12300z.m30532a(a7) || a7.equals(C16398a.f51288V)) {
                                    String a8 = C12300z.m30544a(context, "ro.aa.romver");
                                    if (C12300z.m30532a(a8) || a8.equals(C16398a.f51288V)) {
                                        String a9 = C12300z.m30544a(context, "ro.lewa.version");
                                        if (C12300z.m30532a(a9) || a9.equals(C16398a.f51288V)) {
                                            String a10 = C12300z.m30544a(context, "ro.gn.gnromvernumber");
                                            if (C12300z.m30532a(a10) || a10.equals(C16398a.f51288V)) {
                                                String a11 = C12300z.m30544a(context, "ro.build.tyd.kbstyle_version");
                                                if (C12300z.m30532a(a11) || a11.equals(C16398a.f51288V)) {
                                                    return C12300z.m30544a(context, "ro.build.fingerprint") + "/" + C12300z.m30544a(context, "ro.build.rom.id");
                                                }
                                                return "dido/" + a11;
                                            }
                                            return "amigo/" + a10 + "/" + C12300z.m30544a(context, "ro.build.display.id");
                                        }
                                        return "tcl/" + a9 + "/" + C12300z.m30544a(context, "ro.build.display.id");
                                    }
                                    return "htc/" + a8 + "/" + C12300z.m30544a(context, "ro.build.description");
                                }
                                return "vivo/FUNTOUCH/" + a7;
                            }
                            return "Oppo/COLOROS/" + a6;
                        }
                        return "Meizu/FLYME/" + C12300z.m30544a(context, "ro.build.display.id");
                    }
                    return "Zte/NUBIA/" + a4 + AbstractC17582d.f55805a + C12300z.m30544a(context, "ro.build.nubia.rom.code");
                }
                String a12 = C12300z.m30544a(context, "ro.build.version.incremental");
                return "Lenovo/VIBE/" + a12;
            }
            return "HuaWei/EMOTION/" + a2;
        }
        return "XiaoMi/MIUI/" + a;
    }

    /* renamed from: e */
    public static String m30944e(Context context) {
        return C12300z.m30544a(context, "ro.board.platform");
    }

    /* renamed from: p */
    public static boolean m30926p() {
        boolean z;
        String[] strArr = f41460a;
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

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:32:0x0089
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: q */
    public static java.lang.String m30925q() {
        /*
            java.lang.String r0 = "/sys/block/mmcblk0/device/cid"
            java.lang.String r1 = "/sys/block/mmcblk0/device/name"
            java.lang.String r2 = ","
            java.lang.String r3 = "/sys/block/mmcblk0/device/type"
            r4 = 0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La4
            r5.<init>()     // Catch: java.lang.Throwable -> La4
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> La4
            r6.<init>(r3)     // Catch: java.lang.Throwable -> La4
            boolean r6 = r6.exists()     // Catch: java.lang.Throwable -> La4
            if (r6 == 0) goto L30
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> La4
            java.io.FileReader r7 = new java.io.FileReader     // Catch: java.lang.Throwable -> La4
            r7.<init>(r3)     // Catch: java.lang.Throwable -> La4
            r6.<init>(r7)     // Catch: java.lang.Throwable -> La4
            java.lang.String r3 = r6.readLine()     // Catch: java.lang.Throwable -> L95
            if (r3 == 0) goto L2c
            r5.append(r3)     // Catch: java.lang.Throwable -> L95
        L2c:
            r6.close()     // Catch: java.lang.Throwable -> L95
            goto L31
        L30:
            r6 = r4
        L31:
            r5.append(r2)     // Catch: java.lang.Throwable -> L95
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L95
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L95
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> L95
            if (r3 == 0) goto L56
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L95
            java.io.FileReader r7 = new java.io.FileReader     // Catch: java.lang.Throwable -> L95
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L95
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L95
            java.lang.String r1 = r3.readLine()     // Catch: java.lang.Throwable -> L90
            if (r1 == 0) goto L52
            r5.append(r1)     // Catch: java.lang.Throwable -> L90
        L52:
            r3.close()     // Catch: java.lang.Throwable -> L90
            goto L57
        L56:
            r3 = r6
        L57:
            r5.append(r2)     // Catch: java.lang.Throwable -> L90
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L90
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L90
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> L90
            if (r1 == 0) goto L79
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L90
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L90
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L90
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L90
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L8c
            if (r0 == 0) goto L7a
            r5.append(r0)     // Catch: java.lang.Throwable -> L8c
            goto L7a
        L79:
            r1 = r3
        L7a:
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L8c
            if (r1 == 0) goto L88
            r1.close()     // Catch: java.io.IOException -> L84
            goto L88
        L84:
            r1 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r1)
        L88:
            return r0
        L89:
            r0 = move-exception
            r3 = r1
            goto L99
        L8c:
            goto La5
        L8e:
            r0 = move-exception
            goto L99
        L90:
            r1 = r3
            goto La5
        L92:
            r0 = move-exception
            r3 = r6
            goto L99
        L95:
            r1 = r6
            goto La5
        L97:
            r0 = move-exception
            r3 = r4
        L99:
            if (r3 == 0) goto La3
            r3.close()     // Catch: java.io.IOException -> L9f
            goto La3
        L9f:
            r1 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r1)
        La3:
            throw r0
        La4:
            r1 = r4
        La5:
            if (r1 == 0) goto Laf
            r1.close()     // Catch: java.io.IOException -> Lab
            goto Laf
        Lab:
            r0 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r0)
        Laf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C12214b.m30925q():java.lang.String");
    }

    /* renamed from: f */
    public static String m30942f(Context context) {
        StringBuilder sb = new StringBuilder();
        String a = C12300z.m30544a(context, "ro.genymotion.version");
        if (a != null) {
            sb.append("ro.genymotion.version");
            sb.append("|");
            sb.append(a);
            sb.append("\n");
        }
        String a2 = C12300z.m30544a(context, "androVM.vbox_dpi");
        if (a2 != null) {
            sb.append("androVM.vbox_dpi");
            sb.append("|");
            sb.append(a2);
            sb.append("\n");
        }
        String a3 = C12300z.m30544a(context, "qemu.sf.fake_camera");
        if (a3 != null) {
            sb.append("qemu.sf.fake_camera");
            sb.append("|");
            sb.append(a3);
        }
        return sb.toString();
    }

    /* renamed from: g */
    public static String m30940g(Context context) {
        Throwable th;
        String readLine;
        StringBuilder sb = new StringBuilder();
        if (f41463d == null) {
            f41463d = C12300z.m30544a(context, "ro.secure");
        }
        if (f41463d != null) {
            sb.append("ro.secure");
            sb.append("|");
            sb.append(f41463d);
            sb.append("\n");
        }
        if (f41464e == null) {
            f41464e = C12300z.m30544a(context, "ro.debuggable");
        }
        if (f41464e != null) {
            sb.append("ro.debuggable");
            sb.append("|");
            sb.append(f41464e);
            sb.append("\n");
        }
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/status"));
            do {
                try {
                    readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C12296x.m30575a(th);
                        return sb.toString();
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e) {
                                C12296x.m30575a(e);
                            }
                        }
                    }
                }
            } while (!readLine.startsWith("TracerPid:"));
            if (readLine != null) {
                String trim = readLine.substring(10).trim();
                sb.append("tracer_pid");
                sb.append("|");
                sb.append(trim);
            }
            String sb2 = sb.toString();
            try {
                bufferedReader.close();
            } catch (IOException e2) {
                C12296x.m30575a(e2);
            }
            return sb2;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:12:0x003b
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: r */
    public static java.lang.String m30924r() {
        /*
            java.lang.String r0 = "/sys/class/power_supply/battery/capacity"
            java.lang.String r1 = "/sys/class/power_supply/usb/online"
            java.lang.String r2 = "\n"
            java.lang.String r3 = "/sys/class/power_supply/ac/online"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 0
            java.io.File r6 = new java.io.File     // Catch: java.lang.Throwable -> Lae
            r6.<init>(r3)     // Catch: java.lang.Throwable -> Lae
            boolean r6 = r6.exists()     // Catch: java.lang.Throwable -> Lae
            java.lang.String r7 = "|"
            if (r6 == 0) goto L42
            java.io.BufferedReader r6 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lae
            java.io.FileReader r8 = new java.io.FileReader     // Catch: java.lang.Throwable -> Lae
            r8.<init>(r3)     // Catch: java.lang.Throwable -> Lae
            r6.<init>(r8)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r3 = r6.readLine()     // Catch: java.lang.Throwable -> L3f
            if (r3 == 0) goto L36
            java.lang.String r5 = "ac_online"
            r4.append(r5)     // Catch: java.lang.Throwable -> L3f
            r4.append(r7)     // Catch: java.lang.Throwable -> L3f
            r4.append(r3)     // Catch: java.lang.Throwable -> L3f
        L36:
            r6.close()     // Catch: java.lang.Throwable -> L3f
            r5 = r6
            goto L42
        L3b:
            r0 = move-exception
            r5 = r6
            goto Lb1
        L3f:
            r5 = r6
            goto Lbc
        L42:
            r4.append(r2)     // Catch: java.lang.Throwable -> Lae
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> Lae
            r3.<init>(r1)     // Catch: java.lang.Throwable -> Lae
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> Lae
            if (r3 == 0) goto L75
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lae
            java.io.FileReader r6 = new java.io.FileReader     // Catch: java.lang.Throwable -> Lae
            r6.<init>(r1)     // Catch: java.lang.Throwable -> Lae
            r3.<init>(r6)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r1 = r3.readLine()     // Catch: java.lang.Throwable -> L73
            if (r1 == 0) goto L6b
            java.lang.String r5 = "usb_online"
            r4.append(r5)     // Catch: java.lang.Throwable -> L73
            r4.append(r7)     // Catch: java.lang.Throwable -> L73
            r4.append(r1)     // Catch: java.lang.Throwable -> L73
        L6b:
            r3.close()     // Catch: java.lang.Throwable -> L73
            r5 = r3
            goto L75
        L70:
            r0 = move-exception
            r5 = r3
            goto Lb1
        L73:
            r5 = r3
            goto Lbc
        L75:
            r4.append(r2)     // Catch: java.lang.Throwable -> Lae
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lae
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lae
            boolean r1 = r1.exists()     // Catch: java.lang.Throwable -> Lae
            if (r1 == 0) goto La7
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> Lae
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> Lae
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Lae
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lae
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> La5
            if (r0 == 0) goto L9e
            java.lang.String r2 = "battery_capacity"
            r4.append(r2)     // Catch: java.lang.Throwable -> La5
            r4.append(r7)     // Catch: java.lang.Throwable -> La5
            r4.append(r0)     // Catch: java.lang.Throwable -> La5
        L9e:
            r1.close()     // Catch: java.lang.Throwable -> La5
            goto La8
        La2:
            r0 = move-exception
            r5 = r1
            goto Lb1
        La5:
            r5 = r1
            goto Lbc
        La7:
            r1 = r5
        La8:
            if (r1 == 0) goto Lc6
            r1.close()     // Catch: java.io.IOException -> Lc2
            goto Lc6
        Lae:
            goto Lbc
        Lb0:
            r0 = move-exception
        Lb1:
            if (r5 == 0) goto Lbb
            r5.close()     // Catch: java.io.IOException -> Lb7
            goto Lbb
        Lb7:
            r1 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r1)
        Lbb:
            throw r0
        Lbc:
            if (r5 == 0) goto Lc6
            r5.close()     // Catch: java.io.IOException -> Lc2
            goto Lc6
        Lc2:
            r0 = move-exception
            com.tencent.bugly.proguard.C12296x.m30575a(r0)
        Lc6:
            java.lang.String r0 = r4.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.common.info.C12214b.m30924r():java.lang.String");
    }

    /* renamed from: h */
    public static String m30938h(Context context) {
        StringBuilder sb = new StringBuilder();
        String a = C12300z.m30544a(context, "gsm.sim.state");
        if (a != null) {
            sb.append("gsm.sim.state");
            sb.append("|");
            sb.append(a);
        }
        sb.append("\n");
        String a2 = C12300z.m30544a(context, "gsm.sim.state2");
        if (a2 != null) {
            sb.append("gsm.sim.state2");
            sb.append("|");
            sb.append(a2);
        }
        return sb.toString();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0030 -> B:30:0x0047). Please submit an issue!!! */
    /* renamed from: s */
    public static long m30923s() {
        BufferedReader bufferedReader;
        float f = 0.0f;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/uptime"));
            } catch (Throwable unused) {
            }
        } catch (IOException e) {
            C12296x.m30575a(e);
        }
        try {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                f = ((float) (System.currentTimeMillis() / 1000)) - Float.parseFloat(readLine.split(ConstantUtils.PLACEHOLDER_STR_ONE)[0]);
            }
            bufferedReader.close();
        } catch (Throwable unused2) {
            bufferedReader2 = bufferedReader;
            try {
                C12296x.m30576a("Failed to get boot time of device.", new Object[0]);
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return f;
            } catch (Throwable th) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e2) {
                        C12296x.m30575a(e2);
                    }
                }
                throw th;
            }
        }
        return f;
    }

    /* renamed from: i */
    public static boolean m30936i(Context context) {
        if (m30932k(context) != null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String[] strArr = f41462c;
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

    /* renamed from: k */
    private static String m30932k(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String[] strArr = f41461b;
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

    /* renamed from: j */
    public static boolean m30934j(Context context) {
        return (((m30930l(context) | m30919w()) | m30918x()) | m30920v()) > 0;
    }

    /* renamed from: v */
    private static int m30920v() {
        try {
            Method method = Class.forName("android.app.ActivityManagerNative").getMethod("getDefault", new Class[0]);
            method.setAccessible(true);
            return method.invoke(null, new Object[0]).getClass().getName().startsWith("$Proxy") ? 256 : 0;
        } catch (Exception unused) {
            return 256;
        }
    }

    /* renamed from: l */
    private static int m30930l(Context context) {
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

    /* renamed from: w */
    private static int m30919w() {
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

    /* renamed from: x */
    private static int m30918x() {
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
                        } else if (readLine.endsWith(".so") || readLine.endsWith(ShareConstants.JAR_SUFFIX)) {
                            hashSet.add(readLine.substring(readLine.lastIndexOf(ConstantUtils.PLACEHOLDER_STR_ONE) + 1));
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

    /* renamed from: t */
    public static boolean m30922t() {
        double maxMemory = Runtime.getRuntime().maxMemory();
        Double.isNaN(maxMemory);
        float f = (float) (maxMemory / 1048576.0d);
        double d = Runtime.getRuntime().totalMemory();
        Double.isNaN(d);
        float f2 = (float) (d / 1048576.0d);
        float f3 = f - f2;
        C12296x.m30571c("maxMemory : %f", Float.valueOf(f));
        C12296x.m30571c("totalMemory : %f", Float.valueOf(f2));
        C12296x.m30571c("freeMemory : %f", Float.valueOf(f3));
        return f3 < 10.0f;
    }
}
